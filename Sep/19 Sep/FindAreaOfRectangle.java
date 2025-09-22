public class FindAreaOfRectangle{
		public static void main(String[] args){
			int length = Integer.parseInt(args[0]);
			int breadth = Integer.parseInt(args[1]);
			int areaOfRectangle = length * breadth;
			
			System.out.println("The Area Of Rectangle is: "+areaOfRectangle);
		}
}