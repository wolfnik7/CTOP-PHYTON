<?php
session_start();
if (!isset($_SESSION["usuario"]) || $_SESSION["rol"] != "usuario") {
    header("Location: login.php"); exit;
}
echo "<h2>Bienvenido Usuario ({$_SESSION['usuario']})</h2>";
?>
