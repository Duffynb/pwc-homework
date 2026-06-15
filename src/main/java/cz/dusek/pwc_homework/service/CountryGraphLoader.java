package cz.dusek.pwc_homework.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import tools.jackson.databind.ObjectMapper;

import cz.dusek.pwc_homework.graph.BorderGraph;
import cz.dusek.pwc_homework.model.CountryRecord;
import jakarta.annotation.PostConstruct;

@Component
public class CountryGraphLoader {

	private final RestClient restClient;
	private final ObjectMapper objectMapper;
	private final String countriesDataUrl;
	private BorderGraph borderGraph;

	public CountryGraphLoader(RestClient restClient, ObjectMapper objectMapper,
			@Value("${countries.data.url}") String countriesDataUrl) {
		this.restClient = restClient;
		this.objectMapper = objectMapper;
		this.countriesDataUrl = countriesDataUrl;
	}

	@PostConstruct
	void load() {
		this.borderGraph = loadFromUrl(countriesDataUrl);
	}

	public BorderGraph getBorderGraph() {
		return borderGraph;
	}

	public BorderGraph loadFromUrl(String url) {
		try {
			String json = restClient.get()
					.uri(url)
					.retrieve()
					.body(String.class);
			if (json == null || json.isBlank()) {
				throw new IllegalStateException("Failed to load country data from " + url);
			}
			CountryRecord[] countries = objectMapper.readValue(json, CountryRecord[].class);
			if (countries.length == 0) {
				throw new IllegalStateException("Failed to load country data from " + url);
			}
			return BorderGraph.fromCountries(Arrays.asList(countries));
		}
		catch (IllegalStateException exception) {
			throw exception;
		}
		catch (Exception exception) {
			throw new IllegalStateException("Failed to load country data from " + url, exception);
		}
	}

	public BorderGraph loadFromRecords(List<CountryRecord> countries) {
		return BorderGraph.fromCountries(countries);
	}

}
