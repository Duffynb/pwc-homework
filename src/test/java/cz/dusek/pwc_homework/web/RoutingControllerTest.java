package cz.dusek.pwc_homework.web;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import cz.dusek.pwc_homework.graph.BorderGraphTestHelper;
import cz.dusek.pwc_homework.service.CountryGraphLoader;

@SpringBootTest
class RoutingControllerTest {

	@Autowired
	private WebApplicationContext webApplicationContext;

	@MockitoBean
	private CountryGraphLoader countryGraphLoader;

	private MockMvc mockMvc;

	@BeforeEach
	void setUp() throws Exception {
		when(countryGraphLoader.getBorderGraph()).thenReturn(BorderGraphTestHelper.sampleGraph());
		mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
	}

	@Test
	void returnsRouteForValidRequest() throws Exception {
		mockMvc.perform(get("/routing/CZE/ITA"))
				.andExpect(status().isOk())
				.andExpect(content().json("{\"route\":[\"CZE\",\"AUT\",\"ITA\"]}"));
	}

	@Test
	void returnsBadRequestWhenRouteDoesNotExist() throws Exception {
		mockMvc.perform(get("/routing/CZE/ISL"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.error").value("No land route found from CZE to ISL"));
	}

}
