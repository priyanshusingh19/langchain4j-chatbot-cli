package com.gangforcode;

import com.gangforcode.service.AiService;
import com.gangforcode.service.AiServiceImpl;

import java.util.Scanner;

public class Application {

    public static void main(String[] args) {

        AiService aiService = new AiServiceImpl();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=====================================");
        System.out.println("🤖 Gemini AI Interactive Console");
        System.out.println("Type 'exit' to quit.");
        System.out.println("=====================================");

        while (true) {

            System.out.print("\nYou: ");
            String userInput = scanner.nextLine();

            if ("exit".equalsIgnoreCase(userInput.trim())) {
                System.out.println("👋 Exiting... Goodbye!");
                break;
            }

            try {
                String response = aiService.ask(userInput);

                System.out.println("\nAI: ");
                System.out.println(response);

            } catch (Exception e) {
                System.err.println("❌ Error calling Gemini:");
                e.printStackTrace();
            }
        }

        scanner.close();
    }
}
