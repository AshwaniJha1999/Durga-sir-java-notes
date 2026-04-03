class P {
    public Object m1(){
        return  "Ashu";
    }
}
class C extends P{
    public String m1(){
        return null;
    }
}
class Test{
    public static void main(String[] args) {
        P p=new P();
        p.m1();

    }
}




//CASE 1

// class P {
//
//    public void property(){
//        System.out.println("cash+land+gold");
//    }
//    public void marry(){
//        System.out.println(" Marry to Subh Laxmi");
//    }
//}
//class C extends P{
//    public void marry(){
//        System.out.println("marry to Anuradha");
//    }
//}
//class Test{
//    public static void main(String[] args) {
//        P p= new P();
//        p.marry();
//
//        C c=new C();
//        c.marry();
//
//        P p1=new C();
//        p1.marry();
//    }
//}