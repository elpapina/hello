import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {
    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();

        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        String json = "{\"id\": 2, \"name\": \"faye\", \"email\": {\"email\": \"faye@reqres.in\"}}";

        try {
            User user = mapper.readValue(json, User.class);
            System.out.println(user.getId());
            System.out.println(user.getName());
            System.out.println(user.getEmail());
        } catch (JsonProcessingException e) {
            System.out.println("Ошибка парсинга: " + e.getMessage());
        }

    }
}



