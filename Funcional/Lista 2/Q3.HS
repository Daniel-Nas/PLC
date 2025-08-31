{-
Time limit: 1000ms
Author: plcecufpe
Valid: true
Solve
Problem Statement

diâmetro de uma arvore
Dado o seguinte tipo algébrico:
data Tree t = Nilt |
              Node t (Tree t) (Tree t)
              deriving (Read)
Escreva a função: "maiorDiametro :: Ord t => Tree t -> Int", que calcula o maior diâmetro de uma arvore. o diâmetro de uma árvore e maior distância entre entre dois nós.
Utilize a seguinte função main para chamar maiorDiametro:
main = do
       s <- getLine
       let result = maiorDiametro (read s::Tree Int)
       print result
Input
Uma árvore de inteiros

Output
Um inteiro

Examples
Case: 1
Input
(Node 5 (Node 3 (Node 2 Nilt Nilt) (Node 4 Nilt Nilt)) (Node 6 Nilt (Node 7 Nilt Nilt)))

Output
5
-}

data Tree t = Nilt | Node t (Tree t) (Tree t) deriving (Read)

maiorDiametro :: Tree t -> Int
maiorDiametro Nilt = 0
maiorDiametro (Node _ left right) = maximum [altura left + altura right + 1, maiorDiametro left, maiorDiametro right]
  where
    altura Nilt = 0
    altura (Node _ l r) = 1 + max (altura l) (altura r)

main = do
    s <- getLine
    let result = maiorDiametro (read s :: Tree Int)
    print result
