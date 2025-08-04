package immutablefinalclassImp;

public class Departmet {
	
	public Departmet(int dpId, String dpName) {
		super();
		this.dpId = dpId;
		this.dpName = dpName;
	}
	@Override
	public String toString() {
		return "Departmet [dpId=" + dpId + ", dpName=" + dpName + "]";
	}
	private int dpId;
	private String dpName;
	public int getDpId() {
		return dpId;
	}
	public void setDpId(int dpId) {
		this.dpId = dpId;
	}
	public String getDpName() {
		return dpName;
	}
	public void setDpName(String dpName) {
		this.dpName = dpName;
	}
	
	

}
