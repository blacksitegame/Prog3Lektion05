package Opgave01;

public class Bil {
    private int registreringsNummer;
    private String mærke;
    private String model;
    private String farve;

    public Bil(int registreringsNummer, String mærke, String model, String farve) {
        this.registreringsNummer = registreringsNummer;
        this.mærke = mærke;
        this.model = model;
        this.farve = farve;
    }

    public int getRegistreringsNummer() {
        return registreringsNummer;
    }

    public String getMærke() {
        return mærke;
    }

    public String getModel() {
        return model;
    }

    public String getFarve() {
        return farve;
    }

    public void setRegistreringsNummer(int registreringsNummer) {
        this.registreringsNummer = registreringsNummer;
    }

    public void setMærke(String mærke) {
        this.mærke = mærke;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setFarve(String farve) {
        this.farve = farve;
    }

    @Override
    public String toString() {
        return "\nRegisterings Nummer: " + registreringsNummer
                + "\nMærke: " + mærke
                + "\nModel: " + model
                + "\nFarve: " + farve;
    }
}
