package com.trading.trade.service;

import com.trading.trade.requestDto.TradeRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class TradePublisherService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${spring.kafka.topic}")
    private String topic;

    @Autowired
    private ObjectMapper objectMapper;

    public TradePublisherService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishTrade(TradeRequestDTO requestDTO) {
        try {
            String xmlString = objectMapper.writeValueAsString(requestDTO);
            kafkaTemplate.send(topic, requestDTO.getTradeId(), xmlString);
            System.out.println("Published XML to Kafka: " + xmlString);
        } catch (Exception e) {
            throw new RuntimeException("Error publishing message to Kafka", e);
        }
    }
}