<?php
// logout.php
session_start();
// No destruir la sesión completa para mantener el contador de visitas, solo desloguear al usuario
unset($_SESSION['username']);
header('Location: login.php');
exit;
?>