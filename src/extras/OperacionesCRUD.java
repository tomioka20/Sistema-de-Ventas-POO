package extras;

public interface OperacionesCRUD<T> {

    boolean guardar(T objeto);

    boolean actualizar(T objeto, int id);

    boolean eliminar(int id);

    boolean existe(String campo);
}
