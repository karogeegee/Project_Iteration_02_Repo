
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;



public class animalRescueCenter02 {

	public static void main(String[] args) {
		
		displayOverview();
		
		Animal animal1 = new Animal("Max", "Cat", 15, 3.1);
		Animal animal2 = new Animal("Filip", "Dog", 32, 6.3);
		Animal animal3 = new Animal("Emile", "Bird", 4.2, 1.54);
		
		RescueCenter kCenter = new RescueCenter("KCenter", 3);
		kCenter.addAnimal(animal1);
		kCenter.addAnimal(animal2);
		kCenter.addAnimal(animal3);
		
		try {
			kCenter.writeAnimalsToFile(kCenter.getRescueName() + ".txt");
		} catch (FileNotFoundException e) 
		{
			System.out.println("Error: File cannot be created");
		}
		
		
		String fileName = "rescue2.txt";
		try 
		{
			System.out.println("Reading file: " + fileName);
			RescueCenter rescue2 = new RescueCenter("Second Chance Rescue", 4);
			
			rescueSetUp(fileName, rescue2);
			runAnalysis(rescue2);
			
		} 
		catch (FileNotFoundException exception) 
		{
			System.out.println("Error: Unable to find file " + fileName);
		}
		
		
		displayProgramSummary(kCenter);
		
		

	}


	public static void displayOverview() 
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
	
	
	public static void rescueSetUp(String fileName, RescueCenter rescue2) throws FileNotFoundException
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
			rescue2.addAnimal(animal);
		}
		fileScanner.close();
	}

	
	public static void runAnalysis (RescueCenter rescue2) throws FileNotFoundException
	{
		System.out.printf("\n======== %s Summary =========", rescue2.getRescueName());
		System.out.println(" ");
		
		System.out.println(" ");
		
		System.out.println("Rescue Name: " + rescue2.getRescueName());
		System.out.println("Maximum amount of animals: " + rescue2.animals.length);
		System.out.println("Current number of animals: "+ rescue2.getAnimalCount());
		
		System.out.println(" ");
		
		rescue2.displayAnimalResults();
	}
	
	public static void displayProgramSummary(RescueCenter kCenter) 
	{
		
		System.out.println(" ");
		
		System.out.printf("======== %s Food Analysis ========\n", kCenter.getRescueName());
		System.out.println(" ");
		System.out.println("Total amount of animals: " + kCenter.animals.length);
		System.out.printf("Total weekly food required: %.2f cups\n", kCenter.calculateTotalWeeklyFood());
		System.out.printf("Average daily food amount: %.2f cups\n", kCenter.calculateAverageDailyFood());
		System.out.println("Animals at or above the average daily food amount: ");
		kCenter.displayAnimalsAtOrAboveAverageDailyFood(kCenter.calculateAverageDailyFood());
		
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
			System.out.println("Error: Animal limit exceeded");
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
			for (int index = 0; index < animals.length - difference; index++) 
			{
				writer.printf("%s %s %.1f %.2f\n", animals[index].getName(), animals[index].getSpecies(), animals[index].getWeight(), animals[index].getDailyAmount());
			}
			
			writer.println(" ");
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