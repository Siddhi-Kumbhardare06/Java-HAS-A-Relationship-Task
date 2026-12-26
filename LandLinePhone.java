package dec22HasHW;

public class LandLinePhone {

	private int buttonNo;
	private String connection;
	
	public LandLinePhone() {
		
	}

	public LandLinePhone(int buttonNo, String connection) {
		super();
		this.buttonNo = buttonNo;
		this.connection = connection;
	}

	public int getButtonNo() {
		return buttonNo;
	}

	public void setButtonNo(int buttonNo) {
		this.buttonNo = buttonNo;
	}

	public String getConnection() {
		return connection;
	}

	public void setConnection(String connection) {
		this.connection = connection;
	}

	@Override
	public String toString() {
		return "LandLinePhone [buttonNo=" + buttonNo + ", connection=" + connection + "]";
	}
}
