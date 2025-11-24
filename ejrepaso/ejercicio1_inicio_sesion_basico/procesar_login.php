<?php
// procesar_login.php
session_start();

if ($_SERVER['REQUEST_METHOD'] === 'POST' && isset($_POST['username'])) {
    $_SESSION['username'] = $_POST['username'];
    header('Location: index.php');
    exit;
} else {
    header('Location: login.php');
    exit;
}
?>