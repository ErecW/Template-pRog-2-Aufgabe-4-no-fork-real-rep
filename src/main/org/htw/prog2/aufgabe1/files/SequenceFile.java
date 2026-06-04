package org.htw.prog2.aufgabe1.files;

import org.htw.prog2.aufgabe1.exceptions.FileFormatException;

import java.io.*;
import java.util.HashSet;

public class SequenceFile {

    String firstSeq = "";
    private File fastaFile;

    public SequenceFile(String filename) throws IOException, FileFormatException {

        this.fastaFile = new File(filename);
        BufferedReader reader = new BufferedReader(new FileReader(fastaFile));
        String line;
        int header_counter = 0;
        line = reader.readLine();
        if (!line.contains(">")) {
            throw new FileFormatException("FASTA File does not start with sequence header line.");
        } else {
            header_counter += 1;
        }
        line = reader.readLine();
        if (line.contains(">")) {
            header_counter += 1;
        }
        if (header_counter == 2) {
            throw new FileFormatException("Two header lines are directly following each other");
        }
        String last_line = "";
        while (!(line == null)) {
            last_line = line;
            line = reader.readLine();

        }
        if (last_line.contains(">")) {
            throw new FileFormatException("The last line is a sequence header");
        }

    }


    /**
     * Reads the specified FASTA file.
     * @param filename The path to the FASTA file
     * @return void
     */
    private void readFile(String filename) throws IOException, FileFormatException {
    }

    /**
     * Adds the sequence in the passed StringBuilder to the internal list and also sets the first sequence if it
     * is still empty.
     * @param seq SequenceBuilder to get the sequence from.
     * @return The length of the added sequence.
     */
    private int addSequence(StringBuilder seq) {
        return 0;
    }

    public int getNumberOfSequences() {
        int counter = 0;
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fastaFile));
            String line;
            while ((line = reader.readLine() ) != null) {
                if (line.contains(">")){
                    counter ++;
                }
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
        return counter;
    }

    public HashSet<String> getSequences() {
        HashSet<String> sequences = new HashSet<>();
        String temp_line = "";
        // remove
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fastaFile));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains(">")) {

                    if (!(temp_line == "")) {
                        sequences.add(temp_line);
                        temp_line = "";
                    }
                }
                else {
                    temp_line += (line);
                    System.out.println(line);
                }
            }
            if (!(temp_line == "")) {
                sequences.add(temp_line);
                temp_line = "";}

        }
        catch (IOException e){
            e.printStackTrace();
        }
        return sequences;

    }

    public String getFirstSequence() {
        String return_line = "";
        //remove

        try {
            BufferedReader reader = new BufferedReader(new FileReader(fastaFile));
            String line;
            // first sequence
            line = reader.readLine();
            line = reader.readLine();
            while ((line != null && !line.startsWith(">"))) {
                return_line += line ;
                line = reader.readLine();
            }
            return return_line;
        }
        catch(IOException e){
            e.printStackTrace();
        }

        return "";
    }


}
