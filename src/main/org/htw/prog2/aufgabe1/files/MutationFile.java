package org.htw.prog2.aufgabe1.files;
import org.htw.prog2.aufgabe1.exceptions.FileFormatException;

import java.io.*;
import java.util.*;

public class MutationFile {
    private int mutation_count;
    /**
     * Contructor für MutationPatterns. Liest die CSV-Datei infile ein.
     * @param infile Pfad zu CSV-Datei zum Einlesen
     * @throws IOException bei allgemeinen IO-Fehlern
     * @throws FileNotFoundException falls die Datei nicht gefunden wurde
     * @throws FileFormatException falls das Format der Definitionszeile inkorrekt ist oder die Anzahl der Spalten
     * nicht in jeder Zeile gleich ist
     */
    public MutationFile(String infile) throws IOException, FileNotFoundException, FileFormatException {
        System.out.println(infile);
        BufferedReader reader = new BufferedReader(new FileReader(infile));
        String line;
        String erste_zeile = null;
        int länge_erste_zeile = 0;

        while((line = reader.readLine()) != null){
            if(line.contains("#")){
                continue;
            }
            if(erste_zeile == null){
                erste_zeile = line;
                String [] temp2 = erste_zeile.split(";");
                länge_erste_zeile = temp2.length;
                if (!(temp2[0].equals("\"Mutation Patterns\""))) {
                    throw new FileFormatException( "First line of mutation pattern CSV file must be a header");
                }
                if ((!temp2[1].equals("\"Number of Sequences\""))) {
                    throw new FileFormatException( "First line of mutation pattern CSV file must be a header");
                }
                for (int i = 2; i < temp2.length; i++) {
                    if (!(temp2[i].endsWith("foldn\"")) || !(temp2[i].contains(" "))) {
                        throw new FileFormatException("\"First line of mutation pattern CSV file must be a header\"");
                    }

                }
                continue;
            }
            if(line.isEmpty()){
                continue;
            }
            if(erste_zeile != null){
                String [] temp1 = line.split(";");
                if((temp1.length) == länge_erste_zeile){
                    mutation_count ++;
                    continue;

                }
                else{
                    throw new FileFormatException( "All lines in a CSV file must have the same number of elements");
                }
            }
        }

    }

    /**
     * Gibt die Anzahl der eingelesenen Mutationspattern zurück.
     * @return Anzahl der eingelesenen Mutationspattern
     */
    public int getNumberOfMutations() {
        return mutation_count;
    }

    /**
     * Parst die Definitionszeile.
     * @param line Definitionszeile aus der CSV-Datei
     * @return Liste der Medikamentennamen aus der Definitionszeile
     */
    public static List<String> parseDrugs(String line) throws FileFormatException {
        List<String> medication_names = new ArrayList<>();
        String [] temp_array= line.split(";");
        if (!(temp_array[0].equals("\"Mutation Patterns\""))) {
            throw new FileFormatException("First element not Mutation Pattern");
        }
        if ((!temp_array[1].equals("\"Number of Sequences\""))) {
            throw new FileFormatException("Second element not Number of Sequences");
        }
        for (int i = 2; i < temp_array.length; i++){
            if(!(temp_array[i].endsWith("foldn\""))){
                throw new FileFormatException("element foldn is missing");
            }
        }// O(n) weil zweite schleif konstant ist
        for (int i = 2; i < temp_array.length; i++) {
            String temp_string = temp_array[i];
            String temp_final ="";
            for (int j = 1; j < 4; j++) {
                temp_final += temp_string.charAt(j);

            }
            medication_names.add(temp_final);
        }
        return medication_names;

    }
}