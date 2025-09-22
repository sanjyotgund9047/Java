class Calculater //Integer
{
	public static int doSum(int x, int y)
	{
		return x + y;
	}
}

public class ParseIntWorking
{
	public static void main(String[] args)
	{
		int sum = Calculater.doSum(12, 24);
		System.out.println("Sum is :"+sum);
	}
}

/*
Output:
java -cp Class ParseIntWorking
Sum is :36
*/