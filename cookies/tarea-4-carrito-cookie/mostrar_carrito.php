<?php
// Incluir el catálogo para obtener los detalles de los productos
require 'catalog.php';

$cookie_name = 'cart';
$cart = [];
$total = 0;

// Leer la cookie del carrito
if (isset($_COOKIE[$cookie_name])) {
    $cart = json_decode($_COOKIE[$cookie_name], true);
}

?>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Carrito de Compras</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@picocss/pico@1/css/pico.min.css">
</head>
<body>
    <main class="container">
        <h1>Tu Carrito de Compras</h1>

        <?php if (empty($cart)): ?>
            <article>
                <p>Tu carrito está vacío.</p>
                <a href="catalog.php" role="button">Volver al catálogo</a>
            </article>
        <?php else: ?>
            <table>
                <thead>
                    <tr>
                        <th>Producto</th>
                        <th>Precio Unitario</th>
                        <th>Cantidad</th>
                        <th>Subtotal</th>
                        <th>Acción</th>
                    </tr>
                </thead>
                <tbody>
                    <?php foreach ($cart as $product_id => $item): ?>
                        <?php
                        // Asegurarse de que el producto todavía existe en el catálogo
                        if (isset($products[$product_id])) {
                            $product = $products[$product_id];
                            $subtotal = $product['price'] * $item['quantity'];
                            $total += $subtotal;
                        ?>
                        <tr>
                            <td><?php echo htmlspecialchars($product['name']); ?></td>
                            <td>$<?php echo number_format($product['price'], 2); ?></td>
                            <td>
                                <form action="cart.php" method="post" style="display: inline-flex; align-items: center; gap: 10px;">
                                    <input type="hidden" name="product_id" value="<?php echo $product_id; ?>">
                                    <input type="number" name="quantity" value="<?php echo $item['quantity']; ?>" min="1" style="width: 80px;">
                                    <button type="submit" name="action" value="update" class="secondary outline">Actualizar</button>
                                </form>
                            </td>
                            <td>$<?php echo number_format($subtotal, 2); ?></td>
                            <td>
                                <form action="cart.php" method="post" style="display: inline;">
                                    <input type="hidden" name="product_id" value="<?php echo $product_id; ?>">
                                    <button type="submit" name="action" value="remove" class="contrast outline">Quitar</button>
                                </form>
                            </td>
                        </tr>
                        <?php }
                        ?>
                    <?php endforeach; ?>
                </tbody>
                <tfoot>
                    <tr>
                        <td colspan="3"></td>
                        <td><strong>Total:</strong></td>
                        <td><strong>$<?php echo number_format($total, 2); ?></strong></td>
                    </tr>
                </tfoot>
            </table>
            <br>
            <a href="catalog.php" role="button">Seguir comprando</a>
        <?php endif; ?>
    </main>
</body>
</html>
