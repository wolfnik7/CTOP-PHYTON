<?php
session_start();

if (isset($_SESSION['usuario'])) {
    echo "<h1>Bienvenido, " . htmlspecialchars($_SESSION['usuario']) . "</h1>";
    echo '<a href="logout.php">Cerrar sesión</a>';
} else {
    header('Location: inicio_sesion.php');
    exit();
}
?>
