package com.oglcn.bank.customer.application.service;

import com.oglcn.bank.customer.domain.core.event.CustomerCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CustomerEventHandler {

    @EventListener
    public void handleCustomerCreatedEvent(CustomerCreatedEvent customerCreatedEvent) {
      log.info("event published \n" + customerCreatedEvent.toString());
    }

    @EventListener
    public void console(CustomerCreatedEvent customerCreatedEvent) {
        System.out.println("event published \n" + customerCreatedEvent.toString());
    }
}
