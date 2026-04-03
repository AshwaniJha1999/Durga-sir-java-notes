class parent{
	public void property(){
		System.out.println("cash + gold + land ");
	}
	public void marry(){
		System.out.println("parent says : brahmin ");
	}
}
class child extends parent{
	public void marry(){
		System.out.println("child says : any caste ");
	}
	public static void main(String[] args){
	    
		
		parent p=new child();
		p.marry();
	}
}