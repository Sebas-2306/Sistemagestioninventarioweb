<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="dao.ProductoDAO, modelo.Producto, java.util.List"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Productos</title>
</head>
<body>
<h2>Lista de Productos</h2>
<%
    try {
        dao.ProductoDAO dao = new dao.ProductoDAO();
        List<modelo.Producto> productos = dao.listarTodos();
        if (productos.isEmpty()) {
%>
<p>No hay productos registrados.</p>
<%
        } else {
%>
<table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Cantidad</th>
        <th>Precio</th>
    </tr>
<%
            for (modelo.Producto p : productos) {
%>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getNombre() %></td>
        <td><%= p.getCantidad() %></td>
        <td><%= String.format("%.2f", p.getPrecio()) %></td>
    </tr>
<%
            }
%>
</table>
<%
        }
    } catch (Exception e) {
%>
<p style="color:red;">Error al obtener productos: <%= e.getMessage() %></p>
<%
    }
%>
<br><a href="index.jsp">Volver al inicio</a>
</body>
</html>
