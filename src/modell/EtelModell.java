package modell;

public class EtelModell {
    
    private String nev;
    private int ar;

    public EtelModell(String nev, int ar) {
        this.nev = nev;
        this.ar = ar;
    }

    public EtelModell(String nev) {
        this.nev = nev;
    }

    public String getNev() {
        return nev;
    }

    public int getAr() {
        return ar;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }

    public void setAr(int ar) {
        this.ar = ar;
    } 
}
