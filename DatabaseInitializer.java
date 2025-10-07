package util;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {
    
    public static void initializeDatabase() {
        String[] createTables = {
            // Users table
            "CREATE TABLE IF NOT EXISTS users (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "username VARCHAR(50) UNIQUE NOT NULL," +
            "email VARCHAR(100) UNIQUE NOT NULL," +
            "password_hash VARCHAR(255) NOT NULL," +
            "salt VARCHAR(255) NOT NULL," +
            "role VARCHAR(20) DEFAULT 'USER'," +
            "created_at DATETIME DEFAULT CURRENT_TIMESTAMP)",
            
            // Quizzes table
            "CREATE TABLE IF NOT EXISTS quizzes (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "title VARCHAR(255) NOT NULL," +
            "description TEXT," +
            "category VARCHAR(100)," +
            "difficulty_level VARCHAR(20)," +
            "time_limit INTEGER DEFAULT 0," +
            "created_by INTEGER," +
            "created_at DATETIME DEFAULT CURRENT_TIMESTAMP," +
            "FOREIGN KEY (created_by) REFERENCES users(id))",
            
            // Questions table
            "CREATE TABLE IF NOT EXISTS questions (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "quiz_id INTEGER NOT NULL," +
            "question_text TEXT NOT NULL," +
            "question_type VARCHAR(20) DEFAULT 'MULTIPLE_CHOICE'," +
            "points INTEGER DEFAULT 1," +
            "FOREIGN KEY (quiz_id) REFERENCES quizzes(id) ON DELETE CASCADE)",
            
            // Options table
            "CREATE TABLE IF NOT EXISTS options (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "question_id INTEGER NOT NULL," +
            "option_text TEXT NOT NULL," +
            "is_correct BOOLEAN DEFAULT FALSE," +
            "FOREIGN KEY (question_id) REFERENCES questions(id) ON DELETE CASCADE)",
            
            // Quiz attempts table
            "CREATE TABLE IF NOT EXISTS quiz_attempts (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "user_id INTEGER NOT NULL," +
            "quiz_id INTEGER NOT NULL," +
            "score INTEGER DEFAULT 0," +
            "total_questions INTEGER DEFAULT 0," +
            "start_time DATETIME DEFAULT CURRENT_TIMESTAMP," +
            "end_time DATETIME," +
            "time_taken INTEGER DEFAULT 0," +
            "FOREIGN KEY (user_id) REFERENCES users(id)," +
            "FOREIGN KEY (quiz_id) REFERENCES quizzes(id))",
            
            // User answers table
            "CREATE TABLE IF NOT EXISTS user_answers (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "attempt_id INTEGER NOT NULL," +
            "question_id INTEGER NOT NULL," +
            "selected_option_id INTEGER," +
            "is_correct BOOLEAN DEFAULT FALSE," +
            "FOREIGN KEY (attempt_id) REFERENCES quiz_attempts(id) ON DELETE CASCADE," +
            "FOREIGN KEY (question_id) REFERENCES questions(id)," +
            "FOREIGN KEY (selected_option_id) REFERENCES options(id))"
        };
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            for (String sql : createTables) {
                stmt.execute(sql);
            }
            
            System.out.println("Database initialized successfully!");
            
        } catch (Exception e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }
}