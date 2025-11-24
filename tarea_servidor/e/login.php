<?php
session_start();
$usuario = "foc";
$clave = "Fdwes!22";

$error = "";
if ($_SERVER["REQUEST_METHOD"] === "POST") {
    if ($_POST["usuario"] === $usuario && $_POST["clave"] === $clave) {
        $_SESSION["usuario"] = $usuario;
        header("Location: sesion.php"); exit;
    } else {
        $error = "Credenciales incorrectas";
    }
}
?>
<form method="post">
    Usuario: <input name="usuario"><br>
    Contraseña: <input type="password" name="clave"><br>
    <button type="submit">Entrar</button>
    <?php if ($error) echo "<p style='color:red;'>$error</p>"; ?>
</form>
