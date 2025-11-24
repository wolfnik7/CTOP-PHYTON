<!DOCTYPE html>
<html>
<head>
    <title>Leer Cookie</title>
</head>
<body>
<h1>Lectura de Cookie</h1>
<?php
$nombre_cookie = "usuario";


if (isset($_COOKIE[$nombre_cookie])) {
    $valor = $_COOKIE[$nombre_cookie];
    echo "<p><strong>Cookie encontrada!</strong></p>";
    echo "<p>Nombre de la cookie: <strong>" . $nombre_cookie . "</strong></p>";
    echo "<p>Valor almacenado: <strong>" . $valor . "</strong></p>";


    echo "<p><strong>Fecha de expiracion:</strong> No se puede determinar desde PHP. Las cookies no envian su fecha de expiracion de vuelta al servidor.</p>";
    echo "<p><em>Explicacion:</em> Cuando una cookie se envia desde el navegador al servidor, solo se transmite el nombre y el valor. El navegador mantiene la fecha de expiracion internamente, pero no la comparte con PHP.</p>";
} else {
    echo "<p><strong>No hay cookie</strong></p>";
    echo "<p>La cookie '" . $nombre_cookie . "' no existe o ha expirado.</p>";
    echo "<p><a href='set_cookie.php'>Establecer cookie nuevamente</a></p>";
}
?>

<hr>
<p><a href="set_cookie.php">Volver a establecer cookie</a></p>
</body>
</html>
