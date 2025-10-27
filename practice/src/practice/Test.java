package practice;

//Different ways to initialize data in java

public class Test {
	String name;
	int age;
//	
//	Test(String na,int a){
//		name = na;
//		age = a;
//	}
	
	void setter(String na,int a) {
		name = na;
		age = a;
	}
	
	void display() {
		System.out.println(name + " " + age);
	}
	
//	 int instanceVar;
//	{
//		System.out.println("Instance block executed");
//		instanceVar = 20;
//	}
//	
//	Test(){
//		System.out.println("constructor called");
//	}
	
//	static int a;
//	static {
//		System.out.println("Static block called");
//		a = 30;
//	}
	
	
	
//	static String name = new String("Rahul");
    public static void main(String[] args) {
//        System.out.println(name);
    	
    	
//    	Test t1 = new Test("Rahul",18);
//    	t1.display();
    	//Test t1 = new Test("Tahul",19); //can't update
    	
    	
//    	Test t2 = new Test();
//    	t2.setter("Rahul",18);
//    	t2.display(); //Rahul 18
//    	t2.setter("Rahu",19);
//    	t2.display();//Rahu 19
    	
//    	Test t2 = new Test();
//    	t2.setter("Rahul", 18);
//    	System.out.println(t2.name);
//    	System.out.println(t2.age);
    	
//    	Test t3 = new Test();
//    	System.out.println(t3.instanceVar);
//    	System.out.println(t3.instanceVar);
//    	
//    	Test t4 = new Test();
//    	System.out.println(t4.instanceVar);
//    	System.out.println(t4.instanceVar);
    	
//    	System.out.println(a);
    }
}