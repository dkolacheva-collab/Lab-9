import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * SalesAnalysis asks:
 * 1) Create File and Scanner objects to get user input.
 * 2) Set an Array Element and add total to weeklyNumber.
 * 3) Process weeklyNumber and provide the required output.
 * 4) Close Scanner.
 *
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 11/23/2025
 */
public class SalesAnalysis{
    //Create a public static int constant for WEEKS_IN_MONTH set to 4
    public static final int WEEKS_IN_MONTH=4;
    //Set up field vars
    private double[] weeklyNumber; //double array called weeklyNumber
    private String inputFile; //String inputFile
    private int lineNumber = 0; //int lineNumber set to 0 
    
    //Create a constructor that sets inputFile and assigns weeklyNumber to a WEEKS_IN_MONTH sized array
    /**
     * This constructor initializes the input file path and creates an array to hold weekly totals.
     * @param inputFile The path to the sales data file.
     */
    public SalesAnalysis(String inputFile){
        this.inputFile = inputFile;
        weeklyNumber = new double[WEEKS_IN_MONTH];
    }
    
    //+processFile()-void  //You will need to throws IOException
    public void processFile() throws IOException{
        //OK to create local vars inside the method
        File file = new File(inputFile); //Create a file object 
        Scanner input = new Scanner(file); //Create a Scanner object with the file object
        
        //While Scanner object hasNextLine()
        while(input.hasNextLine()){
            String line = input.nextLine(); //Get the line
            String[] temp = line.split(","); //Split the line to create a String array
            setArrayElement(temp); //Call setArrayElement passing in the array as an argument
        }
        input.close(); //close your Scanner object
    }
    
    //-setArrayElement(String[] inArray) - void
    /**
     * This constructor will parse inArray elements and add total to weeklyNumber.
     * @param inArray The array of String values representing the daily sales.
     */
    private void setArrayElement(String[] inArray){
        //OK to create local vars inside the method
        double total = 0; //double total
        
        //Use a for each or for loop to parse inArray elements and total
        for(String value:inArray){
            total += Double.parseDouble(value); //Double.parseDouble will be helpful
        }
        //Add total to weeklyNumber. HINT - use field var lineNumber and then increment lineNumber
        weeklyNumber[lineNumber]=total;
        lineNumber++;
    }
    
    //+writeOutput() - void
    public void writeOutput(){
        //OK to create local vars inside the method
        double totalSales = 0;
        double min = weeklyNumber[0];
        double max = weeklyNumber[0];
        ////Set min and max to first element in weeklyNumber. 
        int minWeek = 0;
        int maxWeek = 0;
        
        //Use a for loop
        for(int i=0; i<WEEKS_IN_MONTH; i++){ 
            //Get elements from weeklyNumber and add to totalSales accumulator.
            double weeklySales = weeklyNumber[i];
            double dailyAverage = weeklySales/7.0;
            totalSales += weeklySales;
            //If you divide weekly sales by 7, you will get (drum roll), average daily sales.
            //Test min and max and set minWeek and maxWeek to the index as necessary.
            if(weeklySales<min){
                min = weeklySales;
                minWeek = i;
            }
            
            if(weeklySales>max){
                max = weeklySales;
                maxWeek = i;
            }
            //Print out Week X data.
            System.out.println();
            System.out.println("Week" + (i+1) + " " + "Info");
            System.out.printf("Total Sales: $%,.2f%n", weeklySales);
            System.out.printf("Avg Daily Sales for Week: $%,.2f%n", dailyAverage);
        }
        // After the for loop, print out:
        System.out.println();
        //Total Sales - format nicely for currency
        System.out.printf("Total Sales for all Weeks: $%,.2f%n", totalSales);
        //Weekly Sales - format nicely for currency HINT- WEEKS_IN_MONTH will be helpful
        System.out.printf("Avg Weekly Sales: $%,.2f%n", totalSales/WEEKS_IN_MONTH);
        //Print out min week and max week.  HINT-Indices are based on 0 and weeks start with 1
        System.out.println("Week" + (maxWeek+1) + "had the highest amount of sales");
        System.out.println("Week" + (minWeek+1) + "had the lowest amount of sales");
    }
}