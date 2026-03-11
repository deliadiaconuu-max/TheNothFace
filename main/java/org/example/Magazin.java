package org.example;

import java.util.*;

public class Magazin {
    private Map<String , Produs> produse;

    public Magazin(){
        produse=new HashMap<>();
    }

    public void adaugaProdus(Produs produs){
        if(produse.containsKey(produs.getNume())){
            System.out.println("Exista deja produsul "+produs.getNume());
        }else
        {
            produse.put(produs.getNume(),produs);
            System.out.println("Produsul "+produs.getNume()+" a fost adaugat");
        }
    }

    public void updateProdus(String nume, double pret, int cantitate){
        Produs p1=produse.get(nume);
        if(p1!=null){
            System.out.println();
            System.out.println(p1.getNume()+" "+p1.getPret()+" "+p1.getMarime()+" "+p1.getCuloare()+" "+p1.getCantitate());
            p1.setPret(pret);
            p1.setCantitate(cantitate);
            System.out.println("Produsul "+nume+" a fost modificat");
            System.out.println(p1.getNume()+" "+p1.getPret()+" "+p1.getMarime()+" "+p1.getCuloare()+" "+p1.getCantitate());
        }else
            System.out.println("produsul nu a fost gasit");
    }
    public void stergeProdus(String nume){
        Produs p2=produse.remove(nume);
        if(p2!=null)
            System.out.println("produsul "+nume+" a fsot sters");
        else
            System.out.println("Prosusul nu a fost gasit");
    }

    public void primesteDiscount(String nume){
        Produs p3=produse.get(nume);
        if(p3!=null)
        {
            p3.discount();
            System.out.println("Produsul "+nume+" a primit reducere");
            System.out.println(p3.getPret());
        }else
            System.out.println("Prosusul nu a fost gasit");
    }

    public void raportProduse(){
        System.out.println("Raportul produselor: ");
        for(Produs p4:produse.values()){
            System.out.println(p4.getNume()+" : "+p4.getPret()+"Lei | Cantitate "+p4.getCantitate());
        }
    }

    public void cautaProdus(String nume){
         Produs p5=produse.get(nume);
        if(p5!=null)
            System.out.println("Produs gasit: "+p5.getNume());
        else
            System.out.println("Produsul nu a fost gasit");
    }


}
