package cz.dusek.pwc_homework.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cz.dusek.pwc_homework.exception.RouteNotFoundException;
import cz.dusek.pwc_homework.graph.BorderGraphTestHelper;
import cz.dusek.pwc_homework.model.RouteResponse;

class RouteFinderServiceTest {

	private CountryGraphLoader countryGraphLoader;
	private RouteFinderService routeFinderService;

	@BeforeEach
	void setUp() throws Exception {
		countryGraphLoader = mock(CountryGraphLoader.class);
		when(countryGraphLoader.getBorderGraph()).thenReturn(BorderGraphTestHelper.sampleGraph());
		routeFinderService = new RouteFinderService(countryGraphLoader);
	}

	@Test
	void findsShortestLandRoute() {
		RouteResponse response = routeFinderService.findRoute("CZE", "ITA");

		assertThat(response.route()).containsExactly("CZE", "AUT", "ITA");
	}

	@Test
	void returnsSingleCountryWhenOriginEqualsDestination() {
		RouteResponse response = routeFinderService.findRoute("cze", "CZE");

		assertThat(response.route()).containsExactly("CZE");
	}

	@Test
	void throwsWhenCountryIsUnknown() {
		assertThatThrownBy(() -> routeFinderService.findRoute("CZE", "XYZ"))
				.isInstanceOf(RouteNotFoundException.class)
				.hasMessage("Unknown country code");
	}

	@Test
	void throwsWhenNoLandRouteExists() {
		assertThatThrownBy(() -> routeFinderService.findRoute("CZE", "ISL"))
				.isInstanceOf(RouteNotFoundException.class)
				.hasMessage("No land route found from CZE to ISL");
	}

}
