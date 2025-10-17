package Prezentace;

import Data.Data;
import Logika.logika;

public class prezentace {
    private final logika logika = new logika();


    public void zobrazVysledek(Data g1, Data g2) {
        Data vitez = logika.bojuj(g1, g2);
        System.out.println("Zápas mezi " + g1.getJmeno() + " a " + g2.getJmeno());
        System.out.println("Vítězem se stává: " + vitez.getJmeno());
        System.out.println("(Podrobný průběh je uložen v 'vypis.txt')");
    }
}
