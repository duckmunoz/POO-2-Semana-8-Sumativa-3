package vista;

import controlador.ControladorPrincipal;
import modelo.CategoriaPedido;
import modelo.Pedido;
import modelo.Repartidor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class VentanaPrincipal extends JFrame {
    private ControladorPrincipal controlador;

    // PESTAÑAS
    private JTabbedPane tabbedPane;

    // REPARTIDORES
    private JTextField txtNombreRep;
    private JTable tblRepartidores;
    private DefaultTableModel modelRepartidores;

    // PEDIDOS
    private JComboBox<CategoriaPedido> cmbTipoPedido;
    private JTextField txtDireccion;
    private JComboBox<String> cmbEstadoPedido;
    private JTable tblPedidos;
    private DefaultTableModel modelPedidos;

    // ENTREGAS
    private JComboBox<Pedido> cmbPedidoEntrega;
    private JComboBox<Repartidor> cmbRepartidorEntrega;
    private JTable tblEntregas;
    private DefaultTableModel modelEntregas;

    public VentanaPrincipal() {
        controlador = new ControladorPrincipal();
        controlador.cargarDatosIniciales();
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setTitle("SpeedFast - Gestión Completa CRUD");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();

        crearPestanaRepartidores();
        crearPestanaPedidos();
        crearPestanaEntregas();

        add(tabbedPane);
    }

    private void crearPestanaRepartidores() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

// Formulario
        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.add(new JLabel("Nombre Repartidor:"));
        txtNombreRep = new JTextField();
        form.add(txtNombreRep);

        JButton btnAgregarRep = new JButton("Agregar");
        JButton btnEliminarRep = new JButton("Eliminar");
        btnAgregarRep.addActionListener(this::agregarRepartidor);
        btnEliminarRep.addActionListener(this::eliminarRepartidor);

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnAgregarRep);
        botones.add(btnEliminarRep);
        form.add(botones);

// Tabla
        modelRepartidores = new DefaultTableModel(new String[]{"ID", "Nombre"}, 0);
        tblRepartidores = new JTable(modelRepartidores);
        actualizarTablaRepartidores();

        JScrollPane scrollRep = new JScrollPane(tblRepartidores);

        panel.add(form, BorderLayout.NORTH);
        panel.add(scrollRep, BorderLayout.CENTER);

        tabbedPane.addTab("Repartidores", panel);
    }

    private void crearPestanaPedidos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

// Formulario
        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.add(new JLabel("Tipo:"));
        cmbTipoPedido = new JComboBox<>(CategoriaPedido.values());
        form.add(cmbTipoPedido);

        form.add(new JLabel("Dirección:"));
        txtDireccion = new JTextField();
        form.add(txtDireccion);

        form.add(new JLabel("Estado:"));
        cmbEstadoPedido = new JComboBox<>(new String[]{"PENDIENTE", "EN_REPARTO", "ENTREGADO"});
        form.add(cmbEstadoPedido);

        JButton btnAgregarPed = new JButton("Agregar Pedido");
        JButton btnEliminarPed = new JButton("Eliminar");
        btnAgregarPed.addActionListener(this::agregarPedido);
        btnEliminarPed.addActionListener(this::eliminarPedido);

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnAgregarPed);
        botones.add(btnEliminarPed);
        form.add(botones);

// Tabla
        modelPedidos = new DefaultTableModel(new String[]{"ID", "Tipo", "Dirección", "Estado"}, 0);
        tblPedidos = new JTable(modelPedidos);
        actualizarTablaPedidos();

        JScrollPane scrollPed = new JScrollPane(tblPedidos);

        panel.add(form, BorderLayout.NORTH);
        panel.add(scrollPed, BorderLayout.CENTER);

        tabbedPane.addTab("Pedidos", panel);
    }

    private void crearPestanaEntregas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

// Formulario
        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.add(new JLabel("Pedido:"));
        cmbPedidoEntrega = new JComboBox<>();
        form.add(cmbPedidoEntrega);

        form.add(new JLabel("Repartidor:"));
        cmbRepartidorEntrega = new JComboBox<>();
        form.add(cmbRepartidorEntrega);

        JButton btnAgregarEnt = new JButton("Registrar Entrega");
        btnAgregarEnt.addActionListener(this::agregarEntrega);
        form.add(btnAgregarEnt);

// Cargar combos
        actualizarCombosEntregas();

// Tabla
        modelEntregas = new DefaultTableModel(new String[]{"ID", "Pedido", "Repartidor", "Fecha", "Hora"}, 0);
        tblEntregas = new JTable(modelEntregas);
        actualizarTablaEntregas();

        JScrollPane scrollEnt = new JScrollPane(tblEntregas);

        panel.add(form, BorderLayout.NORTH);
        panel.add(scrollEnt, BorderLayout.CENTER);

        tabbedPane.addTab("Entregas", panel);
    }

    // ============ EVENTOS ============
    private void agregarRepartidor(ActionEvent e) {
        String nombre = txtNombreRep.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre requerido");
            return;
        }

        try {
            controlador.agregarRepartidor(nombre, modelRepartidores);
            txtNombreRep.setText("");
            JOptionPane.showMessageDialog(this, "Repartidor agregado");
            actualizarCombosEntregas();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void eliminarRepartidor(ActionEvent e) {
        int fila = tblRepartidores.getSelectedRow();
        if (fila >= 0) {
            int id = (int) modelRepartidores.getValueAt(fila, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar repartidor ID " + id + "?");
            if (confirm == JOptionPane.YES_OPTION) {
                controlador.eliminarRepartidor(id, modelRepartidores);
                JOptionPane.showMessageDialog(this, "Repartidor eliminado");
                actualizarCombosEntregas();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un repartidor");
        }
    }

    private void agregarPedido(ActionEvent e) {
        String direccion = txtDireccion.getText().trim();
        if (direccion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Dirección requerida");
            return;
        }

        CategoriaPedido tipo = (CategoriaPedido) cmbTipoPedido.getSelectedItem();
        String estado = (String) cmbEstadoPedido.getSelectedItem();

        try {
            controlador.agregarPedido(direccion, tipo, estado, modelPedidos);
            txtDireccion.setText("");
            cmbTipoPedido.setSelectedIndex(0);
            cmbEstadoPedido.setSelectedIndex(0);
            JOptionPane.showMessageDialog(this, "Pedido creado");
            actualizarCombosEntregas();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void eliminarPedido(ActionEvent e) {
        int fila = tblPedidos.getSelectedRow();
        if (fila >= 0) {
            int id = (int) modelPedidos.getValueAt(fila, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar pedido ID " + id + "?");
            if (confirm == JOptionPane.YES_OPTION) {
                controlador.eliminarPedido(id, modelPedidos);
                JOptionPane.showMessageDialog(this, "Pedido eliminado");
                actualizarCombosEntregas();
                actualizarTablaEntregas();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un pedido");
        }
    }

    private void agregarEntrega(ActionEvent e) {
        Pedido pedido = (Pedido) cmbPedidoEntrega.getSelectedItem();
        Repartidor repartidor = (Repartidor) cmbRepartidorEntrega.getSelectedItem();

        if (pedido == null || repartidor == null) {
            JOptionPane.showMessageDialog(this, "Seleccione pedido y repartidor");
            return;
        }

        try {
            controlador.agregarEntrega(pedido.getId(), repartidor.getId(), modelEntregas);
            JOptionPane.showMessageDialog(this, "Entrega registrada");
            actualizarCombosEntregas();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    // ============ ACTUALIZACIONES ============
    private void actualizarTablaRepartidores() {
        controlador.getRepartidores().forEach(r ->
                modelRepartidores.addRow(new Object[]{r.getId(), r.getNombre()}));
    }

    private void actualizarTablaPedidos() {
        controlador.getPedidos().forEach(p ->
                modelPedidos.addRow(new Object[]{p.getId(), p.getTipo(), p.getDireccion(), p.getEstado()}));
    }

    private void actualizarTablaEntregas() {
        try {
            controlador.cargarDatosIniciales(); // Recargar
// Nota: implementación completa requeriría JOINs más complejos
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void actualizarCombosEntregas() {
        cmbPedidoEntrega.removeAllItems();
        cmbRepartidorEntrega.removeAllItems();

        controlador.getPedidos().forEach(cmbPedidoEntrega::addItem);
        controlador.getRepartidores().forEach(cmbRepartidorEntrega::addItem);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new VentanaPrincipal().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error al iniciar: " + e.getMessage());
            }
        });
    }
}
