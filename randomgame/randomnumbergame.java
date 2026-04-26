package New;
import java.util.*;
public class randomnumbergame {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("RandoM Number Game");
		int gval=(int)(Math.random()*100);
		String again="" ;
		do {
			System.out.println("If you Want To Play:(Yes/No)");
			String s=sc.next();
			int lives=10;
			if(s.equalsIgnoreCase("yes")) {
				while(lives!=0) {
					System.out.println("Try Guess Number: "+"(Lives)"+lives);
					int val=sc.nextInt();
					if(val==gval) {
						System.out.println("Congrats ...You Won");
						break;
					}
					 if(val>gval) {
						System.out.println("Try with Minimum Value:");	
					}
					 if(val<gval) {
						System.out.println("Try with Maximum value:");
					}	
					lives--;
				}
				if(lives==0) {
					System.out.println("You Lost");
				}
				System.out.println("If You Wants To Try Again:(Yes/No)");
				again=sc.next();
			}
		}while(again.equalsIgnoreCase("yes"));
		System.out.println("Thank You .....");
		
		}}
