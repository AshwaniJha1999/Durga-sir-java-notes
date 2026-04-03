import java.util.ArrayList;
import java.util.Scanner;
class ArrayListCRUD{
	public static void main(String[] args)
	{
		
		ArrayList<String> list=new ArrayList<>();
		Scanner sc=new Scanner(System.in);
		
		while(true)
		{
			System.out.println("\n1. Insert");
			System.out.println("2. Update");
			System.out.println("3. Delete");
			System.out.println("4. view");
			System.out.println("5. Exit");
			System.out.println(" Enter Your Choice: ");
			
			int choice=sc.nextInt();
			sc.nextLine(); //buffer clear
			
			switch(choice)
			{
				case 1:
				     System.out.println("Enter element to insert");
					 String item=sc.nextLine();
					 list.add(item);
					 System.out.println("Inserted successfully!...");
					 break;
					 
				case 2:
				    System.out.println("Enter Index to Update: ");
					int updateIndex=sc.nextInt();
					sc.nextLine();
					
					if(updateIndex>=0 && updateIndex<list.size())
					{
						System.out.println("Enter new value: ");
						String newValue=sc.nextLine();
						list.set(updateIndex,newValue);
						System.out.println("Updated successfully...");
					}
					else
					{
						System.out.println("invalid index!");
					}
					break;
					
				case 3:
				     System.out.println("Enter Index to delete ");
					 int deleteIndex=sc.nextInt();
					 if(deleteIndex>=0 && deleteIndex<list.size())
					 {
						 list.remove(deleteIndex);
						 System.out.println("deletion successfull...");
					 }
					 else{
						 System.out.println("Invalid index!");
					 }
					 break;
					 
			    case 4:
				    System.out.println("list element ");
					for(int i=0;i<list.size();i++){
						System.out.println(i+"-> "+list.get(i));
					}
					break;
				
				case 5:
				    System.out.println("Exiting...");
					return;
					
				default:
				    System.out.println("invalid choice ? try again...");
			}
		}
	}
}