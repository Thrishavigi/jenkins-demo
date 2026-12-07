package com.example.jenkins_demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GreetingControllerTest {

	@Test
	void testHello() {
		GreetingController controller = new GreetingController();

		assertEquals("Hello, Jenkins 123!",
			controller.hello());
	}
}