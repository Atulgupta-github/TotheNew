package Java8Features.optinalClassImp;

import java.util.Optional;

public class OptionalImp {

	public static void main(String[] args) {


		Integer a = null;
		
		Optional<Integer> x = Optional.ofNullable(a);
		
		if(x.isPresent()) {
			System.out.println(x.get());
		}else {
			a=10;
			Optional<Integer> y = Optional.ofNullable(a);
			if(y.isPresent()) {
				System.out.println(y.get());
			}
		}

	}

}
