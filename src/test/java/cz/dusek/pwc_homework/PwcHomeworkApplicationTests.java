package cz.dusek.pwc_homework;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import cz.dusek.pwc_homework.graph.BorderGraphTestHelper;
import cz.dusek.pwc_homework.service.CountryGraphLoader;

@SpringBootTest
class PwcHomeworkApplicationTests {

	@MockitoBean
	private CountryGraphLoader countryGraphLoader;

	@BeforeEach
	void setUp() throws Exception {
		when(countryGraphLoader.getBorderGraph()).thenReturn(BorderGraphTestHelper.sampleGraph());
	}

	@Test
	void contextLoads() {
	}

}
