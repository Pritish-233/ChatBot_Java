package chatbot;

import java.util.Scanner;

public class ChatBot {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("🤖 Hello! I am ChatBot. Type 'bye' to exit.");
        System.out.println("----------------------------------------------");

        while (true) {
            System.out.print("You: ");
            String userInput = scanner.nextLine().toLowerCase().trim();

            if (userInput.equals("bye")) {
                System.out.println("ChatBot: Goodbye! Have a great day! 👋");
                break;
            }

            String response = getResponse(userInput);
            System.out.println("ChatBot: " + response);
        }

        scanner.close();
    }

    private static String getResponse(String input) {

        if (input.contains("hi") || input.contains("hello")) {
            return "Hello there! How can I help you today?";
        } else if (input.contains("how are you")) {
            return "I'm just a bot, but I'm doing great! Thanks for asking.";
        } else if (input.contains("your name")) {
            return "I'm SimpleBot — your friendly Java chatbot!";
        } else if (input.contains("time")) {
            return "Sorry, I can't tell time yet — maybe in the next version!";
        } else if (input.contains("date")) {
            return "I don't have a calendar, but I can chat anytime!";
        } else if (input.contains("help")) {
            return "I can talk about greetings, my name, or how I feel. Try saying 'hello'!";
        } else {
            return "Hmm... I didn't understand that. Try saying 'help'!";
        }
    }
}
