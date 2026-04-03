class Calc{
	int add(int a,int b){
		return a+b;
	}
	int add(int a,int b,int c){
		return a+b+c;
	}
	double add(double a,double b){
		return a+b;
	}
	String add(String a,String b){
		return a+b;
	}
}
public class OverLoading{
	public static void main(String[] args){
		Calc c=new Calc();
		System.out.println(c.add(10,20));
		System.out.println(c.add(10,20,20));
		System.out.println(c.add(10.5,20.6));
		System.out.println(c.add("Ashu","jha"));
	}
}