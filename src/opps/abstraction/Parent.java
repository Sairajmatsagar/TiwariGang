package opps.abstraction;

public abstract class Parent {
	Parent(){
		System.out.println("This is p d constructor");
	}
	public abstract void mOne();//abstract methods /incomplete methods 
	public void mTwo() {
		System.out.println("This is mTwo method in abstacrt class");
	}
	
}
