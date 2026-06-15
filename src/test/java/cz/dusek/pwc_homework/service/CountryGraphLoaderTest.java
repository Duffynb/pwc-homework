package cz.dusek.pwc_homework.service;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;

import cz.dusek.pwc_homework.graph.BorderGraph;
import cz.dusek.pwc_homework.graph.BorderGraphTestHelper;
import tools.jackson.databind.ObjectMapper;

class CountryGraphLoaderTest {

	@Test
	void buildsBidirectionalBorderGraphFromRecords() throws Exception {
		CountryGraphLoader loader = new CountryGraphLoader(RestClient.builder().build(), new ObjectMapper(), "unused");

		BorderGraph graph = loader.loadFromRecords(BorderGraphTestHelper.sampleCountries());

		assertThat(graph.contains("CZE")).isTrue();
		assertThat(graph.neighbors("CZE")).contains("AUT");
		assertThat(graph.neighbors("AUT")).contains("CZE");
	}

}
