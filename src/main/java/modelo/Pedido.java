package modelo;

public class Pedido {
    private int id;
    private String direccion;
    private CategoriaPedido tipo;
    private String estado;

    public Pedido() {}

    public Pedido(int id, String direccion, CategoriaPedido tipo, String estado) {
        this.id = id;
        this.direccion = direccion;
        this.tipo = tipo;
        this.estado = estado;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public CategoriaPedido getTipo() { return tipo; }
    public void setTipo(CategoriaPedido tipo) { this.tipo = tipo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return id + " - " + tipo + " (" + direccion + ")";
    }
}