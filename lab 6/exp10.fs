module Exp10

open System
open System.Text.RegularExpressions

let reverseString (s: string) =
    new string(Array.rev (s.ToCharArray()))

let isPalindrome (s: string) =
    s = reverseString s

let transformString (s: string) =
    match s with
    | x when x.Length > 0 && x |> Seq.forall Char.IsLetter -> s.ToUpper()
    | x when x.Length > 0 && x |> Seq.forall Char.IsDigit -> s + s
    | _ -> s

let isValidEmail (email: string) =
    Regex.IsMatch(email, @"^[^@\s]+@[^@\s]+\.[^@\s]+$")

printfn "---- Reverse and Palindrome ----"
let words = ["madam"; "hello"; "level"]

words |> List.iter (fun s ->
    printfn "%s -> Reverse: %s, Palindrome: %b"
        s (reverseString s) (isPalindrome s)
)

printfn "\n---- String Transformation ----"
let inputs = ["hello"; "1234"; "abc123"]

inputs |> List.iter (fun s ->
    printfn "%s -> %s" s (transformString s)
)

printfn "\n---- Email Validation ----"
let emails = ["abc@gmail.com"; "hello@yahoo.com"; "invalidemail"]

emails |> List.iter (fun e ->
    printfn "%s -> %b" e (isValidEmail e)
)
