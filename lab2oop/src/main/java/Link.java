public class Link {
    private String title;
    private long pageid;
    public Link() {
    }

    public String getTitle() {
        return title;
    }
    public long getPageid() {
        return pageid;
    }
    @Override
    public String toString() {
        return title;
    }
}