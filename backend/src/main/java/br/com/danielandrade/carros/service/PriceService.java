package br.com.danielandrade.carros.service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class PriceService {

    private final CurrencyService currency;

    public PriceService(CurrencyService c) {
        this.currency = c;
    }

    public Map<String, Object> converted(BigDecimal priceBrl, String originCurrency, String preferredCurrency) {
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("priceBrl", priceBrl);
        out.put("origin", Map.of("currency", originCurrency, "amount", currency.convertFromBrl(priceBrl, originCurrency), "note", "conversão cambial, não preço de mercado local"));
        out.put("preferred", Map.of("currency", preferredCurrency, "amount", currency.convertFromBrl(priceBrl, preferredCurrency), "note", "conversão cambial, não preço de mercado local"));
        return out;
    }
}
