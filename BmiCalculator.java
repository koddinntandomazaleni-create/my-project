import java.util.Scanner;

public class BmiCalculator {

    static double bmiCalc(double weight,double height){
	  double bmi = weight/(height * height);
	  
	  if( bmi < 18.5){
		  System.out.println("Underweight:");
	  }else if(bmi < 25){
		 System.out.println("Normal weight:"); 
	  }else if(bmi < 30){
		  System.out.println("Overweight:");
	  }else if(bmi < 35){
		  System.out.println("Obese:");
	  }else if(bmi >= 35){
		  System.out.println("Severly obese:");
	  }
	  
	  return bmi;
	  
	}
	
	public static void main(String[] args){
	  Scanner a = new Scanner(System.in);
	  int choice;
		
		while(true) {
			System.out.println("Select a preferred unit:\n"
					+ "1. Metric (kg, m)\n"
					+ "2. Imperial (lbs, in)\n"
					+ "Please select either option 1 or option 2"); 
				  
			if (a.hasNextInt()) {
                choice = a.nextInt();
                if(choice == 1 || choice == 2) {
                    break;
                } else {
                       System.out.println("Invalid choice. Please enter either 1 or 2");
                } 
			} else {
                System.out.println("Invalid input. Please enter a number(1 or 2)");
			}
		}if(choice == 1){
	       System.out.println("Enter your weight in kilograms:");
	  
	       double weight = a.nextDouble();
	  
	       System.out.println("Enter your height in meters:");
	  
	       double height = a.nextDouble();
	  
	       System.out.println("BMI:" + bmiCalc(weight,height));
		}if(choice == 2){
		 
		 System.out.println("Enter your weight in (lbs):");
	  
	         double weight = a.nextDouble();
	  
	         System.out.println("Enter your height in (in):");
	  
        	     double height = a.nextDouble();
	  
	         System.out.println("BMI:" + bmiCalc(weight,height));
		}
	  a.close();
	} 
}