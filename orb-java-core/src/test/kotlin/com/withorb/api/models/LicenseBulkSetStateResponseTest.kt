// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.withorb.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LicenseBulkSetStateResponseTest {

    @Test
    fun create() {
        val licenseBulkSetStateResponse =
            LicenseBulkSetStateResponse.builder()
                .addData(
                    LicenseBulkSetStateResponse.Data.builder()
                        .externalLicenseId("external_license_id")
                        .license(
                            LicenseBulkSetStateResponse.Data.License.builder()
                                .id("id")
                                .endDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .externalLicenseId("external_license_id")
                                .licenseTypeId("license_type_id")
                                .startDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .status(LicenseBulkSetStateResponse.Data.License.Status.ACTIVE)
                                .subscriptionId("subscription_id")
                                .build()
                        )
                        .licenseTypeId("license_type_id")
                        .result(LicenseBulkSetStateResponse.Data.Result.CREATED)
                        .build()
                )
                .build()

        assertThat(licenseBulkSetStateResponse.data())
            .containsExactly(
                LicenseBulkSetStateResponse.Data.builder()
                    .externalLicenseId("external_license_id")
                    .license(
                        LicenseBulkSetStateResponse.Data.License.builder()
                            .id("id")
                            .endDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .externalLicenseId("external_license_id")
                            .licenseTypeId("license_type_id")
                            .startDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .status(LicenseBulkSetStateResponse.Data.License.Status.ACTIVE)
                            .subscriptionId("subscription_id")
                            .build()
                    )
                    .licenseTypeId("license_type_id")
                    .result(LicenseBulkSetStateResponse.Data.Result.CREATED)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val licenseBulkSetStateResponse =
            LicenseBulkSetStateResponse.builder()
                .addData(
                    LicenseBulkSetStateResponse.Data.builder()
                        .externalLicenseId("external_license_id")
                        .license(
                            LicenseBulkSetStateResponse.Data.License.builder()
                                .id("id")
                                .endDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .externalLicenseId("external_license_id")
                                .licenseTypeId("license_type_id")
                                .startDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .status(LicenseBulkSetStateResponse.Data.License.Status.ACTIVE)
                                .subscriptionId("subscription_id")
                                .build()
                        )
                        .licenseTypeId("license_type_id")
                        .result(LicenseBulkSetStateResponse.Data.Result.CREATED)
                        .build()
                )
                .build()

        val roundtrippedLicenseBulkSetStateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(licenseBulkSetStateResponse),
                jacksonTypeRef<LicenseBulkSetStateResponse>(),
            )

        assertThat(roundtrippedLicenseBulkSetStateResponse).isEqualTo(licenseBulkSetStateResponse)
    }
}
