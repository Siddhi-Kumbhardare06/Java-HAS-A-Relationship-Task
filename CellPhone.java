package dec22HasHW;

public class CellPhone {
	
	private String company;
	private String use;
	
	public CellPhone() {
		
	}

	public CellPhone(String company, String use) {
		super();
		this.company = company;
		this.use = use;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getUse() {
		return use;
	}

	public void setUse(String use) {
		this.use = use;
	}

	@Override
	public String toString() {
		return "CellPhone [company=" + company + ", use=" + use + "]";
	}
}
