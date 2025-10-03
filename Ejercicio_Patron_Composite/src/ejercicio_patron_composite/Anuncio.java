package ejercicio_patron_composite;

//publi individual
public class Anuncio extends CampañaComponente {

    private String tipo;     // de la publi, img, text
    private String contenido;

    public Anuncio(String nombre, String tipo, String contenido) {
        super(nombre);
        this.tipo = tipo;
        this.contenido = contenido;
    }

    @Override
    public void mostrar(String indentacion) {
        System.out.println(indentacion + "- Anuncio: " + nombre
                + " [" + tipo + "] Contenido: " + contenido);
    }

    @Override
    public CampañaComponente clonar() {
        return new Anuncio(this.nombre, this.tipo, this.contenido);
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }
}
