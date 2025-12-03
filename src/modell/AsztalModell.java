package modell;

public class AsztalModell {

    private String szin;
    public static final int ETEL_DB = 5;
    private EtelModell[] etelek = new EtelModell[ETEL_DB];

    public String getSzin() {
        return szin;
    }

    public void setSzin(String szin) {
        this.szin = szin;
    }

    public EtelModell[] getEtelek() {
        return etelek;
    }

    public void setEtel(int index, EtelModell etel) {
        this.etelek[index] = etel;
    }
}
