public class uc4 {
    public static void main(String[] args) {
        StringBuilder namBuilder = new StringBuilder();

        for (int i = 0; i < args.length; i++) {
            namBuilder.append(args[i]);
            
            // Add a comma and space only between elements
            if (i < args.length - 1) {
                namBuilder.append(", ");
            }
        }

        // Convert to string once the loop is done
        String name = namBuilder.toString();
        
        // Optional: Print the result to see if it works
        System.out.println("Names: " + name);
    }
}
