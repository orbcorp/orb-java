// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.withorb.api.core.ClientOptions
import com.withorb.api.core.RequestOptions
import com.withorb.api.core.http.HttpResponse
import com.withorb.api.core.http.HttpResponseFor
import com.withorb.api.models.Customer
import com.withorb.api.models.CustomerCreateParams
import com.withorb.api.models.CustomerCreatePortalSessionByExternalIdParams
import com.withorb.api.models.CustomerCreatePortalSessionByExternalIdResponse
import com.withorb.api.models.CustomerCreatePortalSessionParams
import com.withorb.api.models.CustomerCreatePortalSessionResponse
import com.withorb.api.models.CustomerDeleteParams
import com.withorb.api.models.CustomerFetchByExternalIdParams
import com.withorb.api.models.CustomerFetchParams
import com.withorb.api.models.CustomerListPage
import com.withorb.api.models.CustomerListParams
import com.withorb.api.models.CustomerResetPortalUrlByExternalIdParams
import com.withorb.api.models.CustomerResetPortalUrlParams
import com.withorb.api.models.CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams
import com.withorb.api.models.CustomerSyncPaymentMethodsFromGatewayParams
import com.withorb.api.models.CustomerUpdateByExternalIdParams
import com.withorb.api.models.CustomerUpdateParams
import com.withorb.api.services.blocking.customers.BalanceTransactionService
import com.withorb.api.services.blocking.customers.CostService
import com.withorb.api.services.blocking.customers.CreditService
import com.withorb.api.services.blocking.customers.PaymentGatewayConnectionService
import java.util.function.Consumer

/**
 * A customer is a buyer of your products, and the other party to the billing relationship.
 *
 * In Orb, customers are assigned system generated identifiers automatically, but it's often
 * desirable to have these match existing identifiers in your system. To avoid having to denormalize
 * Orb ID information, you can pass in an `external_customer_id` with your own identifier. See
 * [Customer ID Aliases](/events-and-metrics/customer-aliases) for further information about how
 * these aliases work in Orb.
 *
 * In addition to having an identifier in your system, a customer may exist in a payment provider
 * solution like Stripe. Use the `payment_provider_id` and the `payment_provider` enum field to
 * express this mapping.
 *
 * A customer also has a timezone (from the standard
 * [IANA timezone database](https://www.iana.org/time-zones)), which defaults to your account's
 * timezone. See [Timezone localization](/essentials/timezones) for information on what this
 * timezone parameter influences within Orb.
 */
interface CustomerService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CustomerService

    /**
     * A customer is a buyer of your products, and the other party to the billing relationship.
     *
     * In Orb, customers are assigned system generated identifiers automatically, but it's often
     * desirable to have these match existing identifiers in your system. To avoid having to
     * denormalize Orb ID information, you can pass in an `external_customer_id` with your own
     * identifier. See [Customer ID Aliases](/events-and-metrics/customer-aliases) for further
     * information about how these aliases work in Orb.
     *
     * In addition to having an identifier in your system, a customer may exist in a payment
     * provider solution like Stripe. Use the `payment_provider_id` and the `payment_provider` enum
     * field to express this mapping.
     *
     * A customer also has a timezone (from the standard
     * [IANA timezone database](https://www.iana.org/time-zones)), which defaults to your account's
     * timezone. See [Timezone localization](/essentials/timezones) for information on what this
     * timezone parameter influences within Orb.
     */
    fun costs(): CostService

    /**
     * The [Credit Ledger Entry resource](/product-catalog/prepurchase) models prepaid credits
     * within Orb.
     */
    fun credits(): CreditService

    /**
     * A customer is a buyer of your products, and the other party to the billing relationship.
     *
     * In Orb, customers are assigned system generated identifiers automatically, but it's often
     * desirable to have these match existing identifiers in your system. To avoid having to
     * denormalize Orb ID information, you can pass in an `external_customer_id` with your own
     * identifier. See [Customer ID Aliases](/events-and-metrics/customer-aliases) for further
     * information about how these aliases work in Orb.
     *
     * In addition to having an identifier in your system, a customer may exist in a payment
     * provider solution like Stripe. Use the `payment_provider_id` and the `payment_provider` enum
     * field to express this mapping.
     *
     * A customer also has a timezone (from the standard
     * [IANA timezone database](https://www.iana.org/time-zones)), which defaults to your account's
     * timezone. See [Timezone localization](/essentials/timezones) for information on what this
     * timezone parameter influences within Orb.
     */
    fun balanceTransactions(): BalanceTransactionService

    /**
     * A customer is a buyer of your products, and the other party to the billing relationship.
     *
     * In Orb, customers are assigned system generated identifiers automatically, but it's often
     * desirable to have these match existing identifiers in your system. To avoid having to
     * denormalize Orb ID information, you can pass in an `external_customer_id` with your own
     * identifier. See [Customer ID Aliases](/events-and-metrics/customer-aliases) for further
     * information about how these aliases work in Orb.
     *
     * In addition to having an identifier in your system, a customer may exist in a payment
     * provider solution like Stripe. Use the `payment_provider_id` and the `payment_provider` enum
     * field to express this mapping.
     *
     * A customer also has a timezone (from the standard
     * [IANA timezone database](https://www.iana.org/time-zones)), which defaults to your account's
     * timezone. See [Timezone localization](/essentials/timezones) for information on what this
     * timezone parameter influences within Orb.
     */
    fun paymentGatewayConnections(): PaymentGatewayConnectionService

    /**
     * This operation is used to create an Orb customer, who is party to the core billing
     * relationship. See [Customer](/core-concepts##customer) for an overview of the customer
     * resource.
     *
     * This endpoint is critical in the following Orb functionality:
     * * Automated charges can be configured by setting `payment_provider` and `payment_provider_id`
     *   to automatically issue invoices
     * * [Customer ID Aliases](/events-and-metrics/customer-aliases) can be configured by setting
     *   `external_customer_id`
     * * [Timezone localization](/essentials/timezones) can be configured on a per-customer basis by
     *   setting the `timezone` parameter
     */
    fun create(params: CustomerCreateParams): Customer = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: CustomerCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Customer

    /**
     * This endpoint can be used to update the `payment_provider`, `payment_provider_id`, `name`,
     * `email`, `email_delivery`, `tax_id`, `auto_collection`, `metadata`, `shipping_address`,
     * `billing_address`, `additional_emails`, and `currency` of an existing customer. `currency`
     * can only be set if it has not already been set on the customer. Other fields on a customer
     * are currently immutable.
     */
    fun update(customerId: String): Customer = update(customerId, CustomerUpdateParams.none())

    /** @see update */
    fun update(
        customerId: String,
        params: CustomerUpdateParams = CustomerUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Customer = update(params.toBuilder().customerId(customerId).build(), requestOptions)

    /** @see update */
    fun update(
        customerId: String,
        params: CustomerUpdateParams = CustomerUpdateParams.none(),
    ): Customer = update(customerId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: CustomerUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Customer

    /** @see update */
    fun update(params: CustomerUpdateParams): Customer = update(params, RequestOptions.none())

    /** @see update */
    fun update(customerId: String, requestOptions: RequestOptions): Customer =
        update(customerId, CustomerUpdateParams.none(), requestOptions)

    /**
     * This endpoint returns a list of all customers for an account. The list of customers is
     * ordered starting from the most recently created customer. This endpoint follows Orb's
     * [standardized pagination format](/api-reference/pagination).
     *
     * See [Customer](/core-concepts##customer) for an overview of the customer model.
     */
    fun list(): CustomerListPage = list(CustomerListParams.none())

    /** @see list */
    fun list(
        params: CustomerListParams = CustomerListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CustomerListPage

    /** @see list */
    fun list(params: CustomerListParams = CustomerListParams.none()): CustomerListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CustomerListPage =
        list(CustomerListParams.none(), requestOptions)

    /**
     * This performs a deletion of this customer, its subscriptions, and its invoices, provided the
     * customer does not have any issued invoices. Customers with issued invoices cannot be deleted.
     * This operation is irreversible. Note that this is a _soft_ deletion, but the data will be
     * inaccessible through the API and Orb dashboard.
     *
     * For a hard-deletion, please reach out to the Orb team directly.
     *
     * **Note**: This operation happens asynchronously and can be expected to take a few minutes to
     * propagate to related resources. However, querying for the customer on subsequent GET requests
     * while deletion is in process will reflect its deletion.
     */
    fun delete(customerId: String) = delete(customerId, CustomerDeleteParams.none())

    /** @see delete */
    fun delete(
        customerId: String,
        params: CustomerDeleteParams = CustomerDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().customerId(customerId).build(), requestOptions)

    /** @see delete */
    fun delete(customerId: String, params: CustomerDeleteParams = CustomerDeleteParams.none()) =
        delete(customerId, params, RequestOptions.none())

    /** @see delete */
    fun delete(params: CustomerDeleteParams, requestOptions: RequestOptions = RequestOptions.none())

    /** @see delete */
    fun delete(params: CustomerDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(customerId: String, requestOptions: RequestOptions) =
        delete(customerId, CustomerDeleteParams.none(), requestOptions)

    /**
     * Creates a portal session for the customer, returning a short-lived URL that provides
     * authenticated access to the customer's billing portal. The session expires after
     * `expires_in_minutes` (default 60, max 180). By default, creating a new session invalidates
     * any other active portal sessions for the customer; pass `invalidate_existing=false` to allow
     * concurrent sessions.
     */
    fun createPortalSession(customerId: String): CustomerCreatePortalSessionResponse =
        createPortalSession(customerId, CustomerCreatePortalSessionParams.none())

    /** @see createPortalSession */
    fun createPortalSession(
        customerId: String,
        params: CustomerCreatePortalSessionParams = CustomerCreatePortalSessionParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CustomerCreatePortalSessionResponse =
        createPortalSession(params.toBuilder().customerId(customerId).build(), requestOptions)

    /** @see createPortalSession */
    fun createPortalSession(
        customerId: String,
        params: CustomerCreatePortalSessionParams = CustomerCreatePortalSessionParams.none(),
    ): CustomerCreatePortalSessionResponse =
        createPortalSession(customerId, params, RequestOptions.none())

    /** @see createPortalSession */
    fun createPortalSession(
        params: CustomerCreatePortalSessionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CustomerCreatePortalSessionResponse

    /** @see createPortalSession */
    fun createPortalSession(
        params: CustomerCreatePortalSessionParams
    ): CustomerCreatePortalSessionResponse = createPortalSession(params, RequestOptions.none())

    /** @see createPortalSession */
    fun createPortalSession(
        customerId: String,
        requestOptions: RequestOptions,
    ): CustomerCreatePortalSessionResponse =
        createPortalSession(customerId, CustomerCreatePortalSessionParams.none(), requestOptions)

    /**
     * Creates a portal session for the customer, returning a short-lived URL that provides
     * authenticated access to the customer's billing portal. The session expires after
     * `expires_in_minutes` (default 60, max 180). By default, creating a new session invalidates
     * any other active portal sessions for the customer; pass `invalidate_existing=false` to allow
     * concurrent sessions.
     */
    fun createPortalSessionByExternalId(
        externalCustomerId: String
    ): CustomerCreatePortalSessionByExternalIdResponse =
        createPortalSessionByExternalId(
            externalCustomerId,
            CustomerCreatePortalSessionByExternalIdParams.none(),
        )

    /** @see createPortalSessionByExternalId */
    fun createPortalSessionByExternalId(
        externalCustomerId: String,
        params: CustomerCreatePortalSessionByExternalIdParams =
            CustomerCreatePortalSessionByExternalIdParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CustomerCreatePortalSessionByExternalIdResponse =
        createPortalSessionByExternalId(
            params.toBuilder().externalCustomerId(externalCustomerId).build(),
            requestOptions,
        )

    /** @see createPortalSessionByExternalId */
    fun createPortalSessionByExternalId(
        externalCustomerId: String,
        params: CustomerCreatePortalSessionByExternalIdParams =
            CustomerCreatePortalSessionByExternalIdParams.none(),
    ): CustomerCreatePortalSessionByExternalIdResponse =
        createPortalSessionByExternalId(externalCustomerId, params, RequestOptions.none())

    /** @see createPortalSessionByExternalId */
    fun createPortalSessionByExternalId(
        params: CustomerCreatePortalSessionByExternalIdParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CustomerCreatePortalSessionByExternalIdResponse

    /** @see createPortalSessionByExternalId */
    fun createPortalSessionByExternalId(
        params: CustomerCreatePortalSessionByExternalIdParams
    ): CustomerCreatePortalSessionByExternalIdResponse =
        createPortalSessionByExternalId(params, RequestOptions.none())

    /** @see createPortalSessionByExternalId */
    fun createPortalSessionByExternalId(
        externalCustomerId: String,
        requestOptions: RequestOptions,
    ): CustomerCreatePortalSessionByExternalIdResponse =
        createPortalSessionByExternalId(
            externalCustomerId,
            CustomerCreatePortalSessionByExternalIdParams.none(),
            requestOptions,
        )

    /**
     * This endpoint is used to fetch customer details given an identifier. If the `Customer` is in
     * the process of being deleted, only the properties `id` and `deleted: true` will be returned.
     *
     * See the [Customer resource](/core-concepts#customer) for a full discussion of the Customer
     * model.
     */
    fun fetch(customerId: String): Customer = fetch(customerId, CustomerFetchParams.none())

    /** @see fetch */
    fun fetch(
        customerId: String,
        params: CustomerFetchParams = CustomerFetchParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Customer = fetch(params.toBuilder().customerId(customerId).build(), requestOptions)

    /** @see fetch */
    fun fetch(
        customerId: String,
        params: CustomerFetchParams = CustomerFetchParams.none(),
    ): Customer = fetch(customerId, params, RequestOptions.none())

    /** @see fetch */
    fun fetch(
        params: CustomerFetchParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Customer

    /** @see fetch */
    fun fetch(params: CustomerFetchParams): Customer = fetch(params, RequestOptions.none())

    /** @see fetch */
    fun fetch(customerId: String, requestOptions: RequestOptions): Customer =
        fetch(customerId, CustomerFetchParams.none(), requestOptions)

    /**
     * This endpoint is used to fetch customer details given an `external_customer_id` (see
     * [Customer ID Aliases](/events-and-metrics/customer-aliases)).
     *
     * Note that the resource and semantics of this endpoint exactly mirror
     * [Get Customer](fetch-customer).
     */
    fun fetchByExternalId(externalCustomerId: String): Customer =
        fetchByExternalId(externalCustomerId, CustomerFetchByExternalIdParams.none())

    /** @see fetchByExternalId */
    fun fetchByExternalId(
        externalCustomerId: String,
        params: CustomerFetchByExternalIdParams = CustomerFetchByExternalIdParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Customer =
        fetchByExternalId(
            params.toBuilder().externalCustomerId(externalCustomerId).build(),
            requestOptions,
        )

    /** @see fetchByExternalId */
    fun fetchByExternalId(
        externalCustomerId: String,
        params: CustomerFetchByExternalIdParams = CustomerFetchByExternalIdParams.none(),
    ): Customer = fetchByExternalId(externalCustomerId, params, RequestOptions.none())

    /** @see fetchByExternalId */
    fun fetchByExternalId(
        params: CustomerFetchByExternalIdParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Customer

    /** @see fetchByExternalId */
    fun fetchByExternalId(params: CustomerFetchByExternalIdParams): Customer =
        fetchByExternalId(params, RequestOptions.none())

    /** @see fetchByExternalId */
    fun fetchByExternalId(externalCustomerId: String, requestOptions: RequestOptions): Customer =
        fetchByExternalId(
            externalCustomerId,
            CustomerFetchByExternalIdParams.none(),
            requestOptions,
        )

    /**
     * Resets the customer's permanent portal URL. The existing `portal_url` stops working
     * immediately and the returned customer has a new `portal_url`. Short-lived URLs created with
     * [Create portal session](create-customer-portal-session) are not affected.
     */
    fun resetPortalUrl(customerId: String): Customer =
        resetPortalUrl(customerId, CustomerResetPortalUrlParams.none())

    /** @see resetPortalUrl */
    fun resetPortalUrl(
        customerId: String,
        params: CustomerResetPortalUrlParams = CustomerResetPortalUrlParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Customer = resetPortalUrl(params.toBuilder().customerId(customerId).build(), requestOptions)

    /** @see resetPortalUrl */
    fun resetPortalUrl(
        customerId: String,
        params: CustomerResetPortalUrlParams = CustomerResetPortalUrlParams.none(),
    ): Customer = resetPortalUrl(customerId, params, RequestOptions.none())

    /** @see resetPortalUrl */
    fun resetPortalUrl(
        params: CustomerResetPortalUrlParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Customer

    /** @see resetPortalUrl */
    fun resetPortalUrl(params: CustomerResetPortalUrlParams): Customer =
        resetPortalUrl(params, RequestOptions.none())

    /** @see resetPortalUrl */
    fun resetPortalUrl(customerId: String, requestOptions: RequestOptions): Customer =
        resetPortalUrl(customerId, CustomerResetPortalUrlParams.none(), requestOptions)

    /**
     * Resets the customer's permanent portal URL. The existing `portal_url` stops working
     * immediately and the returned customer has a new `portal_url`. Short-lived URLs created with
     * [Create portal session](create-customer-portal-session) are not affected.
     */
    fun resetPortalUrlByExternalId(externalCustomerId: String): Customer =
        resetPortalUrlByExternalId(
            externalCustomerId,
            CustomerResetPortalUrlByExternalIdParams.none(),
        )

    /** @see resetPortalUrlByExternalId */
    fun resetPortalUrlByExternalId(
        externalCustomerId: String,
        params: CustomerResetPortalUrlByExternalIdParams =
            CustomerResetPortalUrlByExternalIdParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Customer =
        resetPortalUrlByExternalId(
            params.toBuilder().externalCustomerId(externalCustomerId).build(),
            requestOptions,
        )

    /** @see resetPortalUrlByExternalId */
    fun resetPortalUrlByExternalId(
        externalCustomerId: String,
        params: CustomerResetPortalUrlByExternalIdParams =
            CustomerResetPortalUrlByExternalIdParams.none(),
    ): Customer = resetPortalUrlByExternalId(externalCustomerId, params, RequestOptions.none())

    /** @see resetPortalUrlByExternalId */
    fun resetPortalUrlByExternalId(
        params: CustomerResetPortalUrlByExternalIdParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Customer

    /** @see resetPortalUrlByExternalId */
    fun resetPortalUrlByExternalId(params: CustomerResetPortalUrlByExternalIdParams): Customer =
        resetPortalUrlByExternalId(params, RequestOptions.none())

    /** @see resetPortalUrlByExternalId */
    fun resetPortalUrlByExternalId(
        externalCustomerId: String,
        requestOptions: RequestOptions,
    ): Customer =
        resetPortalUrlByExternalId(
            externalCustomerId,
            CustomerResetPortalUrlByExternalIdParams.none(),
            requestOptions,
        )

    /**
     * Sync Orb's payment methods for the customer with their gateway.
     *
     * This method can be called before taking an action that may cause the customer to be charged,
     * ensuring that the most up-to-date payment method is charged.
     *
     * **Note**: This functionality is currently only available for Stripe.
     */
    fun syncPaymentMethodsFromGateway(customerId: String) =
        syncPaymentMethodsFromGateway(
            customerId,
            CustomerSyncPaymentMethodsFromGatewayParams.none(),
        )

    /** @see syncPaymentMethodsFromGateway */
    fun syncPaymentMethodsFromGateway(
        customerId: String,
        params: CustomerSyncPaymentMethodsFromGatewayParams =
            CustomerSyncPaymentMethodsFromGatewayParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) =
        syncPaymentMethodsFromGateway(
            params.toBuilder().customerId(customerId).build(),
            requestOptions,
        )

    /** @see syncPaymentMethodsFromGateway */
    fun syncPaymentMethodsFromGateway(
        customerId: String,
        params: CustomerSyncPaymentMethodsFromGatewayParams =
            CustomerSyncPaymentMethodsFromGatewayParams.none(),
    ) = syncPaymentMethodsFromGateway(customerId, params, RequestOptions.none())

    /** @see syncPaymentMethodsFromGateway */
    fun syncPaymentMethodsFromGateway(
        params: CustomerSyncPaymentMethodsFromGatewayParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see syncPaymentMethodsFromGateway */
    fun syncPaymentMethodsFromGateway(params: CustomerSyncPaymentMethodsFromGatewayParams) =
        syncPaymentMethodsFromGateway(params, RequestOptions.none())

    /** @see syncPaymentMethodsFromGateway */
    fun syncPaymentMethodsFromGateway(customerId: String, requestOptions: RequestOptions) =
        syncPaymentMethodsFromGateway(
            customerId,
            CustomerSyncPaymentMethodsFromGatewayParams.none(),
            requestOptions,
        )

    /**
     * Sync Orb's payment methods for the customer with their gateway.
     *
     * This method can be called before taking an action that may cause the customer to be charged,
     * ensuring that the most up-to-date payment method is charged.
     *
     * **Note**: This functionality is currently only available for Stripe.
     */
    fun syncPaymentMethodsFromGatewayByExternalCustomerId(externalCustomerId: String) =
        syncPaymentMethodsFromGatewayByExternalCustomerId(
            externalCustomerId,
            CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams.none(),
        )

    /** @see syncPaymentMethodsFromGatewayByExternalCustomerId */
    fun syncPaymentMethodsFromGatewayByExternalCustomerId(
        externalCustomerId: String,
        params: CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams =
            CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) =
        syncPaymentMethodsFromGatewayByExternalCustomerId(
            params.toBuilder().externalCustomerId(externalCustomerId).build(),
            requestOptions,
        )

    /** @see syncPaymentMethodsFromGatewayByExternalCustomerId */
    fun syncPaymentMethodsFromGatewayByExternalCustomerId(
        externalCustomerId: String,
        params: CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams =
            CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams.none(),
    ) =
        syncPaymentMethodsFromGatewayByExternalCustomerId(
            externalCustomerId,
            params,
            RequestOptions.none(),
        )

    /** @see syncPaymentMethodsFromGatewayByExternalCustomerId */
    fun syncPaymentMethodsFromGatewayByExternalCustomerId(
        params: CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see syncPaymentMethodsFromGatewayByExternalCustomerId */
    fun syncPaymentMethodsFromGatewayByExternalCustomerId(
        params: CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams
    ) = syncPaymentMethodsFromGatewayByExternalCustomerId(params, RequestOptions.none())

    /** @see syncPaymentMethodsFromGatewayByExternalCustomerId */
    fun syncPaymentMethodsFromGatewayByExternalCustomerId(
        externalCustomerId: String,
        requestOptions: RequestOptions,
    ) =
        syncPaymentMethodsFromGatewayByExternalCustomerId(
            externalCustomerId,
            CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams.none(),
            requestOptions,
        )

    /**
     * This endpoint is used to update customer details given an `external_customer_id` (see
     * [Customer ID Aliases](/events-and-metrics/customer-aliases)). Note that the resource and
     * semantics of this endpoint exactly mirror [Update Customer](update-customer).
     */
    fun updateByExternalId(id: String): Customer =
        updateByExternalId(id, CustomerUpdateByExternalIdParams.none())

    /** @see updateByExternalId */
    fun updateByExternalId(
        id: String,
        params: CustomerUpdateByExternalIdParams = CustomerUpdateByExternalIdParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Customer = updateByExternalId(params.toBuilder().id(id).build(), requestOptions)

    /** @see updateByExternalId */
    fun updateByExternalId(
        id: String,
        params: CustomerUpdateByExternalIdParams = CustomerUpdateByExternalIdParams.none(),
    ): Customer = updateByExternalId(id, params, RequestOptions.none())

    /** @see updateByExternalId */
    fun updateByExternalId(
        params: CustomerUpdateByExternalIdParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Customer

    /** @see updateByExternalId */
    fun updateByExternalId(params: CustomerUpdateByExternalIdParams): Customer =
        updateByExternalId(params, RequestOptions.none())

    /** @see updateByExternalId */
    fun updateByExternalId(id: String, requestOptions: RequestOptions): Customer =
        updateByExternalId(id, CustomerUpdateByExternalIdParams.none(), requestOptions)

    /** A view of [CustomerService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): CustomerService.WithRawResponse

        /**
         * A customer is a buyer of your products, and the other party to the billing relationship.
         *
         * In Orb, customers are assigned system generated identifiers automatically, but it's often
         * desirable to have these match existing identifiers in your system. To avoid having to
         * denormalize Orb ID information, you can pass in an `external_customer_id` with your own
         * identifier. See [Customer ID Aliases](/events-and-metrics/customer-aliases) for further
         * information about how these aliases work in Orb.
         *
         * In addition to having an identifier in your system, a customer may exist in a payment
         * provider solution like Stripe. Use the `payment_provider_id` and the `payment_provider`
         * enum field to express this mapping.
         *
         * A customer also has a timezone (from the standard
         * [IANA timezone database](https://www.iana.org/time-zones)), which defaults to your
         * account's timezone. See [Timezone localization](/essentials/timezones) for information on
         * what this timezone parameter influences within Orb.
         */
        fun costs(): CostService.WithRawResponse

        /**
         * The [Credit Ledger Entry resource](/product-catalog/prepurchase) models prepaid credits
         * within Orb.
         */
        fun credits(): CreditService.WithRawResponse

        /**
         * A customer is a buyer of your products, and the other party to the billing relationship.
         *
         * In Orb, customers are assigned system generated identifiers automatically, but it's often
         * desirable to have these match existing identifiers in your system. To avoid having to
         * denormalize Orb ID information, you can pass in an `external_customer_id` with your own
         * identifier. See [Customer ID Aliases](/events-and-metrics/customer-aliases) for further
         * information about how these aliases work in Orb.
         *
         * In addition to having an identifier in your system, a customer may exist in a payment
         * provider solution like Stripe. Use the `payment_provider_id` and the `payment_provider`
         * enum field to express this mapping.
         *
         * A customer also has a timezone (from the standard
         * [IANA timezone database](https://www.iana.org/time-zones)), which defaults to your
         * account's timezone. See [Timezone localization](/essentials/timezones) for information on
         * what this timezone parameter influences within Orb.
         */
        fun balanceTransactions(): BalanceTransactionService.WithRawResponse

        /**
         * A customer is a buyer of your products, and the other party to the billing relationship.
         *
         * In Orb, customers are assigned system generated identifiers automatically, but it's often
         * desirable to have these match existing identifiers in your system. To avoid having to
         * denormalize Orb ID information, you can pass in an `external_customer_id` with your own
         * identifier. See [Customer ID Aliases](/events-and-metrics/customer-aliases) for further
         * information about how these aliases work in Orb.
         *
         * In addition to having an identifier in your system, a customer may exist in a payment
         * provider solution like Stripe. Use the `payment_provider_id` and the `payment_provider`
         * enum field to express this mapping.
         *
         * A customer also has a timezone (from the standard
         * [IANA timezone database](https://www.iana.org/time-zones)), which defaults to your
         * account's timezone. See [Timezone localization](/essentials/timezones) for information on
         * what this timezone parameter influences within Orb.
         */
        fun paymentGatewayConnections(): PaymentGatewayConnectionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /customers`, but is otherwise the same as
         * [CustomerService.create].
         */
        @MustBeClosed
        fun create(params: CustomerCreateParams): HttpResponseFor<Customer> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: CustomerCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Customer>

        /**
         * Returns a raw HTTP response for `put /customers/{customer_id}`, but is otherwise the same
         * as [CustomerService.update].
         */
        @MustBeClosed
        fun update(customerId: String): HttpResponseFor<Customer> =
            update(customerId, CustomerUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            customerId: String,
            params: CustomerUpdateParams = CustomerUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Customer> =
            update(params.toBuilder().customerId(customerId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            customerId: String,
            params: CustomerUpdateParams = CustomerUpdateParams.none(),
        ): HttpResponseFor<Customer> = update(customerId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: CustomerUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Customer>

        /** @see update */
        @MustBeClosed
        fun update(params: CustomerUpdateParams): HttpResponseFor<Customer> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(customerId: String, requestOptions: RequestOptions): HttpResponseFor<Customer> =
            update(customerId, CustomerUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /customers`, but is otherwise the same as
         * [CustomerService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<CustomerListPage> = list(CustomerListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: CustomerListParams = CustomerListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CustomerListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: CustomerListParams = CustomerListParams.none()
        ): HttpResponseFor<CustomerListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<CustomerListPage> =
            list(CustomerListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /customers/{customer_id}`, but is otherwise the
         * same as [CustomerService.delete].
         */
        @MustBeClosed
        fun delete(customerId: String): HttpResponse =
            delete(customerId, CustomerDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            customerId: String,
            params: CustomerDeleteParams = CustomerDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().customerId(customerId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            customerId: String,
            params: CustomerDeleteParams = CustomerDeleteParams.none(),
        ): HttpResponse = delete(customerId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: CustomerDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @MustBeClosed
        fun delete(params: CustomerDeleteParams): HttpResponse =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(customerId: String, requestOptions: RequestOptions): HttpResponse =
            delete(customerId, CustomerDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /customers/{customer_id}/portal_sessions`, but is
         * otherwise the same as [CustomerService.createPortalSession].
         */
        @MustBeClosed
        fun createPortalSession(
            customerId: String
        ): HttpResponseFor<CustomerCreatePortalSessionResponse> =
            createPortalSession(customerId, CustomerCreatePortalSessionParams.none())

        /** @see createPortalSession */
        @MustBeClosed
        fun createPortalSession(
            customerId: String,
            params: CustomerCreatePortalSessionParams = CustomerCreatePortalSessionParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CustomerCreatePortalSessionResponse> =
            createPortalSession(params.toBuilder().customerId(customerId).build(), requestOptions)

        /** @see createPortalSession */
        @MustBeClosed
        fun createPortalSession(
            customerId: String,
            params: CustomerCreatePortalSessionParams = CustomerCreatePortalSessionParams.none(),
        ): HttpResponseFor<CustomerCreatePortalSessionResponse> =
            createPortalSession(customerId, params, RequestOptions.none())

        /** @see createPortalSession */
        @MustBeClosed
        fun createPortalSession(
            params: CustomerCreatePortalSessionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CustomerCreatePortalSessionResponse>

        /** @see createPortalSession */
        @MustBeClosed
        fun createPortalSession(
            params: CustomerCreatePortalSessionParams
        ): HttpResponseFor<CustomerCreatePortalSessionResponse> =
            createPortalSession(params, RequestOptions.none())

        /** @see createPortalSession */
        @MustBeClosed
        fun createPortalSession(
            customerId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CustomerCreatePortalSessionResponse> =
            createPortalSession(
                customerId,
                CustomerCreatePortalSessionParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `post
         * /customers/external_customer_id/{external_customer_id}/portal_sessions`, but is otherwise
         * the same as [CustomerService.createPortalSessionByExternalId].
         */
        @MustBeClosed
        fun createPortalSessionByExternalId(
            externalCustomerId: String
        ): HttpResponseFor<CustomerCreatePortalSessionByExternalIdResponse> =
            createPortalSessionByExternalId(
                externalCustomerId,
                CustomerCreatePortalSessionByExternalIdParams.none(),
            )

        /** @see createPortalSessionByExternalId */
        @MustBeClosed
        fun createPortalSessionByExternalId(
            externalCustomerId: String,
            params: CustomerCreatePortalSessionByExternalIdParams =
                CustomerCreatePortalSessionByExternalIdParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CustomerCreatePortalSessionByExternalIdResponse> =
            createPortalSessionByExternalId(
                params.toBuilder().externalCustomerId(externalCustomerId).build(),
                requestOptions,
            )

        /** @see createPortalSessionByExternalId */
        @MustBeClosed
        fun createPortalSessionByExternalId(
            externalCustomerId: String,
            params: CustomerCreatePortalSessionByExternalIdParams =
                CustomerCreatePortalSessionByExternalIdParams.none(),
        ): HttpResponseFor<CustomerCreatePortalSessionByExternalIdResponse> =
            createPortalSessionByExternalId(externalCustomerId, params, RequestOptions.none())

        /** @see createPortalSessionByExternalId */
        @MustBeClosed
        fun createPortalSessionByExternalId(
            params: CustomerCreatePortalSessionByExternalIdParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CustomerCreatePortalSessionByExternalIdResponse>

        /** @see createPortalSessionByExternalId */
        @MustBeClosed
        fun createPortalSessionByExternalId(
            params: CustomerCreatePortalSessionByExternalIdParams
        ): HttpResponseFor<CustomerCreatePortalSessionByExternalIdResponse> =
            createPortalSessionByExternalId(params, RequestOptions.none())

        /** @see createPortalSessionByExternalId */
        @MustBeClosed
        fun createPortalSessionByExternalId(
            externalCustomerId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CustomerCreatePortalSessionByExternalIdResponse> =
            createPortalSessionByExternalId(
                externalCustomerId,
                CustomerCreatePortalSessionByExternalIdParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `get /customers/{customer_id}`, but is otherwise the same
         * as [CustomerService.fetch].
         */
        @MustBeClosed
        fun fetch(customerId: String): HttpResponseFor<Customer> =
            fetch(customerId, CustomerFetchParams.none())

        /** @see fetch */
        @MustBeClosed
        fun fetch(
            customerId: String,
            params: CustomerFetchParams = CustomerFetchParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Customer> =
            fetch(params.toBuilder().customerId(customerId).build(), requestOptions)

        /** @see fetch */
        @MustBeClosed
        fun fetch(
            customerId: String,
            params: CustomerFetchParams = CustomerFetchParams.none(),
        ): HttpResponseFor<Customer> = fetch(customerId, params, RequestOptions.none())

        /** @see fetch */
        @MustBeClosed
        fun fetch(
            params: CustomerFetchParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Customer>

        /** @see fetch */
        @MustBeClosed
        fun fetch(params: CustomerFetchParams): HttpResponseFor<Customer> =
            fetch(params, RequestOptions.none())

        /** @see fetch */
        @MustBeClosed
        fun fetch(customerId: String, requestOptions: RequestOptions): HttpResponseFor<Customer> =
            fetch(customerId, CustomerFetchParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get
         * /customers/external_customer_id/{external_customer_id}`, but is otherwise the same as
         * [CustomerService.fetchByExternalId].
         */
        @MustBeClosed
        fun fetchByExternalId(externalCustomerId: String): HttpResponseFor<Customer> =
            fetchByExternalId(externalCustomerId, CustomerFetchByExternalIdParams.none())

        /** @see fetchByExternalId */
        @MustBeClosed
        fun fetchByExternalId(
            externalCustomerId: String,
            params: CustomerFetchByExternalIdParams = CustomerFetchByExternalIdParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Customer> =
            fetchByExternalId(
                params.toBuilder().externalCustomerId(externalCustomerId).build(),
                requestOptions,
            )

        /** @see fetchByExternalId */
        @MustBeClosed
        fun fetchByExternalId(
            externalCustomerId: String,
            params: CustomerFetchByExternalIdParams = CustomerFetchByExternalIdParams.none(),
        ): HttpResponseFor<Customer> =
            fetchByExternalId(externalCustomerId, params, RequestOptions.none())

        /** @see fetchByExternalId */
        @MustBeClosed
        fun fetchByExternalId(
            params: CustomerFetchByExternalIdParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Customer>

        /** @see fetchByExternalId */
        @MustBeClosed
        fun fetchByExternalId(params: CustomerFetchByExternalIdParams): HttpResponseFor<Customer> =
            fetchByExternalId(params, RequestOptions.none())

        /** @see fetchByExternalId */
        @MustBeClosed
        fun fetchByExternalId(
            externalCustomerId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Customer> =
            fetchByExternalId(
                externalCustomerId,
                CustomerFetchByExternalIdParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `post /customers/{customer_id}/reset_portal_url`, but is
         * otherwise the same as [CustomerService.resetPortalUrl].
         */
        @MustBeClosed
        fun resetPortalUrl(customerId: String): HttpResponseFor<Customer> =
            resetPortalUrl(customerId, CustomerResetPortalUrlParams.none())

        /** @see resetPortalUrl */
        @MustBeClosed
        fun resetPortalUrl(
            customerId: String,
            params: CustomerResetPortalUrlParams = CustomerResetPortalUrlParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Customer> =
            resetPortalUrl(params.toBuilder().customerId(customerId).build(), requestOptions)

        /** @see resetPortalUrl */
        @MustBeClosed
        fun resetPortalUrl(
            customerId: String,
            params: CustomerResetPortalUrlParams = CustomerResetPortalUrlParams.none(),
        ): HttpResponseFor<Customer> = resetPortalUrl(customerId, params, RequestOptions.none())

        /** @see resetPortalUrl */
        @MustBeClosed
        fun resetPortalUrl(
            params: CustomerResetPortalUrlParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Customer>

        /** @see resetPortalUrl */
        @MustBeClosed
        fun resetPortalUrl(params: CustomerResetPortalUrlParams): HttpResponseFor<Customer> =
            resetPortalUrl(params, RequestOptions.none())

        /** @see resetPortalUrl */
        @MustBeClosed
        fun resetPortalUrl(
            customerId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Customer> =
            resetPortalUrl(customerId, CustomerResetPortalUrlParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /customers/external_customer_id/{external_customer_id}/reset_portal_url`, but is
         * otherwise the same as [CustomerService.resetPortalUrlByExternalId].
         */
        @MustBeClosed
        fun resetPortalUrlByExternalId(externalCustomerId: String): HttpResponseFor<Customer> =
            resetPortalUrlByExternalId(
                externalCustomerId,
                CustomerResetPortalUrlByExternalIdParams.none(),
            )

        /** @see resetPortalUrlByExternalId */
        @MustBeClosed
        fun resetPortalUrlByExternalId(
            externalCustomerId: String,
            params: CustomerResetPortalUrlByExternalIdParams =
                CustomerResetPortalUrlByExternalIdParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Customer> =
            resetPortalUrlByExternalId(
                params.toBuilder().externalCustomerId(externalCustomerId).build(),
                requestOptions,
            )

        /** @see resetPortalUrlByExternalId */
        @MustBeClosed
        fun resetPortalUrlByExternalId(
            externalCustomerId: String,
            params: CustomerResetPortalUrlByExternalIdParams =
                CustomerResetPortalUrlByExternalIdParams.none(),
        ): HttpResponseFor<Customer> =
            resetPortalUrlByExternalId(externalCustomerId, params, RequestOptions.none())

        /** @see resetPortalUrlByExternalId */
        @MustBeClosed
        fun resetPortalUrlByExternalId(
            params: CustomerResetPortalUrlByExternalIdParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Customer>

        /** @see resetPortalUrlByExternalId */
        @MustBeClosed
        fun resetPortalUrlByExternalId(
            params: CustomerResetPortalUrlByExternalIdParams
        ): HttpResponseFor<Customer> = resetPortalUrlByExternalId(params, RequestOptions.none())

        /** @see resetPortalUrlByExternalId */
        @MustBeClosed
        fun resetPortalUrlByExternalId(
            externalCustomerId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Customer> =
            resetPortalUrlByExternalId(
                externalCustomerId,
                CustomerResetPortalUrlByExternalIdParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `post
         * /customers/{customer_id}/sync_payment_methods_from_gateway`, but is otherwise the same as
         * [CustomerService.syncPaymentMethodsFromGateway].
         */
        @MustBeClosed
        fun syncPaymentMethodsFromGateway(customerId: String): HttpResponse =
            syncPaymentMethodsFromGateway(
                customerId,
                CustomerSyncPaymentMethodsFromGatewayParams.none(),
            )

        /** @see syncPaymentMethodsFromGateway */
        @MustBeClosed
        fun syncPaymentMethodsFromGateway(
            customerId: String,
            params: CustomerSyncPaymentMethodsFromGatewayParams =
                CustomerSyncPaymentMethodsFromGatewayParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            syncPaymentMethodsFromGateway(
                params.toBuilder().customerId(customerId).build(),
                requestOptions,
            )

        /** @see syncPaymentMethodsFromGateway */
        @MustBeClosed
        fun syncPaymentMethodsFromGateway(
            customerId: String,
            params: CustomerSyncPaymentMethodsFromGatewayParams =
                CustomerSyncPaymentMethodsFromGatewayParams.none(),
        ): HttpResponse = syncPaymentMethodsFromGateway(customerId, params, RequestOptions.none())

        /** @see syncPaymentMethodsFromGateway */
        @MustBeClosed
        fun syncPaymentMethodsFromGateway(
            params: CustomerSyncPaymentMethodsFromGatewayParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see syncPaymentMethodsFromGateway */
        @MustBeClosed
        fun syncPaymentMethodsFromGateway(
            params: CustomerSyncPaymentMethodsFromGatewayParams
        ): HttpResponse = syncPaymentMethodsFromGateway(params, RequestOptions.none())

        /** @see syncPaymentMethodsFromGateway */
        @MustBeClosed
        fun syncPaymentMethodsFromGateway(
            customerId: String,
            requestOptions: RequestOptions,
        ): HttpResponse =
            syncPaymentMethodsFromGateway(
                customerId,
                CustomerSyncPaymentMethodsFromGatewayParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `post
         * /customers/external_customer_id/{external_customer_id}/sync_payment_methods_from_gateway`,
         * but is otherwise the same as
         * [CustomerService.syncPaymentMethodsFromGatewayByExternalCustomerId].
         */
        @MustBeClosed
        fun syncPaymentMethodsFromGatewayByExternalCustomerId(
            externalCustomerId: String
        ): HttpResponse =
            syncPaymentMethodsFromGatewayByExternalCustomerId(
                externalCustomerId,
                CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams.none(),
            )

        /** @see syncPaymentMethodsFromGatewayByExternalCustomerId */
        @MustBeClosed
        fun syncPaymentMethodsFromGatewayByExternalCustomerId(
            externalCustomerId: String,
            params: CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams =
                CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            syncPaymentMethodsFromGatewayByExternalCustomerId(
                params.toBuilder().externalCustomerId(externalCustomerId).build(),
                requestOptions,
            )

        /** @see syncPaymentMethodsFromGatewayByExternalCustomerId */
        @MustBeClosed
        fun syncPaymentMethodsFromGatewayByExternalCustomerId(
            externalCustomerId: String,
            params: CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams =
                CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams.none(),
        ): HttpResponse =
            syncPaymentMethodsFromGatewayByExternalCustomerId(
                externalCustomerId,
                params,
                RequestOptions.none(),
            )

        /** @see syncPaymentMethodsFromGatewayByExternalCustomerId */
        @MustBeClosed
        fun syncPaymentMethodsFromGatewayByExternalCustomerId(
            params: CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see syncPaymentMethodsFromGatewayByExternalCustomerId */
        @MustBeClosed
        fun syncPaymentMethodsFromGatewayByExternalCustomerId(
            params: CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams
        ): HttpResponse =
            syncPaymentMethodsFromGatewayByExternalCustomerId(params, RequestOptions.none())

        /** @see syncPaymentMethodsFromGatewayByExternalCustomerId */
        @MustBeClosed
        fun syncPaymentMethodsFromGatewayByExternalCustomerId(
            externalCustomerId: String,
            requestOptions: RequestOptions,
        ): HttpResponse =
            syncPaymentMethodsFromGatewayByExternalCustomerId(
                externalCustomerId,
                CustomerSyncPaymentMethodsFromGatewayByExternalCustomerIdParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `put
         * /customers/external_customer_id/{external_customer_id}`, but is otherwise the same as
         * [CustomerService.updateByExternalId].
         */
        @MustBeClosed
        fun updateByExternalId(id: String): HttpResponseFor<Customer> =
            updateByExternalId(id, CustomerUpdateByExternalIdParams.none())

        /** @see updateByExternalId */
        @MustBeClosed
        fun updateByExternalId(
            id: String,
            params: CustomerUpdateByExternalIdParams = CustomerUpdateByExternalIdParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Customer> =
            updateByExternalId(params.toBuilder().id(id).build(), requestOptions)

        /** @see updateByExternalId */
        @MustBeClosed
        fun updateByExternalId(
            id: String,
            params: CustomerUpdateByExternalIdParams = CustomerUpdateByExternalIdParams.none(),
        ): HttpResponseFor<Customer> = updateByExternalId(id, params, RequestOptions.none())

        /** @see updateByExternalId */
        @MustBeClosed
        fun updateByExternalId(
            params: CustomerUpdateByExternalIdParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Customer>

        /** @see updateByExternalId */
        @MustBeClosed
        fun updateByExternalId(
            params: CustomerUpdateByExternalIdParams
        ): HttpResponseFor<Customer> = updateByExternalId(params, RequestOptions.none())

        /** @see updateByExternalId */
        @MustBeClosed
        fun updateByExternalId(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Customer> =
            updateByExternalId(id, CustomerUpdateByExternalIdParams.none(), requestOptions)
    }
}
