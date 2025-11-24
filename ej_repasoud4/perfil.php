<?php
session_start();

// This is the protection block. You can copy this to any page you want to protect.
if (!isset($_SESSION['usuario'])) {
    header('Location: inicio_sesion.php');
    exit();
}

// The rest of the page will only be shown to authenticated users.
?>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Perfil de Usuario</title>
</head>
<body>
    <h1>Perfil de <?php echo htmlspecialchars($_SESSION['usuario']); ?></h1>
    <p>Esta es tu página de perfil personal. Solo tú puedes ver esto.</p>
    <p><a href="principal.php">Volver a la página principal</a></p>
    <p><a href="logout.php">Cerrar sesión</a></p>
</body>
</html>
