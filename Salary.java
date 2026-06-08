import java.util.*;
class Salary{
      public static void main(String args[]){
      Scanner input=new Scanner(System.in);
      
      System.out.println("------------------------------------------------------------------");
      System.out.println("|                  SALARY INFORMATION SYSTEM                     |");
      System.out.println("------------------------------------------------------------------");
      System.out.println("\n");
      
      
      System.out.println("     [1] Calculate Income Tax");
      System.out.println("     [2] Calculate Annual Bonus");
      System.out.println("     [3] Calculate Lone Amount ");
      System.out.println("\n");
      
      System.out.print("Enter an option to continue >");
      
      int option=input.nextInt();
      
      int a=1;
      int b=2;
      int c=3;
      if(option==a){
		  
      
      System.out.println("\n");
      
      System.out.println("-------------------------------------------------------------------");
      System.out.println("|                   Calculate Income Tax                          |");
      System.out.println("-------------------------------------------------------------------");
      System.out.println("\n");
      
      System.out.print("Input Employee Name     - ");
      String name=input.next();
      
      double tax=0;
      System.out.print("Input Employee Salary   - ");
      double salary=input.nextDouble();
      

      
      
      if(salary<=100000){
		  tax=0;
      }else if(salary<=141667){
		  tax=(salary - 100000)*0.06;
		  
	  }else if(salary<=183333){
		  tax=(salary - 141667)*0.12 + 2500;
		  
	  }else if(salary<=225000){
		  tax=(salary - 183333)*0.18 + 7500;
		  
	  }else if(salary<=266667){
		  tax=(salary - 225000)*0.24 + 15000;
		  
	  }else if(salary<=308333){
		  tax=(salary - 266667 )*0.30 + 25000;
		  
	  }else if(salary<=350000){
		  tax=(salary - 308333 )*0.36 + 37500;	 
		   
	  }else if(salary<=450000){
		  tax=(salary - 350000 )*0.36 + 52500;	 
		   
	  }else if(salary<=550000){
		  tax=(salary - 450000)*0.36 + 88500;
		  
	  }else if(salary<=650000){
		  tax=(salary - 550000 )*0.36 + 124500;
		  
	  }else if(salary<=750000){
		  tax=(salary - 650000)*0.36 + 160500; 
		  
	  }else if(salary<=900000){
		  tax=(salary - 750000)*0.36 + 196500;
		  
	  }else if(salary<=1000000){
		  tax=(salary - 900000)*0.36 + 250500;
		  
	  }else{
		  tax=(salary - 1000000 )*0.36 + 286500; 
      }
      
      System.out.println("\n");
      System.out.print("You have to pay Income Tax per month : " + tax);
      System.out.println("\n");
      
      
      }else if(option==b){
      
      System.out.println("-------------------------------------------------------------------");
      System.out.println("|                    Calculate Anual Bonus                        |");
      System.out.println("-------------------------------------------------------------------");
      System.out.println("\n");
      
      System.out.print("Employee Name    - ");
      String employeename=input.next();
      System.out.print("Employee Salary  - ");
      double salary=input.nextDouble();
      double bonus;
       
       if(salary<100000){
		   bonus =5000;
	   
       }else if(salary <= 199999){
            bonus = salary * 0.10;
            
       }else if(salary <= 299999){
            bonus = salary * 0.15;
            
       }else if(salary <= 399999){
            bonus = salary * 0.20;
            
       }else{
            bonus = salary * 0.35;
       }
           System.out.println("\n");
           System.out.print("Annual Bonus  - " + bonus);
           System.out.println("\n");
           
       }else if(option==c){
		   
	   System.out.println("-------------------------------------------------------------------");
       System.out.println("|                    Calculate Loan Amount                        |");
       System.out.println("-------------------------------------------------------------------");
       System.out.println("\n");   
		   
		   
	   System.out.print("Employee Name    - ");
       String employeename=input.next();
       System.out.print("Employee Salary  - ");
       double salary=input.nextDouble();
       double loan;
       
       if(salary<=50000){
		   System.out.println("You cannot get a loan because your salary is less than Rs.50,000");
		   return;
	   }
	   
	   System.out.print("Enter number of years (max 5) : ");
	   int Years=input.nextInt();
	   
	   if(Years>5){
		   System.out.print("Maximum loan period is 5 years. Using 5 years for calculation.");
		   Years =5;
		   return;
	   }
	   
	   double monthlyInstallment = salary * 0.60; 
       double annualInterestRate = 0.15; 
       int months = Years * 12;
       
       
       double monthlyRate = annualInterestRate / 12;
       double presentValueFactor = (1 - (1 / Math.pow(1 + monthlyRate, months))) / monthlyRate;
       double loanAmount = monthlyInstallment * presentValueFactor;
       
       loanAmount = Math.round(loanAmount / 1000) * 1000;  
       System.out.println("You can get loan amount : " + loanAmount);
       
	   
    }else{
	   System.out.println("Wrong Option");
	}
  }
}
