package generics.q2;

import java.util.List;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args) {
        System.out.println(sum(List.of(5,10,15)));
    }

    public static <T extends Number> double sum(List<T> values){
         double result = 0;
         for(T val: values){
             result += val.doubleValue();
         }

         return  result;
    }

}
