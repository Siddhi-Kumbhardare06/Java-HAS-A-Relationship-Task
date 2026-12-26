package dec22HasHW;
import java.util.*;
public class PhoneMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Phone p = new Phone(); 
		System.out.println("Enter Phone type: ");
		p.setType(sc.next());
		System.out.println("Enter Phone Color: ");
		p.setColor(sc.next());
		System.out.println("Phone type: " + p.getType());
		System.out.println("Phone Color: " + p.getColor());
		
		System.out.println();
		
		CellPhone c = new CellPhone();
		System.out.println("Enter CellPhone Company: ");
		c.setCompany(sc.next());
		
		System.out.println("Enter CellPhone Use: ");
		c.setUse(sc.next());
		System.out.println("CellPhone Company: " + c.getCompany());
		System.out.println("CellPhone Use: " + c.getUse());
		
		System.out.println();
		
		SmartPhone s = new SmartPhone();
		System.out.println("Enter SmartPhone Screen Type: ");
		s.setScreentype(sc.next());
		System.out.println("Enter SmartPhone RAM: ");
		s.setRAM(sc.next());
		System.out.println("SmartPhone Screen Type: " + s.getScreentype());
		System.out.println("SmartPhone RAM: " + s.getRAM());
		
		System.out.println();
		
		LandLinePhone l = new LandLinePhone();
		System.out.println("Enter Number of Buttons: ");
		l.setButtonNo(sc.nextInt());
		System.out.println("Enter Connection: ");
		l.setConnection(sc.next());
		System.out.println("Number of Buttons: " + l.getButtonNo());
		System.out.println("Connection: " + l.getConnection());
		
		sc.close();
	}
}
