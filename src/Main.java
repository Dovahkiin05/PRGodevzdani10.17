import Data.Data;
import Prezentace.prezentace;

public class Main {
    public static void main(String[] args) {

        Data g1 = new Data.Builder()
                .setJmeno("Maximus")
                .setSila(10)
                .setObrana(5)
                .setZivoty(30)
                .build();

        Data g2 = new Data.Builder()
                .setJmeno("Commodus")
                .setSila(8)
                .setObrana(6)
                .setZivoty(30)
                .build();


        prezentace p = new prezentace();
        p.zobrazVysledek(g1, g2);
    }
}
