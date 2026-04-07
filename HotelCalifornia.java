package cce;

import java.util.Scanner;

public class HotelCalifornia {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int hotel[][] = new int[7][5];
		int choice = 0;
			
		System.out.println("Welcome To Mohootel Reservation: ");

		
		
		while(choice <= 4) {
			System.out.println("[1] View Rooms: ");
			System.out.println("[2] Check In: ");
			System.out.println("[3] Check Out: ");
			System.out.println("[4] Exit: ");
			System.out.print("Select a number to proceed: ");
			choice = sc.nextInt();
			switch (choice) {
			case 1: 
				System.out.println("\nROOMS AND FLOORS AVAILABLE:");
				System.out.println("0 = Abilabol | 1 = Okyupied\n");
				for (int i = 6; i >= 0; i--) {
				    System.out.print("Floor " + (i + 1) + ": ");

				    for (int j = 0; j < 5; j++) {
				        System.out.print("[" + hotel[i][j] + "] ");
				    }

				    System.out.println();
				}
				break;
			case 2: 
				System.out.println("Check In Process: ");
				System.out.print("Select floor number (1-7): ");
				int floor = sc.nextInt();
				System.out.print("Select room number (1-5): ");
				int room = sc.nextInt();
				if(floor >= 8 || room >= 5) {
					System.out.println("Invalid input");
				}
				
				else if (hotel[floor - 1] [room - 1] == 0) {
					hotel[floor - 1] [room - 1] = 1;
					System.out.println("Check in Succesfull");
				}
				else {
					System.out.println("Room already occupied!");
				}
				break;
			case 3:
				System.out.println("Check Out Process: ");
				System.out.print("Select floor number (1-7): ");
				floor = sc.nextInt();
				System.out.print("Select room  number (1-5): ");
				room = sc.nextInt();
				
				if(floor >= 8 || room >= 5) {
					System.out.println("Invalid input");
				}
				else if (hotel[floor - 1] [room - 1] == 1) {
					hotel[floor - 1] [room - 1] = 0;
					System.out.println("Check Out Succesfull");
				}
				else {
					System.out.println("Room already empty!");
				}
				break;
			case 4:
				System.exit(0);
				break;
			
			
			default:
				System.out.println("Invalid input");
				
		}
		
		
		}
	}

	}
