package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Magazin magazin=new Magazin();

        ///introducere manuala implicita

        magazin.adaugaProdus(new ArticolDeImbracaminte("Tricou", 79.99,"L","Negru",12,"Tricou"));
        magazin.adaugaProdus(new ArticolDeImbracaminte("Bluza", 109.99,"M","Roz",20,"Bluza"));
        magazin.adaugaProdus(new ArticolDeImbracaminte("Maiou", 39.99,"S","Alb",15,"Maiou"));
        magazin.adaugaProdus(new ArticolDeIncaltaminte("Pantof elegant",659.90,"40","Albastru",10,"Elegant"));


        magazin.raportProduse();

        magazin.updateProdus("Tricou",81.00,20);

        magazin.primesteDiscount("Bluza");

        magazin.cautaProdus("Maiou");

        magazin.stergeProdus("Tricou");

        magazin.adaugaProdus(new ArticolDeIncaltaminte("Pantof sport",499.90,"43","Portocaliu",10,"Sport"));

        magazin.raportProduse();

        /// meniul

        System.out.println("Meniul dumneavoastra: ");

        int op;

        do {
            System.out.println("\n1. Modificare produs");
            System.out.println("2. Adaugare produs");
            System.out.println("3. Sterge un produs");
            System.out.println("4. Aplicare discount unui produs");
            System.out.println("5. Generare rapoarte");
            System.out.println("6. Ieși");
            System.out.print("Alegeți o opțiune: ");
            op = sc.nextInt();
            sc.nextLine();
            switch (op) {
                case 1:
                    try {
                        System.out.println();
                        System.out.println("Numele produsului ");
                        String n1 = sc.nextLine();
                        System.out.println("Pretul produsului ");
                        double p1 = sc.nextDouble();
                        System.out.println("Cantitatea produsului ");
                        int c1 = sc.nextInt();
                        magazin.updateProdus(n1, p1, c1);
                    }catch(InputMismatchException ex) {
                        System.out.println("Ceva nu a functionat");
                    }
                    break;
                case 2:
                    try {
                        System.out.println();
                        System.out.println("Numele produsului ");
                        String n2=sc.nextLine();
                        System.out.println("Pretul produsului ");
                        double p2=sc.nextDouble();
                        System.out.println("Marimea produsului ");
                        String m2=sc.nextLine();
                        System.out.println("Culoarea produsului ");
                        String cu2=sc.nextLine();
                        System.out.println("Cantitatea produsului ");
                        int ca2=sc.nextInt();
                        System.out.println("Tipul produsului ");
                        String t2=sc.nextLine();
                        magazin.adaugaProdus(new ArticolDeIncaltaminte(n2,p2,m2,cu2,ca2,t2));
                }catch(InputMismatchException ex) {
                        System.out.println("Ceva nu a functionat");
                    }
                    break;
                case 3:
                    System.out.println();
                    System.out.println("Numele produsului pe care doriti sa l stregeti");
                    String n3=sc.nextLine();
                    magazin.stergeProdus(n3);
                    break;
                case 4:
                    System.out.println();
                    System.out.println("Numele produsul la care doriti sa aplicati discountul");
                    String n4=sc.nextLine();
                    magazin.primesteDiscount(n4);
                    break;
                case 5:
                    System.out.println();
                    magazin.raportProduse();
                    break;
                case 6:
                    System.out.println();
                    System.out.println("La revedere!");
                    break;
                default:
                    System.out.println("Opțiune invalidă.");
                    break;
            }
        } while (op != 6);

        sc.close();
    }

}