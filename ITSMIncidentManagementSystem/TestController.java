package com.shiva.ITSMIncidentManagementSystem;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class TestController {

	public TestController() {
		// ctrl+shift+T
		System.out.println("TestController constructor");
	}

	@RequestMapping("/test")
	public String firstHandler() {
		return "Started pratcing spring !!!!!!!!";
	}
}
