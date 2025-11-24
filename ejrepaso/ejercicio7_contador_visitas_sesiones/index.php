<?php
// index.php
session_start();

// Incrementar el contador de visitas de la sesión
if (isset($_SESSION['visits'])) {
    $_SESSION['visits']++;
} else {
    $_SESSION['visits'] = 1;
}
?>
<!DOCTYPE html>
<html>
<head>
    <title>Contador de Visitas con Sesiones</title>
</head>
<body>
    <h2>Contador de Visitas</h2>
    <p>Has visitado esta página <?php echo $_SESSION['visits']; ?> veces en esta sesión.</p>
    <p>Refresca la página para incrementar el contador.</p>
</body>
</html>