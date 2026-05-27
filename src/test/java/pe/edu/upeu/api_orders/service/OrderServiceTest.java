package pe.edu.upeu.api_orders.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.upeu.api_orders.model.Order;
import pe.edu.upeu.api_orders.repository.OrderRepository;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository repository;

    @InjectMocks
    private OrderService service;

    private Order order;

    @BeforeEach
    void setUp() {
        order = new Order();
        order.setId(1L);
        order.setCustomer("jan");
        order.setAmount(1500.0);
    }

    @Test
    void testCreateOrderWithDiscount() {

        when(repository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Order result = service.createOrder(order);

        assertNotNull(result);
        assertEquals("jan", result.getCustomer());

        // 1500 - 10% = 1350
        assertEquals(1350.0, result.getAmount());

        verify(repository, times(1)).save(any(Order.class));
    }

    @Test
    void testCreateOrderWithoutDiscount() {

        order.setAmount(500.0);

        when(repository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Order result = service.createOrder(order);

        assertEquals(500.0, result.getAmount());
        verify(repository, times(1)).save(any(Order.class));
    }

    @Test
    void testGetAllOrders() {

        when(repository.findAll()).thenReturn(Arrays.asList(order));

        List<Order> result = service.getAllOrders();

        assertEquals(1, result.size());
        assertEquals("jan", result.get(0).getCustomer());
    }
}