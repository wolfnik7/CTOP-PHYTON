<?php
session_start();
if (!isset($_SESSION["usuario"]) || $_SESSION["rol"] != "administrador") {
    header("Location: login.php"); exit;
}
echo "<h2>Bienvenido Administrador ({$_SESSION['usuario']})</h2>";
?>
