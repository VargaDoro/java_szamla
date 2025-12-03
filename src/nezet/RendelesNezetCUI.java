package nezet;

import modell.AsztalModell;
import modell.EtelModell;

public class RendelesNezetCUI {

    public void mutat(String uzenet) {
        System.out.println(uzenet);
    }
    public void szamlaMegjelenites(AsztalModell asztal) {
        mutat(asztal.getSzin()+" asztal:");
        mutat("============================");
        int osszeg = 0;
        for (EtelModell etel : asztal.getEtelek()) {
            if (etel != null) {
                System.out.printf("%-20s %5d Ft%n", etel.getNev(), etel.getAr());
                osszeg += etel.getAr();
            }
        }
        mutat("____________________________");
        System.out.printf("%-20s %5d Ft%n", "Összesen:", osszeg);
        mutat("\n");
    }
}
