<?php
// index.php

// Leer el valor actual de la cookie o inicializarlo a 0
$visits = isset($_COOKIE['visits']) ? $_COOKIE['visits'] : 0;

// Incrementar el contador
$visits++;

// Establecer la cookie para que dure un año
setcookie('visits', $visits, time() + (365 * 24 * 60 * 60));
?>
<!DOCTYPE html>
<html>
<head>
    <title>Contador de Visitas con Cookies</title>
</head>
<body>
    <h2>Contador de Visitas</h2>
    <p>Has visitado esta página un total de <?php echo $visits; ?> veces.</p>
    <p>Cierra y vuelve a abrir el navegador, el contador persistirá.</p>
</body>
</html>