import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Streams {

	public static void main(String[] args) {

        List<String> logs = Arrays.asList("Login", "fundtrasfer","add bene", "Logout");
        
        List<String> names = new ArrayList<String>();
        
        names.add(null);
        
        Stream<String> str = logs.stream();
        
      boolean status =  str.allMatch(name->name.startsWith("L"));
      
      System.out.println("value of status " +status);
      
      
        
       System.out.println("count : "+ logs.stream().filter(str1->str1.startsWith("L")).count());
        
        List<String> filternames = logs.stream().filter(str1->str1.startsWith("L")).collect(Collectors.toList());
        
        filternames.forEach(System.out::println);

	}

}