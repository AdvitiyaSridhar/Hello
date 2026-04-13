public class uc6 {
    public static void main(String[] args) {
        // Sample Code for HelloApp UC6:
        StringBuilder nameBuilder = new StringBuilder();

        for (String name : args) {
            // Adds the name and a comma/space every time
            nameBuilder.append(name).append(", ");
        }

        String name = "World"; // Default if no args
        
        if (nameBuilder.length() > 0) {
            // Remove the last ", " (which is 2 characters long)
            name = nameBuilder.substring(0, nameBuilder.length() - 2);
        }

        System.out.println("Hello, " + name + "!");
    }
}
