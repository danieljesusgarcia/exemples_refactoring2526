package org.entdes.refactor;

public class Calculadora {

    private static final double TAXA_REDUIDA = 0.1;
    private static final double TAXA_GENERAL = 0.21;

    public int calcularAreaRectangle(int a, int b) {
        return a * b;
    }

    public boolean esNombreParell(int a) {
        return a % 2 == 0;
    }

    public double calcularPreuFinal(double preuBase, int tipusImpost, double valorDescompte) {
        double preuDespresImpostos = afegirImpostos(preuBase, tipusImpost);
        return aplicarDescompte(preuDespresImpostos, valorDescompte);
    }



    private double afegirImpostos(double preuBase, int tipusImpost) {
        double taxaImpost = 0;
        switch (tipusImpost) {
            case 1:
                taxaImpost = TAXA_GENERAL;
                break;
            case 2:
                taxaImpost = TAXA_REDUIDA;
                break;
            default:
                break;
        }
        return preuBase + (preuBase * taxaImpost);
    }

    private double aplicarDescompte(double preuBase, double quantitatDescompte) {
        return preuBase - (preuBase * quantitatDescompte);
    }

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println("Àrea: " + calc.calcularAreaRectangle(5, 10));
        System.out.println("Preu final general: " + calc.calcularPreuFinal(100, 1, 0.1));
        System.out.println("Preu final reduït: " + calc.calcularPreuFinal(100, 2, 0.1));
        System.out.println("És parell? " + calc.esNombreParell(8));
    }
}
