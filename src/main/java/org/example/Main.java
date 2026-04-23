package org.example;

import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String argv[]) {
        ArrayList<Integer> list = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        Eleve e = new Eleve("Omar");
        int grade;
        int choice;
        do{
            System.out.println("Enter grade");
            grade = scanner.nextInt();
            e.ajouterNote(grade);
            choice = scanner.nextInt();
        }while(choice != -1);

        System.out.println(e.toString());



    }
}
