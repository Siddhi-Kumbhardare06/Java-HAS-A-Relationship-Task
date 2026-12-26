package dec22HasHW;

public class SmartPhone {
	private String screentype;
	private String RAM;
	
	public SmartPhone() {
		
	}
	
	public SmartPhone(String screentype, String RAM) {
		super();
		this.screentype = screentype;
		this.RAM = RAM;
	}
	
	public String getScreentype() {
		return screentype;
	}
	
	public void setScreentype(String screentype) {
		this.screentype = screentype;
	}
	
	public String getRAM() {
		return RAM;
	}
	
	public void setRAM(String RAM) {
		this.RAM = RAM;
	}

	@Override
	public String toString() {
		return "SmartPhone [screentype=" + screentype + ", RAM=" + RAM + "]";
	}
}
