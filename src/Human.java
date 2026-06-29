import java.util.Arrays;

public class Human {
    private String secret;
    private String[] news;
    private String[] experience;
    private String gossip;

    private String getSecret() {
        return secret;
    }

    String getGossip() {
        return gossip;
    }

    protected String getExperience() {
        return Arrays.toString(experience);
    }

    public String getNews() {
        return Arrays.toString(news);
    }
}