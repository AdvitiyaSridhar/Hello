public class uc7 {
    public static void main(String[] args) {
        // Sample Code for HelloApp UC 4C:
        
        // 1. Set a default value
        String names = "World";

        // 2. Check if command-line arguments exist
        if (args.length > 0) {
            // 3. String.join() automatically adds ", " between every element
            //    but NOT at the end. Much simpler!
            names = String.join(", ", args);
        }

        System.out.println("Hello, " + names + "!");
    }
    
}
