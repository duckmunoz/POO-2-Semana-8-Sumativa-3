package modelo;

public enum CategoriaPedido {
    COMIDA, ENCOMIENDA, EXPRESS;

    @Override
    public String toString() {
        return name().substring(0, 1) + name().substring(1).toLowerCase();
    }
}
