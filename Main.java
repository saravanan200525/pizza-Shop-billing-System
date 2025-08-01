
public class Main {
    public static void main(String[] args) {
		
		pizza a=new pizza(true);
		a.extracheese();
		//a.extraToppings();a.takeAway();
		a.pizzabill();
		
		Deluxpizza dp=new Deluxpizza(true);
		dp.extracheese();
		dp.takeAway();
		dp.pizzabill();
	}

    
}
