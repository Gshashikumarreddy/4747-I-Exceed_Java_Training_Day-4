class sample
  {
   private final engine eng;
   String carname,model;
   sample(String carname,String model)
	
	{
	 eng=new engine("new one");
	 this.carname=carname;
	 this.model=model;
	}

   public void display()
	
	{
	 System.out.println("Carname"+carname);
	 System.out.println("Model"+model);
	 eng.disp1();
	}

   }
class engine
   {
    String Enginedetails;
    engine(String Enginedetails)
	{
	 this.Enginedetails=Enginedetails;
	}
    public void disp1()
	{
   	 System.out.println("Engine condition"+Enginedetails);
	}
   }

class composition
   {
    public static void main(String[] args)
	{
	 sample s1=new sample("Bolero","ZLX");
	 s1.display();
	}
   }