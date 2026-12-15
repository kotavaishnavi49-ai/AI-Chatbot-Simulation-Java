import java.util.Random;
import java.util.Scanner;

public class Chatbot {

    private static final Random random = new Random();
    private String userName = "";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Chatbot bot = new Chatbot();

        System.out.println("================================");
        System.out.println("    WELCOME TO JAVABOT");
        System.out.println("================================");
        System.out.println("Bot: Hello! I am JavaBot.");
        System.out.println("Bot: Let's have a friendly chat.");
        System.out.println("Bot: Type bye to exit.");
        System.out.println();

        while (true) {
            System.out.print("You: ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Bot: Please say something.");
                continue;
            }

            if (bot.isExit(input)) {
                System.out.println(
                    "Bot: Goodbye! It was nice talking to you."
                );
                break;
            }

            System.out.println("Bot: " + bot.getResponse(input));
        }

        scanner.close();
    }

    public String getResponse(String input) {
        String message = input.toLowerCase().trim();
        message = message.replaceAll("\\s+", " ");

        // Remember the user's name
        if (message.startsWith("my name is ")
                || message.startsWith("i am ")
                || message.startsWith("i'm ")
                || message.startsWith("call me ")) {

            String name = input.trim();

            if (message.startsWith("my name is ")) {
                name = input.substring(11).trim();
            } else if (message.startsWith("i am ")) {
                name = input.substring(5).trim();
            } else if (message.startsWith("i'm ")) {
                name = input.substring(4).trim();
            } else if (message.startsWith("call me ")) {
                name = input.substring(8).trim();
            }

            name = name.replaceAll("[.!?]+$", "").trim();

            if (!name.isEmpty()) {
                userName = name;
                return "Nice to meet you, " + userName
                    + "! I am glad we can chat.";
            }
        }

        if (message.contains("what is my name")
                || message.contains("do you remember my name")) {
            if (userName.isEmpty()) {
                return "You have not told me your name yet. "
                    + "Say: my name is Rahul.";
            }
            return "Your name is " + userName + ".";
        }

        // Greetings
        if (isGreeting(message)) {
            return randomReply(
                "Hello! How are you doing?",
                "Hey there! How is your day going?",
                "Hiii! Nice to talk to you.",
                "Hey! What are you doing?",
                "Hello! What is up?"
            );
        }

        if (message.contains("good morning")) {
            return "Good morning! Did you sleep well?";
        }

        if (message.contains("good afternoon")) {
            return "Good afternoon! How is your day going?";
        }

        if (message.contains("good evening")) {
            return "Good evening! How was your day?";
        }

        // Name and introduction
        if (message.contains("your name")
                || message.contains("who are you")) {
            return "My name is JavaBot. What should I call you?";
        }

        // Casual conversation
        if (message.contains("how are you")
                || message.contains("how r u")
                || message.contains("how are u")
                || message.contains("how are you doing")) {
            return randomReply(
                "I am doing well, thanks for asking! How about you?",
                "I am good! It is nice chatting with you.",
                "I am doing great. How has your day been?"
            );
        }

        if (message.contains("i am fine")
                || message.contains("i'm fine")
                || message.contains("im fine")
                || message.contains("i am good")
                || message.contains("i'm good")
                || message.contains("im good")) {
            return "That is good to hear! What are you up to?";
        }

        if (message.contains("i am bored")
                || message.contains("i'm bored")
                || message.contains("im bored")
                || message.contains("feeling bored")) {
            return randomReply(
                "Let's chat then. What do you do for fun?",
                "Want to talk about movies, music or hobbies?",
                "What is on your mind today?"
            );
        }

        if (message.contains("i am sad")
                || message.contains("i'm sad")
                || message.contains("feeling sad")) {
            return "I am sorry to hear that. Would you like to talk about it?";
        }

        if (message.contains("i am happy")
                || message.contains("i'm happy")
                || message.contains("feeling happy")) {
            return "That is wonderful! What made you happy?";
        }

        if (message.contains("what are you doing")
                || message.contains("what r u doing")) {
            return "I am chatting with you. What about you?";
        }

        if (message.contains("how was your day")
                || message.contains("how is your day")) {
            return "My day is going well. How has yours been?";
        }

        if (message.contains("tell me a joke")
                || message.equals("joke")) {
            return "Why do programmers prefer dark mode? "
                + "Because light attracts bugs!";
        }

        if (message.contains("thank you")
                || message.contains("thanks")
                || message.equals("thx")) {
            return "You are welcome! What else would you like to talk about?";
        }

        if (message.contains("good night")
                || message.equals("goodnight")) {
            return "Good night! Have a peaceful sleep.";
        }

        if (message.contains("talk to me")
                || message.contains("can we talk")
                || message.contains("let's talk")) {
            return "Of course! What would you like to talk about?";
        }

        if (message.contains("sorry")) {
            return "No worries. It is completely okay.";
        }

        // Default responses
        return randomReply(
            "Really? Tell me more about that.",
            "That sounds interesting. What happened next?",
            "I am listening. Go on.",
            "Oh, really? Tell me more.",
            "Interesting! What else is on your mind?"
        );
    }

    private boolean isGreeting(String message) {
        String[] greetings = {
            "hi", "hii", "hiii", "hiiii",
            "hello", "helloo", "hellooo",
            "hey", "heyy", "heyyy",
            "helo", "hiya", "howdy", "yo"
        };

        // Exact greeting matches
        for (String greeting : greetings) {
            if (message.equals(greeting)
                    || message.equals(greeting + "!")
                    || message.equals(greeting + ".")) {
                return true;
            }
        }

        // Greetings followed by punctuation or text
        String cleaned = message.replaceAll("[!.,?]+$", "").trim();

        for (String greeting : greetings) {
            if (cleaned.startsWith(greeting + " ")) {
                return true;
            }
        }

        return false;
    }

    private String randomReply(String... replies) {
        return replies[random.nextInt(replies.length)];
    }

    private boolean isExit(String input) {
        String message = input.toLowerCase().trim();

        return message.equals("bye")
            || message.equals("goodbye")
            || message.equals("exit")
            || message.equals("quit");
    }
}
