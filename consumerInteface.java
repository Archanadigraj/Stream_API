package streams.functionalinterfaces;

import java.util.Arrays;

import java.util.List;
import java.util.function.Consumer;

public class consumerInteface {
    public static void main(String[] args) {

    Consumer<List<Integer>> number= s->System.out.print(s +", ");
     number.accept(Arrays.asList(10,20,30,40,50));
    }
}
