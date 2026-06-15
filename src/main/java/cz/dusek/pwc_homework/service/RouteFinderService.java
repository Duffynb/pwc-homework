package cz.dusek.pwc_homework.service;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import cz.dusek.pwc_homework.exception.RouteNotFoundException;
import cz.dusek.pwc_homework.graph.BorderGraph;
import cz.dusek.pwc_homework.model.RouteResponse;

@Service
public class RouteFinderService {

	private final CountryGraphLoader countryGraphLoader;

	public RouteFinderService(CountryGraphLoader countryGraphLoader) {
		this.countryGraphLoader = countryGraphLoader;
	}

	public RouteResponse findRoute(String origin, String destination) {
		String from = normalize(origin);
		String to = normalize(destination);
		BorderGraph graph = countryGraphLoader.getBorderGraph();

		if (!graph.contains(from) || !graph.contains(to)) {
			throw new RouteNotFoundException("Unknown country code");
		}
		if (from.equals(to)) {
			return new RouteResponse(List.of(from));
		}

		List<String> route = breadthFirstSearch(graph, from, to);
		if (route == null) {
			throw new RouteNotFoundException("No land route found from " + from + " to " + to);
		}
		return new RouteResponse(route);
	}

	private static String normalize(String cca3) {
		return cca3.toUpperCase();
	}

	private static List<String> breadthFirstSearch(BorderGraph graph, String origin, String destination) {
		Deque<String> queue = new ArrayDeque<>();
		Map<String, String> previous = new HashMap<>();
		Set<String> visited = new HashSet<>();

		queue.add(origin);
		visited.add(origin);
		previous.put(origin, null);

		while (!queue.isEmpty()) {
			String current = queue.removeFirst();
			if (current.equals(destination)) {
				return reconstructPath(previous, destination);
			}
			for (String neighbor : graph.neighbors(current)) {
				if (visited.add(neighbor)) {
					previous.put(neighbor, current);
					queue.addLast(neighbor);
				}
			}
		}

		return null;
	}

	private static List<String> reconstructPath(Map<String, String> previous, String destination) {
		List<String> path = new ArrayList<>();
		String current = destination;
		while (current != null) {
			path.add(0, current);
			current = previous.get(current);
		}
		return path;
	}

}
