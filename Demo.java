import javax.swing.*;
class Calculator extends JFrame{
	Calculator(){
		setSize(300,300); //Legal ?
		setTitle("Calculator"); //Legal ? 
		setDefaultCloseOperation(EXIT_ON_CLOSE); //Legal ?
	}	
}
class Demo{
	public static void main(String args[]){
		Calculator c1=new Calculator();
		c1.setVisible(true);
	}
}
