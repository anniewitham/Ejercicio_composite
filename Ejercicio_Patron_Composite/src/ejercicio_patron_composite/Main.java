
package ejercicio_patron_composite;

public class Main {
    public static void main(String[] args) {
        
        //construccion con builder
        CampañaBuilder builder = new CampañaBuilder();

        CampañaCompuesta campañaVerano = builder
                .iniciarCampaña("Campaña de Verano")
                .establecerPresupuesto(5000)
                .añadirAnuncioDeTexto("Promo Playa", "Ven a la playa con 50% de descuento!")
                .añadirAnuncioDeVideo("Spot Verano", "Video promocional de vacaciones")
                .añadirSubcampaña("Redes Sociales", 2000,
                        new Anuncio("Banner Instagram", "Imagen", "Imagen colorida con sombrilla"),
                        new Anuncio("Story TikTok", "Video", "Video corto animado"))
                .construir();

        System.out.println("=== Campaña Original (Verano) ===");
        campañaVerano.mostrar("");

        //prototype-clonar
        CampañaCompuesta campañaInvierno = (CampañaCompuesta) campañaVerano.clonar();
        campañaInvierno.setNombre("Campaña de Invierno");
        campañaInvierno.setPresupuesto(6000);

        /* modficar en la campaña seleccionada
        anuncio promo-playa*/
        CampañaComponente primerAnuncio = campañaInvierno.getHijos().get(0);
        if (primerAnuncio instanceof Anuncio) {
            ((Anuncio) primerAnuncio).setContenido("Nueva promo de invierno en la montaña!");
        }

        // anuncio spot-verano
        CampañaComponente segundoAnuncio = campañaInvierno.getHijos().get(1);
        if (segundoAnuncio instanceof Anuncio) {
            ((Anuncio) segundoAnuncio).setContenido("Video promocional de esqui y nieve");
        }

        // resultador
        System.out.println("\n=== Campaña Original (Verano, sin cambios) ===");
        campañaVerano.mostrar("");

        System.out.println("\n=== Campaña Clonada (Invierno, modificada) ===");
        campañaInvierno.mostrar("");
    }
}
