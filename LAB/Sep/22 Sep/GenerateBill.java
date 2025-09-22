public class GenerateBill
{
	public static void main(String[] args)
	{
		int chikenRoll = Integer.parseInt(args[0]);
		int vegPuff = Integer.parseInt(args[1]);
		int discount = 50;
		int billAmount = (chikenRoll*60+vegPuff*25)-discount;
		System.out.println("Total Bill of "+chikenRoll+" chikenRoll and "+vegPuff+" vegPuff is: "+billAmount);
		System.out.println("Your Discount Apply Rs."+discount+" on your Bill");
	}
}