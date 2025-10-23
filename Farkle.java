/* Name: Fangfei Meng
* Course: ICS3U
* Teacher: Mrs. McCaffery
* Date: June 8th, 2024
* Description: This program is a game called farkle, which allowing 2 users to play. The one
* 				who reach 10000 scores is the winner.
*/
package farkle_fangfei;

import java.util.*;

public class Farkle 
{

	public static void main(String[] args) throws InterruptedException 
	{	
		//initialize variables (arrays for dice, name and dice serial number etc.)
		Scanner myInput = new Scanner(System.in);
		Random rand = new Random();
		String name1 = "";
		String name2 = "";
		String user1 = "";
		String user2 = "";
		String quit = "";
		int dice1 = 1;
		int dice2 = 1;
		int totScore = 0;
		int score = 0;
		int i = 0;
		int score1 = 0;
		int score2 = 0;
		int totScore1 = 0;
		int totScore2 = 0;
		int numDice = 0;
		int roundScore=0;
		int [] dice = new int[6]; 
		String []diceName = {"A","B","C","D","E","F"};
		String []diceName1 = {"A","B","C","D","E","F"};
		boolean two = true;
		boolean three = true;
		boolean four = true;
		boolean six = true;
		
		
		//print welcome and rules
		System.out.println("Welcome to Farkle.");
		Thread.sleep(1000);
		printRules("\nRules: \n2 players. \nEach person rolls a die to determine who goes first. \n"
				+ "\nA roll of one is worth 100 points to the player."
				+ "\nA roll of five is worth 50 points to the player."
				+ "\nThree dice rolled at the same time that contain the same value are worth 100 times the face value. (except 1 and 5)"
				+ "\nOtherwise, it is a farkle, you get nothing.\n"
				+ "\nPart 1: work together to reach 1000 to start the game, the score is added up by everyone’s score."
				+ "\nPart 2: Roll the dice keep adding your own score. The first person to reach 10000 wins."
				+ "\n\nPS:"
				+ "\nYou can choose to keep the score from the previous person and roll the rest of dice or start again to roll 6 dice."
				+ "\nYou can also pass the dice or roll again. You must keep at least one scoring die.\n");
		Thread.sleep(1000);
		
		
		//ask and collect user names
		System.out.println("\nPlease tell me your names");
		Thread.sleep(500);
		System.out.print("name1: ");
		name1 = myInput.nextLine();
		System.out.print("name2: ");
		name2 = myInput.nextLine();
		
		
		//roll a die
		do{	
			//user1
			System.out.print("\nHi, " + name1 + ", press enter to roll a die.");
			myInput.nextLine();	//collect enter
			dice1 = rand.nextInt(6) + 1;//user1 rolls a die
			System.out.println(name1+", you got "+ dice1);//print result
			Thread.sleep(300);
			
			//user2
			System.out.print("\nHi, " + name2 + ", press enter to roll a die.");
			myInput.nextLine();	//collect enter
			dice2 = rand.nextInt(6) + 1;//user2 rolls a die
			System.out.println(name2+", you got "+ dice2);//print result
			Thread.sleep(300);
			
		}while(dice1==dice2);//end while loop
		
		
		//If statement to determine the winner and print the result
		if(dice1>dice2)
		{
			user1 = name1;
			user2 = name2;
			System.out.println("\n"+user1 + " won. " + user1+" goes first.");
		}
		else
		{
			user1 = name2;
			user2 = name1;
			System.out.println("\n"+user1 + " won. " + user1+" goes first.");
		}
		
		// print part 1 rule
		Thread.sleep(500);
		System.out.println("\nNow, work together and try to get at or over 1000"
				+ " to start the game!");
		   
		   
		//while loop until total score is over 1000
		do
		{					
			do //user1 loop
			{
				//roll dice
				System.out.println(user1+", press enter to roll dice.");
		        myInput.nextLine();
				   
				dice = diceRoller(dice, diceName);//roll dice
				   
				//calculate and print score
				score = calcScore(dice);
				totScore += score;
				roundScore+=score;
				
				if(score>0)
				{
					System.out.println("The score of your current roll is " + score
							+ ". The total score is " + totScore + " now.");
				}
				else
				{
					totScore = totScore-roundScore;
					System.out.println("Farkle of this roll! The total score is " + totScore + " now.");
					//reset dice arrays
					dice = java.util.Arrays.copyOf(dice, 6);
					diceName = diceName1;
					break;
				}
				Thread.sleep(500);
				
				if(totScore>=1000) //check if over 1000
				{
					break;
				}
				else
				{
					
				}
				
				System.out.println("\nKeep the score and pass the dice(press P)" //ask if want to continue
						+ "\ncontinue rolling(press enter)");
				String choice1 = myInput.nextLine();
				
				if(choice1.equalsIgnoreCase("P"))
				{
					break;
				}
				else
				{
					
				}
				
				//select keepers and reset arrays
				System.out.println("You must keep at least one scoring dice(1 or 5)and roll the rest of the dice. The 3 in a pile is already kept. ");	
				Thread.sleep(300);
				
				do
				{		
					do 
					{
						//reset boolean
						two = true;
						three = true;
						four = true;
						six = true;
						
						//delete all the scoring piles
						int times2 = Array.countElements(2, dice);
						int times3 = Array.countElements(3, dice);
						int times4 = Array.countElements(4, dice);
						int times6 = Array.countElements(6, dice);
						if(times2>=3)
						{
							totScore = totScore+2*100;
							roundScore = roundScore+2*100;
						}
						else if(times3>=3)
						{
							totScore = totScore+3*100;
							roundScore = roundScore+3*100;
						}
						else if(times4>=3)
						{
							totScore = totScore+4*100;
							roundScore = roundScore+4*100;
						}
						else if(times6>=3)
						{
							totScore = totScore+6*100;
							roundScore = roundScore+6*100;
						}
						Object[] array = deletePile(diceName, dice);
						diceName = (String[]) array[0];
						dice = (int[]) array[1];
						
						Thread.sleep(300);
						System.out.println("How many dice do you want to keep?");
						int size = collectInt();
						
						if(size==0) //delete all the scoring dice
						{
							Object[] array1 = deleteScoringDice(diceName, dice);
							diceName = (String[]) array1[0];
							dice = (int[]) array1[1];
						}
						
						Thread.sleep(300);
						String []keeper = Array.createUserDefinedIntArray(size);
						int position = 0;
						int length = keeper.length;
						int[]keeperNum = new int[length];
						
						for(int p = 0; p < keeper.length; p++)//find corresponding element in dice array
						{
							position = Array.findStringElement(keeper[p], diceName);
							if(position==-1)
							{
								break;
							}
							keeperNum[p] = dice[position];
						}
						if(position==-1)
						{
							System.out.println("Invalid input, please try again.");
							break;
						}
						
						two = Array.checkIfIdenticalInt(2, keeperNum);
						three = Array.checkIfIdenticalInt(3, keeperNum);
						four = Array.checkIfIdenticalInt(4, keeperNum);
						six = Array.checkIfIdenticalInt(6, keeperNum);
						
						//check if they have wrong input
						if(two==true||three==true||four==true||six==true)//wrong input
						{
							System.out.println("Sorry, you can only keep scoring dice. Try again please.");
							break;
							
						}	
						
						
						//Recalculate the score
						totScore = totScore-score;
						roundScore = roundScore-score;
						score = calcScore(keeperNum);
						totScore = totScore+score;
						roundScore = roundScore+score;
						
						//delete keepers
						for(int c = 0; c < keeper.length; c++)
						{
							position = Array.findStringElement(keeper[c], diceName);
							diceName = Array.deleteStringElement(diceName, position);
							dice = Array.deleteElement(dice, position);
						}
						
						if(dice.length==0)
						{
							//reset arrays
							dice = java.util.Arrays.copyOf(dice, 6);
							diceName = diceName1;
						}
						
					}while(two==true||three==true||four==true||six==true);	
				}while(two==true||three==true||four==true||six==true);
				
				//show how many dice left
				numDice = dice.length;
				Thread.sleep(300);
				System.out.println("\nNow you have "+numDice+" dice left.\n");
				Thread.sleep(300);
				myInput.nextLine();
				
			}while(true); //end user1 loop
			
			roundScore = 0;//reset roundScore
			
			if(totScore>=1000)//check is over 1000
			{
				break;
			}
			else
			{
				
			}
			
			//second user goes
			System.out.println("\n"+user2+", it's your turn.");
			
			Thread.sleep(500);
			System.out.println("Do you want to keep the dice and score from previous person?"
					+ "\nKeeping the score(Press K) or Start again(Press enter)"); //ask if want to keep from previous user
			String choice = myInput.nextLine();
			
			if(choice.equalsIgnoreCase("K"))
			{
				//delete all the scoring dice from arrays
				Object[] arrayObjects = deleteScoringDice(diceName, dice);
				diceName = (String[]) arrayObjects[0];
				dice = (int[]) arrayObjects[1];
				totScore= totScore+score;
			}
			
			else
			{
				//reset dice arrays
				dice = java.util.Arrays.copyOf(dice, 6);
				diceName = diceName1;
			}
			
			
			do //user2 loop
			{
				//roll dice
				System.out.println(user2+", press enter to roll dice.");
		        myInput.nextLine();
				   
				dice = diceRoller(dice, diceName);//roll dice
				   
				//calculate and print score
				score = calcScore(dice);
				totScore += score;
				roundScore+=score;
				
				if(score>0)
				{
					System.out.println("The score of your current roll is " + score
							+ ". The total score is " + totScore + " now.");
				}
				else
				{
					totScore = totScore-roundScore;
					System.out.println("Farkle of this roll! The total score is " + totScore + " now.");
					//reset dice arrays
					dice = java.util.Arrays.copyOf(dice, 6);
					diceName = diceName1;
					break;
				}
				Thread.sleep(500);
				
				if(totScore>=1000) //check if over 1000
				{
					break;
				}
				else
				{
					
				}
				
				System.out.println("\nKeep the score and pass the dice(press P)" //ask if want to continue
						+ "\ncontinue rolling(press enter)");
				
				String choice1 = myInput.nextLine();
				
				if(choice1.equalsIgnoreCase("P"))
				{
					break;
				}
				else
				{
					
				}
				
				//select keepers and reset arrays
				System.out.println("You must keep at least one scoring dice(1 or 5)and roll the rest of the dice. The 3 in a pile is already kept. ");	
				Thread.sleep(300);
				
				do
				{		
					do 
					{
						//reset boolean
						two = true;
						three = true;
						four = true;
						six = true;
						
						//delete all the scoring piles
						int times2 = Array.countElements(2, dice);
						int times3 = Array.countElements(3, dice);
						int times4 = Array.countElements(4, dice);
						int times6 = Array.countElements(6, dice);
						if(times2>=3)
						{
							totScore = totScore+2*100;
							roundScore = roundScore+2*100;
						}
						else if(times3>=3)
						{
							totScore = totScore+3*100;
							roundScore = roundScore+3*100;
						}
						else if(times4>=3)
						{
							totScore = totScore+4*100;
							roundScore = roundScore+4*100;
						}
						else if(times6>=3)
						{
							totScore = totScore+6*100;
							roundScore = roundScore+6*100;
						}
						
						Object[] array1 = deletePile(diceName, dice);
						diceName = (String[]) array1[0];
						dice = (int[]) array1[1];
						
						Thread.sleep(300);
						System.out.println("How many dice do you want to keep?");
						int size = collectInt();
						
						if(size==0) //delete all the scoring dice
						{
							Object[] array2 = deleteScoringDice(diceName, dice);
							diceName = (String[]) array2[0];
							dice = (int[]) array2[1];
						}
						
						Thread.sleep(300);
						String []keeper = Array.createUserDefinedIntArray(size);
						int position = 0;
						int length = keeper.length;
						int[]keeperNum = new int[length];
						
						for(int p = 0; p < keeper.length; p++)//find corresponding element in dice array
						{
							position = Array.findStringElement(keeper[p], diceName);
							if(position==-1)
							{
								break;
							}
							keeperNum[p] = dice[position];
						}
						if(position==-1)
						{
							System.out.println("Invalid input, please try again.");
							break;
						}
						
						two = Array.checkIfIdenticalInt(2, keeperNum);
						three = Array.checkIfIdenticalInt(3, keeperNum);
						four = Array.checkIfIdenticalInt(4, keeperNum);
						six = Array.checkIfIdenticalInt(6, keeperNum);
						
						//check if they have wrong input
						if(two==true||three==true||four==true||six==true)//wrong input
						{
							System.out.println("Sorry, you can only keep scoring dice. Try again please.");
							break;
							
						}	
						
						//Recalculate the score
						totScore = totScore-score;
						roundScore = roundScore-score;
						score = calcScore(keeperNum);
						totScore = totScore+score;
						roundScore = roundScore+score;
						
						//delete keepers
						for(int c = 0; c < keeper.length; c++)
						{
							position = Array.findStringElement(keeper[c], diceName);
							diceName = Array.deleteStringElement(diceName, position);
							dice = Array.deleteElement(dice, position);
						}
						
						if(dice.length==0)
						{
							//reset arrays
							dice = java.util.Arrays.copyOf(dice, 6);
							diceName = diceName1;
						}
						
					}while(two==true||three==true||four==true||six==true);	
				}while(two==true||three==true||four==true||six==true);
				
				//show how many dice left
				numDice = dice.length;
				Thread.sleep(300);
				System.out.println("\nNow you have "+numDice+" dice left.\n");
				Thread.sleep(300);
				myInput.nextLine();
			}while(true); //end user2 loop
			
			roundScore = 0;//reset roundScore
					
			if(totScore>=1000)//check is over 1000
			{
				break;
			}
			else
			{
				
			}
			
			//ask user1 about keeping
			System.out.println("\n"+user1+", it's your turn.");
			Thread.sleep(500);
			System.out.println("Do you want to keep the dice and score from previous person?"
					+ "\nKeeping the score(Press K) or Start again(Press enter)"); //ask if want to keep from previous user
			String choice1 = myInput.nextLine();
			
			if(choice1.equalsIgnoreCase("K"))
			{
				//delete all the scoring dice from arrays
				Object[] arrayObjects = deleteScoringDice(diceName, dice);
				diceName = (String[]) arrayObjects[0];
				dice = (int[]) arrayObjects[1];
				totScore = totScore+score;
			}
			
			else
			{
				//reset dice arrays
				dice = java.util.Arrays.copyOf(dice, 6);
				diceName = diceName1;
			}
			
		}while(true);
		
		//over 1000, game starts
		Thread.sleep(500);
		System.out.println("You made it! Game starts.");
		Thread.sleep(500);
		System.out.println("\nThe person who reaches 10000 first wins");
		
		//reset dice arrays
		dice = java.util.Arrays.copyOf(dice, 6);
		diceName = diceName1;
		
		//while loop until someone reaches 10000
		do
		{					
			do //user1 loop
			{
				//roll dice
				System.out.println(user1+", press enter to roll dice.");
		        myInput.nextLine();
				   
				dice = diceRoller(dice, diceName);//roll dice
				   
				//calculate and print score
				score1 = calcScore(dice);
				totScore1+= score1;
				roundScore+=score1;
				
				
				if(score1>0)
				{
					System.out.println("The score of your current roll is " + score1
							+ ". Your total score is " + totScore1 + " now.");
				}
				else
				{
					totScore1 = totScore1-roundScore;
					System.out.println("Farkle of this roll! Your total score is " + totScore1 + " now.");
					//reset dice arrays
					dice = java.util.Arrays.copyOf(dice, 6);
					diceName = diceName1;
					break;
				}
				Thread.sleep(500);
				
				if(totScore1>=10000) //check if over 10000
				{
					break;
				}
				else
				{
					
				}
				
				System.out.println("\nKeep the score and pass the dice(press P)" //ask if want to continue
						+ "\ncontinue rolling(press enter)");
				
				String choice1 = myInput.nextLine();
				
				if(choice1.equalsIgnoreCase("P"))
				{
					break;
				}
				else
				{
					
				}
				
				//select keepers and reset arrays
				System.out.println("You must keep at least one scoring dice(1 or 5)and roll the rest of the dice. The 3 in a pile is already kept. ");	
				Thread.sleep(300);
				
				do
				{		
					do 
					{
						//reset boolean
						two = true;
						three = true;
						four = true;
						six = true;
						
						//delete all the scoring piles
						int times2 = Array.countElements(2, dice);
						int times3 = Array.countElements(3, dice);
						int times4 = Array.countElements(4, dice);
						int times6 = Array.countElements(6, dice);
						if(times2>=3)
						{
							totScore1 = totScore1+2*100;
							roundScore = roundScore+2*100;
						}
						else if(times3>=3)
						{
							totScore1 = totScore1+3*100;
							roundScore = roundScore+3*100;
						}
						else if(times4>=3)
						{
							totScore1 = totScore1+4*100;
							roundScore = roundScore+4*100;
						}
						else if(times6>=3)
						{
							totScore1 = totScore1+6*100;
							roundScore = roundScore+6*100;
						}
						
						Object[] array1 = deletePile(diceName, dice);
						diceName = (String[]) array1[0];
						dice = (int[]) array1[1];
						
						Thread.sleep(300);
						System.out.println("How many dice do you want to keep?");
						int size = collectInt();
						
						if(size==0) //delete all the scoring dice
						{
							Object[] array11 = deleteScoringDice(diceName, dice);
							diceName = (String[]) array11[0];
							dice = (int[]) array11[1];
						}
						
						Thread.sleep(300);
						String []keeper = Array.createUserDefinedIntArray(size);
						int position = 0;
						int length = keeper.length;
						int[]keeperNum = new int[length];
						
						for(int p = 0; p < keeper.length; p++)//find corresponding element in dice array
						{
							position = Array.findStringElement(keeper[p], diceName);
							if(position==-1)
							{
								break;
							}
							keeperNum[p] = dice[position];
						}
						if(position==-1)
						{
							System.out.println("Invalid input, please try again.");
							break;
						}
						
						two = Array.checkIfIdenticalInt(2, keeperNum);
						three = Array.checkIfIdenticalInt(3, keeperNum);
						four = Array.checkIfIdenticalInt(4, keeperNum);
						six = Array.checkIfIdenticalInt(6, keeperNum);
						
						//check if they have wrong input
						if(two==true||three==true||four==true||six==true)//wrong input
						{
							System.out.println("Sorry, you can only keep scoring dice. Try again please.");
							break;
							
						}	
						
					    //Recalculate the score
						totScore1 = totScore1-score1;
						roundScore = roundScore-score1;
						score1 = calcScore(keeperNum);
						totScore1 = totScore1+score1;
						roundScore = roundScore+score1;
						
						//delete keepers
						for(int c = 0; c < keeper.length; c++)
						{
							position = Array.findStringElement(keeper[c], diceName);
							diceName = Array.deleteStringElement(diceName, position);
							dice = Array.deleteElement(dice, position);
						}
						
						if(dice.length==0)
						{
							//reset arrays
							dice = java.util.Arrays.copyOf(dice, 6);
							diceName = diceName1;
						}
						
					}while(two==true||three==true||four==true||six==true);	
				}while(two==true||three==true||four==true||six==true);
				
				//show how many dice left
				numDice = dice.length;
				Thread.sleep(300);
				System.out.println("\nNow you have "+numDice+" dice left.\n");
				Thread.sleep(300);
				myInput.nextLine();
				
			}while(true); //end user1 loop
			
			roundScore = 0;//reset roundScore
			
			if(totScore1>=10000)//check is over 10000
			{
				break;
			}
			else
			{
				
			}
			
			//second user goes
			System.out.println("\n"+user2+", it's your turn.");
			
			Thread.sleep(500);
			System.out.println("Do you want to keep the dice and score from previous person?"
					+ "\nKeeping the score(Press K) or Start again(Press enter)"); //ask if want to keep from previous user
			
			String choice = myInput.nextLine();
			
			if(choice.equalsIgnoreCase("K"))
			{
				//delete all the scoring dice from arrays
				Object[] arrayObjects = deleteScoringDice(diceName, dice);
				diceName = (String[]) arrayObjects[0];
				dice = (int[]) arrayObjects[1];
				totScore2 = totScore2+score1;
			}
			
			else
			{
				//reset dice arrays
				dice = java.util.Arrays.copyOf(dice, 6);
				diceName = diceName1;
			}
			
			
			do //user2 loop
			{
				//roll dice
				System.out.println(user2+", press enter to roll dice.");
		        myInput.nextLine();
				   
				dice = diceRoller(dice, diceName);//roll dice
				   
				//calculate and print score
				score2 = calcScore(dice);
				totScore2 += score2;
				roundScore+=score2;
				
				if(score2>0)
				{
					System.out.println("The score of your current roll is " + score2
							+ ". Your total score is " + totScore2 + " now.");
				}
				else
				{
					totScore2 = totScore2-roundScore;
					System.out.println("Farkle of this roll! Your total score is " + totScore2 + " now.");
					//reset dice arrays
					dice = java.util.Arrays.copyOf(dice, 6);
					diceName = diceName1;
					break;
				}
				Thread.sleep(500);
				
				if(totScore2>=10000) //check if over 10000
				{
					break;
				}
				else
				{
					
				}
				
				System.out.println("\nKeep the score and pass the dice(press P)" //ask if want to continue
						+ "\ncontinue rolling(press enter)");
				
				String choice1 = myInput.nextLine();
				
				if(choice1.equalsIgnoreCase("P"))
				{
					break;
				}
				else
				{
					
				}
				
				//select keepers and reset arrays
				System.out.println("You must keep at least one scoring dice(1 or 5)and roll the rest of the dice. The 3 in a pile is already kept. ");	
				Thread.sleep(300);
				
				do
				{		
					do 
					{
						//reset boolean
						two = true;
						three = true;
						four = true;
						six = true;
						
						//delete all the scoring piles
						int times2 = Array.countElements(2, dice);
						int times3 = Array.countElements(3, dice);
						int times4 = Array.countElements(4, dice);
						int times6 = Array.countElements(6, dice);
						if(times2>=3)
						{
							totScore2 = totScore2+2*100;
							roundScore = roundScore+2*100;
						}
						else if(times3>=3)
						{
							totScore2 = totScore2+3*100;
							roundScore = roundScore+3*100;
						}
						else if(times4>=3)
						{
							totScore2 = totScore2+4*100;
							roundScore = roundScore+4*100;
						}
						else if(times6>=3)
						{
							totScore2 = totScore2+6*100;
							roundScore = roundScore+6*100;
						}
						Object[] array1 = deletePile(diceName, dice);
						diceName = (String[]) array1[0];
						dice = (int[]) array1[1];
						
						Thread.sleep(300);
						System.out.println("How many dice do you want to keep?");
						int size = collectInt();
						
						if(size==0) //delete all the scoring dice
						{
							Object[] array11 = deleteScoringDice(diceName, dice);
							diceName = (String[]) array11[0];
							dice = (int[]) array11[1];
						}
						
						Thread.sleep(300);
						String []keeper = Array.createUserDefinedIntArray(size);
						int position = 0;
						int length = keeper.length;
						int[]keeperNum = new int[length];
						
						for(int p = 0; p < keeper.length; p++)//find corresponding element in dice array
						{
							position = Array.findStringElement(keeper[p], diceName);
							if(position==-1)
							{
								break;
							}
							keeperNum[p] = dice[position];
						}
						if(position==-1)
						{
							System.out.println("Invalid input, please try again.");
							break;
						}
						
						two = Array.checkIfIdenticalInt(2, keeperNum);
						three = Array.checkIfIdenticalInt(3, keeperNum);
						four = Array.checkIfIdenticalInt(4, keeperNum);
						six = Array.checkIfIdenticalInt(6, keeperNum);
						
						//check if they have wrong input
						if(two==true||three==true||four==true||six==true)//wrong input
						{
							System.out.println("Sorry, you can only keep scoring dice. Try again please.");
							break;
							
						}	
						
						//Recalculate the score
						totScore2 = totScore2-score2;
						roundScore = roundScore-score2;
						score2 = calcScore(keeperNum);
						totScore2 = totScore2+score2;
						roundScore = roundScore+score2;
						
						//delete keepers
						for(int c = 0; c < keeper.length; c++)
						{
							position = Array.findStringElement(keeper[c], diceName);
							diceName = Array.deleteStringElement(diceName, position);
							dice = Array.deleteElement(dice, position);
						}
						
						if(dice.length==0)
						{
							//reset arrays
							dice = java.util.Arrays.copyOf(dice, 6);
							diceName = diceName1;
						}
						
					}while(two==true||three==true||four==true||six==true);	
				}while(two==true||three==true||four==true||six==true);
				
				//show how many dice left
				numDice = dice.length;
				Thread.sleep(300);
				System.out.println("\nNow you have "+numDice+" dice left.\n");
				Thread.sleep(300);
				myInput.nextLine();
				
			}while(true); //end user2 loop
			
			roundScore = 0;//reset roundScore
					
			if(totScore2>=10000)//check is over 10000
			{
				break;
			}
			else
			{
				
			}
			
			//ask user1 about keeping
			System.out.println("\n"+user1+", it's your turn.");
			Thread.sleep(500);
			System.out.println("Do you want to keep the dice and score from previous person?"
					+ "\nKeeping the score(Press K) or Start again(Press enter)"); //ask if want to keep from previous user
			String choice1 = myInput.nextLine();
			
			if(choice1.equalsIgnoreCase("K"))
			{
				//delete all the scoring dice from arrays
				Object[] arrayObjects = deleteScoringDice(diceName, dice);
				diceName = (String[]) arrayObjects[0];
				dice = (int[]) arrayObjects[1];
				totScore1 = totScore1+score2;
			}
			
			else
			{
				//reset dice arrays
				dice = java.util.Arrays.copyOf(dice, 6);
				diceName = diceName1;
			}
			
		}while(true);
		
		//print winner
		if(totScore1>=10000)
		{
			System.out.println(user1+" wins!");
		}
		else if(totScore2>=10000)
		{
			System.out.println(user2+" wins!");
		}
		Thread.sleep(500);
		
		//print thanks message
		System.out.println("Interesting Game!\nThank you for playing Farkle. Come back soon!");
	
	}//end main	
	
	
	/* Method Name:findNum
	 * Description: find the corresponding dice in the dice array from keepers array 
	 * and then keep them in a new array
	 * Parameters: diceName[], dice[]
	 * Returns: diceName[], dice[](Object array form)
	 */	
	private static int[] findNum(String[] keeper, String[] diceName, int[] dice) 
	{
		int[]array = new int [keeper.length];
		
		for(int i = 0; i < keeper.length; i++)
		{
			int position = Array.findStringElement(keeper[i], diceName);
			array[i] = dice[position];
		}
		
		return array;
	}



	/* Method Name:deletePile
	 * Description: delete all the scoring pile from dice array and diceName array 
	 * Parameters: diceName[], dice[]
	 * Returns: diceName[], dice[](Object array form)
	 */
		private static Object[] deletePile(String[] diceName, int[] dice) 
		{
			int pile2 = 0;
			int pile3 = 0;
			int pile4 = 0;
			int pile6 = 0;
			int a = 1;
			
			//count and delete piles
			int times2 = Array.countElements(2, dice);
			int times3 = Array.countElements(3, dice);
			int times4 = Array.countElements(4, dice);
			int times6 = Array.countElements(6, dice);
			
			//count piles
			if(times2>=3)
			{
				pile2 = times2/3;
				if(pile2 ==1)
				{
					while(a<=3) 
					{
						int i = Array.findElement(2, dice);
						dice = Array.deleteElement(dice, i);
						diceName = Array.deleteStringElement(diceName, i);
						a++;
					} //end while loop
				}
				else if(pile2 ==2)
				{
					System.out.println("Sorry, you can't keep the dice as there is no remaining left. "
							+ "All dice are scoring dice.");
					//reset arrays
					dice = java.util.Arrays.copyOf(dice, 6);
					String []diceName1 = {"A","B","C","D","E","F"};
					diceName = diceName1;
				}
				
			}
			
			if(times3>=3)
			{
				pile3 = times3/3;
				if(pile3 ==1)
				{
					while(a<=3) 
					{
						int i = Array.findElement(3, dice);
						dice = Array.deleteElement(dice, i);
						diceName = Array.deleteStringElement(diceName, i);
						a++;
					} //end while loop
				}
				else if(pile3 ==2)
				{
					System.out.println("Sorry, you can't keep the dice as there is no remaining left. "
							+ "All dice are scoring dice.");
					//reset arrays
					dice = java.util.Arrays.copyOf(dice, 6);
					String []diceName1 = {"A","B","C","D","E","F"};
					diceName = diceName1;
				}
				
			}
			
			if(times4>=3)
			{
				pile4 = times4/3;
				if(pile4 ==1)
				{
					while(a<=3) 
					{
						int i = Array.findElement(4, dice);
						dice = Array.deleteElement(dice, i);
						diceName = Array.deleteStringElement(diceName, i);
						a++;
					} //end while loop
				}
				else if(pile4 ==2)
				{
					System.out.println("Sorry, you can't keep the dice as there is no remaining left. "
							+ "All dice are scoring dice.");
					//reset arrays
					dice = java.util.Arrays.copyOf(dice, 6);
					String []diceName1 = {"A","B","C","D","E","F"};
					diceName = diceName1;
				}
				
			}
			
			if(times6>=3)
			{
				pile6 = times6/3;
				if(pile6 ==1)
				{
					while(a<=3) 
					{
						int i = Array.findElement(6, dice);
						dice = Array.deleteElement(dice, i);
						diceName = Array.deleteStringElement(diceName, i);
						a++;
					} //end while loop
				}
				else if(pile6 ==2)
				{
					System.out.println("Sorry, you can't keep the dice as there is no remaining left. "
							+ "All dice are scoring dice.");
					//reset arrays
					dice = java.util.Arrays.copyOf(dice, 6);
					String []diceName1 = {"A","B","C","D","E","F"};
					diceName = diceName1;
				}
				
			}
			
			//check if all scoring
			int num = pile2*3+pile3*3+pile4*3+pile6*3;
			if(num==6)
			{
				System.out.println("Sorry, you can't keep the dice as there is no remaining left. Press P to pass the dice.");
				//reset arrays
				dice = java.util.Arrays.copyOf(dice, 6);
				String []diceName1 = {"A","B","C","D","E","F"};
				diceName = diceName1;
			}
			
			//using object array to return
			Object[] array = new Object[2];
			array[0] = diceName;
			array[1] = dice;
			return array;

		} //end method
	
	
/* Method Name:deleteScoringDice
 * Description: delete all the scoring dice from dice array and diceName array so that the user can use the previous score
 * From:https://stackoverflow.com/questions/2832472/how-to-return-2-values-from-a-java-method
 * Parameters: diceName[], dice[]
 * Returns: diceName[], dice[](Object array form)
 */
	private static Object[] deleteScoringDice(String[] diceName, int[] dice) 
	{
		int pile2 = 0;
		int pile3 = 0;
		int pile4 = 0;
		int pile6 = 0;
		
		//count and delete 1
		int times1 = Array.countElements(1, dice);
		int a = 1;
		while(a<=times1)
		{
			int i = Array.findElement(1, dice);
			dice = Array.deleteElement(dice, i);
			diceName = Array.deleteStringElement(diceName, i);
			a++;
		}//end while loop
		
		//count and delete 5
		int times5 = Array.countElements(5, dice);
		while(a<=times5)
		{
			int i = Array.findElement(5, dice);
			dice = Array.deleteElement(dice, i);
			diceName = Array.deleteStringElement(diceName, i);
			a++;
		}//end while loop
		
		//count and delete piles
		int times2 = Array.countElements(2, dice);
		int times3 = Array.countElements(3, dice);
		int times4 = Array.countElements(4, dice);
		int times6 = Array.countElements(6, dice);
		
		int b = 0;
		//count piles
		if(times2>=3)
		{
			pile2 = times2/3;
			if(pile2 ==1)
			{
				while(b<=3) 
				{
					int i = Array.findElement(2, dice);
					dice = Array.deleteElement(dice, i);
					diceName = Array.deleteStringElement(diceName, i);
					a++;
				} //end while loop
			}
			else if(pile2 ==2)
			{
				System.out.println("Sorry, you can't keep the dice as there is no remaining left. "
						+ "All dice are scoring dice.");
				//reset arrays
				dice = java.util.Arrays.copyOf(dice, 6);
				String []diceName1 = {"A","B","C","D","E","F"};
				diceName = diceName1;
			}
			
		}
		
		if(times3>=3)
		{
			pile3 = times3/3;
			if(pile3 ==1)
			{
				while(b<=3) 
				{
					int i = Array.findElement(3, dice);
					dice = Array.deleteElement(dice, i);
					diceName = Array.deleteStringElement(diceName, i);
					a++;
				} //end while loop
			}
			else if(pile3 ==2)
			{
				System.out.println("Sorry, you can't keep the dice as there is no remaining left. "
						+ "All dice are scoring dice.");
				//reset arrays
				dice = java.util.Arrays.copyOf(dice, 6);
				String []diceName1 = {"A","B","C","D","E","F"};
				diceName = diceName1;
			}
			
		}
		
		if(times4>=3)
		{
			pile4 = times4/3;
			if(pile4 ==1)
			{
				while(b<=3) 
				{
					int i = Array.findElement(4, dice);
					dice = Array.deleteElement(dice, i);
					diceName = Array.deleteStringElement(diceName, i);
					a++;
				} //end while loop
			}
			else if(pile4 ==2)
			{
				System.out.println("Sorry, you can't keep the dice as there is no remaining left. "
						+ "All dice are scoring dice.");
				//reset arrays
				dice = java.util.Arrays.copyOf(dice, 6);
				String []diceName1 = {"A","B","C","D","E","F"};
				diceName = diceName1;
			}
			
		}
		
		if(times6>=3)
		{
			pile6 = times6/3;
			if(pile6 ==1)
			{
				while(b<=3) 
				{
					int i = Array.findElement(6, dice);
					dice = Array.deleteElement(dice, i);
					diceName = Array.deleteStringElement(diceName, i);
					a++;
				} //end while loop
			}
			else if(pile6 ==2)
			{
				System.out.println("Sorry, you can't keep the dice as there is no remaining left. "
						+ "All dice are scoring dice.");
				//reset arrays
				dice = java.util.Arrays.copyOf(dice, 6);
				String []diceName1 = {"A","B","C","D","E","F"};
				diceName = diceName1;
			}
			
		}
		
		//check if all scoring
		int num = times1+times5+pile2*3+pile3*3+pile4*3+pile6*3;
		if(num==6)
		{
			System.out.println("Sorry, you can't keep the dice as there is no remaining left. "
					+ "All dice are scoring dice.");
			//reset arrays
			dice = java.util.Arrays.copyOf(dice, 6);
			String []diceName1 = {"A","B","C","D","E","F"};
			diceName = diceName1;
		}
		
		//using object array to return
		Object[] arrayObjects = new Object[2];
		arrayObjects[0] = diceName;
		arrayObjects[1] = dice;
		return arrayObjects;

	} //end method



/* Method Name:calcScore
 * Description: count scoring dice and calculate the score of the dice
 * Parameters: int[]dice
 * Returns: int score
 */
	private static int calcScore(int[] dice) 
	{
		//initial setup
		int pile2 = 0;
		int pile3 = 0;
		int pile4 = 0;
		int pile6 = 0;
		
		//count numbers
		int times1 = Array.countElements(1, dice);
		int times2 = Array.countElements(2, dice);
		int times3 = Array.countElements(3, dice);
		int times4 = Array.countElements(4, dice);
		int times5 = Array.countElements(5, dice);
		int times6 = Array.countElements(6, dice);
		 
		//count piles
		if(times2>=3)
		{
			pile2 = times2/3;
		}
		else if(times3>=3)
		{
			pile3 = times3/3;
		}
		else if(times4>=3)
		{
			pile4 = times4/3;
		}
		else if(times6>=3)
		{
			pile6 = times6/3;
		}
		
		//calculate the final score
		int score = times1*100 + times5*50 + pile2*2*100 + pile3*3*100 + pile4*4*100 + pile6*6*100;
		
		return score;
		
	} //end method

	
	
/* Method Name:diceRoller
  * Description: roll all the dice in dice array and print numbers
  * Parameters: int[]dice
  * Returns: int[]dice
  */
   private static int[] diceRoller(int[]dice, String[]diceName) 
   {
	 //initial setup
	   Scanner myInput = new Scanner(System.in);
	   Random rand = new Random();
	   
	   for (int i = 0; i<dice.length; i++)
	   {
		   
		   dice[i] = rand.nextInt(6) + 1;

		} //end for loop
	   
	   Array.printString(diceName);
	   System.out.println();
	   Array.print(dice);
	   myInput.nextLine();
	   
	   return dice;
		
   } //end method

   

/* Method Name:printRules
  * Description: print all the rules of the game farkle, including score patterns. Use slow print to help users read
  * From: https://stackoverflow.com/questions/58089090/creating-a-custom-method-to-slowly-print-text-in-java
  * Parameters: String rule
  * Returns: n/a
  */
	private static void printRules(String rule) throws InterruptedException 
	{
		 char[] chars = rule.toCharArray();

	        for (int i = 0; i < chars.length; i++)
	        {
	            System.out.print(chars[i]);
	            Thread.sleep(20);
	            
	        }//end for loop
		
	} //end method
	
	
	/* Method Name: collectInt
     * Description: Ensures user enters a integer that is returned. 
     *                 Does not crash when other data types are entered.
     * Parameters: n/a
     * Returns: a integer value
     */
    public static int collectInt() 
    {
        //initial setup
        Scanner myInput = new Scanner(System.in);
        int userValue = 0;
        
        //loops until valid double is entered (breaks after collected)
        do
        {
            try 
            {
                //piece of code that could potentially crash the program
                userValue = myInput.nextInt();
                myInput.nextLine(); //collects the enter at end of line
                break;
            } 
            catch (Exception e) 
            {
                //when an invalid data type is entered
                myInput.nextLine(); //collects the enter at end of line
                System.out.println("I'm sorry, I don't understand");
            }
                
        }while(true);
        
        return userValue;
    } //end collectInt


} //end class
