<?php
// Definir un catálogo de productos estático
$products = [
    1 => ['id' => 1, 'name' => 'Laptop Pro', 'price' => 1200.50],
    2 => ['id' => 2, 'name' => 'Teclado Mecánico', 'price' => 95.75],
    3 => ['id' => 3, 'name' => 'Monitor 4K', 'price' => 450.00],
    4 => ['id' => 4, 'name' => 'Ratón Inalámbrico', 'price' => 40.25],
];
?>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Catálogo de Productos</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@picocss/pico@1/css/pico.min.css">
</head>
<body>
    <main class="container">
        <hgroup>
            <h1>Catálogo de Productos</h1>
            <h2>Añade productos a tu carrito</h2>
        </hgroup>

        <a href="mostrar_carrito.php" role="button">Ver Carrito</a>
        <hr>

        <div class="grid">
            <?php foreach ($products as $product): ?>
                <article>
                    <header>
                        <strong><?php echo htmlspecialchars($product['name']); ?></strong>
                    </header>
                    <p>Precio: $<?php echo number_format($product['price'], 2); ?></p>
                    <footer>
                        <form action="cart.php" method="post">
                            <input type="hidden" name="product_id" value="<?php echo $product['id']; ?>">
                            <label for="quantity-<?php echo $product['id']; ?>">Cantidad:</label>
                            <input type="number" id="quantity-<?php echo $product['id']; ?>" name="quantity" value="1" min="1">
                            <button type="submit" name="action" value="add">Añadir al carrito</button>
                        </form>
                    </footer>
                </article>
            <?php endforeach; ?>
        </div>

    </main>
</body>
</html>
