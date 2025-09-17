package com.example.demo.Listner;

import com.example.demo.Config.*;
import com.example.demo.POJO.*;
import com.rabbitmq.stream.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
public class EventListener {

    @RabbitListener(queues = RabbitMQCarConfig.CAR_QUEUE)
    public void receiveCarEvent(CarEvent event) throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " received: " + event);
        // Simulate some processing time (optional)
        Thread.sleep(1000);
    }



    @RabbitListener(queues = RabbitMQSaleConfig.Sale_QUEUE)
    public void receiveSaleEvent(SaleEvent event) throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " received: " + event);
        // Simulate some processing time (optional)
        Thread.sleep(1000);
    }

    @RabbitListener(queues = RabbitMQCustomerConfig.CUSTOMER_QUEUE)
    public void receiveCustomerEvent(CustomerEvent event) throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " received: " + event);
        // Simulate some processing time (optional)
        Thread.sleep(1000);
    }

    @RabbitListener(queues = RabbitMQUserConfig.User_QUEUE)
    public void receiveUserEvent(UserEvent event) throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " received: " + event);
        // Simulate some processing time (optional)
        Thread.sleep(1000);
    }

    @RabbitListener(queues = RabbitMQSalespersonConfig.SALESPERSON_QUEUE)
    public void receiveSalespersonEvent(SalesPersonEvent event) throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " received: " + event);
        // Simulate some processing time (optional)
        Thread.sleep(1000);
    }
}
