/* Name: Fangfei Meng
 * Course: ICS 3U  
 * Teacher: Mrs. McCaffery  
 * Date: April 23rd, 2024
 * Description: This file creates all of the array methods for the file IntegerArraysTestScript.
*/
package farkle_fangfei;

import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Array 
{

	
/* Name: createEmptyIntArray
* Description: Returns empty array of size indicated
* Parameters: int size
* Returns: int [ ] newArray
*/
	public static int[] createEmptyIntArray(int size) 
	{
		int [ ] newArray = new int[size]; 
		return  newArray;
	} // end createUserDefinedIntArray method


/* Name: createRandomIntArray
* Description: Returns array of size indicated filled 
* with random integers between min and max
* Parameters: int size, int min, int max
* Returns: int [ ] newArray
*/
	public static int[] createRandomIntArray(int size, int min, int max)
	{
		Random rand = new Random();
		int [ ] newArray = new int[size];
		
		for(int i = 0; i<newArray.length; i++)
		{
		newArray[i] = rand.nextInt(max-min)+min;
		}
		return newArray;
	}

	
/* Name: createUserDefinedIntArray
* Description: Returns array of size indicated filled with information entered by the user
* Parameters: 
* Returns: String [] newArray
*/
	public static String[] createUserDefinedIntArray(int size) throws InterruptedException 
	{
		Scanner myInput = new Scanner(System.in);	
		String[] newArray = new String[size];
		
		System.out.println("Type the letter of the dice with a space between each letter. Press enter when you finish. ");
		Thread.sleep(300);
		System.out.print("Keepers: ");
		for (int i = 0; i <newArray.length; i++)
		{	
			newArray[i]= myInput.next(); //collect user's input
		}
			
		return newArray;
	}//finish method

/* Name: print
 * Description: prints the values in the array with one element per line
* Parameters: int [] - the array to be printed
* Returns: n/a
*/
	public static void print(int[] array)
	{	
		//goes through each element and prints it on the screen
		
		System.out.print(array[0]);	
		
		for(int i = 1; i<array.length; i++)
		{	
		 System.out.print(" " + array[i] );	
		}
	}//end method(for int arrays)
	
/* Name: printString
 * Description: prints the values in the array with one element per line
* Parameters: int [] - the array to be printed
* Returns: n/a
*/
	public static void printString(String[] array)
	{	
		//goes through each element and prints it on the screen
				
		System.out.print(array[0]);	
				
		for(int i = 1; i<array.length; i++)
		{	
		 System.out.print(" " + array[i] );	
		}
	}//end print (for String arrays)
		
/* Name: findMax
 * Description: Returns the position of the maximum value in the array
 * Parameters: int []
 * Returns: int position
 */	
	public static int findMax(int[] numbersArray) 
	{
		int max= numbersArray[0];
		int position = 0;
		
		for(int i=0; i<numbersArray.length; i++)
		{
			if(numbersArray[i]>max) //compare the values
			{
				max = numbersArray[i]; 
				position = i; //update the position
			}//end if
			
		}//end for loop
		
		return position;
	} //end method

	/* Name: findMin
	 * Description: Returns the position of the minimum value in the array
	 * Parameters: int []
	 * Returns: int position
	 */	
		public static int findMin(int[] numbersArray) 
		{
			int min= numbersArray[0];
			int position = 0;
			
			for(int i=0; i<numbersArray.length; i++)
			{
				if(numbersArray[i]<min) //compare the values
				{
					min = numbersArray[i]; 
					position = i; //update the position
				}//end if
				
			}//end for loop
			
			return position;
		} //end method

	/* Name: swapElements
	 * Description: Swaps the values at index position1 with index position2.
	 * Parameters: (int [ ] array, int position1, int position2)
	 * Returns: void
	 */	
	public static void swapElements(int[] numbersArray, int i, int j) 
	{
		int a = numbersArray[i];
		
		numbersArray[i] = numbersArray[j];
		numbersArray[j] = a;
		
	} //end method

	/* Name: findElement
	 * Description: Returns the position of the first instance of the indicated value. Returns -1 if the ‘value’ is not found.
	 * Parameters: int value, int [ ] array
	 * Returns: int position
	 */	
	public static int findElement(int value, int[] Array) 
	{
		
		for (int i = 0; i < Array.length; i++) 
		{
	        if (Array[i] == value) 
	        {
	            return i; // Return the position if value is found
	        }
	    }
	    return -1; // Return -1 if value is not found
		
	} //end method

	/* Name: findStringElement
	 * Description: Returns the position of the first instance of the indicated value. Returns -1 if the ‘value’ is not found.
	 * Parameters: String value, String [ ] array
	 * Returns: int position
	 */	
	public static int findStringElement(String value, String[] Array) 
	{
		
		for (int i = 0; i < Array.length; i++) 
		{
	        if (Array[i].equalsIgnoreCase(value)) 
	        {
	            return i; // Return the position if value is found
	        }
	    }
		return -1;
	} //end method
	
	/* Name: countElements
	 * Description: Returns the number of times the ‘value’ is found in the array.
	 * Parameters: int value, int [ ] array
	 * Returns: int numOfElements
	 */	
	public static int countElements(int value, int[] Array) 
	{
		int a = 0;
		
		for (int i = 0; i < Array.length; i++) 
		{
	        if (Array[i] == value) 
	        {
	            a++;
	        }
	    }
		return a;
	} //end method

	
	/* Name: copyArray
	 * Description: Makes a copy of the original array in another location and returns the copy.
	 * Parameters: int [ ] originalArray
	 * Returns: int []newArray
	 */	
	public static int[] copyArray(int[]originalArray) 
	{
		int[]copyArray = new int [originalArray.length];
		System.arraycopy(originalArray, 0, copyArray, 0, originalArray.length); //copy array from one to another location
		return copyArray;
	}

	/* Name: checkIfCopy
	 * Description: A copy means that there are two unique arrays that 
	 * contain all the same elements in the same order but stored in a different location. 
	 * Compares the individual elements in the array and returns true if the arrays are the same.
	 * Parameters: int [ ] array1, int [ ] array2
	 * Returns: boolean isCopy
	 */	
	public static boolean checkIfCopy(int[]Array1, int[] Array2) 
	{
		if(Array1 == Array2) //must have different locations
		{
			return false;
		}
		else if(Array1.length !=Array2.length)
		{
			return false;
		}
		
		for (int i = 0; i < Array2.length; i++) 
		{
	        if (Array1[i] == Array2[i]) 
	        {
	            return true;
	        }
	    }
		return false;
	} //end method

	
	/* Name: checkIfIdentical
	 * Description: Identical arrays may have different names but are located in the same place in memory 
	 * - hence they automatically have the same items in the same order. Compares the location of each array 
	 * and identifies if they point to the same array
	 * 
	 * Parameters: int [ ] array1, int [ ] array2
	 * Returns: boolean identical
	 */	
	public static boolean checkIfIdentical(int[]Array1, int[]Array2) 
	{
		
		if(Array1 == Array2) // have same locations
		{
			return true;
		}
		else if(Array1.length !=Array2.length)
		{
			return false;
		}
		
		for (int i = 0; i < Array2.length; i++) 
		{
	        if (Array1[i] == Array2[i]) 
	        {
	            return true;
	        }
	    }
		return false;
	} //end method

	
	/* Name: checkIfIdenticalElement
	 * Description: check if the array have the user determined element
	 * 
	 * Parameters: int a, int[]Array
	 * Returns: boolean identical
	 */	
	public static boolean checkIfIdenticalInt(int a, int[]Array) 
	{
		
		for (int i = 0; i < Array.length; i++) 
		{
	        if (a == Array[i]) 
	        {
	            return true;
	        }
	    }
		return false;
	} //end method

	
	/* Name: replaceElement
	 * Description: Replaces the element at index ‘position’ with the indicated ‘value’
	 * Parameters: int [ ] array, int value, int position
	 * Returns: n/a
	 */	
	public static void replaceElement(int[] array, int value, int position) 
	{
		array[position] = value;
		
	} //end method

	
	/* Name: replaceElements
	 * Description: Replaces all elements of the original value with the new value.
	 * Parameters: int [ ] array, int originalValue, int newValue
	 * Returns: n/a
	 */	
	public static void replaceElements(int[] array, int originalValue, int newValue) 
	{
		for (int i = 0; i < array.length; i++) 
		{
	      if(array[i] == originalValue)
	      {
	    	  array[i] = newValue;
	      }
	      
		}//end for loop
		
	} //end method

	
	/* Name: insertELement
	 * Description: Creates an array with size originalArray.length +1 and inserts the element ‘value’ at index ‘position’.
	 *  All other values >position, are shifted to index+1
	 *  
	 * Parameters: int [ ] originalArray, int value, int position
	 * Returns: int [ ] newArray
	 */	
	public static int[] insertElement(int [ ] originalArray, int value, int position) 
	{
		int[]newArray = new int [originalArray.length+1];
		
		for (int i = 0; i < position; i++) 
		{
	      newArray[i] = originalArray[i];
	    } 
		
		newArray[position] = value; //insert value
		
		for (int i = position+1; i<originalArray.length+1; i++) 
		{
	      newArray[i] = originalArray[i-1];
	    } 
		
		return newArray;
	} //end method

	/* Name: deleteElement
	 * Description: Creates an array with size originalArray.length -1 and deletes the element at index ‘position’.
	 *  All other values >position, are shifted to index+1
	 * Parameters: int [ ] originalArray, int position
	 * Returns: int [ ] newArray
	 */	
	public static int[] deleteElement(int[] originalArray, int position) 
	{
		int[]newArray = new int [originalArray.length-1];
		
		for (int i = 0; i < position; i++) 
		{
	      newArray[i] = originalArray[i];
	    } 
			
		for (int i = position; i<originalArray.length-1; i++) 
		{
	      newArray[i] = originalArray[i+1];
	    } 
		
		return newArray;
	}
	
	/* Name: deleteStringElement
	 * Description: Creates an array with size originalArray.length -1 and deletes the element at index ‘position’.
	 *  All other values >position, are shifted to index+1
	 * Parameters: String [ ] originalArray, String position
	 * Returns: String [ ] newArray
	 */	
	public static String[] deleteStringElement(String[] originalArray, int position) 
	{
		String[]newArray = new String [originalArray.length-1];
		
		for (int i = 0; i < position; i++) 
		{
	      newArray[i] = originalArray[i];
	    } 
		
		
		for (int i = position; i<originalArray.length-1; i++) 
		{
	      newArray[i] = originalArray[i+1];
	    } 
	
	
		return newArray;
	}

	/* Name: sortHighToLow
	 * Description: Creates a new array where the values from 
	 * the original array are sorted from the Highest value to the Lowest value
	 * Parameters: int [ ] originalArray
	 * Returns: int [ ] newArray
	 */	
	public static int[] sortHighToLow(int[] originalArray) 
	{
		int[]newArray = Array.copyArray(originalArray);
		Arrays.sort(newArray);
		
		//inverse the array
			int start = 0;
			int end = newArray.length -1;
			int a;
			
			while (start < end)
			{
			    a = newArray[start];
				newArray[start] = newArray[end];
		        newArray[end] = a;
		         
		        //move to the middle
		        start++;
		        end--;
		        
		     } //end while loop
		
		return newArray;
	} //end method
 
	
	
	
	/* Name: sortLowToHigh
	 * Description: Creates a new array where the values from 
	 * the original array are sorted from the Lowest value to the Highest value
	 * Parameters: int[]originalArray
	 * Returns: newArray
	 */	
	public static int[] sortLowToHigh(int[] originalArray)
	{
		int[]newArray = Array.copyArray(originalArray);
		Arrays.sort(newArray);
		
		return newArray;	
	} //end method
	
	/**Prints each element in an array to a file on a single line, separated by commas.
	* @param myOutput a PrintWriter indicating where to print the information
	* @param array the array of values to print
	* @author Mrs McCaffery
	*/
	public static void printArrayToFile(PrintWriter myOutput, int [] array)
	{
	//prints first line
	myOutput.print(array[0]);

	// prints the rest of the elements separated by commas and spaces
	for (int i = 1; i<=array.length-1; i++)
	{
	myOutput.print(", "+ array[i]);
	} 
	myOutput.println(); //brings cursor to a new line

	}// ends printArrayToFile method


	/**Prints each element in an array to a file on a single line, separated by commas.
	* @param myOutput a PrintWriter indicating where to print the information
	* @param array the array of values to print
	* @author Mrs McCaffery
	*/
	public static void printArrayToFile(PrintWriter myOutput, String [] array) 
	{
	//prints first line
	myOutput.print(array[0]);

	// prints the rest of the elements separated by commas and spaces
	for (int i = 1; i<=array.length-1; i++)
	{
	myOutput.print(", "+ array[i]);
	}
	myOutput.println(); //brings cursor to a new line

	}// ends printArrayToFile method

	
}//end class

