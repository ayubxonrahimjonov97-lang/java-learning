package exceptions.reader;

import java.util.Scanner;
import java.nio.file.Path;
import java.io.IOException;

public class ReaderMain {
    public static void main(String[] args){
        try(Scanner notes = new Scanner(Path.of("notes.txt"))){
            int count = 0;
            while(notes.hasNextLine()){
                System.out.printf("Line %d: %s%n", count + 1, notes.nextLine());
                count++;
            }
            System.out.printf("The files has %d lines%n", count);
        } catch(IOException e){
            System.out.println("Couldn't read the file: " + e.getMessage());
        }
    }
}
