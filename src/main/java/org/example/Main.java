package org.example;

import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String argv[]) {
        Scanner scanner = new Scanner(System.in);
        Eleve e = new Eleve("Omar");
        Eleve e1 = new Eleve("Jamal");
        EtudiantCompare comp = new EtudiantCompare();
        int grade;
        int choice;
        do{
            System.out.println("Enter grade");
            grade = scanner.nextInt();
            e.ajouterNote(grade);
            choice = scanner.nextInt();
        }while(choice != -1);

        System.out.println(e.toString());

        if(e.compareTo(e1) > 0)
        {
            System.out.println(e.nom);
        }


        System.out.println("compare");
        if(comp.compare(e,e1)>0)
        {
            System.out.println(e.nom);
        }
        else{
            System.out.println(e1.nom);
        }

    }
}
