package pe.edu.upeu.api_orders.steps;

import io.cucumber.java.en.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;
import pe.edu.upeu.api_orders.model.Order;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class OrderSteps {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private Order order;
    private ResponseEntity<Order> response;

    private String getBaseUrl() {
        return "http://localhost:" + port + "/api/orders";
    }

    @Given("que tengo una orden con cliente {string} y monto {double}")
    public void crearOrden(String customer, double amount) {
        order = new Order();
        order.setCustomer(customer);
        order.setAmount(amount);
    }

    @When("envío la orden al endpoint")
    public void enviarOrden() {
        response = restTemplate.postForEntity(getBaseUrl(), order, Order.class);
    }

    @Then("la orden es creada correctamente")
    public void validarOrden() {
        assertNotNull(response.getBody());
        assertEquals(order.getCustomer(), response.getBody().getCustomer());
        assertEquals(order.getAmount(), response.getBody().getAmount());
    }
}