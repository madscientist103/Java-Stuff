

package jacsim;

//imported packages
import java.util.Scanner;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.HashSet;
import java.util.Collection;
import java.util.Collections;
import java.text.DecimalFormat;

/*
This class will contain methods used to read
an input file of sentences, convert each sentence
to a shingle set, compute the jaccard value of each
pair of sentences as well as the most similar pair,
and output these results to the user screen.
*/
public class JacSim {

    /*
    The main method will function as the primary driver
    of the program and will exercise several auxilary methods
    to compute and output the results.
    */
    public static void main(String[] args) {
        
        // Variable Declarations
        String line;
        boolean run;
        int size, i, j, i_Sim = 0,j_Sim = 0;
        double max_Jac = 0;
        DecimalFormat df = new DecimalFormat("0.0000");
        List<String> lines = new ArrayList();
        
        
        
        // create an instance of the File class:
	File file = new File (args[0]);

	try {
            
            // create an instance of the scanner class
            // for reading of the input file.
            Scanner scanner = new Scanner( new FileInputStream(file));
            
            // Determine if the input file is empty, and
            // set the "run" variable accordingly:
            run = scanner.hasNextLine();
            
            if (!run){
                
                System.out.println("The input file is empty.");
            }
            
            // Read in the contents of the input file to an
            // array:
            while (run){
            
                line = scanner.nextLine();
                lines.add(line);
            
                run = scanner.hasNextLine();
            
            }
            
            // Determine the length of the array of sentences: 
            size = lines.size();
            
            // Create a new object array for shingle sets:
            Object[][] shingles = new Object[size][];
            
            System.out.println("Input Sentences:");
            
            // This for loop will serve to display the input
            // sentences to the user screen as well as convert
            // each sentence to a shingle set using the "shing_ConV"
            // method.
            for (i=0;i<size;i++){
                
                System.out.println(i+"  "+lines.get(i));
                shingles[i] = shing_Conv(lines.get(i));
            }
            
            System.out.println("\nSorted Shingle Arrays:");
            
            // This for loop serves to display the shingle sets for
            // each input sentence using the "shing_Show" method.
            for (i=0;i<size;i++){
                
                System.out.print(i+"");
                shing_Show(shingles[i]);
            }
            
            // Create a two dimensional array of doubles for the
            // jaccard similarity matrix:
            double[][] j_Mtrx = new double[size][size];
        
            // This nested for loop structure will iterate over every
            // index position in the similarity matrix.
            for (i=0;i<size;i++){
                
                for (j=0;j<size;j++){
                    
                    // Compute the jaccard value utilizing the "shing_Int"
                    // and "shing_Un" methods and store in the array:
                    int intrsct = shing_Int(shingles[i], shingles[j]);
                    int union = shing_Un(shingles[i], shingles[j]);
                    double j_Cof = ((double)(intrsct))/(union);
                    j_Mtrx[i][j] = j_Cof;
                    
                    // Determine the highest jaccard value and its corresponding
                    // sentence pair:
                    if (i != j && j_Cof > max_Jac){
                        
                        max_Jac = j_Cof;
                        i_Sim = i;
                        j_Sim = j;
                    }
                }
            }
            
            // Display the jaccard matrix using the "j_Mat_Show" method.
            j_Mat_Show(j_Mtrx, size);
            
            // Output the most similar sentences to the user.
            System.out.println("\nMost Similar Sentences: "+i_Sim+" and "
            +j_Sim+" with Jaccard value = "+df.format(max_Jac));
        }
        
        // exception handler for missing input file: 
	catch (FileNotFoundException fnfe) {

            System.out.println("The input file could not be located.");
	}
        
    }
    
    /*
    This method takes in a string as a parameter and returns an object
    array of "shingles" corresponding to the input string.
    */
    private static Object[] shing_Conv(String line){
        
        // Local Variables
        int i, length = line.length();
        String substr;
        HashSet shing = new HashSet();
        
        // This for loop will create substrings of each two consecutive 
        // character pair in the input string and add the substrings to 
        // a hashset, which ensures no duplicates will be added.
        for (i=0;i<length-1;i++){
            
            substr = line.substring(i, i+2);
            shing.add(substr);
            
        }
        
        // Convert the set of shingles to an array and utilize the Arrays
        // class sort method to order the shingles in lexigraphical order, 
        // then return the array to the parent function.
        Object[] shing_Arr = shing.toArray();
        Arrays.sort(shing_Arr);
        return shing_Arr;
       
    }
    
    /*
    This method takes in an object array and displays each element in the
    array to the user screen, returning no values.
    */
    private static void shing_Show(Object[] shing_Arr){
        
        for (Object o : shing_Arr){
            
            System.out.print(o+" ");
        }
        
        System.out.println();
    }
    
    /*
    This method takes in two arrays and calculates the cardinality of the
    intersection of the two arrays, returning this value as an integer to 
    the parent function.
    */
    private static int shing_Int(Object[] array1, Object[] array2){
        
        // Counter for intersection cardinality:
        int count = 0;
        
        // Convert the first input array to a list:
        List<Object> shing_List = Arrays.asList(array1);
        
        // This for loop will iterate over each element in the second
        // input array:
        for (Object o : array2){
        
            // Using the ArrayList "contains" method we determine which
            // elements are shared between the arrays, incrementing the 
            // count variable for each shared element.
            if (shing_List.contains(o))
                count++;
        }
        
        return count;
    }
    
    /*
    This method takes in two arrays as parameters and computes the cardinality 
    of the union of the two arrays, returning this value as an integer to the
    parent function.
    */
    private static int shing_Un(Object[] array1, Object[] array2){
        
        // Create a new list to represent the union of the two arrays:
        List<Object> shing_List = new ArrayList();
        
        // Iterate over each element in the first array and add to the
        // union list:
        for (Object o : array1){
            
            shing_List.add(o);
        }
        
        // Iterate over each element in the second array and determine
        // if the element is present in the union list already, adding 
        // it to the list if this is not the case.
        for (Object o : array2){
            
            if (!shing_List.contains(o))
                shing_List.add(o);
        }
        
        // Return the cardinality of the union list using the ArrayList
        // size method.
        return shing_List.size();
    }
    
    /*
    This method takes in a 2d matrix of doubles and an integer representing
    the number of sentences in the input file, which will correspond to the
    length and width of the resulting similarity matrix. It will output the
    matrix to the user and return no values.
    */
    private static void j_Mat_Show(double[][] matrx, int size){
        
        DecimalFormat df = new DecimalFormat("0.0000");
        
        System.out.println("\nJaccard Similarity Matrix:");
        
        for (int i=0;i<size;i++){
                
                for (int j=0;j<size;j++){
                   
                    System.out.print(df.format(matrx[i][j])+"  ");
                }
                
                System.out.println();
            }
    }
}
