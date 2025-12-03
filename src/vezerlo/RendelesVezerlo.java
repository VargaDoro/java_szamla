package vezerlo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import modell.AsztalModell;
import modell.EtelModell;
import nezet.RendelesNezetCUI;

public class RendelesVezerlo {
    
    private EtelModell etelModell;
    private AsztalModell asztalModell;
    private RendelesNezetCUI nezet;

    public RendelesVezerlo(EtelModell etelModell, AsztalModell asztalModell, RendelesNezetCUI nezet) {
        this.etelModell = etelModell;
        this.asztalModell = asztalModell;
        this.nezet = nezet;
    }
    
    public void beolvasAsztal(int index) {
        String content = "";
        try {
            content = Files.readString(Path.of("asztalok.txt"));
        } catch (IOException ex) {
            ex.printStackTrace();
            return;
        }
        String[] sorok = content.split("\n");
        int asztalSzamlalo = 0;
        int i = 0;
        while (i < sorok.length) {
            if (sorok[i].trim().isEmpty()) {
                i++;
                continue;
            }
            if (asztalSzamlalo == index) {
                asztalModell.setSzin(sorok[i].trim());
                i++;
                EtelModell[] etelek = asztalModell.getEtelek();
                int etelIdx = 0;
                while (i < sorok.length &&
                       !sorok[i].trim().isEmpty() &&
                       etelIdx < AsztalModell.ETEL_DB) {
                    etelek[etelIdx] = new EtelModell(sorok[i].trim());
                    etelIdx++;
                    i++;
                }
                return;
            }
            while (i < sorok.length && !sorok[i].trim().isEmpty()) {
                i++;
            }
            asztalSzamlalo++;
        }
    }

    public void beolasArak() {
        String content = "";
        try {
            content = Files.readString(Path.of("etelek.txt"));
        } catch (IOException ex) {
            ex.printStackTrace();
            return;
        }
        String[] sorok = content.split("\n");
        for (String sor : sorok) {
            sor = sor.trim();
            if (sor.isEmpty()) continue;
                String[] darabok = sor.split("\\|");
            if (darabok.length != 2) continue;
                String etelNev = darabok[0].trim();
                int ar = Integer.parseInt(darabok[1].trim());
                for (EtelModell etel : asztalModell.getEtelek()) {
                    if (etel != null && etel.getNev().equalsIgnoreCase(etelNev)) {
                        etel.setAr(ar);
                    }
                }
        }
    }

}
