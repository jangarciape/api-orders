package pe.edu.upeu.api_orders;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import pe.edu.upeu.api_orders.controller.OrderController;
import pe.edu.upeu.api_orders.model.Order;
import pe.edu.upeu.api_orders.service.OrderService;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class ApiOrdersApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService service;

    @Autowired
    private ObjectMapper objectMapper;

    private Order order;

    @BeforeEach
    void setUp() {
        order = new Order();
        order.setId(1L);
        order.setCustomer("Levi");
        order.setAmount(1500.0);
    }

    @Test
    void testSaveOrder() throws Exception {
        // Asegurar que el mock devuelva el objeto esperado por el controlador
        when(service.createOrder(any(Order.class)))
                .thenReturn(order);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(order)))
                .andExpect(status().isCreated()) // Mantenlo en isCreated() ya que el controlador usa HttpStatus.CREATED
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.customer").value("Levi"))
                .andExpect(jsonPath("$.amount").value(1500.0));
    }

    @Test
    void testGetAllOrders() throws Exception {

        List<Order> orders = Arrays.asList(order);

        when(service.getAllOrders()).thenReturn(orders);

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].customer").value("Levi"));
    }
}