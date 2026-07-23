import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {
    static final ObjectMapper MAPPER = new ObjectMapper();

    public static void main(String[] args) {
        String json = "{\"id\": 2, \"name\": \"faye\", \"email\": {\"email\": \"faye@reqres.in\"}}";

        try {
            User user = MAPPER.readValue(json, User.class);
            System.out.println(user.getId());
            System.out.println(user.getName());
            System.out.println(user.getEmail());
        } catch (JsonProcessingException e) {
            System.out.println("Ошибка парсинга: " + e.getOriginalMessage());
        }

    }
}



