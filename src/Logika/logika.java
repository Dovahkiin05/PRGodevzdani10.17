package Logika;

import Data.Data;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class logika {
    private final Random random = new Random();


    public Data bojuj(Data g1, Data g2) {
        Data vitez;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("vypis.txt", true))) {
            writer.write("=== Nový zápas ===");
            writer.newLine();
            writer.write(g1.getJmeno() + " vs " + g2.getJmeno());
            writer.newLine();

            while (jeNazivu(g1) && jeNazivu(g2)) {
                int dmg1 = utoc(g1, g2);
                writer.write(g1.getJmeno() + " zasadil " + dmg1 + " poškození (" + g2.getZivoty() + " HP)");
                writer.newLine();

                if (!jeNazivu(g2)) break;

                int dmg2 = utoc(g2, g1);
                writer.write(g2.getJmeno() + " zasadil " + dmg2 + " poškození (" + g1.getZivoty() + " HP)");
                writer.newLine();
            }

            vitez = jeNazivu(g1) ? g1 : g2;
            writer.write("Vítěz: " + vitez.getJmeno());
            writer.newLine();
            writer.write("--------------------------");
            writer.newLine();

        } catch (IOException e) {
            System.err.println("Chyba při zápisu do souboru: " + e.getMessage());
            vitez = g1;
        }

        return vitez;
    }


    private int utoc(Data utocnik, Data obrance) {
        int dmg = Math.max(0, utocnik.getSila() - obrance.getObrana() + random.nextInt(5));
        utrpZraneni(obrance, dmg);
        return dmg;
    }


    private void utrpZraneni(Data gladiator, int dmg) {
        int noveZivoty = gladiator.getZivoty() - dmg;
        if (noveZivoty < 0) noveZivoty = 0;
        gladiator.setZivoty(noveZivoty);
    }


    private boolean jeNazivu(Data gladiator) {
        return gladiator.getZivoty() > 0;
    }
}
