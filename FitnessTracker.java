import java.io.*;
import java.util.*;

//  OOP CONCEPT 1 — ABSTRACTION (Abstract Class + Abstract Method)
//  `Person` is an abstract base that cannot be instantiated.
//  It defines the contract: every Person MUST implement getInfo().
abstract class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // OOP: ABSTRACTION — abstract method forces subclasses to implement
    public abstract String getInfo();

    public String getName() { return name; }
    public int getAge()     { return age; }
}

//  OOP CONCEPT 2 — INTERFACE (Trackable)
//  Defines a contract: anything trackable can be saved to a file
//  and generate a summary string.
interface Trackable {
    String toFileString();   // serialize to file line
    String getSummary();     // human-readable summary
}

//  OOP CONCEPT 3 — INTERFACE (HealthCalculable)
//  Separates health-metric concern from identity concern.
interface HealthCalculable {
    double calculateBMI();
    String getDietPlan();
}

//  OOP CONCEPT 4 — INHERITANCE + INTERFACE IMPLEMENTATION
//  User extends Person (inherits name, age, getters)
//  and implements both Trackable and HealthCalculable.
class User extends Person implements Trackable, HealthCalculable {
    private String username;
    private String password;
    private double weight;
    private double height;

    public User(String username, String password,
                String name, int age, double weight, double height) {
        super(name, age);           // OOP: calls parent constructor
        this.username = username;
        this.password = password;
        this.weight   = weight;
        this.height   = height;
    }

    // OOP: POLYMORPHISM — overrides abstract method from Person
    @Override
    public String getInfo() {
        return String.format("User[%s | BMI: %.2f | %s]",
                username, calculateBMI(), getDietPlan());
    }

    // OOP: implements HealthCalculable
    @Override
    public double calculateBMI() {
        return weight / (height * height);
    }

    @Override
    public String getDietPlan() {
        double bmi = calculateBMI();
        if (bmi < 18.5) return "Underweight  → High-Protein Diet Recommended";
        else if (bmi < 24.9) return "Normal       → Maintain a Balanced Diet";
        else return "Overweight   → Low-Carb Diet Recommended";
    }

    // OOP: implements Trackable
    @Override
    public String toFileString() {
        return username + "," + password + "," + name + ","
                + age + "," + weight + "," + height;
    }

    @Override
    public String getSummary() {
        return "Name: " + name + " | Weight: " + weight + " kg | BMI: "
                + String.format("%.2f", calculateBMI());
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public double getWeight()   { return weight; }
    public double getHeight()   { return height; }
}

// ═══════════════════════════════════════════════════════════════
//  OOP CONCEPT 5 — ABSTRACT CLASS (LogEntry)
//  Base for all log entries (food / exercise).
//  Demonstrates: abstraction, encapsulation, polymorphism.
// ═══════════════════════════════════════════════════════════════
abstract class LogEntry implements Trackable {
    protected String date;

    public LogEntry(String date) {
        this.date = date;
    }

    // OOP: ABSTRACTION — subclasses must define how calories are reported
    public abstract double getCalories();

    public String getDate() { return date; }
}

// ═══════════════════════════════════════════════════════════════
//  OOP CONCEPT 6 — INHERITANCE (FoodLogEntry extends LogEntry)
//  Inherits date field and getDate(); adds food-specific state.
// ═══════════════════════════════════════════════════════════════
class FoodLogEntry extends LogEntry {
    private String foodName;
    private double servings;
    private String servingLabel;
    private int totalKcal;

    public FoodLogEntry(String foodName, double servings,
                        String servingLabel, int totalKcal, String date) {
        super(date);    // OOP: calls LogEntry constructor
        this.foodName     = foodName;
        this.servings     = servings;
        this.servingLabel = servingLabel;
        this.totalKcal    = totalKcal;
    }

    // OOP: POLYMORPHISM — concrete implementation of abstract method
    @Override
    public double getCalories() { return totalKcal; }

    // OOP: implements Trackable.toFileString()
    @Override
    public String toFileString() {
        return foodName + "," + servings + " x " + servingLabel
                + "," + totalKcal + "," + date;
    }

    @Override
    public String getSummary() {
        return String.format("%.1f serving(s) of %s → %d kcal",
                servings, foodName, totalKcal);
    }
}

// ═══════════════════════════════════════════════════════════════
//  OOP CONCEPT 7 — INHERITANCE (ExerciseLogEntry extends LogEntry)
//  Same parent, completely different data + behaviour.
// ═══════════════════════════════════════════════════════════════
class ExerciseLogEntry extends LogEntry {
    private String exerciseName;
    private int durationMin;
    private double kcalBurned;

    public ExerciseLogEntry(String exerciseName, int durationMin,
                            double kcalBurned, String date) {
        super(date);
        this.exerciseName = exerciseName;
        this.durationMin  = durationMin;
        this.kcalBurned   = kcalBurned;
    }

    @Override
    public double getCalories() { return kcalBurned; }

    @Override
    public String toFileString() {
        return exerciseName + "," + durationMin + "min,"
                + String.format("%.1f", kcalBurned) + "," + date;
    }

    @Override
    public String getSummary() {
        return String.format("%d min of %s → %.1f kcal burned",
                durationMin, exerciseName, kcalBurned);
    }

    public String getExerciseName() { return exerciseName; }
    public int getDurationMin()     { return durationMin; }
}

// ═══════════════════════════════════════════════════════════════
//  OOP CONCEPT 8 — ENCAPSULATION (FoodItem)
//  All fields are package-private (same package access).
//  Logic for calorie calculation is hidden inside the class.
// ═══════════════════════════════════════════════════════════════
class FoodItem {
    final int    kcalPer100g;
    final int    defaultServingGrams;
    final String servingLabel;

    FoodItem(int kcalPer100g, int defaultServingGrams, String servingLabel) {
        this.kcalPer100g         = kcalPer100g;
        this.defaultServingGrams = defaultServingGrams;
        this.servingLabel        = servingLabel;
    }

    int caloriesForServings(double servings) {
        return (int) Math.round(kcalPer100g * defaultServingGrams * servings / 100.0);
    }
}

// ═══════════════════════════════════════════════════════════════
//  OOP CONCEPT 9 — ABSTRACT CLASS + POLYMORPHISM (Database<T>)
//  Generic abstract database.  FoodDatabase and ExerciseDatabase
//  both extend it, sharing printMenu logic polymorphically.
// ═══════════════════════════════════════════════════════════════
abstract class AbstractDatabase<T> {

    // OOP: ENCAPSULATION — data hidden behind protected map
    protected final Map<String, T> data = new LinkedHashMap<>();

    public T getItem(String key) {
        return data.get(key.toLowerCase().trim());
    }

    // OOP: ABSTRACTION — subclasses define their own menu header/row format
    public abstract void printMenu();
}

// ═══════════════════════════════════════════════════════════════
//  OOP CONCEPT 10 — INHERITANCE (FoodDatabase extends AbstractDatabase)
// ═══════════════════════════════════════════════════════════════
class FoodDatabase extends AbstractDatabase<FoodItem> {

    // OOP: ENCAPSULATION — singleton pattern, constructor is private
    private static final FoodDatabase INSTANCE = new FoodDatabase();

    private FoodDatabase() {
        // Fruits
        data.put("apple",    new FoodItem(52,  182, "1 medium apple"));
        data.put("banana",   new FoodItem(89,  118, "1 medium banana"));
        data.put("orange",   new FoodItem(47,  131, "1 medium orange"));
        data.put("mango",    new FoodItem(60,  200, "1 cup sliced"));
        data.put("grapes",   new FoodItem(69,  150, "1 cup"));
        // Vegetables
        data.put("potato",   new FoodItem(77,  150, "1 medium potato"));
        data.put("carrot",   new FoodItem(41,   61, "1 medium carrot"));
        data.put("spinach",  new FoodItem(23,  180, "1 cup cooked"));
        data.put("tomato",   new FoodItem(18,  123, "1 medium tomato"));
        data.put("onion",    new FoodItem(40,  110, "1 medium onion"));
        // Grains / Staples
        data.put("rice",     new FoodItem(130, 200, "1 bowl (cooked)"));
        data.put("bread",    new FoodItem(265,  30, "1 slice"));
        data.put("oats",     new FoodItem(389,  80, "1 bowl (cooked)"));
        data.put("pasta",    new FoodItem(131, 220, "1 bowl (cooked)"));
        data.put("chapati",  new FoodItem(297,  40, "1 chapati"));
        data.put("idli",     new FoodItem(58,   80, "1 idli"));
        data.put("dosa",     new FoodItem(168, 100, "1 dosa"));
        // Proteins
        data.put("egg",      new FoodItem(155,  50, "1 egg"));
        data.put("chicken",  new FoodItem(165, 150, "1 medium serving"));
        data.put("fish",     new FoodItem(206, 150, "1 medium fillet"));
        data.put("dal",      new FoodItem(116, 200, "1 bowl"));
        data.put("paneer",   new FoodItem(265,  80, "1 small serving"));
        data.put("tofu",     new FoodItem(76,  100, "1 small serving"));
        // Dairy
        data.put("milk",     new FoodItem(61,  240, "1 glass (240ml)"));
        data.put("curd",     new FoodItem(98,  150, "1 bowl"));
        data.put("cheese",   new FoodItem(402,  28, "1 slice/cube"));
        data.put("butter",   new FoodItem(717,  14, "1 tbsp"));
        // Snacks / Fast food
        data.put("pizza",    new FoodItem(266, 100, "1 slice"));
        data.put("burger",   new FoodItem(295, 150, "1 burger"));
        data.put("samosa",   new FoodItem(262,  80, "1 samosa"));
        data.put("chips",    new FoodItem(547,  30, "1 small packet"));
        data.put("biscuit",  new FoodItem(458,  30, "3-4 biscuits"));
        // Beverages
        data.put("juice",    new FoodItem(45,  240, "1 glass (240ml)"));
        data.put("tea",      new FoodItem(1,   240, "1 cup"));
        data.put("coffee",   new FoodItem(2,   240, "1 cup"));
        data.put("cola",     new FoodItem(42,  355, "1 can (355ml)"));
    }

    public static FoodDatabase getInstance() { return INSTANCE; }

    // OOP: POLYMORPHISM — implements abstract printMenu() specific to food
    @Override
    public void printMenu() {
        System.out.println("\n  +-- Available Foods -------------------------------------------------------+");
        System.out.printf("  |  %-14s  %-26s  %s%n", "Food", "1 Serving =", "kcal/serving");
        System.out.println("  |  -----------------------------------------------------------------");
        for (Map.Entry<String, FoodItem> e : data.entrySet()) {
            FoodItem f = e.getValue();
            System.out.printf("  |  %-14s  %-26s  ~%d kcal%n",
                    e.getKey(), f.servingLabel, f.caloriesForServings(1));
        }
        System.out.println("  +--------------------------------------------------------------------------+");
    }
}

// ═══════════════════════════════════════════════════════════════
//  OOP: INHERITANCE (ExerciseDatabase extends AbstractDatabase)
// ═══════════════════════════════════════════════════════════════
class ExerciseDatabase extends AbstractDatabase<Double> {

    private static final ExerciseDatabase INSTANCE = new ExerciseDatabase();

    private ExerciseDatabase() {
        data.put("running",      8.0);
        data.put("walking",      3.5);
        data.put("cycling",      7.5);
        data.put("swimming",     7.0);
        data.put("yoga",         2.5);
        data.put("skipping",     9.8);
        data.put("push-ups",     3.8);
        data.put("sit-ups",      3.8);
        data.put("squats",       5.0);
        data.put("weightlifting",5.0);
        data.put("dancing",      5.0);
        data.put("football",     7.0);
        data.put("basketball",   6.5);
        data.put("badminton",    5.5);
        data.put("cricket",      4.8);
        data.put("gym",          5.0);
        data.put("hiit",        10.0);
        data.put("zumba",        6.0);
        data.put("aerobics",     6.0);
        data.put("boxing",       9.0);
    }

    public static ExerciseDatabase getInstance() { return INSTANCE; }

    /** kcal = MET x weight(kg) x duration(min) / 60 */
    public double calculateCaloriesBurned(String exercise, double weightKg, int durationMin) {
        Double met = getItem(exercise);
        if (met == null) return -1;
        return met * weightKg * durationMin / 60.0;
    }

    @Override
    public void printMenu() {
        System.out.println("\n  +-- Available Exercises ------------------------------------------------+");
        System.out.printf("  |  %-20s  %-8s  %s%n", "Exercise", "MET", "Example: 30 min @ 70 kg");
        System.out.println("  |  -----------------------------------------------------------------");
        for (Map.Entry<String, Double> e : data.entrySet()) {
            double example = e.getValue() * 70 * 30 / 60.0;
            System.out.printf("  |  %-20s  %-8.1f  ~%.0f kcal%n",
                    e.getKey(), e.getValue(), example);
        }
        System.out.println("  +-----------------------------------------------------------------------+");
    }
}

// ═══════════════════════════════════════════════════════════════
//  OOP CONCEPT 11 — ABSTRACT CLASS (FileLogger)
//  Template Method pattern: saveEntry() calls abstract hook getFilename().
//  All persistence logic is centralised here.
// ═══════════════════════════════════════════════════════════════
abstract class FileLogger {

    protected String username;

    public FileLogger(String username) {
        this.username = username;
    }

    // OOP: ABSTRACTION — subclass provides the filename
    protected abstract String getFilename();

    // OOP: TEMPLATE METHOD — shared save logic, filename varies by subclass
    public void saveEntry(Trackable entry) {
        try (FileWriter fw = new FileWriter(getFilename(), true)) {
            fw.write(entry.toFileString() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving entry: " + e.getMessage());
        }
    }

    public void printAll(String emptyMsg) {
        try (BufferedReader br = new BufferedReader(new FileReader(getFilename()))) {
            String line;
            boolean hasData = false;
            while ((line = br.readLine()) != null) {
                System.out.println("  " + line);
                hasData = true;
            }
            if (!hasData) System.out.println("  " + emptyMsg);
        } catch (Exception e) {
            System.out.println("  " + emptyMsg);
        }
    }
}

// ═══════════════════════════════════════════════════════════════
//  OOP: INHERITANCE — concrete loggers extending FileLogger
// ═══════════════════════════════════════════════════════════════
class FoodLogger extends FileLogger {
    public FoodLogger(String username) { super(username); }

    @Override
    protected String getFilename() { return username + "_calories.txt"; }
}

class ExerciseLogger extends FileLogger {
    public ExerciseLogger(String username) { super(username); }

    @Override
    protected String getFilename() { return username + "_burned.txt"; }
}

class WorkoutLogger extends FileLogger {
    public WorkoutLogger(String username) { super(username); }

    @Override
    protected String getFilename() { return username + "_workouts.txt"; }
}

// ═══════════════════════════════════════════════════════════════
//  OOP CONCEPT 12 — ENCAPSULATION + SINGLE RESPONSIBILITY
//  UserRepository handles all user persistence cleanly.
// ═══════════════════════════════════════════════════════════════
class UserRepository {
    private static final String FILE = "users.txt";

    public boolean usernameExists(String username) {
        return find(username) != null;
    }

    public void save(User user) throws IOException {
        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(user.toFileString() + "\n");
        }
    }

    public User find(String username) {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length >= 6 && p[0].equalsIgnoreCase(username)) {
                    return new User(p[0], p[1], p[2],
                            Integer.parseInt(p[3]),
                            Double.parseDouble(p[4]),
                            Double.parseDouble(p[5]));
                }
            }
        } catch (Exception ignored) {}
        return null;
    }
}

// ═══════════════════════════════════════════════════════════════
//  OOP CONCEPT 13 — POLYMORPHISM via LogEntry list in ReportService
//  ReportService uses List<LogEntry> — it doesn't care whether the
//  entry is food or exercise; it calls getCalories() polymorphically.
// ═══════════════════════════════════════════════════════════════
class ReportService {
    private final String username;

    public ReportService(String username) { this.username = username; }

    public void printWeeklyReport(String ownerName) {
        int    totalConsumed   = 0;
        double totalBurned     = 0;
        int    foodEntries     = 0;
        int    exerciseEntries = 0;

        // read food
        try (BufferedReader br = new BufferedReader(
                new FileReader(username + "_calories.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length >= 3) {
                    totalConsumed += Integer.parseInt(p[2].trim());
                    foodEntries++;
                }
            }
        } catch (Exception ignored) {}

        // read burned
        try (BufferedReader br = new BufferedReader(
                new FileReader(username + "_burned.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length >= 3) {
                    totalBurned += Double.parseDouble(p[2].trim());
                    exerciseEntries++;
                }
            }
        } catch (Exception ignored) {}

        double netCalories = totalConsumed - totalBurned;
        String status = netCalories > 500
                ? "  Calorie surplus - consider more exercise"
                : netCalories < -500
                ? "  Large deficit - ensure adequate nutrition"
                : "  Calories are well balanced";

        System.out.println("\n+======================================+");
        System.out.printf("|      WEEKLY REPORT -- %-15s|%n", ownerName);
        System.out.println("+======================================+");
        System.out.printf("|  Food entries logged  : %-12d|%n", foodEntries);
        System.out.printf("|  Exercise sessions    : %-12d|%n", exerciseEntries);
        System.out.printf("|  Total Calories IN    : %-9d kcal|%n", totalConsumed);
        System.out.printf("|  Total Calories BURNED: %-9.1f kcal|%n", totalBurned);
        System.out.printf("|  Net Calories         : %-9.1f kcal|%n", netCalories);
        System.out.println("+======================================+");
        System.out.printf("|  %-36s|%n", status);
        System.out.println("+======================================+");
    }
}

// ═══════════════════════════════════════════════════════════════
//  Main application — orchestrates all OOP components
// ═══════════════════════════════════════════════════════════════
public class FitnessTracker {

    static Scanner        sc         = new Scanner(System.in);
    static User           loggedInUser;
    static UserRepository userRepo   = new UserRepository();

    // Loggers — instantiated after login (OOP: object composition)
    static FoodLogger     foodLogger;
    static ExerciseLogger exerciseLogger;
    static WorkoutLogger  workoutLogger;
    static ReportService  reportService;

    public static void main(String[] args) {
        authMenu();
    }

    // ── Authentication menu ──────────────────
    static void authMenu() {
        int choice;
        do {
            System.out.println("\n+==============================+");
            System.out.println("|     FITNESS TRACKER LOGIN    |");
            System.out.println("+==============================+");
            System.out.println("|  1. Register New Account     |");
            System.out.println("|  2. Login                    |");
            System.out.println("|  3. Exit                     |");
            System.out.println("+==============================+");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: registerUser(); break;
                case 2: if (login()) mainMenu(); break;
                case 3: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 3);
    }

    // ── Register ─────────────────────────────
    static void registerUser() {
        try {
            sc.nextLine();
            System.out.print("Choose a Username : "); String username = sc.nextLine().trim();

            if (userRepo.usernameExists(username)) {
                System.out.println("Username already exists. Please choose another.");
                return;
            }

            System.out.print("Choose a Password : "); String password = sc.nextLine().trim();
            System.out.print("Full Name         : "); String name     = sc.nextLine().trim();
            System.out.print("Age               : "); int    age      = sc.nextInt();
            System.out.print("Weight (kg)       : "); double weight   = sc.nextDouble();
            System.out.print("Height (meters)   : "); double height   = sc.nextDouble();

            User user = new User(username, password, name, age, weight, height);
            userRepo.save(user);
            System.out.println("\n  Account created! You can now login.");
        } catch (Exception e) {
            System.out.println("Error during registration: " + e.getMessage());
        }
    }

    // ── Login ────────────────────────────────
    static boolean login() {
        try {
            sc.nextLine();
            System.out.print("Username : "); String username = sc.nextLine().trim();
            System.out.print("Password : "); String password = sc.nextLine().trim();

            User user = userRepo.find(username);
            if (user != null && user.getPassword().equals(password)) {
                loggedInUser   = user;
                // OOP: Composition — logger objects created for this user
                foodLogger     = new FoodLogger(username);
                exerciseLogger = new ExerciseLogger(username);
                workoutLogger  = new WorkoutLogger(username);
                reportService  = new ReportService(username);
                System.out.println("\n  Welcome back, " + user.getName() + "!");
                return true;
            } else {
                System.out.println("  Invalid username or password.");
                return false;
            }
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
            return false;
        }
    }

    // ── Main menu ────────────────────────────
    static void mainMenu() {
        int choice;
        do {
            System.out.println("\n+======================================+");
            System.out.printf("|  Logged in as: %-22s|%n", loggedInUser.getName());
            System.out.println("+======================================+");
            System.out.println("|  1. View My Profile & BMI            |");
            System.out.println("|  2. Log Food (Calories In)           |");
            System.out.println("|  3. Log Exercise (Calories Burned)   |");
            System.out.println("|  4. View My Previous Data            |");
            System.out.println("|  5. Weekly Report                    |");
            System.out.println("|  6. Logout                           |");
            System.out.println("+======================================+");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: viewProfile();      break;
                case 2: logFood();          break;
                case 3: logExercise();      break;
                case 4: viewPreviousData(); break;
                case 5: reportService.printWeeklyReport(loggedInUser.getName()); break;
                case 6:
                    System.out.println("Logged out. See you soon, "
                            + loggedInUser.getName() + "!");
                    loggedInUser = null;
                    break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    // ── 1. Profile & BMI ─────────────────────
    // OOP: calls getInfo() — polymorphic dispatch on User (overrides Person)
    static void viewProfile() {
        User u   = loggedInUser;
        double bmi = u.calculateBMI();      // HealthCalculable interface
        System.out.println("\n+--- My Profile -----------------------------------------+");
        System.out.printf("|  Name    : %-30s|%n", u.getName());
        System.out.printf("|  Age     : %-30d|%n", u.getAge());
        System.out.printf("|  Weight  : %-28.1f kg|%n", u.getWeight());
        System.out.printf("|  Height  : %-28.2f m|%n", u.getHeight());
        System.out.printf("|  BMI     : %-30.2f|%n", bmi);
        System.out.printf("|  Status  : %-30s|%n", u.getDietPlan());
        System.out.println("+-------------------------------------------------------+");
        // OOP: polymorphic getInfo() defined in Person, overridden in User
        System.out.println("  Info: " + u.getInfo());
    }

    // ── 2. Log Food ───────────────────────────
    static void logFood() {
        try {
            FoodDatabase db = FoodDatabase.getInstance(); // Singleton
            db.printMenu();   // OOP: polymorphic call (AbstractDatabase → FoodDatabase)
            sc.nextLine();

            System.out.print("\nEnter food name  : ");
            String   food    = sc.nextLine().trim().toLowerCase();
            FoodItem item    = db.getItem(food);

            if (item == null) {
                System.out.println("  Food not found. Please choose from the list.");
                return;
            }

            System.out.printf("How many servings of %s (%s each)? -> ", food, item.servingLabel);
            double servings  = sc.nextDouble();
            int    totalKcal = item.caloriesForServings(servings);

            // OOP: FoodLogEntry IS-A LogEntry IS-A Trackable
            FoodLogEntry entry = new FoodLogEntry(food, servings,
                    item.servingLabel, totalKcal, today());

            foodLogger.saveEntry(entry);   // template method (FileLogger)
            System.out.println("  " + entry.getSummary() + " logged.");

        } catch (Exception e) {
            System.out.println("Error logging food: " + e.getMessage());
        }
    }

    // ── 3. Log Exercise ───────────────────────
    static void logExercise() {
        try {
            ExerciseDatabase db = ExerciseDatabase.getInstance();
            db.printMenu();   // OOP: polymorphic (AbstractDatabase → ExerciseDatabase)
            sc.nextLine();

            System.out.print("\nEnter exercise name     : ");
            String exercise = sc.nextLine().trim();

            if (db.calculateCaloriesBurned(exercise, loggedInUser.getWeight(), 0) < 0) {
                System.out.println("  Exercise not found. Please choose from the list.");
                return;
            }

            System.out.print("Enter duration (minutes): ");
            int    duration   = sc.nextInt();
            double kcalBurned = db.calculateCaloriesBurned(
                    exercise, loggedInUser.getWeight(), duration);

            // OOP: ExerciseLogEntry IS-A LogEntry IS-A Trackable
            ExerciseLogEntry burnEntry    = new ExerciseLogEntry(
                    exercise, duration, kcalBurned, today());
            ExerciseLogEntry workoutEntry = new ExerciseLogEntry(
                    exercise, duration, kcalBurned, today());

            exerciseLogger.saveEntry(burnEntry);
            workoutLogger.saveEntry(workoutEntry);

            System.out.println("  " + burnEntry.getSummary() + " logged.");

        } catch (Exception e) {
            System.out.println("Error logging exercise: " + e.getMessage());
        }
    }

    // ── 4. View Previous Data ─────────────────
    static void viewPreviousData() {
        System.out.println("\n---------- FOOD LOG ----------");
        foodLogger.printAll("No food entries yet.");

        System.out.println("\n-------- EXERCISE LOG --------");
        workoutLogger.printAll("No exercise entries yet.");

        System.out.println("\n------- CALORIES BURNED ------");
        exerciseLogger.printAll("No burn data yet.");
    }
    static String today() {
        return java.time.LocalDate.now().toString();
    }
}