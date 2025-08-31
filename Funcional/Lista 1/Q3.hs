{-
Time limit: 200ms
Author: plcecufpe
Valid: true
Solve
Problem Statement

Faça a função "btoi :: String -> Int" que, dada uma string representando um número binário, retorna o inteiro na base 10 dessa string.
O bit menos significativo é o da direita.
Utilize a seguinte função main para chamar btoi
main = do
    s <- getLine
    let result = btoi s
    print result

Input
Uma String

Output
Um Inteiro

Examples

Case: 1
Input
1010

Output
10
-}

import Data.Char
tam :: String -> Int
tam (a:s) | s == [] = 1
          |otherwise = 1 + tam s

potenc :: Int -> Int
potenc 0 = 1
potenc a = 2 * potenc (a-1)

btoi :: String -> Int
btoi [] = 0
btoi (a:s) = potenc (tam ((a:s)) - 1) * (ord a - ord '0') + btoi s

main = do
    s <- getLine
    let result = btoi s
    print result