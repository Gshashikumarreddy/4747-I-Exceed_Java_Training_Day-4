class student
   {
    private String name,dept;
    private int roll;
    
    student(String name,String dept,int roll)
	{
	 this.name=name;
	 this.dept=dept;
	 this.roll=roll;
	}
    public void display()
	{
	 System.out.println("name"+name);
	 System.out.println("dept"+dept);
	 System.out.println("roll"+roll);
	}
    public String getname()
	{
	 return name;
	}
    public String getdept()
	{
	 return dept;
	}
    public int getroll()
	{
	 return roll;
	}
    public void setname(String name)
	{
	 this.name=name;
	}
    public void setdept(String dept)
	{
	 this.dept=dept;
	}
    public void setroll(int roll)
	{
	 this.roll=roll;
	}
   }
class getset
   {
    public static void main(String[] args)
	{
	 student s1=new student("shashi","CSE",121);
	 s1.display();
	 s1.setname("harshi");
	 System.out.println(s1.getname());
	 s1.setdept("ECE");
	 System.out.println(s1.getdept());
	 s1.setroll(123);
         System.out.println(s1.getroll());
	 s1.setname("harshi2");
	 System.out.println(s1.getname());
	 }
   }
    