package br.com.danielandrade.carros.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class CurrencyService {

    private final RestClient http;
    private final String base;

    public CurrencyService(@Value("${app.cambio.base-url}") String base) {
        this.base = base;
        this.http = RestClient.create();
    }

    /**
     * Converte BRL -> moeda alvo. Conversão cambial, não preço de mercado
     * local.
     */
    @Cacheable("rates")
    public BigDecimal convertFromBrl(BigDecimal amountBrl, String target) {
        if ("BRL".equals(target)) {
            return amountBrl;
        }
        Map<?, ?> r = http.get().uri(base + "/BRL-" + target).retrieve().body(Map.class);
        Map<?, ?> pair = (Map<?, ?>) r.values().iterator().next();
        BigDecimal rate = new BigDecimal(String.valueOf(pair.get("bid")));
        return amountBrl.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }
}
