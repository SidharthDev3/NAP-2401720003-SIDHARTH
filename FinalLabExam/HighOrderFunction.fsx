let numbers = [1; 2; 3; 4; 5; 6]
printfn "Original Numbers: %A" numbers

let doubled = List.map (fun x -> x * 2) numbers
printfn "Doubled Numbers: %A" doubled

let evenNumbers = List.filter (fun x -> x % 2 = 0) numbers
printfn "Even Numbers: %A" evenNumbers

let sum = List.fold (fun acc x -> acc + x) 0 numbers
printfn "Sum of Numbers: %A" sum

let multiply x y = x * y
let triple = multiply 3
let result = List.map triple [1; 2; 3]
printfn "Currying Function in [1;2;3] %A" result

let oddSquares =
    numbers
    |> List.filter (fun x -> x % 2 <> 0)
    |> List.map (fun x -> x * x)

printfn "Odd squares: %A" oddSquares



