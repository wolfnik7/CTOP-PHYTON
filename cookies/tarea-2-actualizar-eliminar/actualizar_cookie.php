<?php
$message = "";
$error = false;

if ($_SERVER["REQUEST_METHOD"] == "POST") {
    if (isset($_POST["nuevo_valor"])) {
        $nuevo_valor = $_POST["nuevo_valor"];

        // Validar que el valor no contenga caracteres de control
        if (ctype_cntrl($nuevo_valor)) {
            $message = "Error: El valor de la cookie no puede contener caracteres de control.";
            $error = true;
        } else {
            $cookie_name = "usuario";
            $expiry_time = time() + (86400 * 7); // 7 días
            $path = "/";

            setcookie($cookie_name, $nuevo_valor, $expiry_time, $path);
            $message = "Cookie 'usuario' actualizada con éxito a: <strong>" . htmlspecialchars($nuevo_valor) . "</strong>";
        }
    } else {
        $message = "Error: No se proporcionó un nuevo valor.";
        $error = true;
    }
} else {
    $message = "Acceso no permitido.";
    $error = true;
}
?>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Actualizar Cookie</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@picocss/pico@1/css/pico.min.css">
</head>
<body>
    <main class="container">
        <h1>Actualizar Cookie</h1>
        <?php if ($error): ?>
            <article class="error">
                <p><?php echo $message; ?></p>
            </article>
        <?php else: ?>
            <article class="success">
                <p><?php echo $message; ?></p>
            </article>
        <?php endif; ?>
        <br>
        <a href="index.html" role="button">Volver al inicio</a>
        <a href="../tarea-1-cookie-basica/leer_cookie.php" role="button" class="secondary">Ver estado de la cookie</a>
    </main>
</body>
</html>
