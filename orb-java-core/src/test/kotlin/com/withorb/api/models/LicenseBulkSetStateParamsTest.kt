// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.models

import java.time.LocalDate
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LicenseBulkSetStateParamsTest {

    @Test
    fun create() {
        LicenseBulkSetStateParams.builder()
            .addOperation(
                LicenseBulkSetStateParams.Operation.builder()
                    .active(true)
                    .externalLicenseId("x")
                    .licenseTypeId("license_type_id")
                    .date(LocalDate.parse("2026-01-27"))
                    .build()
            )
            .subscriptionId("subscription_id")
            .build()
    }

    @Test
    fun body() {
        val params =
            LicenseBulkSetStateParams.builder()
                .addOperation(
                    LicenseBulkSetStateParams.Operation.builder()
                        .active(true)
                        .externalLicenseId("x")
                        .licenseTypeId("license_type_id")
                        .date(LocalDate.parse("2026-01-27"))
                        .build()
                )
                .subscriptionId("subscription_id")
                .build()

        val body = params._body()

        assertThat(body.operations())
            .containsExactly(
                LicenseBulkSetStateParams.Operation.builder()
                    .active(true)
                    .externalLicenseId("x")
                    .licenseTypeId("license_type_id")
                    .date(LocalDate.parse("2026-01-27"))
                    .build()
            )
        assertThat(body.subscriptionId()).isEqualTo("subscription_id")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            LicenseBulkSetStateParams.builder()
                .addOperation(
                    LicenseBulkSetStateParams.Operation.builder()
                        .active(true)
                        .externalLicenseId("x")
                        .licenseTypeId("license_type_id")
                        .build()
                )
                .subscriptionId("subscription_id")
                .build()

        val body = params._body()

        assertThat(body.operations())
            .containsExactly(
                LicenseBulkSetStateParams.Operation.builder()
                    .active(true)
                    .externalLicenseId("x")
                    .licenseTypeId("license_type_id")
                    .build()
            )
        assertThat(body.subscriptionId()).isEqualTo("subscription_id")
    }
}
