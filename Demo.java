class A{
	int a;
	public void printA(){
		System.out.println("print a : "+a);
	}
}
class B extends A{ 
	int b;
	public void printB(){
		System.out.println("print b : "+b);
	}
	public void printAB(){
		System.out.println("print a : "+a); //Legal ?
		System.out.println("print b : "+b);
	}
}
class Demo{
	public static void main(String args[]){
		A a1=new B(); //Legal
		a1.a=100;
		a1.printA();
		//a1.b=200; //Illegal
		//a1.printB(); //Illegal
		//B b1=new A(); //Illegal
	}
}
