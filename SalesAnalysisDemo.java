import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * SalesAnalysisDemo asks:
 * 1) Create File and Scanner objects to get user input.
 * 2) Provide user with a console input.
 * 3) Ask the user to provide the path to the SalesData.txt file.
 * 4) Create a SalesAnalysis object using the String provided by the user.
 * 5) Close Scanner.
 *
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 11/23/2025
 */
public class SalesAnalysisDemo{
    public static void main(String[] args) throws IOException{
        //Ask the user for the file name/path
        Scanner keyboard = new Scanner(System.in);
        String path;
        System.out.print("Enter the path to the SalesData.txt file: ");
        path = keyboard.nextLine();
        
        File test = new File(path);
        while(!test.exists()){ //Use a while (or do while) pit to test if file exists
            System.out.println("File not found. Try again.");
            System.out.print("Enter the path to the SalesData.txt file: ");
            path = keyboard.nextLine();
            test = new File(path);
        }
        
        SalesAnalysis salesAnalysis = new SalesAnalysis(path); //Create a SalesAnalysis object via passing in the file name/path
        salesAnalysis.processFile(); //Call processFile()
        salesAnalysis.writeOutput(); //Call writeOutput()
        
        keyboard.close();
    }
}