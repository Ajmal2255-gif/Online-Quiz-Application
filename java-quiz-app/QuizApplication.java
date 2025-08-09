import java.util.Scanner;

public class QuizApplication {
    private Scanner scanner;
    private UserDAO userDAO;
    private AdminPanel adminPanel;
    private UserDashboard userDashboard;
    
    public QuizApplication() {
        this.scanner = new Scanner(System.in);
        this.userDAO = new UserDAO();
        this.adminPanel = new AdminPanel();
        this.userDashboard = new UserDashboard();
    }
    
    public void start() {
        System.out.println("🎓 Welcome to the Online Quiz Application!");
        System.out.println("=".repeat(50));
        
        while (true) {
            showMainMenu();
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    userLogin();
                    break;
                case 2:
                    adminLogin();
                    break;
                case 3:
                    userRegistration();
                    break;
                case 4:
                    System.out.println("👋 Thank you for using Quiz Application! Goodbye!");
                    DatabaseConnection.closeConnection();
                    System.exit(0);
                    break;
                default:
                    System.out.println("❌ Invalid option! Please try again.");
            }
        }
    }
    
    private void showMainMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("🏠 MAIN MENU");
        System.out.println("=".repeat(40));
        System.out.println("1. 👤 User Login");
        System.out.println("2. 🔧 Admin Login");
        System.out.println("3. 📝 User Registration");
        System.out.println("4. 🚪 Exit");
        System.out.print("\nSelect an option: ");
    }
    
    private void userLogin() {
        System.out.println("\n👤 USER LOGIN");
        System.out.println("─".repeat(20));
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Username: ");
        String username = scanner.nextLine();
        
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        User user = userDAO.loginUser(username, password);
        
        if (user != null && user.getRole().equals("USER")) {
            System.out.println("✅ Login successful! Welcome, " + user.getUsername() + "!");
            userDashboard.showUserMenu(user);
        } else {
            System.out.println("❌ Invalid credentials or not a user account!");
        }
    }
    
    private void adminLogin() {
        System.out.println("\n🔧 ADMIN LOGIN");
        System.out.println("─".repeat(20));
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Username: ");
        String username = scanner.nextLine();
        
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        User admin = userDAO.loginUser(username, password);
        
        if (admin != null && admin.getRole().equals("ADMIN")) {
            System.out.println("✅ Admin login successful! Welcome, " + admin.getUsername() + "!");
            adminPanel.showAdminMenu(admin);
        } else {
            System.out.println("❌ Invalid admin credentials!");
        }
    }
    
    private void userRegistration() {
        System.out.println("\n📝 USER REGISTRATION");
        System.out.println("─".repeat(25));
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Username: ");
        String username = scanner.nextLine();
        
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        User newUser = new User(username, password, email, "USER");
        
        if (userDAO.registerUser(newUser)) {
            System.out.println("✅ Registration successful! You can now login.");
        } else {
            System.out.println("❌ Registration failed! Username or email might already exist.");
        }
    }
    
    private int getIntInput() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }
    
    public static void main(String[] args) {
        QuizApplication app = new QuizApplication();
        app.start();
    }
}
