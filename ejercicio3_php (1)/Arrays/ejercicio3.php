<?php


$matriz = [
    [1, 2, 3],
    [4, 5, 6],
    [7, 8, 9]
];


$suma_diagonal = 0;


for ($i = 0; $i < 3; $i++) {
    $suma_diagonal += $matriz[$i][$i];
}


echo "<h1>Suma de la Diagonal Principal</h1>";
echo "<p>La suma de la diagonal es: <b>" . $suma_diagonal . "</b></p>";

?>
