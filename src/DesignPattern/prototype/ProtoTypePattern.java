package DesignPattern.prototype;

public class ProtoTypePattern {

	public static void main(String[] args) {
		
		Book book1 = new Book(1, "Wings of fire");
		System.out.println(book1.toString());
		Book book2 = book1.clone();
		book2.setName("hdjvsjavd");
		System.out.println(book2.toString());
		

	}

}


class Book implements Cloneable{
	private int id;
	private String name;
	
	
	
	
	public Book(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
	
	
	@Override
	public String toString() {
		return "Book [id=" + id + ", name=" + name + "]";
	}
	public Book clone() {
		return new Book(id, name);
	}
	
	
}