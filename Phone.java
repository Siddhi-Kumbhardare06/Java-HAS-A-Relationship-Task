package dec22HasHW;

public class Phone {
	
	private String type;
	private String color;
	private CellPhone c;
	private SmartPhone s;
	private LandLinePhone l;
	
	public Phone() {
		
	}

	public Phone(String type, String color, CellPhone c, SmartPhone s, LandLinePhone l) {
		super();
		this.type = type;
		this.color = color;
		this.c = c;
		this.s = s;
		this.l = l;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public CellPhone getC() {
		return c;
	}

	public void setC(CellPhone c) {
		this.c = c;
	}

	public SmartPhone getS() {
		return s;
	}

	public void setS(SmartPhone s) {
		this.s = s;
	}

	public LandLinePhone getL() {
		return l;
	}

	public void setL(LandLinePhone l) {
		this.l = l;
	}

	@Override
	public String toString() {
		return "Phone [type=" + type + ", color=" + color + ", c=" + c + ", s=" + s + ", l=" + l + "]";
	}
}
