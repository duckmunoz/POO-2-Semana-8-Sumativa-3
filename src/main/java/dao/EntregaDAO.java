package dao;

import conexion.ConexionDB;
import modelo.Entrega;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class EntregaDAO {

    // CREATE
    public void create(Entrega entrega) throws SQLException {
        String sql = "INSERT INTO entregas (id_pedido, id_repartidor, fecha, hora) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, entrega.getIdPedido());
            pstmt.setInt(2, entrega.getIdRepartidor());
            pstmt.setDate(3, Date.valueOf(LocalDate.now()));
            pstmt.setTime(4, Time.valueOf(LocalTime.now()));

            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                entrega.setId(rs.getInt(1));
            }
        }
    }

    // READ ALL
    public List<Entrega> readAll() throws SQLException {
        List<Entrega> lista = new ArrayList<>();
        String sql = "SELECT * FROM entregas e " +
                "JOIN pedidos p ON e.id_pedido = p.id " +
                "ORDER BY e.fecha DESC, e.hora DESC";

        try (Connection conn = ConexionDB.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Entrega e = new Entrega();
                e.setId(rs.getInt("id"));
                e.setIdPedido(rs.getInt("id_pedido"));
                e.setIdRepartidor(rs.getInt("id_repartidor"));
                e.setFecha(rs.getDate("fecha").toLocalDate());
                e.setHora(rs.getTime("hora").toLocalTime());
                lista.add(e);
            }
        }
        return lista;
    }

    // DELETE
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM entregas WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    // DELETE BY PEDIDO
    public void deleteByPedido(int idPedido) throws SQLException {
        String sql = "DELETE FROM entregas WHERE id_pedido = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idPedido);
            pstmt.executeUpdate();
        }
    }
}