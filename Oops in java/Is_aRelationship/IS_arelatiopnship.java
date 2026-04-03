////inheritance
//class P{
//    public  void m1()
//    {
//        System.out.println("parent");
//    }
//}
//class C extends P{
//    public void m2()
//    {
//        System.out.println("child");
//    }
//}
//class Test{
//    public static void main(String[] args) {
//        P p=new P();
//        p.m1();
//        // p.m2(); //child method not available to the parent that why it is showin
//        //error m2()
//
//		C c=new C();
//		c.m1();
//		c.m2();
//
//
//		P p1= new C();
//		p1.m1();//parent refrance use to hold child child method
//		//p1.m2(); //but we can't call child method by using child refrance
//
//		//C c1=new P();// child refrance can notbe
//
//
//
//
//    }
//}