<?php
// index.php
session_start();

// Si el usuario no está autenticado, redirigir a login.php
if (!isset($_SESSION['username'])) {
    header('Location: login.php');
    exit;
}
?>
<!DOCTYPE html>
<html>
<head>
    <title>Página de Inicio Segura</title>
</head>
<body>
    <h2>Bienvenido, <?php echo htmlspecialchars($_SESSION['username']); ?>!</h2>
    <p>Has iniciado sesión de forma segura.</p>
    <a href="logout.php">Cerrar Sesión</a>
</body>
</html>