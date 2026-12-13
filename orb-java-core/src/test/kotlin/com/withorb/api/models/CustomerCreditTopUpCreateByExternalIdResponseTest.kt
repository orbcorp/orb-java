// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.withorb.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CustomerCreditTopUpCreateByExternalIdResponseTest {

    @Test
    fun create() {
        val customerCreditTopUpCreateByExternalIdResponse =
            CustomerCreditTopUpCreateByExternalIdResponse.builder()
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
                .expiresAfterUnit(
                    CustomerCreditTopUpCreateByExternalIdResponse.ExpiresAfterUnit.DAY
                )
                .build()

        assertThat(customerCreditTopUpCreateByExternalIdResponse.id()).isEqualTo("id")
        assertThat(customerCreditTopUpCreateByExternalIdResponse.active()).isEqualTo(true)
        assertThat(customerCreditTopUpCreateByExternalIdResponse.amount()).isEqualTo("amount")
        assertThat(customerCreditTopUpCreateByExternalIdResponse.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(customerCreditTopUpCreateByExternalIdResponse.currency()).isEqualTo("currency")
        assertThat(customerCreditTopUpCreateByExternalIdResponse.invoiceSettings())
            .isEqualTo(
                TopUpInvoiceSettings.builder()
                    .autoCollection(true)
                    .netTerms(0L)
                    .memo("memo")
                    .requireSuccessfulPayment(true)
                    .build()
            )
        assertThat(customerCreditTopUpCreateByExternalIdResponse.perUnitCostBasis())
            .isEqualTo("per_unit_cost_basis")
        assertThat(customerCreditTopUpCreateByExternalIdResponse.threshold()).isEqualTo("threshold")
        assertThat(customerCreditTopUpCreateByExternalIdResponse.expiresAfter()).contains(0L)
        assertThat(customerCreditTopUpCreateByExternalIdResponse.expiresAfterUnit())
            .contains(CustomerCreditTopUpCreateByExternalIdResponse.ExpiresAfterUnit.DAY)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val customerCreditTopUpCreateByExternalIdResponse =
            CustomerCreditTopUpCreateByExternalIdResponse.builder()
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
                .expiresAfterUnit(
                    CustomerCreditTopUpCreateByExternalIdResponse.ExpiresAfterUnit.DAY
                )
                .build()

        val roundtrippedCustomerCreditTopUpCreateByExternalIdResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(customerCreditTopUpCreateByExternalIdResponse),
                jacksonTypeRef<CustomerCreditTopUpCreateByExternalIdResponse>(),
            )

        assertThat(roundtrippedCustomerCreditTopUpCreateByExternalIdResponse)
            .isEqualTo(customerCreditTopUpCreateByExternalIdResponse)
    }
}
