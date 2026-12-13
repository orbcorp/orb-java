// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.withorb.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CustomerCreditTopUpListByExternalIdResponseTest {

    @Test
    fun create() {
        val customerCreditTopUpListByExternalIdResponse =
            CustomerCreditTopUpListByExternalIdResponse.builder()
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
                .expiresAfterUnit(CustomerCreditTopUpListByExternalIdResponse.ExpiresAfterUnit.DAY)
                .build()

        assertThat(customerCreditTopUpListByExternalIdResponse.id()).isEqualTo("id")
        assertThat(customerCreditTopUpListByExternalIdResponse.active()).isEqualTo(true)
        assertThat(customerCreditTopUpListByExternalIdResponse.amount()).isEqualTo("amount")
        assertThat(customerCreditTopUpListByExternalIdResponse.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(customerCreditTopUpListByExternalIdResponse.currency()).isEqualTo("currency")
        assertThat(customerCreditTopUpListByExternalIdResponse.invoiceSettings())
            .isEqualTo(
                TopUpInvoiceSettings.builder()
                    .autoCollection(true)
                    .netTerms(0L)
                    .memo("memo")
                    .requireSuccessfulPayment(true)
                    .build()
            )
        assertThat(customerCreditTopUpListByExternalIdResponse.perUnitCostBasis())
            .isEqualTo("per_unit_cost_basis")
        assertThat(customerCreditTopUpListByExternalIdResponse.threshold()).isEqualTo("threshold")
        assertThat(customerCreditTopUpListByExternalIdResponse.expiresAfter()).contains(0L)
        assertThat(customerCreditTopUpListByExternalIdResponse.expiresAfterUnit())
            .contains(CustomerCreditTopUpListByExternalIdResponse.ExpiresAfterUnit.DAY)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val customerCreditTopUpListByExternalIdResponse =
            CustomerCreditTopUpListByExternalIdResponse.builder()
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
                .expiresAfterUnit(CustomerCreditTopUpListByExternalIdResponse.ExpiresAfterUnit.DAY)
                .build()

        val roundtrippedCustomerCreditTopUpListByExternalIdResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(customerCreditTopUpListByExternalIdResponse),
                jacksonTypeRef<CustomerCreditTopUpListByExternalIdResponse>(),
            )

        assertThat(roundtrippedCustomerCreditTopUpListByExternalIdResponse)
            .isEqualTo(customerCreditTopUpListByExternalIdResponse)
    }
}
