package AnonymousFunction;

public class AnonymousFuncImp {

	public static void main(String[] args) {
		
		// Anonymous function which have not a name and return type
		Student e = (String name)->{
			return name+"is engineering student";
		};
		
		// Anonymous Function
		
		Student l = new Student() {

			@Override
			public String getStudent(String s) {
				
				return  s+"is law student";
			}
			
		};
		
		Student a = name->{
			return  name+"is art student";
		};
		
		Student1 st = name ->System.out.println(name+" is commorse student");
		
		
		

	}

}

interface Student{
	public String getStudent(String s);
}

interface Student1{
	public void getStudent(String s);
}