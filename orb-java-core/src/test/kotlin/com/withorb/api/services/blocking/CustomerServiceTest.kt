// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.services.blocking

import com.withorb.api.TestServerExtension
import com.withorb.api.client.okhttp.OrbOkHttpClient
import com.withorb.api.core.JsonValue
import com.withorb.api.models.AccountingProviderConfig
import com.withorb.api.models.AddressInput
import com.withorb.api.models.CustomerCreateParams
import com.withorb.api.models.CustomerCreatePortalSessionByExternalIdParams
import com.withorb.api.models.CustomerCreatePortalSessionParams
import com.withorb.api.models.CustomerHierarchyConfig
import com.withorb.api.models.CustomerTaxId
import com.withorb.api.models.CustomerUpdateByExternalIdParams
import com.withorb.api.models.CustomerUpdateParams
import com.withorb.api.models.NewAccountingSyncConfiguration
import com.withorb.api.models.NewAvalaraTaxConfiguration
import com.withorb.api.models.NewReportingConfiguration
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class CustomerServiceTest {

    @Test
    fun create() {
        val client =
            OrbOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerService = client.customers()

        val customer =
            customerService.create(
                CustomerCreateParams.builder()
                    .email("dev@stainless.com")
                    .name("x")
                    .accountingSyncConfiguration(
                        NewAccountingSyncConfiguration.builder()
                            .addAccountingProvider(
                                AccountingProviderConfig.builder()
                                    .externalProviderId("external_provider_id")
                                    .providerType(AccountingProviderConfig.ProviderType.QUICKBOOKS)
                                    .build()
                            )
                            .excluded(true)
                            .build()
                    )
                    .addAdditionalEmail("dev@stainless.com")
                    .autoCollection(true)
                    .autoIssuance(true)
                    .billingAddress(
                        AddressInput.builder()
                            .country("x")
                            .city("city")
                            .line1("line1")
                            .line2("line2")
                            .postalCode("postal_code")
                            .state("state")
                            .build()
                    )
                    .billingEntityId("billing_entity_id")
                    .currency("currency")
                    .emailDelivery(true)
                    .externalCustomerId("external_customer_id")
                    .hierarchy(
                        CustomerHierarchyConfig.builder()
                            .addChildCustomerId("string")
                            .parentCustomerId("parent_customer_id")
                            .build()
                    )
                    .invoicingProviderConfiguration(
                        CustomerCreateParams.InvoicingProviderConfiguration.builder()
                            .addInvoicingProvider(
                                CustomerCreateParams.InvoicingProviderConfiguration
                                    .InvoicingProvider
                                    .builder()
                                    .providerType(
                                        CustomerCreateParams.InvoicingProviderConfiguration
                                            .InvoicingProvider
                                            .ProviderType
                                            .STRIPE
                                    )
                                    .addCustomField(
                                        CustomerCreateParams.InvoicingProviderConfiguration
                                            .InvoicingProvider
                                            .CustomField
                                            .builder()
                                            .name("x")
                                            .value("x")
                                            .build()
                                    )
                                    .footer("x")
                                    .addPaymentMethodType("string")
                                    .renderingTemplate("x")
                                    .build()
                            )
                            .build()
                    )
                    .metadata(
                        CustomerCreateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .paymentConfiguration(
                        CustomerCreateParams.PaymentConfiguration.builder()
                            .addPaymentProvider(
                                CustomerCreateParams.PaymentConfiguration.PaymentProvider.builder()
                                    .providerType(
                                        CustomerCreateParams.PaymentConfiguration.PaymentProvider
                                            .ProviderType
                                            .STRIPE
                                    )
                                    .defaultSharedPaymentToken("default_shared_payment_token")
                                    .addExcludedPaymentMethodType("string")
                                    .build()
                            )
                            .build()
                    )
                    .paymentProvider(CustomerCreateParams.PaymentProvider.QUICKBOOKS)
                    .paymentProviderId("payment_provider_id")
                    .reportingConfiguration(
                        NewReportingConfiguration.builder().exempt(true).build()
                    )
                    .shippingAddress(
                        AddressInput.builder()
                            .country("x")
                            .city("city")
                            .line1("line1")
                            .line2("line2")
                            .postalCode("postal_code")
                            .state("state")
                            .build()
                    )
                    .taxConfiguration(
                        NewAvalaraTaxConfiguration.builder()
                            .taxExempt(true)
                            .taxProvider(NewAvalaraTaxConfiguration.TaxProvider.AVALARA)
                            .automaticTaxEnabled(true)
                            .taxExemptionCode("tax_exemption_code")
                            .build()
                    )
                    .taxId(
                        CustomerTaxId.builder()
                            .country(CustomerTaxId.Country.AD)
                            .type(CustomerTaxId.Type.AD_NRT)
                            .value("value")
                            .build()
                    )
                    .addTaxId(
                        CustomerTaxId.builder()
                            .country(CustomerTaxId.Country.AD)
                            .type(CustomerTaxId.Type.AD_NRT)
                            .value("value")
                            .build()
                    )
                    .timezone("timezone")
                    .build()
            )

        customer.validate()
    }

    @Test
    fun update() {
        val client =
            OrbOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerService = client.customers()

        val customer =
            customerService.update(
                CustomerUpdateParams.builder()
                    .customerId("customer_id")
                    .accountingSyncConfiguration(
                        NewAccountingSyncConfiguration.builder()
                            .addAccountingProvider(
                                AccountingProviderConfig.builder()
                                    .externalProviderId("external_provider_id")
                                    .providerType(AccountingProviderConfig.ProviderType.QUICKBOOKS)
                                    .build()
                            )
                            .excluded(true)
                            .build()
                    )
                    .addAdditionalEmail("string")
                    .autoCollection(true)
                    .autoIssuance(true)
                    .billingAddress(
                        AddressInput.builder()
                            .country("x")
                            .city("city")
                            .line1("line1")
                            .line2("line2")
                            .postalCode("postal_code")
                            .state("state")
                            .build()
                    )
                    .billingEntityId("billing_entity_id")
                    .currency("currency")
                    .defaultPaymentMethodId("default_payment_method_id")
                    .email("dev@stainless.com")
                    .emailDelivery(true)
                    .externalCustomerId("external_customer_id")
                    .hierarchy(
                        CustomerHierarchyConfig.builder()
                            .addChildCustomerId("string")
                            .parentCustomerId("parent_customer_id")
                            .build()
                    )
                    .invoicingProviderConfiguration(
                        CustomerUpdateParams.InvoicingProviderConfiguration.builder()
                            .addInvoicingProvider(
                                CustomerUpdateParams.InvoicingProviderConfiguration
                                    .InvoicingProvider
                                    .builder()
                                    .providerType(
                                        CustomerUpdateParams.InvoicingProviderConfiguration
                                            .InvoicingProvider
                                            .ProviderType
                                            .STRIPE
                                    )
                                    .addCustomField(
                                        CustomerUpdateParams.InvoicingProviderConfiguration
                                            .InvoicingProvider
                                            .CustomField
                                            .builder()
                                            .name("x")
                                            .value("x")
                                            .build()
                                    )
                                    .footer("x")
                                    .addPaymentMethodType("string")
                                    .renderingTemplate("x")
                                    .build()
                            )
                            .build()
                    )
                    .metadata(
                        CustomerUpdateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .name("name")
                    .paymentConfiguration(
                        CustomerUpdateParams.PaymentConfiguration.builder()
                            .addPaymentProvider(
                                CustomerUpdateParams.PaymentConfiguration.PaymentProvider.builder()
                                    .providerType(
                                        CustomerUpdateParams.PaymentConfiguration.PaymentProvider
                                            .ProviderType
                                            .STRIPE
                                    )
                                    .defaultSharedPaymentToken("default_shared_payment_token")
                                    .addExcludedPaymentMethodType("string")
                                    .build()
                            )
                            .build()
                    )
                    .paymentProvider(CustomerUpdateParams.PaymentProvider.QUICKBOOKS)
                    .paymentProviderId("payment_provider_id")
                    .reportingConfiguration(
                        NewReportingConfiguration.builder().exempt(true).build()
                    )
                    .shippingAddress(
                        AddressInput.builder()
                            .country("x")
                            .city("city")
                            .line1("line1")
                            .line2("line2")
                            .postalCode("postal_code")
                            .state("state")
                            .build()
                    )
                    .taxConfiguration(
                        NewAvalaraTaxConfiguration.builder()
                            .taxExempt(true)
                            .taxProvider(NewAvalaraTaxConfiguration.TaxProvider.AVALARA)
                            .automaticTaxEnabled(true)
                            .taxExemptionCode("tax_exemption_code")
                            .build()
                    )
                    .taxId(
                        CustomerTaxId.builder()
                            .country(CustomerTaxId.Country.AD)
                            .type(CustomerTaxId.Type.AD_NRT)
                            .value("value")
                            .build()
                    )
                    .addTaxId(
                        CustomerTaxId.builder()
                            .country(CustomerTaxId.Country.AD)
                            .type(CustomerTaxId.Type.AD_NRT)
                            .value("value")
                            .build()
                    )
                    .build()
            )

        customer.validate()
    }

    @Test
    fun list() {
        val client =
            OrbOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerService = client.customers()

        val page = customerService.list()

        page.response().validate()
    }

    @Test
    fun delete() {
        val client =
            OrbOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerService = client.customers()

        customerService.delete("customer_id")
    }

    @Test
    fun createPortalSession() {
        val client =
            OrbOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerService = client.customers()

        val response =
            customerService.createPortalSession(
                CustomerCreatePortalSessionParams.builder()
                    .customerId("customer_id")
                    .expiresInMinutes(1L)
                    .invalidateExisting(true)
                    .build()
            )

        response.validate()
    }

    @Test
    fun createPortalSessionByExternalId() {
        val client =
            OrbOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerService = client.customers()

        val response =
            customerService.createPortalSessionByExternalId(
                CustomerCreatePortalSessionByExternalIdParams.builder()
                    .externalCustomerId("external_customer_id")
                    .expiresInMinutes(1L)
                    .invalidateExisting(true)
                    .build()
            )

        response.validate()
    }

    @Test
    fun fetch() {
        val client =
            OrbOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerService = client.customers()

        val customer = customerService.fetch("customer_id")

        customer.validate()
    }

    @Test
    fun fetchByExternalId() {
        val client =
            OrbOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerService = client.customers()

        val customer = customerService.fetchByExternalId("external_customer_id")

        customer.validate()
    }

    @Test
    fun resetPortalUrl() {
        val client =
            OrbOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerService = client.customers()

        val customer = customerService.resetPortalUrl("customer_id")

        customer.validate()
    }

    @Test
    fun resetPortalUrlByExternalId() {
        val client =
            OrbOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerService = client.customers()

        val customer = customerService.resetPortalUrlByExternalId("external_customer_id")

        customer.validate()
    }

    @Test
    fun syncPaymentMethodsFromGateway() {
        val client =
            OrbOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerService = client.customers()

        customerService.syncPaymentMethodsFromGateway("customer_id")
    }

    @Test
    fun syncPaymentMethodsFromGatewayByExternalCustomerId() {
        val client =
            OrbOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerService = client.customers()

        customerService.syncPaymentMethodsFromGatewayByExternalCustomerId("external_customer_id")
    }

    @Test
    fun updateByExternalId() {
        val client =
            OrbOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerService = client.customers()

        val customer =
            customerService.updateByExternalId(
                CustomerUpdateByExternalIdParams.builder()
                    .id("external_customer_id")
                    .accountingSyncConfiguration(
                        NewAccountingSyncConfiguration.builder()
                            .addAccountingProvider(
                                AccountingProviderConfig.builder()
                                    .externalProviderId("external_provider_id")
                                    .providerType(AccountingProviderConfig.ProviderType.QUICKBOOKS)
                                    .build()
                            )
                            .excluded(true)
                            .build()
                    )
                    .addAdditionalEmail("string")
                    .autoCollection(true)
                    .autoIssuance(true)
                    .billingAddress(
                        AddressInput.builder()
                            .country("x")
                            .city("city")
                            .line1("line1")
                            .line2("line2")
                            .postalCode("postal_code")
                            .state("state")
                            .build()
                    )
                    .billingEntityId("billing_entity_id")
                    .currency("currency")
                    .defaultPaymentMethodId("default_payment_method_id")
                    .email("dev@stainless.com")
                    .emailDelivery(true)
                    .externalCustomerId("external_customer_id")
                    .hierarchy(
                        CustomerHierarchyConfig.builder()
                            .addChildCustomerId("string")
                            .parentCustomerId("parent_customer_id")
                            .build()
                    )
                    .invoicingProviderConfiguration(
                        CustomerUpdateByExternalIdParams.InvoicingProviderConfiguration.builder()
                            .addInvoicingProvider(
                                CustomerUpdateByExternalIdParams.InvoicingProviderConfiguration
                                    .InvoicingProvider
                                    .builder()
                                    .providerType(
                                        CustomerUpdateByExternalIdParams
                                            .InvoicingProviderConfiguration
                                            .InvoicingProvider
                                            .ProviderType
                                            .STRIPE
                                    )
                                    .addCustomField(
                                        CustomerUpdateByExternalIdParams
                                            .InvoicingProviderConfiguration
                                            .InvoicingProvider
                                            .CustomField
                                            .builder()
                                            .name("x")
                                            .value("x")
                                            .build()
                                    )
                                    .footer("x")
                                    .addPaymentMethodType("string")
                                    .renderingTemplate("x")
                                    .build()
                            )
                            .build()
                    )
                    .metadata(
                        CustomerUpdateByExternalIdParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .name("name")
                    .paymentConfiguration(
                        CustomerUpdateByExternalIdParams.PaymentConfiguration.builder()
                            .addPaymentProvider(
                                CustomerUpdateByExternalIdParams.PaymentConfiguration
                                    .PaymentProvider
                                    .builder()
                                    .providerType(
                                        CustomerUpdateByExternalIdParams.PaymentConfiguration
                                            .PaymentProvider
                                            .ProviderType
                                            .STRIPE
                                    )
                                    .defaultSharedPaymentToken("default_shared_payment_token")
                                    .addExcludedPaymentMethodType("string")
                                    .build()
                            )
                            .build()
                    )
                    .paymentProvider(CustomerUpdateByExternalIdParams.PaymentProvider.QUICKBOOKS)
                    .paymentProviderId("payment_provider_id")
                    .reportingConfiguration(
                        NewReportingConfiguration.builder().exempt(true).build()
                    )
                    .shippingAddress(
                        AddressInput.builder()
                            .country("x")
                            .city("city")
                            .line1("line1")
                            .line2("line2")
                            .postalCode("postal_code")
                            .state("state")
                            .build()
                    )
                    .taxConfiguration(
                        NewAvalaraTaxConfiguration.builder()
                            .taxExempt(true)
                            .taxProvider(NewAvalaraTaxConfiguration.TaxProvider.AVALARA)
                            .automaticTaxEnabled(true)
                            .taxExemptionCode("tax_exemption_code")
                            .build()
                    )
                    .taxId(
                        CustomerTaxId.builder()
                            .country(CustomerTaxId.Country.AD)
                            .type(CustomerTaxId.Type.AD_NRT)
                            .value("value")
                            .build()
                    )
                    .addTaxId(
                        CustomerTaxId.builder()
                            .country(CustomerTaxId.Country.AD)
                            .type(CustomerTaxId.Type.AD_NRT)
                            .value("value")
                            .build()
                    )
                    .build()
            )

        customer.validate()
    }
}
