package org.example;

public class ArticolDeIncaltaminte extends Produs {

    protected String tipIncaltaminte;

    public ArticolDeIncaltaminte(String nume, double pret, String marime, String culoare, int cantitate, String tipIncaltaminte) {
        super(nume, pret, marime, culoare, cantitate);
        this.tipIncaltaminte = tipIncaltaminte;
    }


    public String getTipIncaltaminte() {
        return tipIncaltaminte;
    }

    public void setTipIncaltaminte(String tipIncaltaminte) {
        this.tipIncaltaminte = tipIncaltaminte;
    }

    @Override
    public void discount(){
        if (cantitate < 30)
            pret -=pret*0.1;
        if (cantitate < 10 && pret >= 0.5 * pret)
            pret-=pret*0.2;
    }
}
