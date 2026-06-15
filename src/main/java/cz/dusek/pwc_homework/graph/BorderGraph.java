package cz.dusek.pwc_homework.graph;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import cz.dusek.pwc_homework.model.CountryRecord;

public final class BorderGraph {

	private final Map<String, Set<String>> adjacency;
	private final Set<String> countries;

	private BorderGraph(Map<String, Set<String>> adjacency, Set<String> countries) {
		this.adjacency = adjacency;
		this.countries = countries;
	}

	public static BorderGraph fromCountries(List<CountryRecord> countryRecords) {
		Map<String, Set<String>> adjacency = new HashMap<>();

		for (CountryRecord country : countryRecords) {
			if (country.cca3() == null) {
				continue;
			}
			String cca3 = country.cca3().toUpperCase();
			adjacency.computeIfAbsent(cca3, key -> new HashSet<>());
			if (country.borders() == null) {
				continue;
			}
			for (String border : country.borders()) {
				if (border == null) {
					continue;
				}
				String neighbor = border.toUpperCase();
				adjacency.computeIfAbsent(cca3, key -> new HashSet<>()).add(neighbor);
				adjacency.computeIfAbsent(neighbor, key -> new HashSet<>()).add(cca3);
			}
		}

		Map<String, Set<String>> immutableAdjacency = new HashMap<>();
		for (Map.Entry<String, Set<String>> entry : adjacency.entrySet()) {
			immutableAdjacency.put(entry.getKey(), Set.copyOf(entry.getValue()));
		}

		return new BorderGraph(Map.copyOf(immutableAdjacency), Set.copyOf(immutableAdjacency.keySet()));
	}

	public boolean contains(String cca3) {
		return countries.contains(cca3);
	}

	public Set<String> neighbors(String cca3) {
		return adjacency.getOrDefault(cca3, Set.of());
	}

}
