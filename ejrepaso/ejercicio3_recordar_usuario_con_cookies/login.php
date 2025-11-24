<?php
// login.php
session_start();

// Si el usuario ya está autenticado, redirigir a index.php
if (isset($_SESSION['username'])) {
    header('Location: index.php');
    exit;
}

$remembered_user = isset($_COOKIE['username']) ? $_COOKIE['username'] : '';
?>
<!DOCTYPE html>
<html>
<head>
    <title>Inicio de Sesión</title>
</head>
<body>
    <h2>Iniciar Sesión</h2>
    <form action="procesar_login.php" method="post">
        <label for="username">Nombre de usuario:</label>
        <input type="text" id="username" name="username" value="<?php echo htmlspecialchars($remembered_user); ?>" required>
        <br>
        <input type="checkbox" id="remember" name="remember">
        <label for="remember">Recordar usuario</label>
        <br>
        <button type="submit">Entrar</button>
    </form>
</body>
</html>