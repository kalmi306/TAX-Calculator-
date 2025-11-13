import java.util.Scanner; 
class TaxCalculator{
 public static void main(String args[]){
   Scanner input = new Scanner(System.in);
   boolean running=true;
   
//Figure 1 – Home Page   
   System.out.println("                                    __  ______   ________ ________               ");   
   System.out.println("                                   |  \\/      \\ |        |        \\      ");
   System.out.println("                                    \\$$| $$$$$$\\| $$$$$$$$\\$$$$$$$$            ");
   System.out.println("                                   |  \\| $$   \\$| $$__      | $$         ");
   System.out.println("                                   | $$| $$     | $$  \\     | $$     ");      
   System.out.println("                                   | $$| $$   __| $$$$$     | $$         ");
   System.out.println("                                   | $$| $$__/  | $$_____   | $$    ");
   System.out.println("                                   | $$ \\$$    $| $$     \\  | $$     ");
   System.out.println("                                    \\$$  \\$$$$$$ \\$$$$$$$$   \\$$  ");         
   System.out.println("  "); 
   System.out.println(" _____             __   __     _____              _        _____   _    _   _                 _____    ____    _____              "); 
   System.out.println("|_   _|     /\\     \\ \\ / /    / ____|     /\\     | |      / ____| | |  | | | |         /\\    |_   _|  / __ \\  |  __ \\          "); 
   System.out.println("  | |      /  \\     \\ V /    | |         /  \\    | |     | |      | |  | | | |        /  \\     | |   | |  | | | |__) |          "); 
   System.out.println("  | |     / /\\ \\     > <     | |        / /\\ \\   | |     | |      | |  | | | |       / /\\ \\    | |   | |  | | |  _  /       "); 
   System.out.println("  | |    / ____ \\   / . \\    | |____   / ____ \\  | |___  | |____  | |__| | | |___   / ____ \\   | |   | |__| | | | \\ \\               "); 
   System.out.println("  |_|   /_/    \\_\\ /_/ \\_\\    \\_____| /_/    \\_\\ |_____|  \\_____|  \\____/  |_____| /_/    \\_\\  |_|    \\____/  |_|  \\_\\     "); 
   System.out.println(" "); 
   System.out.println(" ==========================================================================================================================   "); 
   System.out.println(" "); 
//     
   while(running){
	   System.out.println("    [1] Withholding Tax   "); 
       System.out.println("    [2] Payable Tax      ");
       System.out.println("    [3] Income Tax       "); 
       System.out.println("    [4] Social Security Contribution Levy (SSCL) Tax "); 
       System.out.println("    [5] Leasing Payment     "); 
       System.out.println("    [6] Exit   "); 
       System.out.println(" "); 
       
       System.out.print("Enter Option-> "); 
       int option =input.nextInt();
       
       switch(option){
		   case 1:
		   WithholdingTax(input);
		   break;
		   case 2:
		   PayableTax(input);
		   break;
		   case 3:
		   IncomeTax(input);
		   break;
		   case 4:
		   SSCLTax(input);
		   break;
		   case 5:
		   LeasingPayment(input);
		   break;		   		   		   		   
		   case 6:
		   running=false;
		   break;
		   default:
           System.out.println("Invalid Option "); 
        }
        if(running){
            System.out.println("  ");						
            System.out.println("Do you want to go to homepage (Y/N)->");
            String choice=input.next();
            if(!choice.equalsIgnoreCase("Y")){
			    running=false;
		}
	   }
     }
	input.close();
}
//Figure 3 - WithholdingTAX options	 
  public static void WithholdingTax(Scanner input){		
   boolean running=true; 
   System.out.println("  "); 
   System.out.println("+--------------------------------------------------------------------+"); 
   System.out.println("|                       WITHHOLDING TAX                              |"); 
   System.out.println("+--------------------------------------------------------------------+ "); 
   System.out.println("  "); 

   while(running){
	   System.out.println("    [1] Rent Tax   "); 
       System.out.println("    [2] Bank Interest Tax      ");
       System.out.println("    [3] Dividend Tax       "); 
       System.out.println("    [4] Exit "); 
       System.out.println(" "); 
       
       System.out.print("Enter Option to continue->" );
       int option=input.nextInt();

       switch(option){
		   case 1:
		   calculateRentTax(input);
		   break;
		   case 2:
		   BankInterestTax(input);
		   break;
		   case 3:
		   DividendTax(input);
		   break;
		   case 4:
		   running=false;
           System.out.println("Exit ");
		   break;            		   
		   default:
           System.out.println("Invalid Option "); 
        }
        if(running){
        System.out.println("  ");			
        System.out.print("Do you want to go to homepage (Y/N)->");
        String choice=input.next();
        if(!choice.equalsIgnoreCase("Y")){
			running=false;
		}
	}
  }
}
	  

//Figure 4 – Rent Tax 
 public static void calculateRentTax(Scanner input){

   System.out.println("  "); 
   System.out.println("+--------------------------------------------------------------------+"); 
   System.out.println("|                         RENT TAX                                   |"); 
   System.out.println("+--------------------------------------------------------------------+ "); 
   System.out.println("  "); 

   System.out.print("Enter your rent         :" ); 
   int rent=input.nextInt(); 
   System.out.println("  ");

   if(rent>100000){
	   System.out.print("You have to pay rent tax  :10000.00" );
   }else if(rent>=0 && rent<=100000){   
	   System.out.println("You dont have to pay rent tax" );
   }else{
       System.out.println("Invalid input..." );	   
	   } 
   }

//Figure 7 – Bank Interest Tax
 public static void BankInterestTax(Scanner input){	
   System.out.println("  "); 
   System.out.println("+--------------------------------------------------------------------+"); 
   System.out.println("|                       BANK INTEREST TAX                            |"); 
   System.out.println("+--------------------------------------------------------------------+ "); 
   System.out.println("  "); 

   System.out.print("Enter your bank interest per year          :" ); 
   int bankinterest=input.nextInt(); 

   double banktax=bankinterest*0.05;
   System.out.printf("You have to pay Bank Interest Tax per year :%.2f\n",banktax );     
   
}

//Figure 8 - Dividend Tax   
 public static void DividendTax(Scanner input){
   System.out.println("  "); 
   System.out.println("+--------------------------------------------------------------------+"); 
   System.out.println("|                         DIVIDEND TAX                               |"); 
   System.out.println("+--------------------------------------------------------------------+ "); 
   System.out.println("  "); 

   System.out.print("Enter your total dividend per year    :" ); 
   int dividend=input.nextInt(); 
   System.out.println("  ");
   
   if(dividend>100000){
	   int x=dividend-100000;
	   double dividendtax=x*0.14;
	   System.out.printf("You have to pay rent tax        :%.2f\n",dividendtax );
   }else{
       System.out.print("You dont have to pay Dividend tax...");	
   }
 }  
 

//Figure 10 - Payable Tax 
  public static void PayableTax(Scanner input){		
   System.out.println("  "); 
   System.out.println("+--------------------------------------------------------------------+"); 
   System.out.println("|                         PAYABLE TAX                                |"); 
   System.out.println("+--------------------------------------------------------------------+ "); 
   System.out.println("  "); 

   System.out.print("Enter your employee payment per month        :" ); 
   int payment=input.nextInt(); 
   System.out.println("  ");
   
    double tax=0;      
        if(payment>10000){		
        if(payment>308333){
			int x=payment-308333;
			tax+=x*0.36;
		}if(payment>266667){
			int x=Math.min(payment-266667,41667);
			tax+=x*0.30; 
		}if(payment>225000){
			int x=Math.min(payment-225000,41667);
			tax+=x*0.24; 
		}if(payment>183333){
			int x=Math.min(payment-183333,41667);
			tax+=x*0.18; 
		}if(payment>141667){
			int x=Math.min(payment-141667,41667);
			tax+=x*0.12;
  		}if(payment>100000){
			int x=Math.min(payment-100000,41667);
			tax+=x*0.06; 
         } 
         System.out.println("You have to pay Payable Tax per month: " +Math.round(tax));
		}else{
         System.out.println("You don't have to pay Payable Tax..."); 						
			}			
			
     }			
	   
	   	   
//Figure 12 - Income Tax 	   
 public static void IncomeTax(Scanner input){		 
   System.out.println("  "); 
   System.out.println("+--------------------------------------------------------------------+"); 
   System.out.println("|                         INCOME TAX                                 |"); 
   System.out.println("+--------------------------------------------------------------------+ "); 
   System.out.println("  "); 

   System.out.print("Enter your total income per year        :" ); 
   int income=input.nextInt(); 
   System.out.println("  ");
   
    double tax=0;      
        if(income>1200000){		
        if(income>3700000){
			tax+=(income-3700000)*0.36;
		}
		if(income>3200000){
			tax+=Math.min(income-3200000,500000)*0.30;
		}
		if(income>2700000){
			tax+=Math.min(income-2700000,500000)*0.24;
		}
		if(income>2200000){
			tax+=Math.min(income-2200000,500000)*0.18;
		}
		if(income>1700000){
			tax+=Math.min(income-1700000,500000)*0.12;
  		}
  		if(income>1200000){
			tax+=Math.min(income-1200000,500000)*0.06; 
         }
         System.out.println("You have to pay Income Tax per year: " +Math.round(tax));
		}else{
         System.out.println("You don't have to pay Income Tax..."); 								
	}	
 }			

//Figure 14 - SSCL Tax
 public static void SSCLTax(Scanner input){		 
   boolean running=true;
   System.out.println("  "); 
   System.out.println("+--------------------------------------------------------------------+"); 
   System.out.println("|        SOCIAL SECURITY CONTHIBUTION LEVY (SSCL) TAX                |"); 
   System.out.println("+--------------------------------------------------------------------+ "); 
   System.out.println("  "); 

   System.out.print("Enter value of Good or Service       :" ); 
   int value=input.nextInt(); 
   System.out.println("  ");
      
   double tax=value*0.025;
   double aftervalue=value+tax;
   
   double vat=aftervalue*0.15;
   double sscltax=tax+vat;
  
   System.out.printf("You have to pay SSCL Tax :%.2f\n " ,sscltax );
     }			
  

//Figure 15 - Leasing Payment Home Page
  public static void LeasingPayment(Scanner input){		
   boolean running=true;
       System.out.println("  "); 
       System.out.println("+--------------------------------------------------------------------+"); 
       System.out.println("|                       Leasing Payment                              |"); 
       System.out.println("+--------------------------------------------------------------------+ "); 
       System.out.println("  "); 

   while(running){
	   System.out.println("    [1] Calculate Monthly Installment  "); 
       System.out.println("    [2] Search Leasing Category     ");
       System.out.println("    [3] Find Leasing Amount       "); 
       System.out.println("    [4] Exit "); 
       System.out.println(" "); 
       
       System.out.print("Enter Option to continue->" );
       int option=input.nextInt();
       System.out.println("  ");			       

       switch(option){
		   case 1:
		   CalculateMonthlyInstallment(input);
		   break;
		   case 2:
		   SearchLeasingCategory(input);
		   break;
		   case 3:
		   FindLeasingAmount(input);
		   break;		   		             		   
		   default:
           System.out.println("Invalid Option "); 
        }
        if(running){
        System.out.println("  ");			
        System.out.print("Do you want to go to homepage (Y/N)->");
        String choice=input.next();
        if(!choice.equalsIgnoreCase("Y")){
			running=false;
		}
	}
  }
}	
    static void CalculateMonthlyInstallment(Scanner input) {
        boolean repeat = true;

        while (repeat){
            double A = getValidLeaseAmount(input);   
            double annualRate = getValidAnnualRate(input);
            int years = getValidYears(input);      

            double monthlyInstallment = calculateInstallment(A, annualRate, years);
            System.out.println("  ");             
            System.out.printf("Your monthly instalment : %.2f%n", monthlyInstallment);            
            System.out.println("  "); 

            repeat = askRepeat(input); 
        }
    }

// Calculation Method
    static double calculateInstallment(double A, double annualRate, int years) {
        double i=(annualRate/100)/12; 
        int n = years * 12;                
        return (A*i)/(1 -(1/Math.pow(1 + i,n)));
    }

//  Input Validation Methods
    static double getValidLeaseAmount(Scanner input){
        double A;
        while (true) {
            System.out.print("Enter lease amount : ");
            A = input.nextDouble();
            if (A > 0) break;
            System.out.println("  ");             
            System.out.println("Invalid lease amount... Enter the correct value again...");
            System.out.println("  "); 

        }
        return A;
    }
    static double getValidAnnualRate(Scanner input) {
        double rate;
        while(true){
            System.out.println("  ");             			
            System.out.print("Enter annual interest rate : ");
            rate = input.nextDouble();
            if (rate > 0) break;
            System.out.println("     Invalid interest rate... Enter the correct value again...");
            System.out.println("  "); 

        }
        return rate;
    }
    static int getValidYears(Scanner input){
        int years;
        while(true){
            System.out.println("  "); 			
            System.out.print("Enter number of year : ");
            System.out.print("  "); 
            years = input.nextInt();
            if (years <= 5) break;
            System.out.println("  ");            
            System.out.print("      Invalid number of year... Enter the correct value again...");
            System.out.println("  "); 

        }
        return years;
    }

//  Repeat Prompt

    static boolean askRepeat(Scanner input){
        System.out.println("  "); 		
        System.out.print("Do you want to calculate another monthly instalment (Y/N): ");
        System.out.println("  "); 

        String again = input.next();
        return again.equalsIgnoreCase("y");
    }

//  Utility Method
    static void clearScreen(){
        System.out.println("  "); 				
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }


// Search Leasing Category System
  
 static void SearchLeasingCategory(Scanner input){
    boolean repeat = true;
       System.out.println("  "); 
       System.out.println("+--------------------------------------------------------------------+"); 
       System.out.println("|                 Search Leasing Category                            |"); 
       System.out.println("+--------------------------------------------------------------------+ "); 
       System.out.println("  ");     

    while (repeat){
        double A = getValidLeaseAmount(input);   
        double annualRate = getValidAnnualRate(input); 

        for (int years = 3; years <= 5; years++){
            double monthly = calculateInstallment(A, annualRate, years);            
            System.out.printf("Your monthly instalment for %d year leasing plan - %.2f%n", years, monthly);
        }

        repeat = askRepeatCategoryII(input);
    }
}

static boolean askRepeatCategoryII(Scanner input){
    System.out.println("  "); 	
    System.out.print("Do you want to Search another Leasing Category (Y/N): ");
    String again = input.next();
    return again.equalsIgnoreCase("y");
  }

// Find Leasing Amount
 static void FindLeasingAmount(Scanner in) {
    boolean repeat = true;
       System.out.println("  "); 
       System.out.println("+--------------------------------------------------------------------+"); 
       System.out.println("|                      Find Leasing Amount                           |"); 
       System.out.println("+--------------------------------------------------------------------+ "); 
       System.out.println("  ");     


    while (repeat){
        System.out.print("  Enter the monthly lease payment amount you can afford : ");
        double pmt = readPositiveDouble(in);

        System.out.print("\n  Enter number of years (max 5)                          : ");
        int years = readPositiveInt(in);
        while (years > 5){
            System.out.print("  Number of years cannot exceed 5. Enter again: ");
            years = readPositiveInt(in);
        }

        System.out.print("\n  Enter annual interest rate                            : ");
        double annualRate = readPositiveDouble(in);

        int n = years*12;                     
        double r =(annualRate /100.0)/12.0; 

        double leaseAmount = pmt * (1 - Math.pow(1 + r, -n)) /r;

        System.out.printf("%n  You can get Lease Amount                              : %,.2f%n", leaseAmount);

        System.out.print("\nDo you want to calculate another leasing amount (Y/N): ");
        String again = in.next().trim();
        repeat=(again.equalsIgnoreCase("y") || again.equalsIgnoreCase("yes"));

        System.out.println();
    }
}

//Input Validation Helpers 
 private static double readPositiveDouble(Scanner in){
    while (true){
        if (in.hasNextDouble()){
            double v=in.nextDouble();
            if (v > 0) return v;
        } else {
            in.next();
        }
        System.out.print("  Please enter a positive number: ");
    }
}

 private static int readPositiveInt(Scanner in){
    while (true){
        if (in.hasNextInt()){
            int v=in.nextInt();
            if (v > 0) return v;
        }else{
            in.next();
        }
        System.out.print("  Please enter a positive integer: ");
    }
}

}

