// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.withorb.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CustomerCreditTopUpCreateResponseTest {

    @Test
    fun create() {
        val customerCreditTopUpCreateResponse =
            CustomerCreditTopUpCreateResponse.builder()
                .id("id")
                .active(true)
                .amount("amount")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency("currency")
                .invoiceSettings(
                    TopUpInvoiceSettings.builder()
                        .autoCollection(true)
                        .netTerms(0L)
                        .memo("memo")
                        .requireSuccessfulPayment(true)
                        .build()
                )
                .perUnitCostBasis("per_unit_cost_basis")
                .threshold("threshold")
                .expiresAfter(0L)
                .expiresAfterUnit(CustomerCreditTopUpCreateResponse.ExpiresAfterUnit.DAY)
                .build()

        assertThat(customerCreditTopUpCreateResponse.id()).isEqualTo("id")
        assertThat(customerCreditTopUpCreateResponse.active()).isEqualTo(true)
        assertThat(customerCreditTopUpCreateResponse.amount()).isEqualTo("amount")
        assertThat(customerCreditTopUpCreateResponse.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(customerCreditTopUpCreateResponse.currency()).isEqualTo("currency")
        assertThat(customerCreditTopUpCreateResponse.invoiceSettings())
            .isEqualTo(
                TopUpInvoiceSettings.builder()
                    .autoCollection(true)
                    .netTerms(0L)
                    .memo("memo")
                    .requireSuccessfulPayment(true)
                    .build()
            )
        assertThat(customerCreditTopUpCreateResponse.perUnitCostBasis())
            .isEqualTo("per_unit_cost_basis")
        assertThat(customerCreditTopUpCreateResponse.threshold()).isEqualTo("threshold")
        assertThat(customerCreditTopUpCreateResponse.expiresAfter()).contains(0L)
        assertThat(customerCreditTopUpCreateResponse.expiresAfterUnit())
            .contains(CustomerCreditTopUpCreateResponse.ExpiresAfterUnit.DAY)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val customerCreditTopUpCreateResponse =
            CustomerCreditTopUpCreateResponse.builder()
                .id("id")
                .active(true)
                .amount("amount")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency("currency")
                .invoiceSettings(
                    TopUpInvoiceSettings.builder()
                        .autoCollection(true)
                        .netTerms(0L)
                        .memo("memo")
                        .requireSuccessfulPayment(true)
                        .build()
                )
                .perUnitCostBasis("per_unit_cost_basis")
                .threshold("threshold")
                .expiresAfter(0L)
                .expiresAfterUnit(CustomerCreditTopUpCreateResponse.ExpiresAfterUnit.DAY)
                .build()

        val roundtrippedCustomerCreditTopUpCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(customerCreditTopUpCreateResponse),
                jacksonTypeRef<CustomerCreditTopUpCreateResponse>(),
            )

        assertThat(roundtrippedCustomerCreditTopUpCreateResponse)
            .isEqualTo(customerCreditTopUpCreateResponse)
    }
}
