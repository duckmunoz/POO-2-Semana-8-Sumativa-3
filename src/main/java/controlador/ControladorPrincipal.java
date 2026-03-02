package controlador;

import dao.EntregaDAO;
import dao.PedidoDAO;
import dao.RepartidorDAO;
import modelo.*;

import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ControladorPrincipal {
    private final RepartidorDAO repartidorDAO = new RepartidorDAO();
    private final PedidoDAO pedidoDAO = new PedidoDAO();
    private final EntregaDAO entregaDAO = new EntregaDAO();

    private final List<Repartidor> repartidores = new ArrayList<>();
    private final List<Pedido> pedidos = new ArrayList<>();
    private final List<Entrega> entregas = new ArrayList<>();

    public void cargarDatosIniciales() {
        try {
// Cargar repartidores
            repartidores.clear();
            repartidores.addAll(repartidorDAO.readAll());

// Cargar pedidos
            pedidos.clear();
            pedidos.addAll(pedidoDAO.readAll());

// Cargar entregas
            entregas.clear();
            entregas.addAll(entregaDAO.readAll());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ============ REPARTIDORES ============
    public void agregarRepartidor(String nombre, DefaultTableModel model) {
        try {
            Repartidor r = new Repartidor();
            r.setNombre(nombre);
            repartidorDAO.create(r);
            repartidores.add(r);
            actualizarTablaRepartidores(model);
        } catch (SQLException e) {
            throw new RuntimeException("Error agregando repartidor", e);
        }
    }

    public void eliminarRepartidor(int id, DefaultTableModel model) {
        try {
            repartidorDAO.delete(id);
            repartidores.removeIf(r -> r.getId() == id);
            actualizarTablaRepartidores(model);
        } catch (SQLException e) {
            throw new RuntimeException("Error eliminando repartidor", e);
        }
    }

    // ============ PEDIDOS ============
    public void agregarPedido(String direccion, CategoriaPedido tipo, String estado, DefaultTableModel model) {
        try {
            Pedido p = new Pedido();
            p.setDireccion(direccion);
            p.setTipo(tipo);
            p.setEstado(estado);
            pedidoDAO.create(p);
            pedidos.add(p);
            actualizarTablaPedidos(model);
        } catch (SQLException e) {
            throw new RuntimeException("Error agregando pedido", e);
        }
    }

    public void eliminarPedido(int id, DefaultTableModel model) {
        try {
            pedidoDAO.delete(id);
            pedidos.removeIf(p -> p.getId() == id);
            actualizarTablaPedidos(model);
        } catch (SQLException e) {
            throw new RuntimeException("Error eliminando pedido", e);
        }
    }

    // ============ ENTREGAS ============
    public void agregarEntrega(int idPedido, int idRepartidor, DefaultTableModel model) {
        try {
            Entrega e = new Entrega();
            e.setIdPedido(idPedido);
            e.setIdRepartidor(idRepartidor);
            entregaDAO.create(e);
            entregas.add(e);
            actualizarTablaEntregas(model);
        } catch (SQLException ex) {
            throw new RuntimeException("Error agregando entrega", ex);
        }
    }

    // ============ ACTUALIZAR TABLAS ============
    private void actualizarTablaRepartidores(DefaultTableModel model) {
        model.setRowCount(0);
        for (Repartidor r : repartidores) {
            model.addRow(new Object[]{r.getId(), r.getNombre()});
        }
    }

    private void actualizarTablaPedidos(DefaultTableModel model) {
        model.setRowCount(0);
        for (Pedido p : pedidos) {
            model.addRow(new Object[]{p.getId(), p.getTipo(), p.getDireccion(), p.getEstado()});
        }
    }

    private void actualizarTablaEntregas(DefaultTableModel model) {
        model.setRowCount(0);
        for (Entrega e : entregas) {
            model.addRow(new Object[]{e.getId(), e.getIdPedido(), e.getIdRepartidor(), e.getFecha(), e.getHora()});
        }
    }

    // Getters para combos
    public List<Repartidor> getRepartidores() { return new ArrayList<>(repartidores); }
    public List<Pedido> getPedidos() { return new ArrayList<>(pedidos); }
}
