package domain.model;

public class Antidoto extends Items{

    public Antidoto(){
        super("CuraTotal", "Cura problemas de problemas de estado ( quemado, paralizado) " );

    }

    @Override
    public void aplicarEfecto(Pokemon objetivo){
        objetivo.setEstado(String.valueOf(Estado.NORMAL));

        System.out.println(objetivo.getNombre() + "se ha curado problema de estado");

    }

}
