
package com.example.anotherone;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping 

public class security {
	@GetMapping("/getmsg")
	public String sayhii() {
		return "successfull";
	}

	

}