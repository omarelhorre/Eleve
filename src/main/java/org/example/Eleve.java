package org.example;

import java.util.ArrayList;
import java.util.List;
public class Eleve implements Comparable<Eleve> {
    String nom;
    ArrayList<Integer> listeNotes = new ArrayList<>();
    double moyenne ;

    public Eleve(String nom)
    {
        this.nom = nom;
    }

    public double getMoyenne()
    {
        return moyenne;
    }

    public String getNom()
    {
        return this.nom;
    }

    public ArrayList<Integer> getListeNotes()
    {
        return listeNotes;
    }

    public void ajouterNote(int note)
    {
        int noteVal = 0;
        if(note < 0) noteVal = 0;
        else if(note >20) noteVal = 20;
        else noteVal = note;
        moyenne = ( (moyenne * listeNotes.size() ) +  noteVal ) / (listeNotes.size() + 1) ;
        listeNotes.add(noteVal);
    }

    public String toString()
    {
        return " " + nom + "(" + moyenne + ")";
    }


    @Override
    public int compareTo(Eleve o) {
        return this.nom.compareTo(o.nom);
    }
}
