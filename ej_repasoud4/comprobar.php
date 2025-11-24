<?php
session_start();

if (isset($_POST['usuario']) && !empty($_POST['usuario'])) {
    $_SESSION['usuario'] = $_POST['usuario'];
    header('Location: principal.php');
    exit();
} else {
    header('Location: inicio_sesion.php');
    exit();
}
?>
