package opps.inheritance;
public class Executable {
public static void main(String[] args) throws Exception {
	try {
	throw new AgeInvalidException("age is invalid");
	}catch(Exception e) {
		e.printStackTrace();
		System.out.println("Custom exception handled successfu;lly");
	}
}


}



