import java.util.Scanner;
public class If_elseP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Program 1:
        System.out.println("Enter the Value of n: ");
        int a = sc.nextInt();
        if (a > 0) {
            System.out.println("The number " +a+ " is Positive");
        } else if (a < 0) {
            System.out.println("The number " +a+ " is Negative");
        } else {
                System.out.println("The number " +a+ " is Zero");
            } 
            
        // Program 2:
        System.out.println("Enter the Value of b: ");
        int b = sc.nextInt();
        if (b % 2 == 0) {
            System.out.println("The number " +b+ " is Even.");
        } else {
                System.out.println("The number " +b+ " is Odd.");
            } 

        // Program 3:
        System.out.println("Enter the Value of c: ");
        int c = sc.nextInt();
        System.out.println("Enter the Value of d: ");
        int d = sc.nextInt();
        if (c > d) {
            System.out.println(c+ " is greater than " +d+ ".");
        } else if (c < d) {
                System.out.println(d+ " is greater than " +c+ ".");
            } else {
                System.out.println(c+ " and " +d+ " are equal.");
            }

        // Program 4:
        System.out.print("Enter the your Age: ");
        int e = sc.nextInt();
        if (e >= 18) {
            System.out.println("You are Eligible to Vote");
        } else {
                System.out.println("You are not Eligible to Vote.");
            }
           
        // Program 5:
        System.out.print("Enter the value of f: ");
        int f = sc.nextInt();
        if (f %5 == 0) {
            System.out.println(f+ " is divisible by 5");
        } else {
                System.out.println(f+ " is not divisible by 5");
            }
           
        // Program 6:
        System.out.print("Enter the your of marks: ");
        int g = sc.nextInt();
        if (g >= 33) {
            System.out.println("You are Passed.");
        } else {
                System.out.println("You are Failed.");
            } 
           
        // Program 7:
        System.out.print("Enter the year: ");
        int h = sc.nextInt();
        if ((h % 4 == 0 && h % 100 != 0) || (h % 400 == 0)) {
            System.out.println(h+ " is a Leap year.");
        } else {
                System.out.println(h+ " is not a Leap year.");
            } 
        
        //Progrma 8:
        System.out.print("Enter the Letter: ");
        char i= sc.next().charAt(0);
        if(i == 'a' || i == 'e' || i == 'i' || i == 'o' || i == 'u' || i == 'A' || i == 'E' || i == 'I' || i == 'O' || i == 'u') {
            System.out.println(i + " is a Vowel.");
        } else {
            System.out.println(i + " is Consonent.");
        } 

        // Program 9:
        System.out.print("Enter the year: ");
        int j = sc.nextInt();
        if (j % 3 == 0 && j % 7 == 0) {
            System.out.println("No. is Divisible by both 3 & 7");
        } else {
            System.out.println("No. is not Divisible by 3 & 7");
        }
      
        //Program 10:
        int k = sc.nextInt();
        if (k >= 18) {
            System.out.println("Person is eligible for Driving License");
        } else {
            System.out.println("Person is not eligible for Driving License");
        }
        
        //Program 11:
        System.out.print("Enter the First no. : ");
        int l = sc.nextInt();
        System.out.print("Enter the Second no. : ");
        int m = sc.nextInt();
        System.out.print("Enter the Third no. : ");
        int n = sc.nextInt();
        if (l >= m && l >= n) {
            System.out.println(l + " is greater no.");
        } else if (m >= l && m >= n) {
            System.out.println(m + " is greater no.");
        } else {
            System.out.println(n + " is greater no.");
        }

        //Program 12:
        System.out.println("Enter the number: ");
        int o = sc.nextInt();
        if (o >= 10 && o <= 99) {
            System.out.println(o + " is a 2-Digits number.");
        } else if (o >= 100 && o <= 999) {
            System.out.println(o + " is 3-Digits number.");
        } else {
            System.out.println(o + " is neither 2-Digits nor 3-Digits number.");
        }
         
        //Program 13: 
        System.out.println("Enter your Marks: ");
        int p = sc.nextInt();
        if (p >= 90 && p <= 100){
            System.out.println("A");
        } else if (p >= 75 && p <= 89) {
            System.out.println("B");
        } else if (p >= 60 && p <= 74) {
            System.out.println("C");
        } else if (p >= 33 && p <= 59) {
            System.out.println("D");
        } else {
            System.out.println("F");
        } 
          
        //Program 14:
        System.out.print("Enter the Character: ");
        char q = sc.next().charAt(0);
        if (q >= 'A' && q <= 'Z') {
            System.out.println("'" + q + "' is in Uppercase.");
        } else if (q >= 'a' && p <= 'z') {
            System.out.println("'" + q +"' is in Lowercase.");
        } else if (q >= 0 && p <= 9) {
            System.out.println("'" + q + "' is Digit.");
        } else {
            System.out.println("'" + q + "' is Symbol.");
        }
        
        //Program 15:
        System.out.println("Enter the value of r: ");
        int r = sc.nextInt();
        if (r % 2 == 0 && r % 3 == 0) {
            System.out.println(r + " is Divisible by both 2 and 3");
        } else if (r % 2 == 0) {
            System.out.println(r + " id Divisible by only 2");
        } else if (r % 3 == 0) {
            System.out.println(r + " is Divisible by only 3");
        } else {
            System.out.println(r + " is neither Divisible by 2 nor by 3");
        }

        //Program 16:
        System.out.println("Enter the Cost Price: ");
        double s = sc.nextDouble();
        System.out.println("Enter the Selling price: ");
        double t = sc.nextDouble();
        if (t > s) {
            double Profit = t - s;
            double ProfitPercent = (Profit / s) * 100;
            System.out.println("Profit = " + Profit);
            System.out.println("Profit Percent = " + ProfitPercent + "%");
        } else if (s > t) {
            double Loss = s - t;
            double LossPercent = (Loss / s) * 100;
            System.out.println("Loss = " + Loss);
            System.out.println("Loss Percent = " + LossPercent + "%");
        } else {
            System.out.println("No Profit, No Loss.");
        }

        //Program 17:
        System.out.println("Enter the Side u: ");
        double u = sc.nextDouble();
        System.out.println("Enter the Side v: ");
        double v = sc.nextDouble();
        System.out.println("Enter the Side w: ");
        double w = sc.nextDouble();
        if ((u > 0 && v > 0 && w > 0) && (u + v > w) && (u + w > v) && (v + w > u)) {
            System.out.println("Valid Triangle! These Sides can make Triangle");
        } else {
            System.out.println("Invalid Triangle! These sides cannot make Triangle");
        } 

        //Program 18:
        System.out.println("Enter the Side x: ");
        double x = sc.nextDouble();
        System.out.println("Enter The Side y: ");
        double y = sc.nextDouble();
        System.out.println("Enter the Side Z:");
        double z = sc.nextDouble();
        if ((x > 0 && y > 0 && z > 0) && (x + y > z) && (x + z > y) && (y + z > x)) {
            if (x == y && y == z) {
                System.out.println("This is Equilateral Triangle");
            } else if (x == y || x == z) {
                System.out.println("This is Isosceles triangle");
            } else {
                System.out.println("This is Scalene Triangle");
            }
        } else {
            System.out.println("Invalid Triangle! These sides cannot make Triangle");
        }

        //Program 19:
        System.out.println("Enter Total electricity units: ");
        double units = sc.nextDouble();
        double bill;
        if (units < 0) {
            System.out.println("Invlid units! Units is not negative");
        } else if (units <= 100) {
            bill = units * 5.0;
            System.out.printf("Total Electricity Bill = %.2f\n",bill);
        } else if (units <= 200) {
            bill = units * 7.0;
            System.out.printf("Total Electricity Bill = %.2f\n",bill);
        } else {
            bill = units * 10.0;
            System.out.printf("Total Electricity Bill = %.2f\n",bill);
        }

        //Program 20:
        System.out.println("Enter the employee salary:");
        double salary = sc.nextDouble();
        System.out.println("Enter the employee Service years: ");
        double years = sc.nextDouble();
        double bonus = 0;
        if (salary < 0 || years < 0) {
            System.out.println("Employee Salary and Bonus is not be negative.");
        } else{
            if (years > 10) {
                bonus = salary * 0.10;
            } else if (years >= 5) {
                bonus = salary * 0.05;
            } else {
                 bonus = salary * 0.02;
                }
            }
        System.out.println("Bonus = " + bonus);
        System.out.println("Total Salary with Bonus = " + (salary + bonus)); 

        //Program 21:
        System.out.println("Enter first number: ");
        double num1 = sc.nextDouble();
        System.out.println("Enter the Operator (+, -, *, %, /): ");
        char op = sc.next().charAt(0);
        System.out.println("Enter second number: ");
        double num2 = sc.nextDouble();
        if (op == '+') {
            System.out.println("Result = " + (num1 + num2));
        } else if (op == '-') {
            System.out.println("Result = " + (num1 - num2));
        } else if (op == '*') {
            System.out.println("Result = " + (num1 * num2));
        } else if (op == '%') {
            System.out.println("Result = " + (num1 % num2));
        } else if (op == '/') {
            if (num2 != 0) {
                System.out.println("Result = " + (num1 / num2));
            } else {
                System.out.println("Error! Not divide by Zero");
            }
        } else {
            System.out.println("Invalid operator!");
        }

        //Program 22:
        System.out.println("Enter 3-Digit number: ");
        int num = sc.nextInt();
        int n1 = num / 100;        // First digit(Hundred)
        int n2 = (num / 10) % 10;  // Second digit(Tens)
        int n3 = num % 10;         // Third digit (once)
        int sum = (n1 * n1 * n1) + (n2 * n2 * n2) + (n3 * n3 * n3);
        if (sum == num) {
            System.out.println("This 3-Digit number is Armstrong");
        } else {
            System.out.println("This 3-Digit number is not Armstrong");
        } 

        //Program 23:
        System.out.println("Enter three numbers: ");
        int numb1 = sc.nextInt();
        int numb2 = sc.nextInt();
        int numb3 = sc.nextInt();
        if (numb1 < numb2) {
            if (numb1 < numb3) {
                System.out.println("Smallest number = " + numb1);
            } else {
                System.out.println("Smallest number = " + numb3);
            } 
        } else {
            if (num2 < numb3) {
                System.out.println("Smallest number = " + numb2);
            } else {
                System.out.println("Smallest number = " + numb3);
            }
        }

        //Program 24:
        System.out.println("Enter the day upto(1 to 31)");
        int day = sc.nextInt();
        System.out.println("Enter the month upto(1 to 12)");
        int month = sc.nextInt();
        System.out.println("Enter the year: ");
        int year = sc.nextInt();
        boolean Valid = true;
        if (year < 1 || month < 1 || month > 12 || day < 1 || day > 31) {
            Valid = false;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            if (day > 30) {
                Valid = false;
            }
        } else if (month == 2) {
            boolean LeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            if (LeapYear && day > 29) {
                Valid = false;
            } else if (!LeapYear && day > 28) {
                Valid = false;
            } 
        } if (Valid) {
            System.out.println(day + "/" + month + "/" + year + " is a Valid date.");
        } else {
            System.out.println(day + "/" + month + "/" + year + " is an InValid date.");
        }

        //Program 25:
        System.out.println("Enter a 3-Digit number:");
        int nums = sc.nextInt();
        if (nums < 100 || nums > 999) {
            System.out.println("Please enter a valid 3-Digit number.");
        } else {
            int firstDigit = nums / 100;
            int lastDigit = nums % 10;
            if (firstDigit == lastDigit) {
                System.out.println(nums + " is a Palidrome.");
            } else {
                System.out.println(nums + " is Not a Palidrome.");
            }
        }

        //Program 26:
        System.out.println("Enter your annual income: ");
        double income = sc.nextDouble();
        double tax = 0;
        if (income <= 250000) {
            tax = 0;
        } else if (income <= 500000) {
            tax = income * 0.05;
        } else if (income <= 1000000) {
            tax = income * 0.20;
        } else {
            tax = income * 0.30;
        }
        System.out.println("Calculated Income Tax: " + tax);

        //Program 27:
        System.out.print("Enter the marks of Mathmatics: ");
        int Mathmatics = sc.nextInt();
        System.out.print("Enter the marks of Physics: ");
        int Physics = sc.nextInt();
        System.out.print("Enter the marks of Chemistry:");
        int Chemistry = sc.nextInt();
        int total = Mathmatics +  Physics + Chemistry;
        if (Mathmatics >= 60 && Physics >= 50 && Chemistry >= 40 && total >= 200) {
            System.out.println("The total marks is: " + total);
            System.out.println("The student qualifies for admission.");
        } else {
            System.out.println("The total marks is: " + total);
            System.out.println("The studenty does Not qualifies for admission.");
        }

        //Program 28:
        System.out.print("Enter your Salary: ");
        int Salary = sc.nextInt();
        System.out.print("Enter the marks of Credit Score: ");
        int CS = sc.nextInt();
        if (Salary >= 25000 && CS >= 700) {
            System.out.println("You are eligible for a Loan.");
        } else {
            System.out.println("You are not eligible for a Loan.");
        }

        //Program 29:
        System.out.println("Enter the Purchase amount: ");
        double PurchaseAmount = sc.nextDouble();
        double discount = 0;
        if (PurchaseAmount > 5000) {
            discount = PurchaseAmount * 0.20;
        } else if (PurchaseAmount > 2000 && PurchaseAmount <= 5000) {
            discount = PurchaseAmount * 0.10;
        } else {
            discount = 0;
        }
        double finalPrice = PurchaseAmount - discount;
        System.out.println("Discount Amount: " + discount);
        System.out.println("Final Price after discount: " + finalPrice); 

        //Program 30:
        System.out.println("Enter Your age: ");
        int age = sc.nextInt();
        if (age >= 1 && age < 13) {
            System.out.println("You are Child.");
        } else if (age >= 13 && age <= 19) {
            System.out.println("You are Teenager.");
        } else if (age >= 20 && age <= 59) {
            System.out.println("You are Adult.");
        } else if (age >= 60) {
            System.out.println("You are Senior Citizen.");
        } else {
            System.out.println("Negative age is Rejected.");
        }
    }
}