public class Main {

    public static void main(String[] args) {

        Book book = new Book("Odyssey", "Homer", "Poem", 582, "Norton", "Test");
        Chapter chapter = new Chapter("The Boy and the Goddess", "105-119", "Summary: Test");
        Chapter chapter2 = new Chapter("The Boy", "125-1133", "Summary: Test2");
        Chapter chapter3 = new Chapter("the Goddess", "1235-1219", "Summary: Test3");

        book.addChapter(chapter);
        book.addChapter(chapter2);
        book.addChapter(chapter3);

        System.out.println(
            "\nName: " + book.getName() +
            "\nAuthor: " + book.getAuthor() + 
            "\nGenre: " + book.getGenre() + 
            "\nPages: " + book.getNumberOfPages() + 
            "\nPublisher: " + book.getPublisher() + 
            "\nOpinion: " + book.getOpinion() +
            "\n"
        );


        for (int i = 0; i < book.getChapterSize(); i++) {
            Chapter currentChapter = book.getChapter(i);
            if (currentChapter != null) {
                System.out.println(currentChapter + "\n");
            }
        }
    }
}

