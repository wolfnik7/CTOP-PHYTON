<?php
// procesar_login.php
session_start();

if ($_SERVER['REQUEST_METHOD'] === 'POST' && isset($_POST['username'])) {
    $_SESSION['username'] = $_POST['username'];
    // Redirigir a la página de bienvenida
    header('Location: welcome.php');
    exit;
} else {
    header('Location: login.php');
    exit;
}
?>