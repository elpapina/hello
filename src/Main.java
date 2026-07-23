import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {
    static final ObjectMapper MAPPER = new ObjectMapper();

    public static void main(String[] args)  {
        String json2 = buildRequestBody("Elvira", "QA Engineer");
        System.out.println(json2);
    }
    public static String buildRequestBody (String name, String job) {
        CreateUserRequest request = new CreateUserRequest(name, job);

        try {
            return MAPPER.writeValueAsString(request);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Ошибка при сериализации", e);
        }
    }
}



