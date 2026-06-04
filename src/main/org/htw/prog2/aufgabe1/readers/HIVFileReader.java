package org.htw.prog2.aufgabe1.readers;


//gibt hivfile zurüc

public interface HIVFileReader{

    public HIVFile readFile(String filename) throws IOException, FileFormatException;
}