package multicurrency.com.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;

import multicurrency.com.forex.api.ForexApiUtil;
import multicurrency.com.service.ForexService;

@RestController
@RequestMapping("/forex")
@CrossOrigin
public class ForexController {
	@Autowired
	ForexApiUtil util;
	
	@Autowired
	ForexService forexService;
	/*
	 
		  String apiUrl = "https://open.er-api.com/v6/latest/" + base; RestTemplate
		  restTemplate = new RestTemplate(); 
		  try { 
			  Map<?,?> response = restTemplate.getForObject(apiUrl, Map.class); 
		  return ResponseEntity.ok(response); 
		  } catch (Exception e) { 
			  return
		  ResponseEntity.status(500).body("Error fetching exchange rates"); 
			  }
	 */
	private final ObjectMapper objectMapper = new ObjectMapper();

	@GetMapping("/rates")
	public ResponseEntity<?> getExchangeRates(@RequestParam(defaultValue = "USD") String base) {
		// Example API endpoint (replace with your preferred provider and API key)
		System.out.println("Base currency: " + base);
		//util.getLiveForextRatesBasedOnBaseCurrency(base);
		ResponseEntity<?> returnType = null;

		String apiUrl = "https://open.er-api.com/v6/latest/" + base;
		RestTemplate restTemplate = new RestTemplate();
		try {
			Map<?, ?> response = restTemplate.getForObject(apiUrl, Map.class);
			String jsonString = objectMapper.writeValueAsString(response);

			// Log or use the JSON string if needed
			System.out.println("JSON String: " + jsonString);
			forexService.insertBaseCurrencyResponse(jsonString,base);
			return ResponseEntity.ok(response);
		} catch (Exception e) {
			return ResponseEntity.status(500).body("Error fetching exchange rates");
		}
	}
}