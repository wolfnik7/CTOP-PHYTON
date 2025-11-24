<?php
session_start();

$error = "";

if ($_SERVER["REQUEST_METHOD"] == "POST") {
    $usuario = isset($_POST["usuario"]) ? $_POST["usuario"] : "";
    $clave = isset($_POST["clave"]) ? $_POST["clave"] : "";
    $rol = isset($_POST["rol"]) ? $_POST["rol"] : "";


    if ($usuario == "admin" && $clave == "admin123" && $rol == "administrador") {
        $_SESSION["usuario"] = $usuario;
        $_SESSION["rol"] = $rol;
        header("Location: admin.php");
        exit;
    } elseif ($usuario == "user" && $clave == "user123" && $rol == "usuario") {
        $_SESSION["usuario"] = $usuario;
        $_SESSION["rol"] = $rol;
        header("Location: user.php");
        exit;
    } else {
        $error = "Credenciales incorrectas";
    }
}
?>
<!DOCTYPE html>
<html>
<head>
    <title>Login </title>
</head>
<body>
<form method="post" action="login.php">
    Usuario: <input type="text" name="usuario"><br>
    Contraseña: <input type="password" name="clave"><br>
    Rol:
    <select name="rol">
        <option value="administrador">Administrador</option>
        <option value="usuario">Usuario</option>
    </select><br>
    <button type="submit">Iniciar sesión</button>
</form>
<?php
if ($error) {
    echo "<p style='color:red;'>$error</p>";
}
?>
</body>
</html>
