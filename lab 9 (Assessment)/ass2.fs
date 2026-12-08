open System
open Microsoft.Data.Sqlite

// 1. Student status using Discriminated Union
type StudentStatus =
    | Active
    | Inactive

// 2. Student record
type Student = {
    Id: int
    Name: string
    Marks: float
    Status: StudentStatus
}

let connectionString = "Data Source=students.db"

// Convert status into string
let statusToString status =
    match status with
    | Active -> "Active"
    | Inactive -> "Inactive"

// Convert string into status
let stringToStatus status =
    match status with
    | "Active" -> Active
    | _ -> Inactive

// 3. Create database table
let createTable() = async {
    use con = new SqliteConnection(connectionString)
    do! con.OpenAsync() |> Async.AwaitTask

    use cmd = con.CreateCommand()
    cmd.CommandText <-
        "CREATE TABLE IF NOT EXISTS Students
         (Id INTEGER PRIMARY KEY, Name TEXT, Marks REAL, Status TEXT)"

    let! _ = cmd.ExecuteNonQueryAsync() |> Async.AwaitTask
    return ()
}

// 4. CREATE operation
let addStudent (s: Student) = async {
    use con = new SqliteConnection(connectionString)
    do! con.OpenAsync() |> Async.AwaitTask

    use cmd = con.CreateCommand()
    cmd.CommandText <-
        "INSERT INTO Students VALUES ($id, $name, $marks, $status)"

    cmd.Parameters.AddWithValue("$id", s.Id) |> ignore
    cmd.Parameters.AddWithValue("$name", s.Name) |> ignore
    cmd.Parameters.AddWithValue("$marks", s.Marks) |> ignore
    cmd.Parameters.AddWithValue("$status", statusToString s.Status) |> ignore

    let! _ = cmd.ExecuteNonQueryAsync() |> Async.AwaitTask
    return ()
}

// 5. READ operation
let getStudents() = async {
    use con = new SqliteConnection(connectionString)
    do! con.OpenAsync() |> Async.AwaitTask

    use cmd = con.CreateCommand()
    cmd.CommandText <- "SELECT * FROM Students"

    let! reader =
        cmd.ExecuteReaderAsync() |> Async.AwaitTask

    use reader = reader
    let students = ResizeArray<Student>()

    let mutable reading = true

    while reading do
        let! hasRow = reader.ReadAsync() |> Async.AwaitTask

        if hasRow then
            students.Add({
                Id = reader.GetInt32(0)
                Name = reader.GetString(1)
                Marks = reader.GetDouble(2)
                Status = stringToStatus (reader.GetString(3))
            })
        else
            reading <- false

    return students |> Seq.toList
}

// 6. UPDATE operation
let updateStudent id marks = async {
    use con = new SqliteConnection(connectionString)
    do! con.OpenAsync() |> Async.AwaitTask

    use cmd = con.CreateCommand()
    cmd.CommandText <-
        "UPDATE Students SET Marks = $marks WHERE Id = $id"

    cmd.Parameters.AddWithValue("$marks", marks) |> ignore
    cmd.Parameters.AddWithValue("$id", id) |> ignore

    let! result = cmd.ExecuteNonQueryAsync() |> Async.AwaitTask

    if result = 0 then
        return failwith "Student not found"
    else
        return ()
}

// 7. DELETE operation
let deleteStudent id = async {
    use con = new SqliteConnection(connectionString)
    do! con.OpenAsync() |> Async.AwaitTask

    use cmd = con.CreateCommand()
    cmd.CommandText <- "DELETE FROM Students WHERE Id = $id"

    cmd.Parameters.AddWithValue("$id", id) |> ignore

    let! _ = cmd.ExecuteNonQueryAsync() |> Async.AwaitTask
    return ()
}

// 8. Pattern matching
let getResult marks =
    match marks with
    | m when m >= 80.0 -> "Excellent"
    | m when m >= 40.0 -> "Pass"
    | _ -> "Fail"

// 9. Main function
[<EntryPoint>]
let main argv =

    async {
        do! createTable()

        // Add students
        do! addStudent {
            Id = 1
            Name = "Rahul"
            Marks = 85.0
            Status = Active
        }

        do! addStudent {
            Id = 2
            Name = "Aman"
            Marks = 35.0
            Status = Inactive
        }

        // Update student marks
        do! updateStudent 2 55.0

        // Read all students
        let! students = getStudents()

        printfn "\nAll Students:"
        students |> List.iter (printfn "%A")

        // FILTER: Find active students
        let activeStudents =
            students
            |> List.filter (fun s -> s.Status = Active)

        printfn "\nActive Students:"
        activeStudents |> List.iter (printfn "%A")

        // MAP: Convert student data into result
        let results =
            students
            |> List.map (fun s -> s.Name, getResult s.Marks)

        printfn "\nStudent Results:"
        results |> List.iter (printfn "%A")

        // Delete student
        do! deleteStudent 2

        printfn "\nAfter Deletion:"
        let! finalStudents = getStudents()
        finalStudents |> List.iter (printfn "%A")

    } |> Async.RunSynchronously

    0
