import models.*;
import services.*;
import ui.*;
import database.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   SKILL DEVELOPMENT LEARNING APP");
        System.out.println("========================================\n");

        // Initialize database
        DatabaseManager.getInstance().initialize();

        // Seed initial data (only first time or on fresh start)
        DataSeeder seeder = new DataSeeder();
        seeder.seedData();

        // Start the application UI
        AppController appController = new AppController();
        appController.start();
    }
}