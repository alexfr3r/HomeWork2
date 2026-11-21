package practiceStatic;

public class LibaryTest {
    public static void main(String[] args) {
        Libary libary = new Libary();
        //libary.setAuthor("Pushkin");
        //System.out.println(libary.author);
        libary.setBookTitle("War is over");
        libary.year = 2025;
        libary.author = "pushkin";
        libary.category = "Roman";
        System.out.println(libary.getBookTitle());
        System.out.println(libary.getAuthor());
        System.out.println(libary.getYear());
        System.out.println(libary.getCategory());
        System.out.println(libary.author);
        System.out.println(libary.year);
        System.out.println(libary.category);
        //System.out.println(libary.bookTitle);
    }
}
