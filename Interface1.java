package interfacepack;

interface Math1 {
	int Max = 100;// public static and final

	// abstract methods
	void sum(int x, int y);

	int square(int n);

	// static methods
	static void cube(int n) { // these function cant be accessed by object it is called by className
		System.out.println("cube:" + (n * n * n));
	}

	// default methods
	default void mult(int x, int y) {
		System.out.println("mult:" + (x * y));
	}
}

//implementation of code in sub class
class MyMath1 implements Math1 { // the implementation of code to the abstract method sum,square

	@Override
	public void sum(int x, int y) {
		System.out.println("sum:" + (x + y));

	}

	@Override
	public int square(int n) {

		return n * n;
	}

}

public class Interface1 {

	public static void main(String[] args) {
		// 1.super class ref.var prgm
		Math1 m1 = new MyMath1();
		m1.sum(10, 20);
		System.out.println("square:" + m1.square(5));
		m1.mult(2, 3);
		Math1.cube(5); // these is a static so it cant accessed by object it is called by className
		System.out.println("MAX:"+Math1.Max);
		//Math1.Max=200; these is an error because max is an public static final
	}

}
