package dao;

import conexion.ConexionBD;
import modelo.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public void insertar(Producto p) throws SQLException {
        try (Connection c = ConexionBD.conectar();
             PreparedStatement s = c.prepareStatement(
                     "INSERT INTO productos(nombre, cantidad, precio) VALUES(?,?,?)")) {
            s.setString(1, p.getNombre());
            s.setInt(2, p.getCantidad());
            s.setDouble(3, p.getPrecio());
            s.executeUpdate();
        }
    }

    // NUEVO: retorna lista en vez de imprimir en consola
    public List<Producto> listarTodos() throws SQLException {
        List<Producto> lista = new ArrayList<>();
        try (Connection c = ConexionBD.conectar();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery("SELECT * FROM productos")) {
            while (r.next()) {
                lista.add(new Producto(
                        r.getInt("id"),
                        r.getString("nombre"),
                        r.getInt("cantidad"),
                        r.getDouble("precio")));
            }
        }
        return lista;
    }

    public void actualizar(Producto p) throws SQLException {
        try (Connection c = ConexionBD.conectar();
             PreparedStatement s = c.prepareStatement(
                     "UPDATE productos SET nombre=?, cantidad=?, precio=? WHERE id=?")) {
            s.setString(1, p.getNombre());
            s.setInt(2, p.getCantidad());
            s.setDouble(3, p.getPrecio());
            s.setInt(4, p.getId());
            s.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        try (Connection c = ConexionBD.conectar();
             PreparedStatement s = c.prepareStatement(
                     "DELETE FROM productos WHERE id=?")) {
            s.setInt(1, id);
            s.executeUpdate();
        }
    }
}
