package dev.bright.realestate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.Getter;

import java.math.BigDecimal;

public record House(
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "R#.##")
        @JsonView(Views.Summary.class)
        BigDecimal price,
        @JsonView(Views.Public.class)
        int area,
        @JsonView(Views.Summary.class)
        int bedrooms,
        @JsonView(Views.Summary.class)
        int bathrooms,
        @JsonView(Views.Public.class)
        int stories,
        @JsonView(Views.Public.class)
        @JsonProperty(value = "mainroad")
        String mainRoad,
        @JsonView(Views.Public.class)
        String guestroom,
        @JsonView(Views.Public.class)
        String basement,
        @JsonProperty(value = "hotwaterheating")
        @JsonView(Views.Public.class)
        String hotWaterHeating,
        @JsonProperty(value = "airconditioning")
        @JsonView(Views.Public.class)
        String airConditioning,
        @JsonView(Views.Admin.class)
        int parking,
        @JsonProperty(value = "prefarea")
        @JsonView(Views.Internal.class)
        String prefArea,
        @JsonProperty(value = "furnishingstatus")
        @JsonView(Views.Internal.class)
        FurnishingStatus furnishingStatus) {
    public enum FurnishingStatus {
        UNFURNISHED("unfurnished"),
        FURNISHED("furnished"),
        SEMI_FURNISHED("semi-furnished");

        FurnishingStatus(String s) {
            this.value = s;
        }
        @Getter
        @JsonValue
        final String value;
    }
}
