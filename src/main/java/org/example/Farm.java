import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Farm {

    // Animal databases (Lists)
    private static final List<Animal> farmAnimals = new ArrayList<>();
    private static final List<WildAnimal> wildAnimals = new ArrayList<>();
    private static final Random random = new Random();
    private static final String[] ACTIONS = {"Sleeping", "Eating", "Relaxing"};

    public static void main(String[] args) {

        initializeDatabases(); // Initialize databases at startup

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                System.out.println("=== MY LITTLE FARM ===");
                System.out.println("1 [H] -> Go home");
                System.out.println("2 [P] -> Go to the pasture");
                System.out.println("3 [B] -> Look into the barn");
                System.out.println("4 [F] -> Go to the forest");
                System.out.println("5 [X] -> Exit");
                System.out.println("6 [A] -> Admin Menu");
                System.out.print("\nWhere do you want to go? (Number/Letter): ");

                String input = scanner.nextLine().trim().toLowerCase();
                System.out.println("\n-------------------------------------------");

                switch (input) {
                    case "1", "h" -> handleHomeMenu(scanner);
                    case "2", "p" -> showAnimalsAtLocation("Pasture");
                    case "3", "b" -> showAnimalsAtLocation("Barn");
                    case "4", "f" -> showForestWildlife();
                    case "5", "x" -> {
                        System.out.println("Goodbye from the farm!");
                        running = false;
                    }
                    case "6", "a" -> {
                        System.out.println("--- FULL FARM ANIMAL DATABASE ---");
                        for (Animal a : farmAnimals) {
                            String action = ACTIONS[random.nextInt(ACTIONS.length)];
                            String baseSound = getAnimalSound(a.species);

                            System.out.printf("- [%s] %s | Age: %d | Gender: %s | Weight: %.1f kg | Location: %s | State: %s | Sound: \"%s!\"%n",
                                    a.species, a.name, a.age, a.gender, a.weight, a.location, action, baseSound);
                        }

                        System.out.println("\n--- WILDLIFE DATABASE ---");
                        for (WildAnimal wild : wildAnimals) {
                            String action = ACTIONS[random.nextInt(ACTIONS.length)];
                            String baseSound = getAnimalSound(wild.species);

                            System.out.printf("- %s | Age: %d | Gender: %s | Weight: %.1f kg | Location: %s | State: %s | Sound: \"%s!\"%n",
                                    wild.species, wild.age, wild.gender, wild.weight, wild.location, action, baseSound);
                        }
                    }
                    default -> System.out.println("Invalid choice. Please try again.");
                }

                System.out.println("-------------------------------------------\n");

                if (running) {
                    System.out.println("Press ENTER to continue...");
                    scanner.nextLine();
                }
            }
        }
    }

    private static void handleHomeMenu(Scanner scanner) {
        boolean inHome = true;
        while (inHome) {
            System.out.println("\n --- WELCOME HOME --- ");
            System.out.println("1 -> List all farm animals at home");
            System.out.println("2 -> Go to sleep (Starts a new day & moves animals!)");
            System.out.println("3 -> Back to main menu");
            System.out.print("\nWhat do you want to do? ");

            String choice = scanner.nextLine().trim();
            System.out.println("\n-------------------------------------------");

            switch (choice) {
                case "1" -> showAnimalsAtLocation("Home");
                case "2" -> {
                    System.out.println("Zzz... You lie down in your cozy bed and fall asleep.");
                    System.out.println("Good morning! A new day begins.");
                    updateAnimalLocations();
                }
                case "3" -> inHome = false;
                default  -> System.out.println("Invalid choice. Please try again.");
            }
            System.out.println("-------------------------------------------");
            if (inHome) {
                System.out.println("Press ENTER to continue inside your home...");
                scanner.nextLine();
            }
        }
    }

    private static void showAnimalsAtLocation(String location) {
        System.out.println("Animals currently in the " + location + ":");
        boolean found = false;
        for (Animal a : farmAnimals) {
            if (a.location.equals(location)) {
                String action = ACTIONS[random.nextInt(ACTIONS.length)];
                String soundText = generateStateText(a.species, action);

                System.out.printf("  • %s the %s (%s, %d yrs, %.1f kg) | State: %s -> %s%n",
                        a.name, a.species, a.gender, a.age, a.weight, action, soundText);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  (No animals here right now)");
        }
    }

    private static void showForestWildlife() {
        System.out.println("You enter the deep forest. Birds are chirping.");
        System.out.println("You quietly look around and spot some wildlife:");

        boolean spotted = false;
        for (WildAnimal wild : wildAnimals) {
            if (wild.species.equalsIgnoreCase("Fox") || wild.species.equalsIgnoreCase("Deer")) {
                if (random.nextInt(3) == 0) {
                    String action = ACTIONS[random.nextInt(ACTIONS.length)];
                    String soundText = generateStateText(wild.species, action);

                    System.out.printf("  • A wild %s (%s, %d yrs, %.1f kg) | State: %s -> %s%n",
                            wild.species, wild.gender, wild.age, wild.weight, action, soundText);
                    spotted = true;
                }
            } else if (wild.species.equalsIgnoreCase("Wolf")) {
                if (random.nextInt(8) == 0) {
                    String action = ACTIONS[random.nextInt(ACTIONS.length)];
                    String soundText = generateStateText(wild.species, action);

                    System.out.printf("  • A rare wild %s (%s, %d yrs, %.1f kg) | State: %s -> %s%n",
                            wild.species, wild.gender, wild.age, wild.weight, action, soundText);
                    spotted = true;
                }
            }
        }

        if (!spotted) {
            System.out.println("  (The forest is unusually quiet today)");
        }
    }

    private static String generateStateText(String species, String action) {
        String baseSound = getAnimalSound(species);
        return switch (action) {
            case "Sleeping" -> "is softly snoring... \"" + baseSound.toLowerCase() + "... zZz\"";
            case "Eating"   -> "is chewing happily! \"*crunch munch* " + baseSound + "!\"";
            case "Relaxing" -> "is making contented noises. \"" + baseSound + " ~\"";
            default         -> "...";
        };
    }

    private static String getAnimalSound(String species) {
        return switch (species.toLowerCase()) {
            case "cow"     -> "Moo";
            case "chicken" -> "Cluck";
            case "pig"     -> "Oink";
            case "dog"     -> "Woof";
            case "cat"     -> "Meow";
            case "fox"     -> "Yip";
            case "wolf"    -> "Howl";
            case "deer"    -> "Grunt";
            default        -> "Silence";
        };
    }

    private static void updateAnimalLocations() {
        for (Animal a : farmAnimals) {
            int roll = random.nextInt(100);

            if (a.species.equalsIgnoreCase("Cat")) {
                if (roll < 70)       a.location = "Home";
                else if (roll < 90)  a.location = "Barn";
                else                 a.location = "Pasture";
            }
            else if (a.species.equalsIgnoreCase("Dog")) {
                if (roll < 70)       a.location = "Home";
                else if (roll < 75)  a.location = "Barn";
                else                 a.location = "Pasture";
            }
            else {
                if (roll < 30)       a.location = "Barn";
                else                 a.location = "Pasture";
            }
        }
    }

    private static void initializeDatabases() {
        farmAnimals.add(new Animal("Cow", "Bella", 3, "Female", 520.5, false));
        farmAnimals.add(new Animal("Cow", "Daisy", 4, "Female", 550.0, false));
        farmAnimals.add(new Animal("Cow", "Hank", 2, "Male", 610.2, false));

        farmAnimals.add(new Animal("Chicken", "Pip", 1, "Female", 2.1, false));
        farmAnimals.add(new Animal("Chicken", "Cluck", 2, "Female", 2.4, false));
        farmAnimals.add(new Animal("Chicken", "Rooster", 2, "Male", 3.0, false));
        farmAnimals.add(new Animal("Chicken", "Penny", 1, "Female", 1.9, false));

        farmAnimals.add(new Animal("Pig", "Oink", 2, "Male", 120.0, false));
        farmAnimals.add(new Animal("Pig", "Peppa", 1, "Female", 95.4, false));
        farmAnimals.add(new Animal("Pig", "Bacon", 3, "Male", 140.1, false));
        farmAnimals.add(new Animal("Dog", "Rocky", 5, "Male", 28.5, true));
        farmAnimals.add(new Animal("Dog", "Luna", 3, "Female", 22.1, true));
        farmAnimals.add(new Animal("Cat", "Ella", 10, "Female", 4.2, true));

        updateAnimalLocations();

        wildAnimals.add(new WildAnimal("Fox", 3, "Male", 7.2));
        wildAnimals.add(new WildAnimal("Fox", 2, "Female", 6.1));
        wildAnimals.add(new WildAnimal("Wolf", 5, "Male", 40.0));
        wildAnimals.add(new WildAnimal("Wolf", 4, "Female", 35.5));
        wildAnimals.add(new WildAnimal("Deer", 4, "Female", 80.2));
        wildAnimals.add(new WildAnimal("Deer", 6, "Male", 110.5));}

// --- DATA STRUCTURES (CLASSES) ---
    private static class Animal {
        String species;
        String name;
        int age;
        String gender;
        double weight;
        String location;
        boolean isPet;

        Animal(String species, String name, int age, String gender, double weight, boolean isPet)
            {
                this.species = species;
                this.name = name;
                this.age = age;
                this.gender = gender;
                this.weight = weight;
                this.isPet = isPet;
                this.location = "Barn";}
    }

    private static class WildAnimal {
        String species;
        int age;
        String gender;
        double weight;
        String location = "Forest";

        WildAnimal(String species, int age, String gender, double weight)
        {
            this.species = species;
            this.age = age;
            this.gender = gender;
            this.weight = weight;}
    }
}
