package cz.dusek.pwc_homework.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import cz.dusek.pwc_homework.model.RouteResponse;
import cz.dusek.pwc_homework.service.RouteFinderService;

@RestController
public class RoutingController {

	private final RouteFinderService routeFinderService;

	public RoutingController(RouteFinderService routeFinderService) {
		this.routeFinderService = routeFinderService;
	}

	@GetMapping("/routing/{origin}/{destination}")
	public ResponseEntity<RouteResponse> route(@PathVariable String origin, @PathVariable String destination) {
		return ResponseEntity.ok(routeFinderService.findRoute(origin, destination));
	}

}
