package extras;

public enum Estado {
    ACTIVO(1),
    INACTIVO(0);

    private final int valor;

    Estado(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}
