package com.trading.trade.service;

import com.trading.trade.models.AccountDetailsDTO;
import com.trading.trade.requestDto.TradeRequestDTO;
import com.trading.trade.models.EnrichedTradeDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
public class TradeConsumerService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Value("${account-service.url}")
    private String accountServiceUrl;

    @Value("${spring.kafka.topic}")
    private String topic;



    @KafkaListener(topics = "account-trade", groupId = "trade-consumer-group", containerFactory = "kafkaListenerContainerFactory")
    public void consumeTradeEvent(String xmlMessage) {
        try {
            TradeRequestDTO trade = objectMapper.readValue(xmlMessage, TradeRequestDTO.class);
            String url = accountServiceUrl + trade.getAccountNumber();
            ResponseEntity<AccountDetailsDTO> response = restTemplate.getForEntity(url, AccountDetailsDTO.class);

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                AccountDetailsDTO account = response.getBody();
                EnrichedTradeDTO enrichedTrade = new EnrichedTradeDTO(
                        trade.getTradeId(),
                        trade.getTime(),
                        trade.getAmount(),
                        trade.getAccountNumber(),
                        account.getAccountHolderName(),
                        account.getCurrency(),
                        account.getBranch()
                );
                String jsonLog = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(enrichedTrade);
                log.info("ENRICHED TRADE MESSAGE RECEIVED:{}",jsonLog);
            } else {
               log.error("Account not found for number: {}", trade.getAccountNumber());
            }

        } catch (Exception e) {
            log.error("Error processing Kafka message: {}",e.getMessage());
        }
    }
}
