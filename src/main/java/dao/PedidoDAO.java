package dao;

import conexion.ConexionDB;
import modelo.CategoriaPedido;
import modelo.Pedido;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    // CREATE
    public void create(Pedido pedido) throws SQLException {
        String sql = "INSERT INTO pedidos (direccion, tipo, estado) VALUES (?, ?, ?)";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, pedido.getDireccion());
            pstmt.setString(2, pedido.getTipo().name());
            pstmt.setString(3, pedido.getEstado());

            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                pedido.setId(rs.getInt(1));
            }
        }
    }

    // READ ALL
    public List<Pedido> readAll() throws SQLException {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedidos ORDER BY id DESC";

        try (Connection conn = ConexionDB.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Pedido p = new Pedido();
                p.setId(rs.getInt("id"));
                p.setDireccion(rs.getString("direccion"));
                p.setTipo(CategoriaPedido.valueOf(rs.getString("tipo")));
                p.setEstado(rs.getString("estado"));
                lista.add(p);
            }
        }
        return lista;
    }

    // UPDATE
    public void update(Pedido pedido) throws SQLException {
        String sql = "UPDATE pedidos SET direccion = ?, tipo = ?, estado = ? WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, pedido.getDireccion());
            pstmt.setString(2, pedido.getTipo().name());
            pstmt.setString(3, pedido.getEstado());
            pstmt.setInt(4, pedido.getId());
            pstmt.executeUpdate();
        }
    }

    // DELETE
    public void delete(int id) throws SQLException {
// Eliminar entregas asociadas primero
        new EntregaDAO().deleteByPedido(id);

        String sql = "DELETE FROM pedidos WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    // READ BY ID
    public Pedido readById(int id) throws SQLException {
        String sql = "SELECT * FROM pedidos WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Pedido p = new Pedido();
                p.setId(rs.getInt("id"));
                p.setDireccion(rs.getString("direccion"));
                p.setTipo(CategoriaPedido.valueOf(rs.getString("tipo")));
                p.setEstado(rs.getString("estado"));
                return p;
            }
        }
        return null;
    }
}
