package JavaOops;
// collection in java means  represent  a group of individual objects as a single 

import java.util.List;
import java.util.ArrayList;

//strean in java are sequence of  elements that supports  funcional style oprations unlike collectiob  it does not store data only process it 
public class Stream {
    public static void main(String[] args) {
        System.out.println(" day 2 in my spring boot journey it is all about java streams and the related concepts");
        List<String> mylist=new ArrayList<>();
mylist.add("java");
mylist.add("c++");
mylist.add("javascript");
System.out.println("my first collevtion in java"+mylist);
//loop over those 
for (String proLang :mylist){
    System.out.println(proLang);
}
    }
    
}
