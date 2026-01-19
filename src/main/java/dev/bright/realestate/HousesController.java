package dev.bright.realestate;

import com.fasterxml.jackson.annotation.JsonView;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/houses")
@Slf4j
@RequiredArgsConstructor
public class HousesController {
    private final DataLoader dataLoader;

    @GetMapping("/summary")
    @JsonView(Views.Summary.class)
    public List<House> getSummary() {
        log.info("Getting houses summary data");
        return dataLoader.getHouses();
    }

    @GetMapping("/public")
    @JsonView(Views.Public.class)
    public List<House> getPublic() {
        log.info("Getting houses public data");
        return dataLoader.getHouses();
    }

    @GetMapping("/internal")
    @JsonView(Views.Internal.class)
    public List<House> getInternal() {
        log.info("Getting houses internal data");
        return dataLoader.getHouses();
    }

    @GetMapping("/admin")
    @JsonView(Views.Admin.class)
    public List<House> getAdmin() {
        log.info("Getting houses admin data");
        return dataLoader.getHouses();
    }
}
