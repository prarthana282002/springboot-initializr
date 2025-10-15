package com.airline.airline_management.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/airline")
public class Controller {

	@PutMapping("/flightOperation")
	public String flight_Operation() {

		return "Fly the aircraft safely...";
	}

	@GetMapping("/GetAllflights")
	public String Get_All_flights() {

		return "All flights...";
	}

	@GetMapping("/GetflightbyID")
	public String Get_flight_by_ID() {

		return "flight_by_ID...";
	}

	@PutMapping("/updateflight")
	public String Update_flight() {

		return "Update_flight...";
	}

	@DeleteMapping("/deleteflight")
	public String delete_flight() {

		return "cancle flight...";
	}

	@GetMapping("/book_flight")
	public String book_flight() {

		return "book flight...";
	}

	@GetMapping("/booking_ID")
	public String booking_ID() {

		return "booking detils...";
	}

	@PostMapping("/create_flight")
	public String create_flight() {

		return "create flight...";
	}
	@RequestMapping(value = "/Check", method = RequestMethod.POST)
	public String Get_All_Booking() {
		
		return "check all booking...";
	}
	@RequestMapping(value = "/Search",method = RequestMethod.POST)
	public String Search_flight() {
		
		return "Search flight...";
	}

}
