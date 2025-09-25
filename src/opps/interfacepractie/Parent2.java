package opps.interfacepractie;

public interface Parent2 {
	
	public default void mTen() {
		System.out.println("This is mTen default method from parent 2");
	}
	
	public static void Mfourteen() {
		System.out.println("This is compete Mfourteen Method of Parent 2 Interface ");
	}

}
