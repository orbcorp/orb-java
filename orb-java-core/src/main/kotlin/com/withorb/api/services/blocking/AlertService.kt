// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.withorb.api.core.ClientOptions
import com.withorb.api.core.RequestOptions
import com.withorb.api.core.http.HttpResponse
import com.withorb.api.core.http.HttpResponseFor
import com.withorb.api.models.Alert
import com.withorb.api.models.AlertCreateForCustomerParams
import com.withorb.api.models.AlertCreateForExternalCustomerParams
import com.withorb.api.models.AlertCreateForPlanParams
import com.withorb.api.models.AlertCreateForSubscriptionParams
import com.withorb.api.models.AlertDeleteParams
import com.withorb.api.models.AlertDisableParams
import com.withorb.api.models.AlertEnableParams
import com.withorb.api.models.AlertListPage
import com.withorb.api.models.AlertListParams
import com.withorb.api.models.AlertRetrieveParams
import com.withorb.api.models.AlertUpdateParams
import java.util.function.Consumer

/**
 * [Alerts within Orb](/product-catalog/configuring-alerts) monitor spending, usage, or credit
 * balance and trigger webhooks when a threshold is exceeded.
 *
 * Alerts created through the API can be scoped to either customers or subscriptions.
 */
interface AlertService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AlertService

    /** This endpoint retrieves an alert by its ID. */
    fun retrieve(alertId: String): Alert = retrieve(alertId, AlertRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        alertId: String,
        params: AlertRetrieveParams = AlertRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert = retrieve(params.toBuilder().alertId(alertId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(alertId: String, params: AlertRetrieveParams = AlertRetrieveParams.none()): Alert =
        retrieve(alertId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: AlertRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /** @see retrieve */
    fun retrieve(params: AlertRetrieveParams): Alert = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(alertId: String, requestOptions: RequestOptions): Alert =
        retrieve(alertId, AlertRetrieveParams.none(), requestOptions)

    /**
     * This endpoint updates the thresholds of an alert. On cost alerts it also updates
     * `price_filters`, and on subscription-scoped grouped cost alerts `threshold_overrides`;
     * omitting either leaves it unchanged, and an empty list clears it.
     */
    fun update(alertConfigurationId: String, params: AlertUpdateParams): Alert =
        update(alertConfigurationId, params, RequestOptions.none())

    /** @see update */
    fun update(
        alertConfigurationId: String,
        params: AlertUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert =
        update(
            params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
            requestOptions,
        )

    /** @see update */
    fun update(params: AlertUpdateParams): Alert = update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: AlertUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /**
     * This endpoint returns a list of alerts within Orb.
     *
     * The request must specify one of `customer_id`, `external_customer_id`, or `subscription_id`.
     *
     * If querying by subscription_id, the endpoint will return the subscription level alerts as
     * well as the plan level alerts associated with the subscription.
     *
     * The list of alerts is ordered starting from the most recently created alert. This endpoint
     * follows Orb's [standardized pagination format](/api-reference/pagination).
     */
    fun list(): AlertListPage = list(AlertListParams.none())

    /** @see list */
    fun list(
        params: AlertListParams = AlertListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AlertListPage

    /** @see list */
    fun list(params: AlertListParams = AlertListParams.none()): AlertListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): AlertListPage =
        list(AlertListParams.none(), requestOptions)

    /**
     * This endpoint deletes a subscription or customer-scoped alert. The alert is soft-deleted: it
     * stops firing immediately and no longer appears in fetch or list responses, while the
     * underlying record is retained internally for audit.
     *
     * Plan-level alerts cannot be deleted via the API — disable them instead (`POST
     * /v1/alerts/{alert_configuration_id}/disable`). Their removal would need to be unwound from
     * every subscription the alert was propagated to, which isn't supported yet.
     */
    fun delete(alertConfigurationId: String) =
        delete(alertConfigurationId, AlertDeleteParams.none())

    /** @see delete */
    fun delete(
        alertConfigurationId: String,
        params: AlertDeleteParams = AlertDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) =
        delete(
            params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
            requestOptions,
        )

    /** @see delete */
    fun delete(alertConfigurationId: String, params: AlertDeleteParams = AlertDeleteParams.none()) =
        delete(alertConfigurationId, params, RequestOptions.none())

    /** @see delete */
    fun delete(params: AlertDeleteParams, requestOptions: RequestOptions = RequestOptions.none())

    /** @see delete */
    fun delete(params: AlertDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(alertConfigurationId: String, requestOptions: RequestOptions) =
        delete(alertConfigurationId, AlertDeleteParams.none(), requestOptions)

    /**
     * This endpoint creates a new alert to monitor a customer's credit balance. There are three
     * types of alerts that can be scoped to customers: `credit_balance_depleted`,
     * `credit_balance_dropped`, and `credit_balance_recovered`. Customers can have a maximum of one
     * of each type of alert per [credit balance currency](/product-catalog/prepurchase).
     * `credit_balance_dropped` alerts require a list of thresholds to be provided while
     * `credit_balance_depleted` and `credit_balance_recovered` alerts do not require thresholds.
     *
     * The first credit balance alert for a customer and currency records the customer's current
     * balance, which later evaluations compare against to detect a drop, depletion or recovery. By
     * default Orb computes that balance from live usage, which adds latency proportional to the
     * customer's usage queries. Pass the `Orb-Cache-Control: cache` header to use the usage Orb has
     * already processed instead. This is most useful when creating alerts for a customer you just
     * created: they have no processed usage yet, so their starting balance is their credit grants,
     * and Orb skips the usage queries. See
     * [cached usage responses](/api-reference/cached-responses).
     */
    fun createForCustomer(customerId: String, params: AlertCreateForCustomerParams): Alert =
        createForCustomer(customerId, params, RequestOptions.none())

    /** @see createForCustomer */
    fun createForCustomer(
        customerId: String,
        params: AlertCreateForCustomerParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert = createForCustomer(params.toBuilder().customerId(customerId).build(), requestOptions)

    /** @see createForCustomer */
    fun createForCustomer(params: AlertCreateForCustomerParams): Alert =
        createForCustomer(params, RequestOptions.none())

    /** @see createForCustomer */
    fun createForCustomer(
        params: AlertCreateForCustomerParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /**
     * This endpoint creates a new alert to monitor a customer's credit balance. There are three
     * types of alerts that can be scoped to customers: `credit_balance_depleted`,
     * `credit_balance_dropped`, and `credit_balance_recovered`. Customers can have a maximum of one
     * of each type of alert per [credit balance currency](/product-catalog/prepurchase).
     * `credit_balance_dropped` alerts require a list of thresholds to be provided while
     * `credit_balance_depleted` and `credit_balance_recovered` alerts do not require thresholds.
     *
     * The first credit balance alert for a customer and currency records the customer's current
     * balance, which later evaluations compare against to detect a drop, depletion or recovery. By
     * default Orb computes that balance from live usage, which adds latency proportional to the
     * customer's usage queries. Pass the `Orb-Cache-Control: cache` header to use the usage Orb has
     * already processed instead. This is most useful when creating alerts for a customer you just
     * created: they have no processed usage yet, so their starting balance is their credit grants,
     * and Orb skips the usage queries. See
     * [cached usage responses](/api-reference/cached-responses).
     */
    fun createForExternalCustomer(
        externalCustomerId: String,
        params: AlertCreateForExternalCustomerParams,
    ): Alert = createForExternalCustomer(externalCustomerId, params, RequestOptions.none())

    /** @see createForExternalCustomer */
    fun createForExternalCustomer(
        externalCustomerId: String,
        params: AlertCreateForExternalCustomerParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert =
        createForExternalCustomer(
            params.toBuilder().externalCustomerId(externalCustomerId).build(),
            requestOptions,
        )

    /** @see createForExternalCustomer */
    fun createForExternalCustomer(params: AlertCreateForExternalCustomerParams): Alert =
        createForExternalCustomer(params, RequestOptions.none())

    /** @see createForExternalCustomer */
    fun createForExternalCustomer(
        params: AlertCreateForExternalCustomerParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /**
     * This endpoint is used to create alerts at the plan level. Plan level alerts are automatically
     * propagated to all subscriptions associated with the plan. These alerts are scoped to a
     * specific plan version; if no version is specified, the active plan version is used.
     *
     * Plan level alerts can be of three types: `usage_exceeded`, `cost_exceeded`, or
     * `spend_exceeded`. A `usage_exceeded` alert is scoped to a particular metric and is triggered
     * when the usage of that metric exceeds predefined thresholds during the current billing cycle.
     * A `cost_exceeded` alert is triggered when the total amount due during the current billing
     * cycle surpasses predefined thresholds. `cost_exceeded` alerts do not include burndown of
     * pre-purchase credits. A `spend_exceeded` alert is triggered when the rated spend (the pricing
     * subtotal, before invoice-level adjustments and credits) denominated in the alert's currency
     * exceeds predefined thresholds during the current billing cycle; `price_filters` can scope
     * which prices contribute. Each plan can have one `cost_exceeded` alert, one `usage_exceeded`
     * alert per metric that is a part of the plan, and up to 50 `spend_exceeded` alerts, one per
     * combination of currency and `price_filters`, so separate products can each have their own
     * spend alert.
     */
    fun createForPlan(planId: String, params: AlertCreateForPlanParams): Alert =
        createForPlan(planId, params, RequestOptions.none())

    /** @see createForPlan */
    fun createForPlan(
        planId: String,
        params: AlertCreateForPlanParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert = createForPlan(params.toBuilder().planId(planId).build(), requestOptions)

    /** @see createForPlan */
    fun createForPlan(params: AlertCreateForPlanParams): Alert =
        createForPlan(params, RequestOptions.none())

    /** @see createForPlan */
    fun createForPlan(
        params: AlertCreateForPlanParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /**
     * This endpoint is used to create alerts at the subscription level.
     *
     * Subscription level alerts can be one of three types: `usage_exceeded`, `cost_exceeded`, or
     * `spend_exceeded`. A `usage_exceeded` alert is scoped to a particular metric and is triggered
     * when the usage of that metric exceeds predefined thresholds during the current billing cycle.
     * A `cost_exceeded` alert is triggered when the total amount due during the current billing
     * cycle surpasses predefined thresholds. `cost_exceeded` alerts do not include burndown of
     * pre-purchase credits. A `spend_exceeded` alert is triggered when the rated spend (the pricing
     * subtotal, before invoice-level adjustments and credits) denominated in the alert's currency
     * exceeds predefined thresholds during the current billing cycle; `price_filters` can scope
     * which prices contribute. Each subscription can have one `cost_exceeded` alert, one
     * `usage_exceeded` alert per metric that is a part of the subscription, and up to 50
     * `spend_exceeded` alerts, one per combination of currency and `price_filters`, so separate
     * products can each have their own spend alert.
     */
    fun createForSubscription(
        subscriptionId: String,
        params: AlertCreateForSubscriptionParams,
    ): Alert = createForSubscription(subscriptionId, params, RequestOptions.none())

    /** @see createForSubscription */
    fun createForSubscription(
        subscriptionId: String,
        params: AlertCreateForSubscriptionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert =
        createForSubscription(
            params.toBuilder().subscriptionId(subscriptionId).build(),
            requestOptions,
        )

    /** @see createForSubscription */
    fun createForSubscription(params: AlertCreateForSubscriptionParams): Alert =
        createForSubscription(params, RequestOptions.none())

    /** @see createForSubscription */
    fun createForSubscription(
        params: AlertCreateForSubscriptionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /**
     * This endpoint allows you to disable an alert. To disable a plan-level alert for a specific
     * subscription, you must include the `subscription_id`. The `subscription_id` is not required
     * for customer or subscription level alerts.
     */
    fun disable(alertConfigurationId: String): Alert =
        disable(alertConfigurationId, AlertDisableParams.none())

    /** @see disable */
    fun disable(
        alertConfigurationId: String,
        params: AlertDisableParams = AlertDisableParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert =
        disable(
            params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
            requestOptions,
        )

    /** @see disable */
    fun disable(
        alertConfigurationId: String,
        params: AlertDisableParams = AlertDisableParams.none(),
    ): Alert = disable(alertConfigurationId, params, RequestOptions.none())

    /** @see disable */
    fun disable(
        params: AlertDisableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /** @see disable */
    fun disable(params: AlertDisableParams): Alert = disable(params, RequestOptions.none())

    /** @see disable */
    fun disable(alertConfigurationId: String, requestOptions: RequestOptions): Alert =
        disable(alertConfigurationId, AlertDisableParams.none(), requestOptions)

    /**
     * This endpoint allows you to enable an alert. To enable a plan-level alert for a specific
     * subscription, you must include the `subscription_id`. The `subscription_id` is not required
     * for customer or subscription level alerts.
     */
    fun enable(alertConfigurationId: String): Alert =
        enable(alertConfigurationId, AlertEnableParams.none())

    /** @see enable */
    fun enable(
        alertConfigurationId: String,
        params: AlertEnableParams = AlertEnableParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert =
        enable(
            params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
            requestOptions,
        )

    /** @see enable */
    fun enable(
        alertConfigurationId: String,
        params: AlertEnableParams = AlertEnableParams.none(),
    ): Alert = enable(alertConfigurationId, params, RequestOptions.none())

    /** @see enable */
    fun enable(
        params: AlertEnableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Alert

    /** @see enable */
    fun enable(params: AlertEnableParams): Alert = enable(params, RequestOptions.none())

    /** @see enable */
    fun enable(alertConfigurationId: String, requestOptions: RequestOptions): Alert =
        enable(alertConfigurationId, AlertEnableParams.none(), requestOptions)

    /** A view of [AlertService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): AlertService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /alerts/{alert_id}`, but is otherwise the same as
         * [AlertService.retrieve].
         */
        @MustBeClosed
        fun retrieve(alertId: String): HttpResponseFor<Alert> =
            retrieve(alertId, AlertRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            alertId: String,
            params: AlertRetrieveParams = AlertRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            retrieve(params.toBuilder().alertId(alertId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            alertId: String,
            params: AlertRetrieveParams = AlertRetrieveParams.none(),
        ): HttpResponseFor<Alert> = retrieve(alertId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: AlertRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: AlertRetrieveParams): HttpResponseFor<Alert> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(alertId: String, requestOptions: RequestOptions): HttpResponseFor<Alert> =
            retrieve(alertId, AlertRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /alerts/{alert_configuration_id}`, but is otherwise
         * the same as [AlertService.update].
         */
        @MustBeClosed
        fun update(
            alertConfigurationId: String,
            params: AlertUpdateParams,
        ): HttpResponseFor<Alert> = update(alertConfigurationId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            alertConfigurationId: String,
            params: AlertUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            update(
                params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
                requestOptions,
            )

        /** @see update */
        @MustBeClosed
        fun update(params: AlertUpdateParams): HttpResponseFor<Alert> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: AlertUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /**
         * Returns a raw HTTP response for `get /alerts`, but is otherwise the same as
         * [AlertService.list].
         */
        @MustBeClosed fun list(): HttpResponseFor<AlertListPage> = list(AlertListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: AlertListParams = AlertListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AlertListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: AlertListParams = AlertListParams.none()): HttpResponseFor<AlertListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<AlertListPage> =
            list(AlertListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /alerts/{alert_configuration_id}`, but is
         * otherwise the same as [AlertService.delete].
         */
        @MustBeClosed
        fun delete(alertConfigurationId: String): HttpResponse =
            delete(alertConfigurationId, AlertDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            alertConfigurationId: String,
            params: AlertDeleteParams = AlertDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            delete(
                params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
                requestOptions,
            )

        /** @see delete */
        @MustBeClosed
        fun delete(
            alertConfigurationId: String,
            params: AlertDeleteParams = AlertDeleteParams.none(),
        ): HttpResponse = delete(alertConfigurationId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: AlertDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @MustBeClosed
        fun delete(params: AlertDeleteParams): HttpResponse = delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(alertConfigurationId: String, requestOptions: RequestOptions): HttpResponse =
            delete(alertConfigurationId, AlertDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /alerts/customer_id/{customer_id}`, but is
         * otherwise the same as [AlertService.createForCustomer].
         */
        @MustBeClosed
        fun createForCustomer(
            customerId: String,
            params: AlertCreateForCustomerParams,
        ): HttpResponseFor<Alert> = createForCustomer(customerId, params, RequestOptions.none())

        /** @see createForCustomer */
        @MustBeClosed
        fun createForCustomer(
            customerId: String,
            params: AlertCreateForCustomerParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            createForCustomer(params.toBuilder().customerId(customerId).build(), requestOptions)

        /** @see createForCustomer */
        @MustBeClosed
        fun createForCustomer(params: AlertCreateForCustomerParams): HttpResponseFor<Alert> =
            createForCustomer(params, RequestOptions.none())

        /** @see createForCustomer */
        @MustBeClosed
        fun createForCustomer(
            params: AlertCreateForCustomerParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /**
         * Returns a raw HTTP response for `post
         * /alerts/external_customer_id/{external_customer_id}`, but is otherwise the same as
         * [AlertService.createForExternalCustomer].
         */
        @MustBeClosed
        fun createForExternalCustomer(
            externalCustomerId: String,
            params: AlertCreateForExternalCustomerParams,
        ): HttpResponseFor<Alert> =
            createForExternalCustomer(externalCustomerId, params, RequestOptions.none())

        /** @see createForExternalCustomer */
        @MustBeClosed
        fun createForExternalCustomer(
            externalCustomerId: String,
            params: AlertCreateForExternalCustomerParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            createForExternalCustomer(
                params.toBuilder().externalCustomerId(externalCustomerId).build(),
                requestOptions,
            )

        /** @see createForExternalCustomer */
        @MustBeClosed
        fun createForExternalCustomer(
            params: AlertCreateForExternalCustomerParams
        ): HttpResponseFor<Alert> = createForExternalCustomer(params, RequestOptions.none())

        /** @see createForExternalCustomer */
        @MustBeClosed
        fun createForExternalCustomer(
            params: AlertCreateForExternalCustomerParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /**
         * Returns a raw HTTP response for `post /alerts/plan_id/{plan_id}`, but is otherwise the
         * same as [AlertService.createForPlan].
         */
        @MustBeClosed
        fun createForPlan(
            planId: String,
            params: AlertCreateForPlanParams,
        ): HttpResponseFor<Alert> = createForPlan(planId, params, RequestOptions.none())

        /** @see createForPlan */
        @MustBeClosed
        fun createForPlan(
            planId: String,
            params: AlertCreateForPlanParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            createForPlan(params.toBuilder().planId(planId).build(), requestOptions)

        /** @see createForPlan */
        @MustBeClosed
        fun createForPlan(params: AlertCreateForPlanParams): HttpResponseFor<Alert> =
            createForPlan(params, RequestOptions.none())

        /** @see createForPlan */
        @MustBeClosed
        fun createForPlan(
            params: AlertCreateForPlanParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /**
         * Returns a raw HTTP response for `post /alerts/subscription_id/{subscription_id}`, but is
         * otherwise the same as [AlertService.createForSubscription].
         */
        @MustBeClosed
        fun createForSubscription(
            subscriptionId: String,
            params: AlertCreateForSubscriptionParams,
        ): HttpResponseFor<Alert> =
            createForSubscription(subscriptionId, params, RequestOptions.none())

        /** @see createForSubscription */
        @MustBeClosed
        fun createForSubscription(
            subscriptionId: String,
            params: AlertCreateForSubscriptionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            createForSubscription(
                params.toBuilder().subscriptionId(subscriptionId).build(),
                requestOptions,
            )

        /** @see createForSubscription */
        @MustBeClosed
        fun createForSubscription(
            params: AlertCreateForSubscriptionParams
        ): HttpResponseFor<Alert> = createForSubscription(params, RequestOptions.none())

        /** @see createForSubscription */
        @MustBeClosed
        fun createForSubscription(
            params: AlertCreateForSubscriptionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /**
         * Returns a raw HTTP response for `post /alerts/{alert_configuration_id}/disable`, but is
         * otherwise the same as [AlertService.disable].
         */
        @MustBeClosed
        fun disable(alertConfigurationId: String): HttpResponseFor<Alert> =
            disable(alertConfigurationId, AlertDisableParams.none())

        /** @see disable */
        @MustBeClosed
        fun disable(
            alertConfigurationId: String,
            params: AlertDisableParams = AlertDisableParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            disable(
                params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
                requestOptions,
            )

        /** @see disable */
        @MustBeClosed
        fun disable(
            alertConfigurationId: String,
            params: AlertDisableParams = AlertDisableParams.none(),
        ): HttpResponseFor<Alert> = disable(alertConfigurationId, params, RequestOptions.none())

        /** @see disable */
        @MustBeClosed
        fun disable(
            params: AlertDisableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /** @see disable */
        @MustBeClosed
        fun disable(params: AlertDisableParams): HttpResponseFor<Alert> =
            disable(params, RequestOptions.none())

        /** @see disable */
        @MustBeClosed
        fun disable(
            alertConfigurationId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Alert> =
            disable(alertConfigurationId, AlertDisableParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /alerts/{alert_configuration_id}/enable`, but is
         * otherwise the same as [AlertService.enable].
         */
        @MustBeClosed
        fun enable(alertConfigurationId: String): HttpResponseFor<Alert> =
            enable(alertConfigurationId, AlertEnableParams.none())

        /** @see enable */
        @MustBeClosed
        fun enable(
            alertConfigurationId: String,
            params: AlertEnableParams = AlertEnableParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert> =
            enable(
                params.toBuilder().alertConfigurationId(alertConfigurationId).build(),
                requestOptions,
            )

        /** @see enable */
        @MustBeClosed
        fun enable(
            alertConfigurationId: String,
            params: AlertEnableParams = AlertEnableParams.none(),
        ): HttpResponseFor<Alert> = enable(alertConfigurationId, params, RequestOptions.none())

        /** @see enable */
        @MustBeClosed
        fun enable(
            params: AlertEnableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Alert>

        /** @see enable */
        @MustBeClosed
        fun enable(params: AlertEnableParams): HttpResponseFor<Alert> =
            enable(params, RequestOptions.none())

        /** @see enable */
        @MustBeClosed
        fun enable(
            alertConfigurationId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Alert> =
            enable(alertConfigurationId, AlertEnableParams.none(), requestOptions)
    }
}
