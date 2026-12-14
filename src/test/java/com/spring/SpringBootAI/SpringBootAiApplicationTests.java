package com.spring.SpringBootAI;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SpringBootAiApplicationTests {
	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void swaggerUiAndOpenApiDescribeMultipartFileUpload() throws Exception {
		mockMvc.perform(get("/swagger-ui/index.html"))
				.andExpect(status().isOk())
				.andExpect(content().contentTypeCompatibleWith("text/html"));

		mockMvc.perform(get("/v3/api-docs"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.paths['/api/files'].post.requestBody.content['multipart/form-data'].schema.required[0]")
						.value("file"))
				.andExpect(jsonPath("$.paths['/api/files'].post.requestBody.content['multipart/form-data'].schema.properties.file.type")
						.value("string"))
				.andExpect(jsonPath("$.paths['/api/files'].post.requestBody.content['multipart/form-data'].schema.properties.file.format")
						.value("binary"))
				.andExpect(jsonPath("$.paths['/api/files'].post.responses['201'].description")
						.value("File uploaded successfully"))
				.andExpect(jsonPath("$.paths['/api/chat/option'].get.parameters[0].name")
						.value("msg"))
				.andExpect(jsonPath("$.paths['/api/chat/memory'].get.parameters[0].required")
						.value(true))
				.andExpect(jsonPath("$.paths['/api/chat/memory'].get.parameters[1].required")
						.value(true));
	}
}
