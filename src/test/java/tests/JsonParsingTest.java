package tests;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Request;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class JsonParsingTest {
    private final ClassLoader cl = JsonParsingTest.class.getClassLoader();
    private static final JsonFactory jsonFactory = new JsonFactory();

    @DisplayName("Проверка Json-файла")
    @Test
    void jsonFileParsingTest() throws Exception {
        try (JsonParser parser = jsonFactory.createParser(
                cl.getResourceAsStream("request.json"))) {
            ObjectMapper objectMapper = new ObjectMapper();
            Request request = objectMapper.readValue(parser, Request.class);

            assertNotNull(request);
            assertEquals("TST-1",request.getNumber());
            assertEquals("Test name",request.getName());
            assertEquals("Канбан",request.getAreaTemplateType());
            assertEquals("default",request.getDomain());
            assertEquals("area_template",request.getType());

            List<Request.EntityTypesStatusModels> entityTypesStatusModels = request.getEntityTypesStatusModels();
            Request.EntityTypesStatusModels firstStatusModel = entityTypesStatusModels.get(0);
            Request.EntityTypesStatusModels secondStatusModel = entityTypesStatusModels.get(1);
            assertEquals("epic", firstStatusModel.getEntityType());
            assertEquals("story", secondStatusModel.getEntityType());
            assertEquals("epicStatusModel",firstStatusModel.getStatusModel());
            assertEquals("storyStatusModel",secondStatusModel.getStatusModel());
            }



        }
    }
