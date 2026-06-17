<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registrar Producto</title>
</head>
<body>
<h2>Registrar Producto</h2>
<form action="producto" method="post">
    Nombre: <input type="text" name="nombre" required><br><br>
    Cantidad: <input type="number" name="cantidad" required><br><br>
    Precio: <input type="number" step="0.01" name="precio" required><br><br>
    <input type="submit" value="Guardar">
</form>
<br><a href="index.jsp">Volver al inicio</a>
</body>
</html>
