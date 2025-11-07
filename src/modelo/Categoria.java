package modelo;

import extras.Estado; // Asegúrate de importar el enum Estado

public class Categoria {
    
    private int idCategoria;
    private String descripcion;
    private Estado estado; // Cambiamos el tipo de estado a Estado (enum)
    
    public Categoria(){
        this.idCategoria = 0;
        this.descripcion = "";
        this.estado = Estado.INACTIVO; // Usamos el valor predeterminado del enum
    }

    public Categoria(int idCategoria, String descripcion, Estado estado) {
        this.idCategoria = idCategoria;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}
