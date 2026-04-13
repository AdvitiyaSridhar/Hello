public class uc5 {
    public static void main(String[] args) {
        // Sample Code for HelloApp UC5:
        StringBuilder nameBuilder = new StringBuilder();
        boolean first = true;

        for (String name : args) {
            if (!first) {
                nameBuilder.append(", ");
            }
            nameBuilder.append(name);
            first = false;
        }

        // To see the result, you can print it:
        String result = nameBuilder.toString();
        System.out.println("Hello, " + (result.isEmpty() ? "World" : result) + "!");
    }
    
}
