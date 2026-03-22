package org.entdes.refactor;

abstract class Personatge {
    protected String nom;
        private String tipus;
    
        public Personatge(String nom, String tipus) {
            this.nom = nom;
            this.tipus = tipus;
    }

    abstract public void atacar();
}


public class ConditionalPolymorphism {

    public static void main(String[] args) {
        Personatge tirador = new Tirador("John", "Tirador");
        Personatge arquer = new Arquer("Robin", "Arquer");
        Personatge lluitador = new Lluitador("Bruce", "Lluitador");

        tirador.atacar();
        arquer.atacar();
        lluitador.atacar();
    }
}

final class Tirador extends Personatge {

    public Tirador(String nom, String tipus) {
        super(nom,tipus);
    }
    
    @Override
    public void atacar() {
        System.out.println(nom + " dispara amb una arma de foc!");
    }

}

final class Arquer extends Personatge {

    public Arquer(String nom, String tipus) {
        super(nom,tipus);
    }
    
    @Override
    public void atacar() {
            System.out.println(nom + " llença una fletxa!");
    }

}

final class Lluitador extends Personatge {

    public Lluitador(String nom, String tipus) {
        super(nom,tipus);
    }
    
    @Override
    public void atacar() {
            System.out.println(nom + " dona un cop de puny!");
    }

}