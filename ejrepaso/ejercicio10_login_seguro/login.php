<?php
// login.php
session_start();

// Si el usuario ya está autenticado, redirigir a index.php
if (isset($_SESSION['username'])) {
    header('Location: index.php');
    exit;
}
?>
<!DOCTYPE html>
<html>
<head>
    <title>Inicio de Sesión Seguro</title>
</head>
<body>
    <h2>Iniciar Sesión</h2>
    <?php if (isset($_GET['error'])): ?>
        <p style="color:red;">Usuario o contraseña incorrectos.</p>
    <?php endif; ?>
    <form action="procesar_login.php" method="post">
        <label for="username">Nombre de usuario:</label>
        <input type="text" id="username" name="username" required>
        <br>
        <label for="password">Contraseña:</label>
        <input type="password" id="password" name="password" required>
        <br>
        <button type="submit">Entrar</button>
    </form>
    <p>Para registrar un nuevo usuario, visita <a href="register.php">register.php</a>.</p>
</body>
</html>