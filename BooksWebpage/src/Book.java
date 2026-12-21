import java.util.ArrayList;

public class Book {
    private String name;
    private String author;
    private String genre;
    private int numberOfPages;
    private String publisher;
    private String opinion;

    private ArrayList<Chapter> chapter = new ArrayList<Chapter>();


    public Book(String name, String author, String genre, int numberOfPages, String publisher, String opinion) {
        this.name = name;
        this.author = author;
        this.genre = genre;
        this.numberOfPages = numberOfPages;
        this.publisher = publisher;
        this.opinion = opinion;
    }


    public void addChapter(Chapter newChapter) {
        chapter.add(newChapter);
    }

    public void printChapters() {
        for (Chapter c : chapter) {
            System.out.println(c.getName());
        }
    }

    public Chapter getChapter(int i) {

        if (i >= 0 && i <= chapter.size() - 1) {
            return chapter.get(i);
        }

        return null;
    }

    public int getChapterSize() {
        return chapter.size();
    }

    public String getChapterSummary(Chapter chapter) {
        return chapter.getChapterString();
    }

    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getAuthor() {
        return author;
    }


    public void setAuthor(String author) {
        this.author = author;
    }


    public String getGenre() {
        return genre;
    }


    public void setGenre(String genre) {
        this.genre = genre;
    }


    public int getNumberOfPages() {
        return numberOfPages;
    }


    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }


    public String getPublisher() {
        return publisher;
    }


    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }


    public String getOpinion() {
        return opinion;
    }


    public void setOpinion(String opinion) {
        this.opinion = opinion;
    }

    
}
