import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {

        //print name start with A. Count the number of names start with A

        List<String> names = Arrays.asList("Zoro","Alice", "Cat","Bob", "Anna", "Mike", "Andrew","Abhi");


        long count = names.stream()
                          .filter(name -> name.startsWith("A"))
                          .peek(System.out::println)
                          .count();
        System.out.println("Using Streams = "+count);

        System.out.println();
        int countA = 0;

        for(int i=0;i<names.size();i++)
        {
            String actual = names.get(i);
            if(actual.startsWith("A"))
            {
                countA++;
            }
        }

        System.out.println("Using Traditional Logic with Streams = "+countA);

        System.out.println();

        System.out.println("Stream.of example");

        Stream.of("Apple", "Banana", "Avocado", "Mango", "Apricot")
              .filter(fruit -> fruit.startsWith("A"))
              .forEach(System.out::println);

        System.out.println();

        long d = Stream.of("Abhijeet","Don","Alekhya","Adam","Ram").filter(s->s.startsWith("A")).count();

        System.out.println("Count of names starting with A using Stream.of = "+d);

        System.out.println();

        names.stream().filter(s->s.length()>4).forEach(System.out::println);

        System.out.println();

        names.stream().filter(s->s.length()>4).forEach(s-> System.out.println("Names of length greater than four = "+s));


        //Names with length greater than 4 with uppercase
        System.out.println();
        names.stream().filter(s->s.length()>4).map(String::toUpperCase).forEach(System.out::println);

        System.out.println();

        System.out.println("Example of Sorting");
        //Sort
        names.stream().sorted().map(String::toUpperCase).forEach(System.out::println);
        System.out.println();

        names.stream().filter(s->s.startsWith("A")).sorted().map(String::toUpperCase).forEach(System.out::println);
        System.out.println();

        // Merge two array list

        System.out.println("Merging two lists ===>");
        List<String> names2 = Arrays.asList("Dora","Eve", "Frank","Grace", "Heidi", "Ivan", "Judy","Karl");
        Stream<String> newStream = Stream.concat(names.stream(), names2.stream());
        newStream.sorted().forEach(System.out::println);

        System.out.println();
        System.out.println("Check if Eve is present in the merged list");
        // To check Eve exist in the merged list
        boolean flag = Stream.concat(names.stream(), names2.stream())
                             .anyMatch(s->s.equalsIgnoreCase("Eve"));
        if(flag)
            System.out.println("Eve is present in the list");
        else
            System.out.println("Eve is not present in the list");

        System.out.println();
        System.out.println("Collect example in stream");

        List<String> ls = Stream.of("ABC","BOB","ABHI","Arjun","Cat","Karan","Anita")
                .filter(s->s.startsWith("A"))
                .map(String::toUpperCase).collect(java.util.stream.Collectors.toList());

        System.out.println(ls);

        System.out.println();

        //print uniqu number from the array using streams
        System.out.println("Unique numbers from the array");
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,3,2,1,6,7,8,9,8,7,10);
        numbers.stream().distinct().forEach(System.out::println);


    }
}
