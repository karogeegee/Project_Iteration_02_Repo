

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/*
 * Name: Kairo Garcia
 * Class: CS1050
 * Description: Animal Rescue Center Analysis - Iteration 02
 */

public class animalRescueCenter02 {

	public static void main(String[] args) {
		
		displayProgramSummary();
		
		String fileName = "rescue1.txt";
		try 
		{
			System.out.println("\nReading file: " + fileName);
			System.out.println(" ");
			RescueCenter rescue = new RescueCenter("kCenter", 3);
			
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			
			System.out.println("Ending analysis for " + rescue.getRescueName());
			System.out.println(" ");
		} 
		catch (FileNotFoundException exception) 
		{
			System.out.println("Error: Unable to find file " + fileName);
		}
		
		System.out.println("___________________________________________\n");
		
		// 
		fileName = "rescue2.txt";
		try 
		{
			System.out.println("\nReading file: " + fileName);
			System.out.println(" ");
			RescueCenter rescue = new RescueCenter("Second Chance Rescue", 4);
			
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			
			System.out.println("Ending analysis for " + rescue.getRescueName());
			System.out.println(" ");
		} 
		catch (FileNotFoundException exception) 
		{
			System.out.println("Error: Unable to find file " + fileName);
		}
		

	}


	public static void displayProgramSummary() 
	{
		System.out.println("**************************************");
		System.out.println("        Animal Rescue Analysis");
		System.out.println("**************************************");
		System.out.println(" ");
		System.out.println("In this program the system will:");
		System.out.println("- Read animal information from a text file");
		System.out.println("- Display each animal's weight category and weekly food");
		System.out.println("- Calculate average daily and total weekly food");
		System.out.println("- Write rescue information and analysis to a file");
		System.out.println(" ");
	}
	
	
	public static void rescueSetUp(String fileName, RescueCenter rescue) throws FileNotFoundException
	{
		File inputFile = new File(fileName);
		Scanner fileScanner = new Scanner(inputFile);
		
		while (fileScanner.hasNext()) 
		{
			String name = fileScanner.next();
			String species = fileScanner.next();
			double weight = fileScanner.nextDouble();
			double dailyAmount = fileScanner.nextDouble();
			
			Animal animal = new Animal(name, species, weight, dailyAmount);
			rescue.addAnimal(animal);
		}
		fileScanner.close();
	}

	
	public static void runAnalysis (RescueCenter rescue) throws FileNotFoundException
	{
		System.out.printf("======== %s Summary =========\n", rescue.getRescueName());
		
		System.out.println("\nRescue Name: " + rescue.getRescueName());
		System.out.println("Maximum amount of animals: " + rescue.animals.length);
		System.out.println("Current number of animals: "+ rescue.getAnimalCount());
		
		System.out.println(" ");
		
		rescue.displayAnimalResults();

		System.out.println(" ");
		
		System.out.printf("======== %s Food Analysis ========\n", rescue.getRescueName());
		System.out.println("\nTotal amount of animals: " + rescue.animals.length);
		System.out.printf("Total weekly food required: %.2f cups\n", rescue.calculateTotalWeeklyFood());
		System.out.printf("Average daily food amount: %.2f cups\n", rescue.calculateAverageDailyFood());
		System.out.println("Animals at or above the average daily food amount: ");
		rescue.displayAnimalsAtOrAboveAverageDailyFood(rescue.calculateAverageDailyFood());
		System.out.println(" ");
		
		String outputFileName = rescue.getRescueName().replace(" ", "") + ".txt";
		rescue.writeAnimalsToFile(outputFileName);
	}
	
}

class Animal
{
	/** Instance variables (properties) of the object */
	private String name;
	private String species;
	private double weight;
	private double dailyAmount;
	
	/** Constructor for the variables */
	Animal(String name, String species, double weight, double dailyAmount)
	{
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyAmount = dailyAmount;
	}
	
	/** Getters for each instance variable */
	public String getName() 
	{
		return name;
	}
	
	public String getSpecies() 
	{
		return species;
	}
	
	public double getWeight() 
	{
		return weight;
	}
	
	public double getDailyAmount() 
	{
		return dailyAmount;
	}
	
	/** Method for getting the animal's weight category */
	public String determineWeightCategory() 
	{
		String category = null;
		
		if (weight > 0 && weight < 20) 
		{
			category = "Small";
		}
		else if (weight >= 20 && weight < 50) 
		{
			category = "Medium";
		}
		else if (weight >= 50 && weight < 100) 
		{
			category = "Large";
		}
		else if (weight >= 100) 
		{
			category = "Extra Large";
		}
		else 
		{
			category = "Invalid";
		}
		
		return category;
	}
	
	/** Method for getting the animal's weekly amount */
	public double calculateWeeklyFood() 
	{
		final int WEEKLY_MULTIPLIER = 7;
		double weeklyAmount = dailyAmount * WEEKLY_MULTIPLIER;
		
		return weeklyAmount;
	}
	
	/** method for displaying the animal's details */
	public void displayAnimalAnalysis() 
	{
		System.out.println("Name: " + name);
		System.out.println("Species: " + species);
		System.out.printf("Weight: %.1f lbs \n", weight);
		System.out.println("Weight Category: " + determineWeightCategory());
		System.out.printf("Daily food amount: %.2f \n", dailyAmount);
		System.out.printf("Weekly food amount: %.2f", calculateWeeklyFood());
	}
}


class RescueCenter 
{
	private String rescueName;
	Animal[] animals;
	private int animalCount;
	
	/** Constructor for the 'RescueCenter' class. 'animalCount' isn't 
	 * in the parameter due to starting at 0 and increases as each animal is added  */
	RescueCenter(String rescueName, int maxAnimals)
	{
		this.rescueName = rescueName;
		animalCount = 0;
		animals = new Animal[maxAnimals];
		
	}
	
	/** Getters for 'recueName' and 'animalCount'. The array of objects doesn't have
	 * a getter because of  */
	public String getRescueName() 
	{
		return rescueName;
	}
	
	public int getAnimalCount() 
	{
		return animalCount;
	}
	
	/** Method for adding an animal */
	public void addAnimal(Animal animal) 
	{
		if (animalCount < animals.length) 
		{
			animals[animalCount] = animal;
			animalCount++;
		}
		else 
		{
			System.out.println("Error: Cannot add " + animals[animalCount].getName());
		}
	}
	
	/** Method for displaying current animals */
	public void displayAnimalResults() 
	{
		int difference = animals.length - animalCount;
		for (int index = 0; index < animals.length - difference; index ++) 
		{
			System.out.printf("------ Animal %d Summary ------ \n", index + 1);
			
			animals[index].displayAnimalAnalysis();
			System.out.println(" ");
			System.out.println(" ");
		}
	}
	
	/** Method for getting the total weekly food amount among current animals */
	public double calculateTotalWeeklyFood() 
	{
		double totalWeekly = 0;
		int difference = animals.length - animalCount;
		
		for (int index = 0; index < animals.length - difference; index ++) 
		{
			totalWeekly = totalWeekly + animals[index].calculateWeeklyFood();
		}
		
		return totalWeekly;
	}
	
	/** Method for getting the average daily food among current animals */
	public double calculateAverageDailyFood() 
	{
		double sum = 0;
		int difference = animals.length - animalCount;
		
		for (int index = 0; index < animals.length - difference; index ++) 
		{
			sum = sum + animals[index].getDailyAmount();
		}
		double average = sum / (animals.length - difference);
		
		return average;
	}
	
	/** Method for displaying animals at or above the average daily food amount */
	public void displayAnimalsAtOrAboveAverageDailyFood(double average) 
	{
		int difference = animals.length - animalCount;
		
		for (int index = 0; index < animals.length - difference; index ++) 
		{
			if (animals[index].getDailyAmount() >= average)
			{
				System.out.printf("- %s: %.2f cups \n", animals[index].getName(), animals[index].getDailyAmount());
			}
		}
	}
	
	/** Method for writing animals and the amount of animals at or above average
	 *  daily amount to a file */
	public void writeAnimalsToFile (String fileName) throws FileNotFoundException 
	{
		int difference = animals.length - animalCount;
		
		try 
		{
			PrintWriter writer = new PrintWriter(fileName);
			
			writer.printf("======== %s Summary =========\n", getRescueName());
			
			writer.println("\nRescue Name: " + getRescueName());
			writer.println("Maximum amount of animals: " + animals.length);
			writer.println("Current number of animals: "+ getAnimalCount());
			
			writer.println(" ");
			
			for (int index = 0; index < animals.length - difference; index++) 
			{
				writer.printf("------ Animal %d Summary ------\n", index + 1);
				writer.println("Name: " + animals[index].getName());
				writer.println("Species: "+ animals[index].getSpecies());
				writer.printf("Weight: %.1f lbs \n", animals[index].getWeight());
				writer.println("Weight Category: " + animals[index].determineWeightCategory());
				writer.printf("Daily Food Amount: %.2f\n", animals[index].getDailyAmount());
				writer.printf("Weekly food amount: %.2f\n", animals[index].calculateWeeklyFood());
				
				writer.println(" ");
			}
			
			writer.println(" ");
			
			writer.printf("======== %s Food Analysis ========\n", getRescueName());
			writer.println("\nTotal amount of animals: " + animals.length);
			writer.printf("Total weekly food required: %.2f cups\n", calculateTotalWeeklyFood());
			writer.printf("Average daily food amount: %.2f cups\n", calculateAverageDailyFood());
			
			writer.printf("Animals at or above the average daily food amount of %.2f\n", calculateAverageDailyFood());
			for (int index = 0; index < animals.length - difference; index++) 
			{
				if (animals[index].getDailyAmount() >= calculateAverageDailyFood())
				{
					writer.printf("- %s: %.2f cups \n", animals[index].getName(), animals[index].getDailyAmount());
				}
			}
			
			writer.close();
		} catch (FileNotFoundException e)
		{
			System.out.println("Error: Unable to create or write to file.");
		}
		
	}
}