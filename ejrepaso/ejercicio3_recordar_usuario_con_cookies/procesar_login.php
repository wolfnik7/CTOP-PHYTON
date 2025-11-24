<?php
// procesar_login.php
session_start();

if ($_SERVER['REQUEST_METHOD'] === 'POST' && isset($_POST['username'])) {
    $username = $_POST['username'];
    $_SESSION['username'] = $username;

    if (isset($_POST['remember'])) {
        // Recordar el usuario por 30 días
        setcookie('username', $username, time() + (86400 * 30), "/");
    } else {
        // Si no se marca, eliminar la cookie
        if(isset($_COOKIE['username'])) {
            setcookie('username', '', time() - 3600, "/");
        }
    }

    header('Location: index.php');
    exit;
} else {
    header('Location: login.php');
    exit;
}
?>