package com.cap.MockitoAssessment;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private PaymentGateway paymentGateway;
 
    @InjectMocks 
    private OrderService orderService;

   
    //Successful Payment
  
    @Test
    void testPlaceOrder_SuccessfulPayment() 
    {

        when(paymentGateway.processPayment(2000)).thenReturn(true);
        String result = orderService.placeOrder(2000);
        assertEquals("Order Confirmed", result);
        verify(paymentGateway, times(1)).processPayment(2000);
    }

    // Payment Failure
    @Test
    void testPlaceOrder_PaymentFailure() {

        when(paymentGateway.processPayment(1500)).thenReturn(false);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> orderService.placeOrder(1500)
        );

        assertEquals("Payment Failed", exception.getMessage());

        verify(paymentGateway, times(1)).processPayment(1500);
    }

    
    //Invalid Order Amount
  
    @Test
    void testPlaceOrder_InvalidAmount() {

        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> orderService.placeOrder(0)
        );

        assertEquals("Invalid Order Amount", exception.getMessage());

        verify(paymentGateway, never()).processPayment(anyDouble());
    }
}