
package ejercicio_patron_composite;

//define interfaz
public abstract class CampañaComponente implements Cloneable {
    protected String nombre;

    public CampañaComponente(String nombre) {
        this.nombre = nombre;
    }

    public abstract void mostrar(String indentacion);

    // Prototype
    public abstract CampañaComponente clonar();

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
