package opps.inheritance;

public class AgeInvalidException extends Exception {
	
	AgeInvalidException(String msg){
		super(msg);
	}
	
	AgeInvalidException(){
		super();
	}
}
