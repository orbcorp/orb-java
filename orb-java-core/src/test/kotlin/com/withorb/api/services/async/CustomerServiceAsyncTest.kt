// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.services.async

import com.withorb.api.TestServerExtension
import com.withorb.api.client.okhttp.OrbOkHttpClientAsync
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
internal class CustomerServiceAsyncTest {

    @Test
    fun create() {
        val client =
            OrbOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerServiceAsync = client.customers()

        val customerFuture =
            customerServiceAsync.create(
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

        val customer = customerFuture.get()
        customer.validate()
    }

    @Test
    fun update() {
        val client =
            OrbOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerServiceAsync = client.customers()

        val customerFuture =
            customerServiceAsync.update(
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

        val customer = customerFuture.get()
        customer.validate()
    }

    @Test
    fun list() {
        val client =
            OrbOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerServiceAsync = client.customers()

        val pageFuture = customerServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun delete() {
        val client =
            OrbOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerServiceAsync = client.customers()

        val future = customerServiceAsync.delete("customer_id")

        val response = future.get()
    }

    @Test
    fun createPortalSession() {
        val client =
            OrbOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerServiceAsync = client.customers()

        val responseFuture =
            customerServiceAsync.createPortalSession(
                CustomerCreatePortalSessionParams.builder()
                    .customerId("customer_id")
                    .expiresInMinutes(1L)
                    .invalidateExisting(true)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Test
    fun createPortalSessionByExternalId() {
        val client =
            OrbOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerServiceAsync = client.customers()

        val responseFuture =
            customerServiceAsync.createPortalSessionByExternalId(
                CustomerCreatePortalSessionByExternalIdParams.builder()
                    .externalCustomerId("external_customer_id")
                    .expiresInMinutes(1L)
                    .invalidateExisting(true)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Test
    fun fetch() {
        val client =
            OrbOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerServiceAsync = client.customers()

        val customerFuture = customerServiceAsync.fetch("customer_id")

        val customer = customerFuture.get()
        customer.validate()
    }

    @Test
    fun fetchByExternalId() {
        val client =
            OrbOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerServiceAsync = client.customers()

        val customerFuture = customerServiceAsync.fetchByExternalId("external_customer_id")

        val customer = customerFuture.get()
        customer.validate()
    }

    @Test
    fun resetPortalUrl() {
        val client =
            OrbOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerServiceAsync = client.customers()

        val customerFuture = customerServiceAsync.resetPortalUrl("customer_id")

        val customer = customerFuture.get()
        customer.validate()
    }

    @Test
    fun resetPortalUrlByExternalId() {
        val client =
            OrbOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerServiceAsync = client.customers()

        val customerFuture = customerServiceAsync.resetPortalUrlByExternalId("external_customer_id")

        val customer = customerFuture.get()
        customer.validate()
    }

    @Test
    fun syncPaymentMethodsFromGateway() {
        val client =
            OrbOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerServiceAsync = client.customers()

        val future = customerServiceAsync.syncPaymentMethodsFromGateway("customer_id")

        val response = future.get()
    }

    @Test
    fun syncPaymentMethodsFromGatewayByExternalCustomerId() {
        val client =
            OrbOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerServiceAsync = client.customers()

        val future =
            customerServiceAsync.syncPaymentMethodsFromGatewayByExternalCustomerId(
                "external_customer_id"
            )

        val response = future.get()
    }

    @Test
    fun updateByExternalId() {
        val client =
            OrbOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val customerServiceAsync = client.customers()

        val customerFuture =
            customerServiceAsync.updateByExternalId(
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

        val customer = customerFuture.get()
        customer.validate()
    }
}
