package opps.interfacepractie;

public interface Parent {
	
   public static final int i =20;
   public default void mOne() {
	   System.out.println("This is mOne Default method");
   }
   abstract void mTwo();
}
