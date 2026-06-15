package cz.dusek.pwc_homework.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CountryRecord(String cca3, List<String> borders) {
}
