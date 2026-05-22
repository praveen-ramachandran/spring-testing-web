package com.example.testingweb;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GreetingController.class)
public class EmployeeMockTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private GreetingService service;

	/**
	 * Verify whether the employee servide is returning http 200 as response
	 */
	@Test
	public void employeeService() throws Exception {
		this.mockMvc.perform(get("/getAllEmployees")).andDo(print()).andExpect(status().isOk())
				.andExpect(content().string(containsString("Employye 1")));
	}

	/**
	 * Verify whether the employee details servide for employee id 12345 is returning http 404 as response
	 */
	@Test
	public void employeeDetailsService() throws Exception {
		this.mockMvc.perform(get("/getEmployeeDetails/12345")).andDo(print()).andExpect(status().isNotFound())
				.andExpect(content().string(containsString("Employye 1 details")));
	}
}
