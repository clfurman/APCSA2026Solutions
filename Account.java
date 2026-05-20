public class Account {
    private String username;

    public Account(String requestedName) {
        int num = 1;
        int len = requestedName.length();

        while(!isAvailable(requestedName)) {
            requestedName = requestedName.substring(0, len) + num;
            num++;
        }
        username = requestedName;
    }

    public String getShortenedName() {
        String shorter = username;

        while(shorter.indexOf("-") != -1) {
            int index = shorter.indexOf("-");
            String first = shorter.substring (0, index - 1);
            String last = shorter.substring (index + 1);
            shorter = first + last;
        }
        return shorter;
    }

    private static boolean isAvailable(String requestedName) {
        String ans = IO.readln("enter true or false");
        return (Boolean.parseBoolean(ans));
    }

    public String toString() {
        return username;
    }
} 