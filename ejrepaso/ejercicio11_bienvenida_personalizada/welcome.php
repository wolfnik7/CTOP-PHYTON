<?php
// welcome.php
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
    <title>Bienvenida</title>
</head>
<body>
    <h1>Página de Bienvenida Personalizada</h1>
    <h2>Hola, <?php echo htmlspecialchars($_SESSION['username']); ?>!</h2>
    <p>Esta es tu página de bienvenida personalizada. ¡Nos alegra tenerte de vuelta!</p>
    <a href="logout.php">Cerrar Sesión</a>
</body>
</html>