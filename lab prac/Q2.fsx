let reverse (s: string) = 
    new string(Array.rev (s.ToCharArray()))

let isPalindrome s = 
    s = reverse s

printfn "%s %b" (reverse "level") (isPalindrome "level")
printfn "%s %b" (reverse "hello") (isPalindrome "hello")

let transform (s: string) =
    match s with
    | x when Seq.forall System.Char.IsLetter x -> x.ToUpper()
    | x when Seq.forall System.Char.IsDigit x -> x + x
    | _ -> s

printfn "%s" (transform "abc")
printfn "%s" (transform "123")
printfn "%s" (transform "a1b")
