import com.fasterxml.jackson.databind.ObjectMapper;
import models.Employee;
import org.junit.jupiter.api.Test;

import java.io.InputStream;

import static org.assertj.core.api.Assertions.assertThat;

public class JsonParsingTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void parseJsonTest() throws Exception {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("employee.json")) {
            Employee employee = objectMapper.readValue(is, Employee.class);

            assertThat(employee.name).isEqualTo("Nikita");
            assertThat(employee.age).isEqualTo(24);
            assertThat(employee.skills).containsExactly("Java", "Selenide", "SQL");
            assertThat(employee.department.name).isEqualTo("QA");
            assertThat(employee.department.floor).isEqualTo(5);
        }
    }
}