package org.example.task4.dto;

import org.apache.logging.log4j.core.config.Order;

import java.util.HashMap;
import java.util.Map;

public class OrderStatistic {

    private final Map<String, Order> statistics = new HashMap<>();

    public void addOrderStatistics(String string, Order order) {
        statistics.put(string, order);
    }

}
