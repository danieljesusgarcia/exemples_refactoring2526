package org.entdes.refactor;

import java.time.LocalDate;
import java.util.Random;

class Usuari {
    private LocalDate dataUltimaConnexio;
    private String ipUltimaConnexio;
    Perfil perfil;

    public Usuari(Perfil perfil) {
        this.perfil = perfil;
    }

    public void actualitzarUsuari() {
        if (perfil.teAcces()) {
            this.dataUltimaConnexio = LocalDate.now();
            this.ipUltimaConnexio = randomIp();
        } else {
            System.out.println("L'usuari " + this.perfil.getNom() + " no té accés.");
        }
    }



    private String randomIp() {
        Random random = new Random();
        return random.nextInt(256) + "." + random.nextInt(256) + "." + random.nextInt(256) + "." + random.nextInt(256);
    }

    @Override
    public String toString() {
        return "Usuari [nom=" + perfil.getNom() + ", esAdmin=" + perfil.isEsAdmin() + ", haPagatSubscripcio=" + perfil.isHaPagatSubscripcio()
                + ", esActiu=" + perfil.isEsActiu() + ", dataUltimaConnexio=" + dataUltimaConnexio + ", ipUltimaConnexio="
                + ipUltimaConnexio + "]";
    }

    public static void main(String[] args) {
        Perfil perfil1 = new Perfil("Lucy", true, false, true);
        Perfil perfil2 = new Perfil("in the sky", false, true, true);
        Perfil perfil3 = new Perfil("With diamonds", false, true, false);

        Usuari usuari1 = new Usuari(perfil1);
        Usuari usuari2 = new Usuari(perfil2);
        Usuari usuari3 = new Usuari(perfil3);

        usuari1.actualitzarUsuari();
        usuari2.actualitzarUsuari();
        usuari3.actualitzarUsuari();

        System.out.println(usuari1);
        System.out.println(usuari2);
        System.out.println(usuari3);
    }
}

final class Perfil {

    private String nom;
    private boolean esAdmin;
    public boolean isEsAdmin() {
        return esAdmin;
    }

    public boolean isHaPagatSubscripcio() {
        return haPagatSubscripcio;
    }

    public boolean isEsActiu() {
        return esActiu;
    }

    private boolean haPagatSubscripcio;
    private boolean esActiu;



    public Perfil(String nom, boolean esAdmin, boolean haPagatSubscripcio, boolean esActiu) {
        this.nom = nom;
        this.esAdmin = esAdmin;
        this.haPagatSubscripcio = haPagatSubscripcio;
        this.esActiu = esActiu;
    }

    public String getNom() {
        return nom;
    }

    public boolean teAcces() {
        return esAdmin || (haPagatSubscripcio && esActiu);
    }    

}