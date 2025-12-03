package modell;

public class AsztalModell {

    private String szin;
    public static final int ETEL_DB = 5;
    private String[] etelek = new String[ETEL_DB];

    public AsztalModell(String szin, String[] etelek) {
        this.szin = szin;
        this.etelek = etelek;
    }

    public String getSzin() {
        return szin;
    }

    public String[] getEtelek() {
        return etelek;
    }

    public void setSzin(String szin) {
        this.szin = szin;
    }

    public void setEtelek(String[] etelek) {
        this.etelek = etelek;
    }
    
    
}
