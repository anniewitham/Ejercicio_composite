
package ejercicio_patron_composite;

//crear campañas
public class CampañaBuilder {
    private CampañaCompuesta campañaActual;

    public CampañaBuilder iniciarCampaña(String nombre) {
        campañaActual = new CampañaCompuesta(nombre);
        return this;
    }

    public CampañaBuilder establecerPresupuesto(double presupuesto) {
        if (campañaActual != null) {
            campañaActual.setPresupuesto(presupuesto);
        }
        return this;
    }

    public CampañaBuilder añadirAnuncioDeTexto(String nombre, String contenido) {
        if (campañaActual != null) {
            campañaActual.agregar(new Anuncio(nombre, "Texto", contenido));
        }
        return this;
    }

    public CampañaBuilder añadirAnuncioDeVideo(String nombre, String contenido) {
        if (campañaActual != null) {
            campañaActual.agregar(new Anuncio(nombre, "Video", contenido));
        }
        return this;
    }

    public CampañaBuilder añadirAnuncioDeImagen(String nombre, String contenido) {
        if (campañaActual != null) {
            campañaActual.agregar(new Anuncio(nombre, "Imagen", contenido));
        }
        return this;
    }

    public CampañaBuilder añadirSubcampaña(String nombre, double presupuesto, CampañaComponente... componentes) {
        if (campañaActual != null) {
            CampañaCompuesta sub = new CampañaCompuesta(nombre);
            sub.setPresupuesto(presupuesto);
            for (CampañaComponente c : componentes) {
                sub.agregar(c);
            }
            campañaActual.agregar(sub);
        }
        return this;
    }

    public CampañaCompuesta construir() {
        return campañaActual;
    }
}