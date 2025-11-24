<?php
// Establecer la cookie antes de cualquier salida HTML
$cookie_name = "usuario";
$cookie_value = "alumno123";
$expiry_time = time() + (86400 * 7); // 86400 segundos = 1 día
$path = "/";

setcookie($cookie_name, $cookie_value, $expiry_time, $path);
?>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Set Cookie</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@picocss/pico@1/css/pico.min.css">
</head>
<body>
    <main class="container">
        <h1>Cookie 'usuario' establecida</h1>
        <p>Se ha creado una cookie llamada 'usuario' con el valor 'alumno123'.</p>
        <p>Caducará en 7 días.</p>
        <a href="leer_cookie.php" role="button">Ir a leer la cookie</a>
    </main>
</body>
</html>
