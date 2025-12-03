package main;

import modell.AsztalModell;
import nezet.RendelesNezetCUI;
import vezerlo.RendelesVezerlo;

public class EtteremPrg {

    public static void main(String[] args) {
        for (int i = 0; i < 4; i++) {
            AsztalModell asztalModell = new AsztalModell();
            RendelesNezetCUI nezet = new RendelesNezetCUI();
            RendelesVezerlo vezerlo = new RendelesVezerlo(null, asztalModell, nezet);
            vezerlo.beolvasAsztal(i);
            vezerlo.beolasArak();
            nezet.szamlaMegjelenites(asztalModell);
        }
        
    }
}
