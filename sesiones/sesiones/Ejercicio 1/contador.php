<?php
session_start();

if (isset($_SESSION['visitas'])) {
    $_SESSION['visitas'] += 1;
    echo "Has visitado esta página " . $_SESSION['visitas'] . " veces.";
} else {
    $_SESSION['visitas'] = 1;
    echo "Bienvenido es tu primera visita a esta página.";
}
?>

