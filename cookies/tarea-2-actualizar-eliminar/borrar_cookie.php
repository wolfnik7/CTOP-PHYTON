<?php
// Para borrar una cookie, se debe establecer su fecha de expiración en el pasado.
$cookie_name = "usuario";
$expiry_time = time() - 3600; // Una hora en el pasado
$path = "/"; // Es importante usar el mismo path con el que se creó la cookie

// Establecer la cookie con un valor vacío y una fecha de expiración pasada
setcookie($cookie_name, '', $expiry_time, $path);
?>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Borrar Cookie</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@picocss/pico@1/css/pico.min.css">
</head>
<body>
    <main class="container">
        <h1>Cookie Borrada</h1>
        <p>La cookie 'usuario' ha sido eliminada.</p>
        <br>
        <a href="index.html" role="button">Volver al inicio</a>
        <a href="../tarea-1-cookie-basica/leer_cookie.php" role="button" class="secondary">Verificar que la cookie no existe</a>
    </main>
</body>
</html>
