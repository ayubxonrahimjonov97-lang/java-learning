package exceptions.notes;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;


public class NotesMain {
    public static void main(String[] args){
        Path file = Path.of("notes.txt");
        List<String> notes = List.of("Buy milk", "Call mom", "Study Java");


        List<String> lines = new ArrayList<>();

        try{
            Files.write(file, notes);
            lines = Files.readAllLines(file);
        }
        catch(IOException e){
            System.out.println("Couldn't read the file: " + e.getMessage());
        }

        for(int i = 0; i < lines.size(); i++){
            System.out.printf("%d. %s\n", i + 1, lines.get(i));
        }


        try{
            
            lines = Files.readAllLines(Path.of("missing.txt"));
        }
        catch(IOException e){
            System.out.println("Couldn't read the file: " + e.getMessage());
        }
    }
}
