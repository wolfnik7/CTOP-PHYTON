<?php
session_start();

if (isset($_SESSION['usuario'])) {
    header('Location: principal.php');
    exit();
} else {
    header('Location: inicio_sesion.php');
    exit();
}
?>
