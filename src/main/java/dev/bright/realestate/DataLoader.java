package dev.bright.realestate;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Component
@Getter
public class DataLoader implements CommandLineRunner {
    private final JsonMapper jsonMapper;
    private final ResourceLoader resourceLoader;
    private static final String HOUSES_JSON_PATH = "classpath:/data/houses.json";
    private List<House> houses;

    @Override
    public void run(String... args) throws Exception {
        log.info("Loading houses...");
        try {
            Resource housesJson = resourceLoader.getResource(HOUSES_JSON_PATH);
            if (!housesJson.exists()) {
                log.error("Resource does not exist {}", HOUSES_JSON_PATH);
                return;
            }
            this.houses = jsonMapper.readValue(housesJson.getInputStream(), new TypeReference<>() {});
            houses.forEach(System.out::println);
            validateSerialization(houses);
        }catch (JacksonException e) {
            log.error("Failed to load houses from {}", HOUSES_JSON_PATH);
        }
    }

    private void validateSerialization(List<House> houses) {
        try {
            String json = jsonMapper.writeValueAsString(houses.getFirst());
            log.info("Serializing first house: {}", json);
        } catch (JacksonException e) {
            log.error("Failed to serialize first house from {}", HOUSES_JSON_PATH);
        }
    }
}
