package cz.dusek.pwc_homework.graph;

import java.util.List;

import cz.dusek.pwc_homework.model.CountryRecord;

public final class BorderGraphTestHelper {

	private BorderGraphTestHelper() {
	}

	public static BorderGraph sampleGraph() {
		return BorderGraph.fromCountries(sampleCountries());
	}

	public static List<CountryRecord> sampleCountries() {
		return List.of(
				new CountryRecord("CZE", List.of("AUT", "DEU", "POL", "SVK")),
				new CountryRecord("AUT", List.of("CZE", "DEU", "HUN", "ITA", "SVK", "SVN", "CHE")),
				new CountryRecord("ITA", List.of("AUT", "FRA", "SVN", "CHE")),
				new CountryRecord("DEU", List.of("CZE", "AUT", "POL")),
				new CountryRecord("POL", List.of("CZE", "DEU")),
				new CountryRecord("SVK", List.of("CZE", "AUT")),
				new CountryRecord("USA", List.of("CAN", "MEX")),
				new CountryRecord("CAN", List.of("USA")),
				new CountryRecord("ISL", List.of()));
	}

}
