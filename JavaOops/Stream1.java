package JavaOops;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Stream1 {
    public static void main(String args[]){
        List<String> list=Arrays.asList("gethco","altaseb","leta","abe");
        java.util.stream.Stream<String> mystr=list.stream();
        //2 FORm AN ARRAY 
        String[] arr={"a","b","c"};
        Stream<String> straem2=Arrays.stream(arr);
straem2.forEach(System.out::println);
// USING THE  Stream.of() 
Stream<Integer> stre4=Stream.of(1,2,3,4,5,6,7);
stre4.forEach(System.out::println);
// intermedaiate opration in  straem


// filter(): Filters elements based on a specified condition.
// map(): Transforms each element in a stream to another value.
// Sorted(): Sorts the elements of a stream.
// Distinct(): Remove duplicates.
// Skip(): Skip first n elements.

List<Integer> numbers=Arrays.asList(10,33,67,66,65,45,45);
numbers.stream().filter(n->n>10)
.map(n->n*2)
.distinct()
.sorted()
.forEach(System.out::println);
//3.3 Terminal Operations
//Terminal Operations are the operations that on execution return a final result as an absolute value.

// ForEach(): It iterates all the elements in a stream.
// collect(Collectors.toList()): It collects stream elements into a list (or other collections like set/map).
// Reduce(): It reduces stream elements into a single aggregated result.
// count(): It returns the total number of elements in a stream.
// anyMatch() / allMatch() / noneMatch(): They check whether elements match a given condition.
// findFirst() / findAny(): They return the first or any element from a stream.


List<String> name=Arrays.asList("getch","kelemu","melkamu","melkamu");
//collect in to a set removing duplicates
Set<String> uniqueNames=name.stream().collect(Collectors.toSet());
System.out.println(uniqueNames);
//count the name whose  name s  starts with g
long count=name.stream().filter(n->n.startsWith("g")).count();
System.out.println(count);
System.out.println(name.stream().anyMatch(n->n.equals("getch")));
System.out.println(count);
// reduce concatenate  names
String result=name.stream().reduce(" ",(a,b)->a+b+" " );
System.out.println(result);

// preventing infinite streams  with the limit behaviour
Stream.iterate(1,n->n+1).limit(10).forEach(System.out::print);

    }
    
}
