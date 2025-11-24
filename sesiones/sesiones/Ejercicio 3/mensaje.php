<?php


session_start();


if (!isset($_SESSION['acceso'])) {

    $_SESSION['acceso'] = date("d/m/Y H:i:s");
}

echo "La sesión está activa desde: " . $_SESSION['acceso'];


