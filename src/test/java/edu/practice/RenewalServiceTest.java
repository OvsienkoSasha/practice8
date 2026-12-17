package edu.practice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RenewalServiceTest {
    @Mock
    PriceList priceList;

    @Mock
    EmailSender emailSender;

    @Test
    void renewSendsReceipt() {
        // Given
        when(priceList.monthlyPrice()).thenReturn(199);
        RenewalService service = new RenewalService(priceList, emailSender);
        // When
        double total = service.renew("user@example.com", 6);
        // Then
        assertEquals(1074.6, total, 0.001);
        verify(emailSender).send("user@example.com", "Квитанція: " + total + " грн");
    }
}
