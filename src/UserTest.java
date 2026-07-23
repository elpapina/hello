import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;
import static org.testng.AssertJUnit.assertNotNull;

class UserTest {
    @Test
    public void testCreateUser() throws Exception {

        String requestJson = "{\"id\": 2, \"name\": \"faye\", \"email\": {\"email\": \"faye@reqres.in\"}}";

        User createdUser = Main.MAPPER.readValue(requestJson, User.class);

        assertEquals(2, createdUser.getId());
        assertEquals("faye", createdUser.getName());
        assertNotNull(createdUser.getEmail());
        assertEquals(
                "faye@reqres.in",
                createdUser.getEmailAddress()
        );
    }
}