<?php
// No hay necesidad de llamar a setcookie() aquí, solo leemos la cookie existente.
$cookie_name = "usuario";
$cookie_value = null;
$expiry_date_str = "No se puede determinar";

if (isset($_COOKIE[$cookie_name])) {
    $cookie_value = htmlspecialchars($_COOKIE[$cookie_name]);

    // Nota: No es posible leer la fecha de expiración de una cookie desde el servidor con PHP.
    // La información de expiración solo es gestionada por el navegador.
    // Lo que podemos hacer es mostrar la fecha en que *creemos* que expirará, basada en cómo la establecimos.
    $expiry_time = time() + (86400 * 7);
    $expiry_date_str = date("Y-m-d", $expiry_time);
} 
?>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Leer Cookie</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@picocss/pico@1/css/pico.min.css">
</head>
<body>
    <main class="container">
        <h1>Valor de la Cookie 'usuario'</h1>
        <?php if ($cookie_value !== null): ?>
            <p>El valor de la cookie 'usuario' es: <strong><?php echo $cookie_value; ?></strong></p>
            <p>Fecha de expiración estimada: <strong><?php echo $expiry_date_str; ?></strong></p>
        <?php else: ?>
            <p>No se encontró la cookie 'usuario'.</p>
        <?php endif; ?>
        <br>
        <a href="set_cookie.php">Volver a establecer la cookie</a>
    </main>
</body>
</html>
