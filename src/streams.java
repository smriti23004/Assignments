import java.util.*;
import java.util.stream.Collectors;

public class streams {
    public static void main(String[] args){
        List<String> cities = List.of("Madhya Pradesh","Maharashtra","Andhra Pradesh","Assam","Arunachal Pradesh","West Bengal");
        List<String> filtered_city =cities.stream()
                .filter(city->city.toLowerCase().matches("^[aeiou].*"))
                .collect(Collectors.toList());
        System.out.println("the filtered states starting with vowels are:"+ filtered_city);
    }
}
