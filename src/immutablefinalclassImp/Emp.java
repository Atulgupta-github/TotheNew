package immutablefinalclassImp;

public final class Emp {
    private final int id;
    private final String name;
    
    private final Departmet dep;
    
    public Emp(int id, String name, Departmet dp) {
    	this.id=id;
    	this.name=name;
    	this.dep=dp;
    }

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	/*public Departmet getDep() {
		return dep;
	}*/
	
	public Departmet getDep() {
		return new Departmet(dep.getDpId(), dep.getDpName());
	}
	
	
	
	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", dep=" + dep.toString() + "]";
	}

	public static void main(String args[]) {
		Departmet dp = new Departmet(11,"323");
		Emp e = new Emp(1, "atul", dp);
		
		System.out.println(e.toString());
		e.getDep().setDpId(2121);
		System.out.println(e.toString());

	}
    
    
  
}
