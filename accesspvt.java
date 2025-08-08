import java.lang.reflect.Method;
 
class sampledemo{
  private String str="welcome";
  String name;
  int roll;
  sampledemo(String name,int roll)
	{
	 this.name=name;
	 this.roll=roll;
	}
  private void displayPvt()
  {
    System.out.println("Accessing outside "+str);
    System.out.println("name"+name);
    System.out.println("roll"+roll);
  }
}
 
class accesspvt
 {
      public static void main(String[] args) throws Exception {
	  sampledemo d= new sampledemo("Shashi",121);
          Class c=Class.forName("sampledemo");
          Method m1= c.getDeclaredMethod("displayPvt");
          m1.setAccessible(true);
          m1.invoke(d);
 
      }
 }