public class UC5{
    public static void main(String[] args) {
        StringBuilder names = new StringBuilder();

        if (args.length == 0) {
            names.append("World");
        } else {
           
            for (String s : args) {
                
                if (names.length() > 0) {
                    names.append(", ");
                }
                names.append(s);
            }
        }

        System.out.println("Hello, " + names.toString() + "!");
    }
}