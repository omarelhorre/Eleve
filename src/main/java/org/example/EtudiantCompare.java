package org.example;

import java.util.Comparator;

public class EtudiantCompare implements Comparator<Eleve> {
    public int compare(Eleve e, Eleve e1)
    {
        return e.nom.compareTo(e1.nom);
    }
}
