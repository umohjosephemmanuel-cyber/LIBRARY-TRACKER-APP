import java.util.Scanner;

	public class LibraryTrackerApp {
	public static void main(String[]args) {

		Scanner input = new Scanner(System.in);

int number;

System.out.println("HELLO WELCOME TO HUNT.COM LIBRARY APP.");

System.out.println("Hunt.com Available Books Lists For Today: ");

System.out.println("1. FANTASY.");

System.out.println("2. SCIENCE FICTION.");

System.out.println("3. DYSTOPIAN.");

System.out.println("4. MYSTERY/THRILLER.");

System.out.println("5. CHILDREN'S FICTION.");

System.out.println("6. NON-FICTION.");

System.out.println("7. HISTORICAL FICTION.");

System.out.println("8. YOUNG ADULT (YA).");


System.out.println("HELLO WELCOME HOW MAY WE BE OF HELP TODAY?.");
System.out.println("TOTAL NUMBERS OF BOOKS: 8 LIsts of Books & 16 Series of Books Are Available");
System.out.println("From The Available Book Lists (1-8) What Book Would You Like To Borrow Today?.");
number = input.nextInt();


switch (number){
	case 1:
	System.out.println("FANTASY:");
	System.out.println("1. The lord of the Rings by J.R.R.");
	System.out.println("2. Tolkien.,  A Song of Ice and Fire by George R.R. Martin.");
	System.out.println("You just Borrowed Two Series of Books From list 1");
	System.out.println("Total Number of Books: 7 Lists of Books & 14 Series of Books");

	break;


	case 2:
	System.out.println("SCIENCE FICTION:");
	System.out.println("1. Dune by Frank Herbert.");
        System.out.println("2. The Foundation Series by Isaac Asimov.");
	System.out.println("You just Borrowed Two Series of Books From list 2");
	System.out.println("Total Number of Books: 7 Lists of Books & 14 Series of Books");

	break;


	case 3:
	System.out.println("DYSTOPIAN:");
	System.out.println("1. The Maze Runner by Umoh Joseph Emmanuel.");    
	System.out.println("2. The Hunger Games by Suzanne Collins.");
	System.out.println("You just Borrowed Two Series of Books From list 3");
	System.out.println("Total Number of Books: 7 Lists of Books & 14 Series of Books");

	break;


	case 4:
	System.out.println("MYSTERY/THRILLER:");
	System.out.println("1. Shuttle Island by Umoh Joseph Emmanuel.");
	System.out.println("2. The Jack Reacher Series by Cassandra Clare.");
	System.out.println("You just Borrowed Two Series of Books From list 4");
	System.out.println("Total Number of Books: 7 Lists of Books & 14 Series of Books");

	break;


	case 5:
	System.out.println("CHILDREN'S FICTION.");
	System.out.println("1. Harry Potter by J.K. Rowling");
	System.out.println("2. Percy Jackson & The Olympians by Rick Riordan");
	System.out.println("You just Borrowed Two Series of Books From list 5");
	System.out.println("Total Number of Books: 7 Lists of Books & 14 Series of Books");

	break;

	
	case 6:
	System.out.println("NON-FICTION:");
	System.out.println("1. The Diary of a Young Girl by Anne Frank (Biography).");    
	System.out.println("2. The Life of Pi by Ujei.");
	System.out.println("You just Borrowed Two Series of Books From list 6");
	System.out.println("Total Number of Books: 7 Lists of Books & 14 Series of Books");

	break;



	case 7:
	System.out.println("HISTORICAL FICTION:");
	System.out.println("1. The Pillers of The Earth by Ken Follett.");    
	System.out.println("2. Outlander by Diana Gabaldon.");
	System.out.println("You just Borrowed Two Series of Books From list 7");
	System.out.println("Total Number of Books: 7 Lists of Books & 14 Series of Books");

	break;



	case 8:
	System.out.println("YOUNG ADULT (YA):");
	System.out.println("1. Twillight by Stephenie Meyer.");    
	System.out.println("2. The Mortal Instruments by Cassandra clare.");
	System.out.println("You just Borrowed Two Series of Books From list 8");
	System.out.println("Total Number of Books: 7 Lists of Books & 14 Series of Books");
	break;


	default:
	System.out.println("UNAVAILABLE BOOK LISTS.");
	System.out.println("Try Again.");
	



}
}
}
