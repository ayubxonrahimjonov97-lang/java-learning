package mapsandsets.dupes;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.LinkedHashSet;


public class DupesMain {
    public static void main(String[] args){
        List<String> emails = List.of(
          "ali@mail.com", "sara@mail.com", "ali@mail.com",
          "tom@mail.com", "sara@mail.com", "ali@mail.com"
        );
        System.out.println("Different emails: " + new HashSet<>(emails).size());

        Set<String> seen = new HashSet<>();
        Set<String> duplicates = new HashSet<>();

        for (String email : emails) {
            if (!seen.add(email)) {       
                duplicates.add(email);
            }
        }

        System.out.println("Duplicates: " + duplicates);

        Set<String> ord = new LinkedHashSet<>(emails);

        System.out.println("In order: " + ord);


    }
}
