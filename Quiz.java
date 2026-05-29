import java.util.*;
class Quiz {
  public static void main(String args[]) {
    Scanner obj = new Scanner(System.in);
	int Score=0;
	int one,two,three,four,five;
	System.out.println(" 1: Who introduced Java " );
    System.out.println(" 1) Bill Gates ");
	System.out.println(" 2) Dennis Ritchie ");
	System.out.println(" 3) James Gosling ");
	System.out.println(" 4) Guido Van Rossum ");
	one = obj.nextInt();
	if(one == 3) {
	  System.out.println("Correct");
	  Score ++;
	}
	else {
	  System.out.println("Wrong");
	}
	System.out.println("\n2 : Which is not a feature of Java " );
	
	System.out.println(" 1) Object-Oriented ");
    System.out.println(" 2) Platform Independent ");
    System.out.println(" 3) Secure ");
    System.out.println(" 4) Platform Dependent ");
	two = obj.nextInt();
	if(two == 4) {
	  System.out.println("Correct");
	  Score ++;
	}
	else {
	  System.out.println("Wrong");
	}
	
	System.out.println("\n3 : Which keyword is used to create an object in java");
	System.out.println(" 1) class ");
    System.out.println(" 2) new ");
    System.out.println(" 3) void ");
    System.out.println(" 4) static ");
	three=obj.nextInt();
	if(three == 2) {
		System.out.println("Correct");
		Score ++;
	}
    else {
		System.out.println("Wrong");
	}
	System.out.println("\n4 : Which method is the entry point of a java program");
	System.out.println(" 1) start()");
    System.out.println(" 2) run() ");
    System.out.println(" 3) main() ");
    System.out.println(" 4) init()");
	four=obj.nextInt();
	if(four == 3) {
		System.out.println("Correct");
		Score ++;
	}
    else {
		System.out.println("Wrong");
    }
	System.out.println("\n5 : Which symbol is used to end statement in java");
	System.out.println(" 1) :");
    System.out.println(" 2) . ");
    System.out.println(" 3) ,");
    System.out.println(" 4) ;");
	five = obj.nextInt();
	if(five == 4) {
		System.out.println("Correct");
		Score ++;
	}
    else {
		System.out.println("Wrong");
	}
    System.out.println("Your Score = " + Score + "/5" );
	if(Score==5) {
	  System.out.println("Excellent");
	}
	else if(Score>=3){
		System.out.println("Good Job");
	}
	else {
	  System.out.println("Try again");
    }
  }
 }
	
    	
	