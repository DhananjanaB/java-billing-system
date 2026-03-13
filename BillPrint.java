import java.util.*;
class BillPrint{
	public static void main(String args[]){
		System.out.println("=================================================================================");
		System.out.println("__          __  _                            _          _ __  __            _      ");
		System.out.println("\\ \\        / / | |                          | |        (_)  \\/  |          | |");
		System.out.println(" \\ \\  /\\  / /__| | ___ ___  _ __ ___   ___  | |_ ___    _| \\  / | __ _ _ __| |_");
		System.out.println("  \\ \\/  \\/ / _ \\ |/ __/ _ \\| '_ ` _ \\ / _ \\ | __/ _ \\  | | |\\/| |/ _` | '__| __|");
		System.out.println("   \\  /\\  /  __/ | (_| (_) | | | | | |  __/ | || (_) | | | |  | | (_| | |  | |_  ");
		System.out.println("    \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___|  \\__\\___/  |_|_|  |_|\\__,_|_|   \\__|");
		System.out.println(" ");
		System.out.println("=================================================================================");
		System.out.println(" ");

		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter Customer Phone Number - ");
		int num = input.nextInt();

		System.out.println(" ");
		input.nextLine();

		System.out.print("Enter Customer Name         - ");
		String name = input.nextLine();

		System.out.println(" ");
		System.out.println("=================================================================================");
		System.out.println(" ");
		
		double  u1 = 250.00;
		double  u2 = 180.00;
		double  u3 = 150.00;
		double  u4 = 1200.00;
		double  u5 = 50.00;
		double  u6 = 120.00;
		double  u7 = 160.00;

		System.out.print("Basmathi Qty(Kg) - ");
		int num2 = input.nextInt();
		System.out.println(" ");
		System.out.print("Dhal Qty(Kg)     - ");
		int num3 = input.nextInt();
		System.out.println(" ");
		System.out.print("Sugar Qty(Kg)    - ");
		int num4 = input.nextInt();
		System.out.println(" ");
		System.out.print("Higland Qty      - ");
		int num5 = input.nextInt();
		System.out.println(" ");
		System.out.print("Yoghurt Qty      - ");
		int num6 = input.nextInt();
		System.out.println(" ");
		System.out.print("Flour Qty(Kg)    - ");
		int num7 = input.nextInt();
		System.out.println(" ");
		System.out.print("Soap Qty         - ");
		int num8 = input.nextInt();
		System.out.println(" ");
		System.out.println(" ");

		double total = (u1*num2)+(u2*num3)+(u3*num4)+(u4*num5)+(u5*num6)+(u6*num7)+(u7*num8);
		double disc = total*0.1;
		double price = total - disc;

		double netAmount = price;
				
		System.out.println("+---------------------------------------------------------------+");
		System.out.println("|               _   __  __          ______ _______              |");
		System.out.println("|              (_) |  \\/  |   /\\   |  __  \\__   __|             |  ");
		System.out.println("|               _  | \\  / |  /  \\  | |__) |  | |                |");
		System.out.println("|              | | | |\\/| | / /\\ \\ |  _  /   | |                |" );
		System.out.println("|              | | | |  | |/ ____ \\| | \\ \\   | |                |");
 		System.out.println("|              |_| |_|  |_/_/    \\_\\_|  \\_\\  |_|                |");
		System.out.println("|                   225,Galle Road,Panadura.                    |");
		System.out.println("|                                                               |");
		System.out.println("+---------------------------------------------------------------+");
		System.out.printf("|                     # Tel    : %-15s                |\n", num);
		System.out.printf("|                     # Name   : %-15s                |\n", name);

		System.out.println("+-----------------+------------+---------------+----------------+");
		System.out.println("|                 |     Qty    |  unit price   |     Price      |");
		System.out.println("+-----------------+------------+---------------+----------------+");

		System.out.printf("| # Basmathi      |  %4d      |  %5.2f       |  %8.2f      |\n", num2, u1, num2 * u1);
		System.out.println("|                 |            |               |                |");
		System.out.printf("| # Dhal          |  %4d      |  %5.2f       |  %8.2f      |\n", num3, u2, num3 * u2);
		System.out.println("|                 |            |               |                |");
		System.out.printf("| # Sugar         |  %4d      |  %5.2f       |  %8.2f      |\n", num4, u3, num4 * u3);
		System.out.println("|                 |            |               |                |");
		System.out.printf("| # Highland      |  %4d      |  %5.2f      |  %8.2f      |\n", num5, u4, num5 * u4);
		System.out.println("|                 |            |               |                |");
		System.out.printf("| # Yoghurt       |  %4d      |  %5.2f        |  %8.2f      |\n", num6, u5, num6 * u5);
		System.out.println("|                 |            |               |                |");
		System.out.printf("| # Flour         |  %4d      |  %5.2f       |  %8.2f      |\n", num7, u6, num7 * u6);
		System.out.println("|                 |            |               |                |");
		System.out.printf("| # Soap          |  %4d      |  %5.2f       |  %8.2f      |\n", num8, u7, num8 * u7);
		System.out.println("|                 |            |               |                | ");
		System.out.println("+-----------------+------------+---------------+----------------+");
		
		System.out.printf("|                              | Total         |   %8.2f     |\n",total);
		System.out.println("|                              +---------------+----------------+");
		System.out.printf("|                              | discount(10%%) |   %8.2f     |\n",disc);
		System.out.println("|                              +---------------+----------------+");
		System.out.printf("|                              | Price         |   %8.2f     |\n",price);
		System.out.println("+------------------------------+---------------+----------------+");
		System.out.println(" ");
		System.out.println(" ");
	
		System.out.print("Enter customer given amount - ");
				
		double amount = input.nextInt();
		double change = amount - netAmount;
		int ch = (int)change;
		
		int n5000 = ch/5000;
		ch = ch%5000;

		int n2000 = ch/2000;
		ch = ch%2000;
		
		int n1000 = ch/1000;
		ch = ch%1000;

		int n500 = ch/500;
		ch = ch%500;

		int n100 = ch/100;
		ch = ch%100;

		int n50 = ch/50;
		ch = ch%50;

		int n20 = ch/20;
		ch = ch%20;

		int c10 = ch/10;
		ch = ch%10;

		int c5 = ch/5;
		ch = ch%5;

		int c2 = ch/2;
		ch = ch%2;

		int c1 = ch/1;
		ch = ch%1;
		
		int notes = n5000+n2000+n1000+n500+n100+n50+n20;
		int coins = c10+c5+c2+c1;
		
		System.out.println(" ");
		System.out.println(" ");
		System.out.println("+-----------------+-----------------+");
		System.out.printf("|  Net Amount     |    %8.2f     |\n",netAmount);
		System.out.println("+-----------------+-----------------+");
		System.out.printf("|  Cash           |    %8.2f     |\n",amount);
		System.out.println("+-----------------+-----------------+");
		System.out.printf("|  Change         |    %8.2f     |\n",change);
		System.out.println("+-----------------+-----------------+");
		System.out.println(" ");
		System.out.println(" ");

		System.out.println("+-----------------+-------------+");
		System.out.println("|      Value      |     No      |");
		System.out.println("+-----------------+-------------+");
		System.out.printf("|     Rs.5000     |     %-4d    |\n",n5000);
		System.out.println("+-----------------+-------------+");
		System.out.printf("|     Rs.2000     |     %-4d    |\n",n2000);
		System.out.println("+-----------------+-------------+");
		System.out.printf("|     Rs.1000     |     %-4d    |\n",n1000);
		System.out.println("+-----------------+-------------+");
		System.out.printf("|     Rs.500      |     %-4d    |\n",n500);
		System.out.println("+-----------------+-------------+");
		System.out.printf("|     Rs.100      |     %-4d    |\n",n100);
		System.out.println("+-----------------+-------------+");
		System.out.printf("|     Rs.50       |     %-4d    |\n",n50);
		System.out.println("+-----------------+-------------+");
		System.out.printf("|     Rs.20       |     %-4d    |\n",n20);
		System.out.println("+-----------------+-------------+");
		System.out.printf("|     Rs.10       |     %-4d    |\n",c10);
		System.out.println("+-----------------+-------------+");
		System.out.printf("|     Rs.5        |     %-4d    |\n",c5);
		System.out.println("+-----------------+-------------+");
		System.out.printf("|     Rs.2        |     %-4d    |\n",c2);
		System.out.println("+-----------------+-------------+");
		System.out.printf("|     Rs.1        |     %-4d    |\n",c1);
		System.out.println("+-----------------+-------------+");
		System.out.printf("|   No of Notes   |     %-4d    |\n",notes);
		System.out.println("+-----------------+-------------+");
		System.out.printf("|   No of Coins   |     %-4d    |\n",coins);
		System.out.println("+-----------------+-------------+");

		System.out.println(" ");
		System.out.println(" ");
		System.out.println("----------------------------------------------");
		System.out.println("       THANK YOU FOR SHOPPING WITH US");
		System.out.println("----------------------------------------------");


	}
}