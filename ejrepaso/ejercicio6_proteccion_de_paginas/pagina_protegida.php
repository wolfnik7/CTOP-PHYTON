<?php
// pagina_protegida.php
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
    <title>Página Protegida</title>
</head>
<body>
    <h2>Página Protegida</h2>
    <p>Hola, <?php echo htmlspecialchars($_SESSION['username']); ?>. Solo los usuarios autenticados pueden ver esto.</p>
    <p><a href="index.php">Volver a la página de inicio</a></p>
</body>
</html>