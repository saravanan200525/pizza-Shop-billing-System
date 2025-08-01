public class pizza{

    private int price;
	private boolean veg;
	
	private int extraChees=100;
	private int extratoppings=100;
	
	private int takeAway=20;
	private  int basePizzaprice;
	
	private boolean isextraCheesadded;
	private boolean isextraToppingsadded;
	private boolean takeaway;
	
	public pizza(boolean veg)
	{
		this.veg=veg;
		if(this.veg)
			price=300;
		else
			price=400;
		basePizzaprice=this.price;
		
	}
	
	
	public void pizzabill()
	{
		System.out.println("basePizzaprice : "+basePizzaprice);
			
		String bill="";
		
		if(isextraCheesadded)
		{
			bill+="extra cheese added: "+extraChees+"\n";
		}
		if(isextraToppingsadded)
			bill+="extra Toppings added: "+extratoppings+"\n";
		if(takeaway)
			bill+="takeaway: "+takeAway+"\n";
		
		bill+="total bill : "+this.price+"\n";
		System.out.println(bill);
			
		
	}
		
	public void extracheese()
	{
		isextraCheesadded=true;
		//System.out.println("extra cheese added");
		this.price=price+extraChees;
		
	}
	public void extraToppings()
	{
		isextraToppingsadded=true;
		
		//System.out.println("extra toppings added");
		this.price=price+extratoppings;
		
	}
	
	public void takeAway()
	{
		takeaway=true;
		//System.out.println("for take away extra amount added");
		this.price+=takeAway;
	}
    
}
