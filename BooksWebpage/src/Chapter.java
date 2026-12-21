public class Chapter {
    private String name;
    private String pages;
    private String summary;


    public Chapter(String name, String pages, String summary) {
        this.name = name;
        this.pages = pages;
        this.summary = summary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPages() {
        return pages;
    }

    public void setPages(String pages) {
        this.pages = pages;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Name: ").append(getName())
        .append("\nPages: ").append(getPages())
        .append("\nSummary: ").append(getSummary());

        return sb.toString();
    }
}
