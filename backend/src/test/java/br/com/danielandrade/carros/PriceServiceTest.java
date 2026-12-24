package br.com.danielandrade.carros;

import br.com.danielandrade.carros.service.*;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.Map;

class PriceServiceTest {

    @Test
    void convertsToOriginAndPreferred() {
        CurrencyService c = mock(CurrencyService.class);
        when(c.convertFromBrl(new BigDecimal("100000"), "JPY")).thenReturn(new BigDecimal("2700000"));
        when(c.convertFromBrl(new BigDecimal("100000"), "USD")).thenReturn(new BigDecimal("18000"));
        Map<String, Object> out = new PriceService(c).converted(new BigDecimal("100000"), "JPY", "USD");
        assertEquals(new BigDecimal("2700000"), ((Map<?, ?>) out.get("origin")).get("amount"));
    }
}
