package org.example;

abstract public class Produs {
    protected String nume;
    protected double pret;
    protected String marime;
    protected String culoare;
    protected int cantitate;


    public Produs(String nume, double pret, String marime, String culoare, int cantitate) {

        this.nume = nume;
        this.pret = pret;
        this.marime = marime;
        this.culoare = culoare;
        this.cantitate = cantitate;
    }



    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public String getMarime() {
        return marime;
    }

    public void setMarime(String marime) {
        this.marime = marime;
    }

    public String getCuloare() {
        return culoare;
    }

    public void setCuloare(String culoare) {
        this.culoare = culoare;
    }

    public int getCantitate() {
        return cantitate;
    }

    public void setCantitate(int cantitate) {
        this.cantitate = cantitate;
    }

    public abstract void discount();
}
