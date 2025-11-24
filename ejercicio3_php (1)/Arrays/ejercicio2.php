<?php


$productos = [
    "Televisor" => 450,
    "Smartphone" => 800,
    "Portátil" => 1200,
    "Auriculares" => 150,
    "Tablet" => 600
];



$precio_mas_caro = 0;
$nombre_producto_caro = "";


foreach ($productos as $producto => $precio) {

    if ($precio > $precio_mas_caro) {

        $precio_mas_caro = $precio;
        $nombre_producto_caro = $producto;
    }
}


echo "<h1>Lista de Productos:</h1>";
echo "<ul>";
foreach ($productos as $producto => $precio) {
    echo "<li>" . $producto . ": " . $precio . " €</li>";
}
echo "</ul>";

echo "<hr>";
echo "<h2>El producto más caro es:</h2>";
echo "<p><b>" . $nombre_producto_caro . "</b> con un precio de <b>" . $precio_mas_caro . " €</b>.</p>";

?>
