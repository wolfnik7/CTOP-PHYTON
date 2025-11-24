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
    <title>Página de Inicio</title>
</head>
<body>
    <h2>Bienvenido, <?php echo htmlspecialchars($_SESSION['username']); ?>!</h2>
    <p>Tu rol es: <?php echo htmlspecialchars($_SESSION['role']); ?></p>

    <?php if ($_SESSION['role'] === 'admin'): ?>
        <div style="border: 1px solid #ccc; padding: 10px; margin-top: 20px;">
            <h3>Panel de Administrador</h3>
            <p>Este contenido solo es visible para administradores.</p>
        </div>
    <?php endif; ?>

    <p>Esta es la página de inicio.</p>
    <a href="logout.php">Cerrar Sesión</a>
</body>
</html>