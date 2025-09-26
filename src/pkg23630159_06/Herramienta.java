
package pkg23630159_06;


public class Herramienta {
    int Codigo;
    String Nombre;
    String Especificacion;
    int Existencia;
    float Precio;
    Herramienta Siguiente;

    public Herramienta(int Codigo, String Nombre, String Especificacion, int Existencia, float Precio, Herramienta Siguiente) {
        this.Codigo = Codigo;
        this.Nombre = Nombre;
        this.Especificacion = Especificacion;
        this.Existencia = Existencia;
        this.Precio = Precio;
        this.Siguiente = Siguiente;
    }

    public Herramienta() {
        this.Codigo = 0;
        this.Nombre = "*";
        this.Especificacion = "*";
        this.Existencia = 0;
        this.Precio = 0;
        this.Siguiente = null;
    }
    

    public int getCodigo() {
        return Codigo;
    }

    public void setCodigo(int Codigo) {
        this.Codigo = Codigo;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getEspecificacion() {
        return Especificacion;
    }

    public void setEspecificacion(String Especificacion) {
        this.Especificacion = Especificacion;
    }

    public int getExistencia() {
        return Existencia;
    }

    public void setExistencia(int Existencia) {
        this.Existencia = Existencia;
    }

    public float getPrecio() {
        return Precio;
    }

    public void setPrecio(float Precio) {
        this.Precio = Precio;
    }

    public Herramienta getSiguiente() {
        return Siguiente;
    }

    public void setSiguiente(Herramienta Siguiente) {
        this.Siguiente = Siguiente;
    }
    
}
