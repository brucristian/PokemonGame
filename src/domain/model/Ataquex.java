package domain.model;

public class Ataquex extends Items{
    public Ataquex() {
        super("ChoiceBand", "Aumento mucho el ataque del Pokemon.");
    }

    @Override

    public void aplicarEfecto(Pokemon objetivo){
        int ataqueActual = objetivo.getEstadisticas().getAtaque();

        objetivo.getEstadisticas().setAtaque(ataqueActual+100);

        System.out.println("! El ataque de "+ objetivo.getNombre()+ "ha aumentado muchisimo! ");

    }
}
