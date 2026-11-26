open System

// Asynchronous Task 1
let task1 =
    async {
        printfn "Task 1 started: Downloading data..."
        do! Async.Sleep(3000)
        printfn "Task 1 completed!"
        return "Data Downloaded"
    }

// Asynchronous Task 2
let task2 =
    async {
        printfn "Task 2 started: Processing data..."
        do! Async.Sleep(2000)
        printfn "Task 2 completed!"
        return "Data Processed"
    }

// Asynchronous Task 3
let task3 =
    async {
        printfn "Task 3 started: Saving data..."
        do! Async.Sleep(1000)
        printfn "Task 3 completed!"
        return "Data Saved"
    }

// Main program
printfn "Starting parallel execution...\n"

// Execute all three tasks concurrently
let results =
    [task1; task2; task3]
    |> Async.Parallel
    |> Async.RunSynchronously

// Display final results
printfn "\nAll tasks completed!"
printfn "\nResults:"

results |> Array.iter (fun result -> printfn "%s" result)

printfn "\nProgram finished successfully!"
