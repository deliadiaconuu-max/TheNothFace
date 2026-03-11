package org.example;

public class ArticolDeImbracaminte extends Produs {
    protected String tip;

    public ArticolDeImbracaminte(String nume, double pret, String marime, String culoare, int cantitate, String tip) {
        super(nume, pret, marime, culoare, cantitate);
        this.tip = tip;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    @Override
    public void discount() {
        if (cantitate < 30)
            pret -=pret*0.1;
        if (cantitate < 10 && pret >= 0.5 * pret)
            pret-=pret*0.2;
    }



}
