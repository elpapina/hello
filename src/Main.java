import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {
    static final ObjectMapper MAPPER = new ObjectMapper();

    public static void main(String[] args) {
        String json = "{\"data\":{\"id\":2,\"email\":\"a@b.com\"},"
                + "\"support\":{\"url\":\"https://...\",\"text\":\"To keep...\"}}";

        try {
            JsonNode root = MAPPER.readTree(json);

            int id = root.get("data").get("id").asInt();
            String email = root.get("data").get("email").asText();
            String url = root.get("support").get("url").asText();

            System.out.println("id = " + id + ", email = " + email + ", url = " + url);
        } catch (Exception e) {
            System.out.println("Ошибка при разборе JSON: " + e.getMessage());
        }
    }
}