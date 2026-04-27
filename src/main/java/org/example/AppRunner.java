package org.example;


import org.example.utils.DatabaseMigration;

public class AppRunner {
    public static void main(String[] args) {
//        DatabaseMigration.cleanDatabase();
        DatabaseMigration.migrate();

        ConsoleApplication app = new ConsoleApplication();
        app.run();
    }
}
