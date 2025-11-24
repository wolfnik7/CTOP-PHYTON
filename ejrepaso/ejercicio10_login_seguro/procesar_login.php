<?php
// procesar_login.php
session_start();

// Array de usuarios con contraseñas hasheadas.
// Usa register.php para generar un nuevo hash para un nuevo usuario.
$users = [
    'admin' => '$2y$10$3FLI7V.19.PZ.N3l4d8J5uW3X.qW4w.E2.t.d.a.g.H.i.j.k.l.m', // contraseña: password
    'user' => '$2y$10$9g.E.W.X.Y.Z.a.b.c.d.e.f.g.h.i.j.k.l.m.n.o.p.q.r.s.t.u' // contraseña: userpass
];

// Para el ejemplo, vamos a generar un hash para 'admin' con contraseña 'password'
// y para 'user' con contraseña 'userpass' si no existen.
// En una aplicación real, estos hashes vendrían de una base de datos.
if (!isset($users['admin'])) {
    $users['admin'] = password_hash('password', PASSWORD_DEFAULT);
}
if (!isset($users['user'])) {
    $users['user'] = password_hash('userpass', PASSWORD_DEFAULT);
}


if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $username = $_POST['username'];
    $password = $_POST['password'];

    // Verificar si el usuario existe y la contraseña es correcta
    if (isset($users[$username]) && password_verify($password, $users[$username])) {
        $_SESSION['username'] = $username;
        header('Location: index.php');
        exit;
    } else {
        header('Location: login.php?error=1');
        exit;
    }
} else {
    header('Location: login.php');
    exit;
}
?>