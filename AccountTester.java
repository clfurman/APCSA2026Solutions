void main() {
    String name = IO.readln("enter requested name");
    Account a = new Account(name);
    IO.println(a);
    String shorter = a.getShortenedName();
    IO.println(shorter);
}