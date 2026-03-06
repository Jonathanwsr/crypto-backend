package com.zona_tech.crypto_backend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

// Mapeamento manual (sem Lombok) para evitar erros
public class SubscriptionWebhookDTO {

    private String event; // Ex: "PAYMENT_CONFIRMED"
    private Payment payment;


    public SubscriptionWebhookDTO() {}

    // Getters e Setters
    public String getEvent() {
        return event;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    // --- CLASSE INTERNA PAYMENT (Onde estão os dados reais) ---
    public static class Payment {
        private String id;              // ID da transação no Asaas (pay_123456)
        private String customer;        // ID do cliente no Asaas (cus_123456)
        private BigDecimal value;       // Valor bruto
        private BigDecimal netValue;    // Valor líquido (descontando taxa do Asaas)
        private String billingType;     // PIX, BOLETO, CREDIT_CARD
        private String status;          // CONFIRMED, RECEIVED, OVERDUE
        private String externalReference; // <--- O PULO DO GATO: Aqui virá o Firebase UID
        private LocalDate paymentDate;
        private String invoiceUrl;      // Link da fatura/comprovante

        public Payment() {}

        // Getters e Setters da classe Payment
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getCustomer() { return customer; }
        public void setCustomer(String customer) { this.customer = customer; }

        public BigDecimal getValue() { return value; }
        public void setValue(BigDecimal value) { this.value = value; }

        public BigDecimal getNetValue() { return netValue; }
        public void setNetValue(BigDecimal netValue) { this.netValue = netValue; }

        public String getBillingType() { return billingType; }
        public void setBillingType(String billingType) { this.billingType = billingType; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }

        public String getExternalReference() { return externalReference; }
        public void setExternalReference(String externalReference) { this.externalReference = externalReference; }

        public LocalDate getPaymentDate() { return paymentDate; }
        public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }

        public String getInvoiceUrl() { return invoiceUrl; }
        public void setInvoiceUrl(String invoiceUrl) { this.invoiceUrl = invoiceUrl; }
    }
}