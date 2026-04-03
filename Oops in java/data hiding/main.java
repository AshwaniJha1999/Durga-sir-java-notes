 class person{
    private String name;
    private int age;

    public String getName(){
        return name;
    }

    public void setName(String name){
         this.name=name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
      if(age>0)
         this.age=age;
         else
         System.out.println("enter a valid age");
    }
}
 public class main{
    public static void main(String[] args) {

        person p=new person();
        p.setName("Ashwani jha");
        p.setAge(23);

        System.out.println("name ::"+ p.getName());
        System.out.println("Age ::"+ p.getAge());
    }
}