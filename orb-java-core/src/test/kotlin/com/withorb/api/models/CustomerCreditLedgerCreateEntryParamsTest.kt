// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.models

import com.withorb.api.core.JsonValue
import java.time.LocalDate
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CustomerCreditLedgerCreateEntryParamsTest {

    @Test
    fun create() {
        CustomerCreditLedgerCreateEntryParams.builder()
            .customerId("customer_id")
            .body(
                CustomerCreditLedgerCreateEntryParams.Body.Increment.builder()
                    .amount(0.0)
                    .currency("currency")
                    .description("description")
                    .effectiveDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .expiryDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addFilter(
                        CustomerCreditLedgerCreateEntryParams.Body.Increment.Filter.builder()
                            .field(
                                CustomerCreditLedgerCreateEntryParams.Body.Increment.Filter.Field
                                    .ITEM_ID
                            )
                            .operator(
                                CustomerCreditLedgerCreateEntryParams.Body.Increment.Filter.Operator
                                    .INCLUDES
                            )
                            .addValue("string")
                            .build()
                    )
                    .invoiceSettings(
                        CustomerCreditLedgerCreateEntryParams.Body.Increment.InvoiceSettings
                            .builder()
                            .autoCollection(true)
                            .customDueDate(LocalDate.parse("2019-12-27"))
                            .invoiceDate(LocalDate.parse("2019-12-27"))
                            .itemId("item_id")
                            .markAsPaid(true)
                            .memo("memo")
                            .netTerms(0L)
                            .paymentExternalId("external_payment_id_123")
                            .requireSuccessfulPayment(true)
                            .build()
                    )
                    .metadata(
                        CustomerCreditLedgerCreateEntryParams.Body.Increment.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .perUnitCostBasis("per_unit_cost_basis")
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            CustomerCreditLedgerCreateEntryParams.builder()
                .customerId("customer_id")
                .incrementBody(0.0)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("customer_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            CustomerCreditLedgerCreateEntryParams.builder()
                .customerId("customer_id")
                .body(
                    CustomerCreditLedgerCreateEntryParams.Body.Increment.builder()
                        .amount(0.0)
                        .currency("currency")
                        .description("description")
                        .effectiveDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiryDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addFilter(
                            CustomerCreditLedgerCreateEntryParams.Body.Increment.Filter.builder()
                                .field(
                                    CustomerCreditLedgerCreateEntryParams.Body.Increment.Filter
                                        .Field
                                        .ITEM_ID
                                )
                                .operator(
                                    CustomerCreditLedgerCreateEntryParams.Body.Increment.Filter
                                        .Operator
                                        .INCLUDES
                                )
                                .addValue("string")
                                .build()
                        )
                        .invoiceSettings(
                            CustomerCreditLedgerCreateEntryParams.Body.Increment.InvoiceSettings
                                .builder()
                                .autoCollection(true)
                                .customDueDate(LocalDate.parse("2019-12-27"))
                                .invoiceDate(LocalDate.parse("2019-12-27"))
                                .itemId("item_id")
                                .markAsPaid(true)
                                .memo("memo")
                                .netTerms(0L)
                                .paymentExternalId("external_payment_id_123")
                                .requireSuccessfulPayment(true)
                                .build()
                        )
                        .metadata(
                            CustomerCreditLedgerCreateEntryParams.Body.Increment.Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .perUnitCostBasis("per_unit_cost_basis")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                CustomerCreditLedgerCreateEntryParams.Body.ofIncrement(
                    CustomerCreditLedgerCreateEntryParams.Body.Increment.builder()
                        .amount(0.0)
                        .currency("currency")
                        .description("description")
                        .effectiveDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiryDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addFilter(
                            CustomerCreditLedgerCreateEntryParams.Body.Increment.Filter.builder()
                                .field(
                                    CustomerCreditLedgerCreateEntryParams.Body.Increment.Filter
                                        .Field
                                        .ITEM_ID
                                )
                                .operator(
                                    CustomerCreditLedgerCreateEntryParams.Body.Increment.Filter
                                        .Operator
                                        .INCLUDES
                                )
                                .addValue("string")
                                .build()
                        )
                        .invoiceSettings(
                            CustomerCreditLedgerCreateEntryParams.Body.Increment.InvoiceSettings
                                .builder()
                                .autoCollection(true)
                                .customDueDate(LocalDate.parse("2019-12-27"))
                                .invoiceDate(LocalDate.parse("2019-12-27"))
                                .itemId("item_id")
                                .markAsPaid(true)
                                .memo("memo")
                                .netTerms(0L)
                                .paymentExternalId("external_payment_id_123")
                                .requireSuccessfulPayment(true)
                                .build()
                        )
                        .metadata(
                            CustomerCreditLedgerCreateEntryParams.Body.Increment.Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .perUnitCostBasis("per_unit_cost_basis")
                        .build()
                )
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            CustomerCreditLedgerCreateEntryParams.builder()
                .customerId("customer_id")
                .incrementBody(0.0)
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                CustomerCreditLedgerCreateEntryParams.Body.ofIncrement(
                    CustomerCreditLedgerCreateEntryParams.Body.Increment.builder()
                        .amount(0.0)
                        .build()
                )
            )
    }
}
