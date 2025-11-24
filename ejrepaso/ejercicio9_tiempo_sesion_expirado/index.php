<?php
// index.php
session_start();

// Tiempo de inactividad en segundos (ej. 10 segundos)
$inactive = 10;

// Verificar si el usuario está autenticado
if (!isset($_SESSION['username'])) {
    header('Location: login.php');
    exit;
}

// Verificar si la sesión ha expirado
if (isset($_SESSION['last_activity']) && (time() - $_SESSION['last_activity'] > $inactive)) {
    session_unset();
    session_destroy();
    header('Location: login.php?expired=1');
    exit;
}

// Actualizar el tiempo de la última actividad
$_SESSION['last_activity'] = time();

?>
<!DOCTYPE html>
<html>
<head>
    <title>Página de Inicio</title>
</head>
<body>
    <h2>Bienvenido, <?php echo htmlspecialchars($_SESSION['username']); ?>!</h2>
    <p>Tu sesión expirará después de <?php echo $inactive; ?> segundos de inactividad.</p>
    <p>Refresca la página o navega para mantener la sesión activa.</p>
    <a href="logout.php">Cerrar Sesión</a>
</body>
</html>