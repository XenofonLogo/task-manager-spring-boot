package com.example.taskmanager;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.MediaType;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.TaskStatus;
import com.example.taskmanager.repository.TaskRepository;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TaskApiIntegrationTests {

    @LocalServerPort
    private int port;

    @Autowired
    private TaskRepository taskRepository;

    private final HttpClient httpClient = HttpClient.newHttpClient();

    @Test
    void createTaskWithoutStatusDefaultsToTodo() throws Exception {
  HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create(url("/tasks")))
    .header("Content-Type", MediaType.APPLICATION_JSON_VALUE)
    .POST(HttpRequest.BodyPublishers.ofString("""
                {
                  "title": "Write tests",
                  "description": "Integration test"
                }
    """))
    .build();

  HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

  assertEquals(201, response.statusCode());
  assertTrue(response.body().contains("\"status\":\"TODO\""));
    }

    @Test
    void createTaskWithBlankTitleReturns400() throws Exception {
  HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create(url("/tasks")))
    .header("Content-Type", MediaType.APPLICATION_JSON_VALUE)
    .POST(HttpRequest.BodyPublishers.ofString("""
                {
                  "title": "   ",
                  "description": "Invalid"
                }
    """))
    .build();

  HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

  assertEquals(400, response.statusCode());
  assertTrue(response.body().contains("\"field\":\"title\""));
    }

    @Test
    void missingTaskReturns404() throws Exception {
  HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create(url("/tasks/999999")))
    .GET()
    .build();

  HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

  assertEquals(404, response.statusCode());
    }

    @Test
    void deleteTaskReturns204() throws Exception {
        Task task = new Task();
        task.setTitle("Task to delete");
        task.setDescription("Delete me");
        task.setStatus(TaskStatus.IN_PROGRESS);

        Task savedTask = taskRepository.save(task);

  HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create(url("/tasks/" + savedTask.getId())))
    .DELETE()
    .build();

  HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

  assertEquals(204, response.statusCode());
    }

    private String url(String path) {
  return "http://localhost:" + port + path;
    }
}
