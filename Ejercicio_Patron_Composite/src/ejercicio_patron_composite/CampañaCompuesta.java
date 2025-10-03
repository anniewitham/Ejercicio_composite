
package ejercicio_patron_composite;

import java.util.ArrayList;
import java.util.List;

//sub campañas o anuncios
public class CampañaCompuesta extends CampañaComponente {
    private double presupuesto;
    private List<CampañaComponente> hijos = new ArrayList<>();

    public CampañaCompuesta(String nombre) {
        super(nombre);
    }

    public void agregar(CampañaComponente c) {
        hijos.add(c);
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    @Override
    public void mostrar(String indentacion) {
        System.out.println(indentacion + "+ " + nombre + " (Presupuesto: $" + presupuesto + ")");
        for (CampañaComponente hijo : hijos) {
            hijo.mostrar(indentacion + "  ");
        }
    }

    @Override
    public CampañaComponente clonar() {
        CampañaCompuesta copia = new CampañaCompuesta(this.nombre);
        copia.setPresupuesto(this.presupuesto);
        for (CampañaComponente hijo : this.hijos) {
            copia.agregar(hijo.clonar()); // copia profunda
        }
        return copia;
    }
    public List<CampañaComponente> getHijos() {
    return hijos;
}
}
