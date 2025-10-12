package streams.functionalinterfaces;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class consumer3 {
	public static void main(String[] args) {
		 List<Integer> list = new ArrayList<>(Arrays.asList(90, 80, 70, 50, 40));
		Consumer<List<Integer>> con= s->{
			s.forEach(n->System.out.print(n+" "));
			};
		Consumer<List<Integer>> con1=s->s.replaceAll(n->n*3);
		con1
		  .andThen(con)
		  .andThen(con1)
		  .andThen(con)
		  .accept((list));
	}

}
