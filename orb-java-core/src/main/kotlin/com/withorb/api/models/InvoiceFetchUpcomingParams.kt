// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.models

import com.withorb.api.core.Params
import com.withorb.api.core.checkRequired
import com.withorb.api.core.http.Headers
import com.withorb.api.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * This endpoint can be used to fetch the upcoming [invoice](/core-concepts#invoice) for the current
 * billing period given a subscription.
 */
class InvoiceFetchUpcomingParams
private constructor(
    private val subscriptionId: String,
    private val includeZeroQuantityLineItems: Boolean?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun subscriptionId(): String = subscriptionId

    /**
     * Whether to return line items with a quantity of zero. When omitted, Orb follows the account's
     * invoice setting for hiding zero-quantity line items, and returns every line item if that
     * setting is off. A line item that is grouped as part of a line item minimum is always
     * returned; an invoice-level minimum does not exempt it.
     */
    fun includeZeroQuantityLineItems(): Optional<Boolean> =
        Optional.ofNullable(includeZeroQuantityLineItems)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [InvoiceFetchUpcomingParams].
         *
         * The following fields are required:
         * ```java
         * .subscriptionId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [InvoiceFetchUpcomingParams]. */
    class Builder internal constructor() {

        private var subscriptionId: String? = null
        private var includeZeroQuantityLineItems: Boolean? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(invoiceFetchUpcomingParams: InvoiceFetchUpcomingParams) = apply {
            subscriptionId = invoiceFetchUpcomingParams.subscriptionId
            includeZeroQuantityLineItems = invoiceFetchUpcomingParams.includeZeroQuantityLineItems
            additionalHeaders = invoiceFetchUpcomingParams.additionalHeaders.toBuilder()
            additionalQueryParams = invoiceFetchUpcomingParams.additionalQueryParams.toBuilder()
        }

        fun subscriptionId(subscriptionId: String) = apply { this.subscriptionId = subscriptionId }

        /**
         * Whether to return line items with a quantity of zero. When omitted, Orb follows the
         * account's invoice setting for hiding zero-quantity line items, and returns every line
         * item if that setting is off. A line item that is grouped as part of a line item minimum
         * is always returned; an invoice-level minimum does not exempt it.
         */
        fun includeZeroQuantityLineItems(includeZeroQuantityLineItems: Boolean?) = apply {
            this.includeZeroQuantityLineItems = includeZeroQuantityLineItems
        }

        /**
         * Alias for [Builder.includeZeroQuantityLineItems].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun includeZeroQuantityLineItems(includeZeroQuantityLineItems: Boolean) =
            includeZeroQuantityLineItems(includeZeroQuantityLineItems as Boolean?)

        /**
         * Alias for calling [Builder.includeZeroQuantityLineItems] with
         * `includeZeroQuantityLineItems.orElse(null)`.
         */
        fun includeZeroQuantityLineItems(includeZeroQuantityLineItems: Optional<Boolean>) =
            includeZeroQuantityLineItems(includeZeroQuantityLineItems.getOrNull())

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [InvoiceFetchUpcomingParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .subscriptionId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): InvoiceFetchUpcomingParams =
            InvoiceFetchUpcomingParams(
                checkRequired("subscriptionId", subscriptionId),
                includeZeroQuantityLineItems,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                put("subscription_id", subscriptionId)
                includeZeroQuantityLineItems?.let {
                    put("include_zero_quantity_line_items", it.toString())
                }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is InvoiceFetchUpcomingParams &&
            subscriptionId == other.subscriptionId &&
            includeZeroQuantityLineItems == other.includeZeroQuantityLineItems &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            subscriptionId,
            includeZeroQuantityLineItems,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "InvoiceFetchUpcomingParams{subscriptionId=$subscriptionId, includeZeroQuantityLineItems=$includeZeroQuantityLineItems, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
