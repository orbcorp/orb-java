// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.models

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.withorb.api.core.BaseDeserializer
import com.withorb.api.core.BaseSerializer
import com.withorb.api.core.Enum
import com.withorb.api.core.ExcludeMissing
import com.withorb.api.core.JsonField
import com.withorb.api.core.JsonMissing
import com.withorb.api.core.JsonValue
import com.withorb.api.core.Params
import com.withorb.api.core.allMaxBy
import com.withorb.api.core.checkKnown
import com.withorb.api.core.checkRequired
import com.withorb.api.core.getOrThrow
import com.withorb.api.core.http.Headers
import com.withorb.api.core.http.QueryParams
import com.withorb.api.core.toImmutable
import com.withorb.api.errors.OrbInvalidDataException
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * This endpoint allows you to create a new ledger entry for a specified customer's balance. This
 * can be used to increment balance, deduct credits, and change the expiry date of existing credits.
 *
 * ## Effects of adding a ledger entry
 * 1. After calling this endpoint, [Fetch Credit Balance](fetch-customer-credits) will return a
 *    credit block that represents the changes (i.e. balance changes or transfers).
 * 2. A ledger entry will be added to the credits ledger for this customer, and therefore returned
 *    in the [View Credits Ledger](fetch-customer-credits-ledger) response as well as serialized in
 *    the response to this request. In the case of deductions without a specified block, multiple
 *    ledger entries may be created if the deduction spans credit blocks.
 * 3. If `invoice_settings` is specified, an invoice will be created that reflects the cost of the
 *    credits (based on `amount` and `per_unit_cost_basis`).
 *
 * ## Currency
 * `currency` sets which currency or custom pricing unit ledger the entry applies to. It is
 * optional: if it is omitted, Orb uses the customer's default ledger pricing unit, which may not be
 * the one you intend. We recommend passing `currency` explicitly on every ledger entry.
 *
 * For entries that act on an existing block (`void`, `amendment`, and `expiration_change`),
 * `currency` must match the block's pricing unit. Otherwise the request fails with a currency
 * mismatch error.
 *
 * ## Adding credits
 * Adding credits is done by creating an entry of type `increment`. This requires the caller to
 * specify a number of credits as well as an optional expiry date in `YYYY-MM-DD` format. Orb also
 * recommends specifying a description to assist with auditing. When adding credits, the caller can
 * also specify a cost basis per-credit, to indicate how much in USD a customer paid for a single
 * credit in a block. This can later be used for revenue recognition.
 *
 * The following snippet illustrates a sample request body to increment credits which will expire in
 * January of 2022.
 *
 * ```json
 * {
 *   "entry_type": "increment",
 *   "amount": 100,
 *   "expiry_date": "2022-12-28",
 *   "per_unit_cost_basis": "0.20",
 *   "description": "Purchased 100 credits"
 * }
 * ```
 *
 * Note that an `increment` entry always creates a new credit block (defined by the optional
 * `effective_date` and `expiry_date`); it never modifies an existing block.
 *
 * ### Invoicing for credits
 * By default, Orb manipulates the credit ledger but does not charge for credits. However, if you
 * pass `invoice_settings` in the body of this request, Orb will also generate a one-off invoice for
 * the customer for the credits pre-purchase. Note that you _must_ provide the
 * `per_unit_cost_basis`, since the total charges on the invoice are calculated by multiplying the
 * cost basis with the number of credit units added. If you invoice or handle payment of credits
 * outside of Orb (i.e. marketplace customers), set `mark_as_paid` in the `invoice_settings` to
 * `true` to prevent duplicate invoicing effects.
 * * if `per_unit_cost_basis` is greater than zero, an invoice will be generated and
 *   `invoice_settings` must be included
 * * if `invoice_settings` is passed, one of either `custom_due_date` or `net_terms` is required to
 *   determine the due date
 *
 * ## Deducting Credits
 * Orb allows you to deduct credits from a customer by creating an entry of type `decrement`. A
 * `decrement` entry records credits as usage and immediately recognizes revenue at the block's
 * `per_unit_cost_basis`.
 *
 * For most credit removals, use `void` (no revenue impact) or `expiration_change` (revenue
 * recognized on expiration) instead. Only use `decrement` when credits were genuinely consumed
 * outside of normal event ingestion.
 *
 * Orb matches the algorithm for automatic deductions for determining which credit blocks to
 * decrement from. In the case that the deduction leads to multiple ledger entries, the response
 * from this endpoint will be the final deduction. Orb also optionally allows specifying a
 * description to assist with auditing.
 *
 * The following snippet illustrates a sample request body to decrement credits.
 *
 * ```json
 * {
 *   "entry_type": "decrement",
 *   "amount": 20,
 *   "description": "Removing excess credits"
 * }
 * ```
 *
 * ## Changing credits expiry
 * If you'd like to change when existing credits expire, you should create a ledger entry of type
 * `expiration_change`. For this entry, the required parameter `expiry_date` identifies the
 * _originating_ block, and the required parameter `target_expiry_date` identifies when the
 * transferred credits should now expire. A new credit block will be created with expiry date
 * `target_expiry_date`, with the same cost basis data as the original credit block, if present.
 *
 * Note that the balance of the block with the given `expiry_date` must be at least equal to the
 * desired transfer amount determined by the `amount` parameter.
 *
 * The following snippet illustrates a sample request body to extend the expiration date of credits
 * by one year:
 * ```json
 * {
 *   "entry_type": "expiration_change",
 *   "amount": 10,
 *   "expiry_date": "2022-12-28",
 *   "block_id": "UiUhFWeLHPrBY4Ad",
 *   "target_expiry_date": "2023-12-28",
 *   "description": "Extending credit validity"
 * }
 * ```
 *
 * ## Voiding credits
 *
 * If you'd like to void a credit block, create a ledger entry of type `void`. For this entry,
 * `block_id` is required to identify the block, and `amount` indicates how many credits to void, up
 * to the block's initial balance. Pass in a `void_reason` of `refund` if the void is due to a
 * refund.
 *
 * Pass `currency` set to the block's currency or custom pricing unit. If it is omitted and the
 * block is not in the customer's default ledger pricing unit, the request fails with a currency
 * mismatch error.
 *
 * The following snippet illustrates a sample request body to void 50 credits from a block that uses
 * a custom pricing unit named `tokens`:
 * ```json
 * {
 *   "entry_type": "void",
 *   "block_id": "UiUhFWeLHPrBY4Ad",
 *   "amount": 50,
 *   "currency": "tokens",
 *   "void_reason": "refund"
 * }
 * ```
 *
 * ## Amendment
 *
 * If you'd like to undo a decrement on a credit block, create a ledger entry of type `amendment`.
 * For this entry, `block_id` is required to identify the block that was originally decremented
 * from, and `amount` indicates how many credits to return to the customer, up to the block's
 * initial balance.
 */
class CustomerCreditLedgerCreateEntryByExternalIdParams
private constructor(
    private val externalCustomerId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun externalCustomerId(): Optional<String> = Optional.ofNullable(externalCustomerId)

    fun body(): Body = body

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [CustomerCreditLedgerCreateEntryByExternalIdParams].
         *
         * The following fields are required:
         * ```java
         * .body()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CustomerCreditLedgerCreateEntryByExternalIdParams]. */
    class Builder internal constructor() {

        private var externalCustomerId: String? = null
        private var body: Body? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(
            customerCreditLedgerCreateEntryByExternalIdParams:
                CustomerCreditLedgerCreateEntryByExternalIdParams
        ) = apply {
            externalCustomerId =
                customerCreditLedgerCreateEntryByExternalIdParams.externalCustomerId
            body = customerCreditLedgerCreateEntryByExternalIdParams.body
            additionalHeaders =
                customerCreditLedgerCreateEntryByExternalIdParams.additionalHeaders.toBuilder()
            additionalQueryParams =
                customerCreditLedgerCreateEntryByExternalIdParams.additionalQueryParams.toBuilder()
        }

        fun externalCustomerId(externalCustomerId: String?) = apply {
            this.externalCustomerId = externalCustomerId
        }

        /**
         * Alias for calling [Builder.externalCustomerId] with `externalCustomerId.orElse(null)`.
         */
        fun externalCustomerId(externalCustomerId: Optional<String>) =
            externalCustomerId(externalCustomerId.getOrNull())

        fun body(body: Body) = apply { this.body = body }

        /** Alias for calling [body] with `Body.ofIncrement(increment)`. */
        fun body(increment: Body.Increment) = body(Body.ofIncrement(increment))

        /**
         * Alias for calling [body] with the following:
         * ```java
         * Body.Increment.builder()
         *     .amount(amount)
         *     .build()
         * ```
         */
        fun incrementBody(amount: Double) = body(Body.Increment.builder().amount(amount).build())

        /** Alias for calling [body] with `Body.ofDecrement(decrement)`. */
        fun body(decrement: Body.Decrement) = body(Body.ofDecrement(decrement))

        /**
         * Alias for calling [body] with the following:
         * ```java
         * Body.Decrement.builder()
         *     .amount(amount)
         *     .build()
         * ```
         */
        fun decrementBody(amount: Double) = body(Body.Decrement.builder().amount(amount).build())

        /** Alias for calling [body] with `Body.ofExpirationChange(expirationChange)`. */
        fun body(expirationChange: Body.ExpirationChange) =
            body(Body.ofExpirationChange(expirationChange))

        /**
         * Alias for calling [body] with the following:
         * ```java
         * Body.ExpirationChange.builder()
         *     .targetExpiryDate(targetExpiryDate)
         *     .build()
         * ```
         */
        fun expirationChangeBody(targetExpiryDate: LocalDate) =
            body(Body.ExpirationChange.builder().targetExpiryDate(targetExpiryDate).build())

        /** Alias for calling [body] with `Body.ofVoid(void_)`. */
        fun body(void_: Body.Void) = body(Body.ofVoid(void_))

        /** Alias for calling [body] with `Body.ofAmendment(amendment)`. */
        fun body(amendment: Body.Amendment) = body(Body.ofAmendment(amendment))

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
         * Returns an immutable instance of [CustomerCreditLedgerCreateEntryByExternalIdParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .body()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CustomerCreditLedgerCreateEntryByExternalIdParams =
            CustomerCreditLedgerCreateEntryByExternalIdParams(
                externalCustomerId,
                checkRequired("body", body),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> externalCustomerId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    @JsonDeserialize(using = Body.Deserializer::class)
    @JsonSerialize(using = Body.Serializer::class)
    class Body
    private constructor(
        private val increment: Increment? = null,
        private val decrement: Decrement? = null,
        private val expirationChange: ExpirationChange? = null,
        private val void_: Void? = null,
        private val amendment: Amendment? = null,
        private val _json: JsonValue? = null,
    ) {

        fun increment(): Optional<Increment> = Optional.ofNullable(increment)

        fun decrement(): Optional<Decrement> = Optional.ofNullable(decrement)

        fun expirationChange(): Optional<ExpirationChange> = Optional.ofNullable(expirationChange)

        fun void_(): Optional<Void> = Optional.ofNullable(void_)

        fun amendment(): Optional<Amendment> = Optional.ofNullable(amendment)

        fun isIncrement(): Boolean = increment != null

        fun isDecrement(): Boolean = decrement != null

        fun isExpirationChange(): Boolean = expirationChange != null

        fun isVoid(): Boolean = void_ != null

        fun isAmendment(): Boolean = amendment != null

        fun asIncrement(): Increment = increment.getOrThrow("increment")

        fun asDecrement(): Decrement = decrement.getOrThrow("decrement")

        fun asExpirationChange(): ExpirationChange = expirationChange.getOrThrow("expirationChange")

        fun asVoid(): Void = void_.getOrThrow("void_")

        fun asAmendment(): Amendment = amendment.getOrThrow("amendment")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.withorb.api.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = body.accept(new Body.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitIncrement(Increment increment) {
         *         return Optional.of(increment.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws OrbInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
         *   the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                increment != null -> visitor.visitIncrement(increment)
                decrement != null -> visitor.visitDecrement(decrement)
                expirationChange != null -> visitor.visitExpirationChange(expirationChange)
                void_ != null -> visitor.visitVoid(void_)
                amendment != null -> visitor.visitAmendment(amendment)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OrbInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitIncrement(increment: Increment) {
                        increment.validate()
                    }

                    override fun visitDecrement(decrement: Decrement) {
                        decrement.validate()
                    }

                    override fun visitExpirationChange(expirationChange: ExpirationChange) {
                        expirationChange.validate()
                    }

                    override fun visitVoid(void_: Void) {
                        void_.validate()
                    }

                    override fun visitAmendment(amendment: Amendment) {
                        amendment.validate()
                    }
                }
            )
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OrbInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(
                object : Visitor<Int> {
                    override fun visitIncrement(increment: Increment) = increment.validity()

                    override fun visitDecrement(decrement: Decrement) = decrement.validity()

                    override fun visitExpirationChange(expirationChange: ExpirationChange) =
                        expirationChange.validity()

                    override fun visitVoid(void_: Void) = void_.validity()

                    override fun visitAmendment(amendment: Amendment) = amendment.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                increment == other.increment &&
                decrement == other.decrement &&
                expirationChange == other.expirationChange &&
                void_ == other.void_ &&
                amendment == other.amendment
        }

        override fun hashCode(): Int =
            Objects.hash(increment, decrement, expirationChange, void_, amendment)

        override fun toString(): String =
            when {
                increment != null -> "Body{increment=$increment}"
                decrement != null -> "Body{decrement=$decrement}"
                expirationChange != null -> "Body{expirationChange=$expirationChange}"
                void_ != null -> "Body{void_=$void_}"
                amendment != null -> "Body{amendment=$amendment}"
                _json != null -> "Body{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Body")
            }

        companion object {

            @JvmStatic fun ofIncrement(increment: Increment) = Body(increment = increment)

            @JvmStatic fun ofDecrement(decrement: Decrement) = Body(decrement = decrement)

            @JvmStatic
            fun ofExpirationChange(expirationChange: ExpirationChange) =
                Body(expirationChange = expirationChange)

            @JvmStatic fun ofVoid(void_: Void) = Body(void_ = void_)

            @JvmStatic fun ofAmendment(amendment: Amendment) = Body(amendment = amendment)
        }

        /** An interface that defines how to map each variant of [Body] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitIncrement(increment: Increment): T

            fun visitDecrement(decrement: Decrement): T

            fun visitExpirationChange(expirationChange: ExpirationChange): T

            fun visitVoid(void_: Void): T

            fun visitAmendment(amendment: Amendment): T

            /**
             * Maps an unknown variant of [Body] to a value of type [T].
             *
             * An instance of [Body] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version
             * than the API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws OrbInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OrbInvalidDataException("Unknown Body: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Body>(Body::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Body {
                val json = JsonValue.fromJsonNode(node)
                val entryType =
                    json.asObject().getOrNull()?.get("entry_type")?.asString()?.getOrNull()

                when (entryType) {
                    "increment" -> {
                        return tryDeserialize(node, jacksonTypeRef<Increment>())?.let {
                            Body(increment = it, _json = json)
                        } ?: Body(_json = json)
                    }
                    "decrement" -> {
                        return tryDeserialize(node, jacksonTypeRef<Decrement>())?.let {
                            Body(decrement = it, _json = json)
                        } ?: Body(_json = json)
                    }
                    "expiration_change" -> {
                        return tryDeserialize(node, jacksonTypeRef<ExpirationChange>())?.let {
                            Body(expirationChange = it, _json = json)
                        } ?: Body(_json = json)
                    }
                    "void" -> {
                        return tryDeserialize(node, jacksonTypeRef<Void>())?.let {
                            Body(void_ = it, _json = json)
                        } ?: Body(_json = json)
                    }
                    "amendment" -> {
                        return tryDeserialize(node, jacksonTypeRef<Amendment>())?.let {
                            Body(amendment = it, _json = json)
                        } ?: Body(_json = json)
                    }
                }

                return Body(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Body>(Body::class) {

            override fun serialize(
                value: Body,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.increment != null -> generator.writeObject(value.increment)
                    value.decrement != null -> generator.writeObject(value.decrement)
                    value.expirationChange != null -> generator.writeObject(value.expirationChange)
                    value.void_ != null -> generator.writeObject(value.void_)
                    value.amendment != null -> generator.writeObject(value.amendment)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Body")
                }
            }
        }

        class Increment
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val amount: JsonField<Double>,
            private val entryType: JsonValue,
            private val currency: JsonField<String>,
            private val description: JsonField<String>,
            private val effectiveDate: JsonField<OffsetDateTime>,
            private val expiryDate: JsonField<OffsetDateTime>,
            private val filters: JsonField<List<Filter>>,
            private val invoiceSettings: JsonField<InvoiceSettings>,
            private val metadata: JsonField<Metadata>,
            private val perUnitCostBasis: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("amount")
                @ExcludeMissing
                amount: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("entry_type") @ExcludeMissing entryType: JsonValue = JsonMissing.of(),
                @JsonProperty("currency")
                @ExcludeMissing
                currency: JsonField<String> = JsonMissing.of(),
                @JsonProperty("description")
                @ExcludeMissing
                description: JsonField<String> = JsonMissing.of(),
                @JsonProperty("effective_date")
                @ExcludeMissing
                effectiveDate: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("expiry_date")
                @ExcludeMissing
                expiryDate: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("filters")
                @ExcludeMissing
                filters: JsonField<List<Filter>> = JsonMissing.of(),
                @JsonProperty("invoice_settings")
                @ExcludeMissing
                invoiceSettings: JsonField<InvoiceSettings> = JsonMissing.of(),
                @JsonProperty("metadata")
                @ExcludeMissing
                metadata: JsonField<Metadata> = JsonMissing.of(),
                @JsonProperty("per_unit_cost_basis")
                @ExcludeMissing
                perUnitCostBasis: JsonField<String> = JsonMissing.of(),
            ) : this(
                amount,
                entryType,
                currency,
                description,
                effectiveDate,
                expiryDate,
                filters,
                invoiceSettings,
                metadata,
                perUnitCostBasis,
                mutableMapOf(),
            )

            /**
             * The number of credits to effect. Note that this is required for increment, decrement,
             * void, or undo operations.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun amount(): Double = amount.getRequired("amount")

            /**
             * Expected to always return the following:
             * ```java
             * JsonValue.from("increment")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("entry_type") @ExcludeMissing fun _entryType(): JsonValue = entryType

            /**
             * The currency or custom pricing unit to use for this ledger entry. If this is a
             * real-world currency, it must match the customer's invoicing currency.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun currency(): Optional<String> = currency.getOptional("currency")

            /**
             * Optional metadata that can be specified when adding ledger results via the API. For
             * example, this can be used to note an increment refers to trial credits, or for noting
             * corrections as a result of an incident, etc.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun description(): Optional<String> = description.getOptional("description")

            /**
             * An ISO 8601 format date that denotes when this credit balance should become available
             * for use.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun effectiveDate(): Optional<OffsetDateTime> =
                effectiveDate.getOptional("effective_date")

            /**
             * An ISO 8601 format date that denotes when this credit balance should expire.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun expiryDate(): Optional<OffsetDateTime> = expiryDate.getOptional("expiry_date")

            /**
             * Optional filter to specify which items this credit block applies to. If not
             * specified, the block will apply to all items for the pricing unit.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun filters(): Optional<List<Filter>> = filters.getOptional("filters")

            /**
             * Passing `invoice_settings` automatically generates an invoice for the newly added
             * credits. If `invoice_settings` is passed, you must specify per_unit_cost_basis, as
             * the calculation of the invoice total is done on that basis.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun invoiceSettings(): Optional<InvoiceSettings> =
                invoiceSettings.getOptional("invoice_settings")

            /**
             * User-specified key/value pairs for the resource. Individual keys can be removed by
             * setting the value to `null`, and the entire metadata mapping can be cleared by
             * setting `metadata` to `null`.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

            /**
             * Can only be specified when entry_type=increment. How much, in the customer's
             * currency, a customer paid for a single credit in this block
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun perUnitCostBasis(): Optional<String> =
                perUnitCostBasis.getOptional("per_unit_cost_basis")

            /**
             * Returns the raw JSON value of [amount].
             *
             * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<Double> = amount

            /**
             * Returns the raw JSON value of [currency].
             *
             * Unlike [currency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

            /**
             * Returns the raw JSON value of [description].
             *
             * Unlike [description], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("description")
            @ExcludeMissing
            fun _description(): JsonField<String> = description

            /**
             * Returns the raw JSON value of [effectiveDate].
             *
             * Unlike [effectiveDate], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("effective_date")
            @ExcludeMissing
            fun _effectiveDate(): JsonField<OffsetDateTime> = effectiveDate

            /**
             * Returns the raw JSON value of [expiryDate].
             *
             * Unlike [expiryDate], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("expiry_date")
            @ExcludeMissing
            fun _expiryDate(): JsonField<OffsetDateTime> = expiryDate

            /**
             * Returns the raw JSON value of [filters].
             *
             * Unlike [filters], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("filters")
            @ExcludeMissing
            fun _filters(): JsonField<List<Filter>> = filters

            /**
             * Returns the raw JSON value of [invoiceSettings].
             *
             * Unlike [invoiceSettings], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("invoice_settings")
            @ExcludeMissing
            fun _invoiceSettings(): JsonField<InvoiceSettings> = invoiceSettings

            /**
             * Returns the raw JSON value of [metadata].
             *
             * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("metadata")
            @ExcludeMissing
            fun _metadata(): JsonField<Metadata> = metadata

            /**
             * Returns the raw JSON value of [perUnitCostBasis].
             *
             * Unlike [perUnitCostBasis], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("per_unit_cost_basis")
            @ExcludeMissing
            fun _perUnitCostBasis(): JsonField<String> = perUnitCostBasis

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [Increment].
                 *
                 * The following fields are required:
                 * ```java
                 * .amount()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Increment]. */
            class Builder internal constructor() {

                private var amount: JsonField<Double>? = null
                private var entryType: JsonValue = JsonValue.from("increment")
                private var currency: JsonField<String> = JsonMissing.of()
                private var description: JsonField<String> = JsonMissing.of()
                private var effectiveDate: JsonField<OffsetDateTime> = JsonMissing.of()
                private var expiryDate: JsonField<OffsetDateTime> = JsonMissing.of()
                private var filters: JsonField<MutableList<Filter>>? = null
                private var invoiceSettings: JsonField<InvoiceSettings> = JsonMissing.of()
                private var metadata: JsonField<Metadata> = JsonMissing.of()
                private var perUnitCostBasis: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(increment: Increment) = apply {
                    amount = increment.amount
                    entryType = increment.entryType
                    currency = increment.currency
                    description = increment.description
                    effectiveDate = increment.effectiveDate
                    expiryDate = increment.expiryDate
                    filters = increment.filters.map { it.toMutableList() }
                    invoiceSettings = increment.invoiceSettings
                    metadata = increment.metadata
                    perUnitCostBasis = increment.perUnitCostBasis
                    additionalProperties = increment.additionalProperties.toMutableMap()
                }

                /**
                 * The number of credits to effect. Note that this is required for increment,
                 * decrement, void, or undo operations.
                 */
                fun amount(amount: Double) = amount(JsonField.of(amount))

                /**
                 * Sets [Builder.amount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amount] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amount(amount: JsonField<Double>) = apply { this.amount = amount }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("increment")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun entryType(entryType: JsonValue) = apply { this.entryType = entryType }

                /**
                 * The currency or custom pricing unit to use for this ledger entry. If this is a
                 * real-world currency, it must match the customer's invoicing currency.
                 */
                fun currency(currency: String?) = currency(JsonField.ofNullable(currency))

                /** Alias for calling [Builder.currency] with `currency.orElse(null)`. */
                fun currency(currency: Optional<String>) = currency(currency.getOrNull())

                /**
                 * Sets [Builder.currency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currency] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currency(currency: JsonField<String>) = apply { this.currency = currency }

                /**
                 * Optional metadata that can be specified when adding ledger results via the API.
                 * For example, this can be used to note an increment refers to trial credits, or
                 * for noting corrections as a result of an incident, etc.
                 */
                fun description(description: String?) =
                    description(JsonField.ofNullable(description))

                /** Alias for calling [Builder.description] with `description.orElse(null)`. */
                fun description(description: Optional<String>) =
                    description(description.getOrNull())

                /**
                 * Sets [Builder.description] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.description] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun description(description: JsonField<String>) = apply {
                    this.description = description
                }

                /**
                 * An ISO 8601 format date that denotes when this credit balance should become
                 * available for use.
                 */
                fun effectiveDate(effectiveDate: OffsetDateTime?) =
                    effectiveDate(JsonField.ofNullable(effectiveDate))

                /** Alias for calling [Builder.effectiveDate] with `effectiveDate.orElse(null)`. */
                fun effectiveDate(effectiveDate: Optional<OffsetDateTime>) =
                    effectiveDate(effectiveDate.getOrNull())

                /**
                 * Sets [Builder.effectiveDate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.effectiveDate] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun effectiveDate(effectiveDate: JsonField<OffsetDateTime>) = apply {
                    this.effectiveDate = effectiveDate
                }

                /** An ISO 8601 format date that denotes when this credit balance should expire. */
                fun expiryDate(expiryDate: OffsetDateTime?) =
                    expiryDate(JsonField.ofNullable(expiryDate))

                /** Alias for calling [Builder.expiryDate] with `expiryDate.orElse(null)`. */
                fun expiryDate(expiryDate: Optional<OffsetDateTime>) =
                    expiryDate(expiryDate.getOrNull())

                /**
                 * Sets [Builder.expiryDate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.expiryDate] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun expiryDate(expiryDate: JsonField<OffsetDateTime>) = apply {
                    this.expiryDate = expiryDate
                }

                /**
                 * Optional filter to specify which items this credit block applies to. If not
                 * specified, the block will apply to all items for the pricing unit.
                 */
                fun filters(filters: List<Filter>?) = filters(JsonField.ofNullable(filters))

                /** Alias for calling [Builder.filters] with `filters.orElse(null)`. */
                fun filters(filters: Optional<List<Filter>>) = filters(filters.getOrNull())

                /**
                 * Sets [Builder.filters] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.filters] with a well-typed `List<Filter>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun filters(filters: JsonField<List<Filter>>) = apply {
                    this.filters = filters.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Filter] to [filters].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addFilter(filter: Filter) = apply {
                    filters =
                        (filters ?: JsonField.of(mutableListOf())).also {
                            checkKnown("filters", it).add(filter)
                        }
                }

                /**
                 * Passing `invoice_settings` automatically generates an invoice for the newly added
                 * credits. If `invoice_settings` is passed, you must specify per_unit_cost_basis,
                 * as the calculation of the invoice total is done on that basis.
                 */
                fun invoiceSettings(invoiceSettings: InvoiceSettings?) =
                    invoiceSettings(JsonField.ofNullable(invoiceSettings))

                /**
                 * Alias for calling [Builder.invoiceSettings] with `invoiceSettings.orElse(null)`.
                 */
                fun invoiceSettings(invoiceSettings: Optional<InvoiceSettings>) =
                    invoiceSettings(invoiceSettings.getOrNull())

                /**
                 * Sets [Builder.invoiceSettings] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.invoiceSettings] with a well-typed
                 * [InvoiceSettings] value instead. This method is primarily for setting the field
                 * to an undocumented or not yet supported value.
                 */
                fun invoiceSettings(invoiceSettings: JsonField<InvoiceSettings>) = apply {
                    this.invoiceSettings = invoiceSettings
                }

                /**
                 * User-specified key/value pairs for the resource. Individual keys can be removed
                 * by setting the value to `null`, and the entire metadata mapping can be cleared by
                 * setting `metadata` to `null`.
                 */
                fun metadata(metadata: Metadata?) = metadata(JsonField.ofNullable(metadata))

                /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
                fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

                /**
                 * Sets [Builder.metadata] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.metadata] with a well-typed [Metadata] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

                /**
                 * Can only be specified when entry_type=increment. How much, in the customer's
                 * currency, a customer paid for a single credit in this block
                 */
                fun perUnitCostBasis(perUnitCostBasis: String?) =
                    perUnitCostBasis(JsonField.ofNullable(perUnitCostBasis))

                /**
                 * Alias for calling [Builder.perUnitCostBasis] with
                 * `perUnitCostBasis.orElse(null)`.
                 */
                fun perUnitCostBasis(perUnitCostBasis: Optional<String>) =
                    perUnitCostBasis(perUnitCostBasis.getOrNull())

                /**
                 * Sets [Builder.perUnitCostBasis] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.perUnitCostBasis] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun perUnitCostBasis(perUnitCostBasis: JsonField<String>) = apply {
                    this.perUnitCostBasis = perUnitCostBasis
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Increment].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .amount()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Increment =
                    Increment(
                        checkRequired("amount", amount),
                        entryType,
                        currency,
                        description,
                        effectiveDate,
                        expiryDate,
                        (filters ?: JsonMissing.of()).map { it.toImmutable() },
                        invoiceSettings,
                        metadata,
                        perUnitCostBasis,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OrbInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Increment = apply {
                if (validated) {
                    return@apply
                }

                amount()
                _entryType().let {
                    if (it != JsonValue.from("increment")) {
                        throw OrbInvalidDataException("'entryType' is invalid, received $it")
                    }
                }
                currency()
                description()
                effectiveDate()
                expiryDate()
                filters().ifPresent { it.forEach { it.validate() } }
                invoiceSettings().ifPresent { it.validate() }
                metadata().ifPresent { it.validate() }
                perUnitCostBasis()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: OrbInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                (if (amount.asKnown().isPresent) 1 else 0) +
                    entryType.let { if (it == JsonValue.from("increment")) 1 else 0 } +
                    (if (currency.asKnown().isPresent) 1 else 0) +
                    (if (description.asKnown().isPresent) 1 else 0) +
                    (if (effectiveDate.asKnown().isPresent) 1 else 0) +
                    (if (expiryDate.asKnown().isPresent) 1 else 0) +
                    (filters.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                    (invoiceSettings.asKnown().getOrNull()?.validity() ?: 0) +
                    (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (perUnitCostBasis.asKnown().isPresent) 1 else 0)

            /** A PriceFilter that only allows item_id field for block filters. */
            class Filter
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val field: JsonField<Field>,
                private val operator: JsonField<Operator>,
                private val values: JsonField<List<String>>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("field")
                    @ExcludeMissing
                    field: JsonField<Field> = JsonMissing.of(),
                    @JsonProperty("operator")
                    @ExcludeMissing
                    operator: JsonField<Operator> = JsonMissing.of(),
                    @JsonProperty("values")
                    @ExcludeMissing
                    values: JsonField<List<String>> = JsonMissing.of(),
                ) : this(field, operator, values, mutableMapOf())

                /**
                 * The property of the price the block applies to. Only item_id is supported.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun field(): Field = field.getRequired("field")

                /**
                 * Should prices that match the filter be included or excluded.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun operator(): Operator = operator.getRequired("operator")

                /**
                 * The IDs or values that match this filter.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun values(): List<String> = values.getRequired("values")

                /**
                 * Returns the raw JSON value of [field].
                 *
                 * Unlike [field], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("field") @ExcludeMissing fun _field(): JsonField<Field> = field

                /**
                 * Returns the raw JSON value of [operator].
                 *
                 * Unlike [operator], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("operator")
                @ExcludeMissing
                fun _operator(): JsonField<Operator> = operator

                /**
                 * Returns the raw JSON value of [values].
                 *
                 * Unlike [values], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("values")
                @ExcludeMissing
                fun _values(): JsonField<List<String>> = values

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [Filter].
                     *
                     * The following fields are required:
                     * ```java
                     * .field()
                     * .operator()
                     * .values()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Filter]. */
                class Builder internal constructor() {

                    private var field: JsonField<Field>? = null
                    private var operator: JsonField<Operator>? = null
                    private var values: JsonField<MutableList<String>>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(filter: Filter) = apply {
                        field = filter.field
                        operator = filter.operator
                        values = filter.values.map { it.toMutableList() }
                        additionalProperties = filter.additionalProperties.toMutableMap()
                    }

                    /**
                     * The property of the price the block applies to. Only item_id is supported.
                     */
                    fun field(field: Field) = field(JsonField.of(field))

                    /**
                     * Sets [Builder.field] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.field] with a well-typed [Field] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun field(field: JsonField<Field>) = apply { this.field = field }

                    /** Should prices that match the filter be included or excluded. */
                    fun operator(operator: Operator) = operator(JsonField.of(operator))

                    /**
                     * Sets [Builder.operator] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.operator] with a well-typed [Operator] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun operator(operator: JsonField<Operator>) = apply { this.operator = operator }

                    /** The IDs or values that match this filter. */
                    fun values(values: List<String>) = values(JsonField.of(values))

                    /**
                     * Sets [Builder.values] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.values] with a well-typed `List<String>`
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun values(values: JsonField<List<String>>) = apply {
                        this.values = values.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [String] to [values].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addValue(value: String) = apply {
                        values =
                            (values ?: JsonField.of(mutableListOf())).also {
                                checkKnown("values", it).add(value)
                            }
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Filter].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .field()
                     * .operator()
                     * .values()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Filter =
                        Filter(
                            checkRequired("field", field),
                            checkRequired("operator", operator),
                            checkRequired("values", values).map { it.toImmutable() },
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OrbInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Filter = apply {
                    if (validated) {
                        return@apply
                    }

                    field().validate()
                    operator().validate()
                    values()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OrbInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (field.asKnown().getOrNull()?.validity() ?: 0) +
                        (operator.asKnown().getOrNull()?.validity() ?: 0) +
                        (values.asKnown().getOrNull()?.size ?: 0)

                /** The property of the price the block applies to. Only item_id is supported. */
                class Field @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val ITEM_ID = of("item_id")

                        @JvmStatic fun of(value: String) = Field(JsonField.of(value))
                    }

                    /** An enum containing [Field]'s known values. */
                    enum class Known {
                        ITEM_ID
                    }

                    /**
                     * An enum containing [Field]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Field] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        ITEM_ID,
                        /**
                         * An enum member indicating that [Field] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            ITEM_ID -> Value.ITEM_ID
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws OrbInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            ITEM_ID -> Known.ITEM_ID
                            else -> throw OrbInvalidDataException("Unknown Field: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws OrbInvalidDataException if this class instance's value does not have
                     *   the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            OrbInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OrbInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Field = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: OrbInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Field && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /** Should prices that match the filter be included or excluded. */
                class Operator
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val INCLUDES = of("includes")

                        @JvmField val EXCLUDES = of("excludes")

                        @JvmStatic fun of(value: String) = Operator(JsonField.of(value))
                    }

                    /** An enum containing [Operator]'s known values. */
                    enum class Known {
                        INCLUDES,
                        EXCLUDES,
                    }

                    /**
                     * An enum containing [Operator]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [Operator] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        INCLUDES,
                        EXCLUDES,
                        /**
                         * An enum member indicating that [Operator] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            INCLUDES -> Value.INCLUDES
                            EXCLUDES -> Value.EXCLUDES
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws OrbInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            INCLUDES -> Known.INCLUDES
                            EXCLUDES -> Known.EXCLUDES
                            else -> throw OrbInvalidDataException("Unknown Operator: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws OrbInvalidDataException if this class instance's value does not have
                     *   the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            OrbInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OrbInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Operator = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: OrbInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Operator && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Filter &&
                        field == other.field &&
                        operator == other.operator &&
                        values == other.values &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(field, operator, values, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Filter{field=$field, operator=$operator, values=$values, additionalProperties=$additionalProperties}"
            }

            /**
             * Passing `invoice_settings` automatically generates an invoice for the newly added
             * credits. If `invoice_settings` is passed, you must specify per_unit_cost_basis, as
             * the calculation of the invoice total is done on that basis.
             */
            class InvoiceSettings
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val autoCollection: JsonField<Boolean>,
                private val customDueDate: JsonField<CustomDueDate>,
                private val invoiceDate: JsonField<InvoiceDate>,
                private val itemId: JsonField<String>,
                private val markAsPaid: JsonField<Boolean>,
                private val memo: JsonField<String>,
                private val netTerms: JsonField<Long>,
                private val paymentExternalId: JsonField<String>,
                private val requireSuccessfulPayment: JsonField<Boolean>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("auto_collection")
                    @ExcludeMissing
                    autoCollection: JsonField<Boolean> = JsonMissing.of(),
                    @JsonProperty("custom_due_date")
                    @ExcludeMissing
                    customDueDate: JsonField<CustomDueDate> = JsonMissing.of(),
                    @JsonProperty("invoice_date")
                    @ExcludeMissing
                    invoiceDate: JsonField<InvoiceDate> = JsonMissing.of(),
                    @JsonProperty("item_id")
                    @ExcludeMissing
                    itemId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("mark_as_paid")
                    @ExcludeMissing
                    markAsPaid: JsonField<Boolean> = JsonMissing.of(),
                    @JsonProperty("memo")
                    @ExcludeMissing
                    memo: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("net_terms")
                    @ExcludeMissing
                    netTerms: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("payment_external_id")
                    @ExcludeMissing
                    paymentExternalId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("require_successful_payment")
                    @ExcludeMissing
                    requireSuccessfulPayment: JsonField<Boolean> = JsonMissing.of(),
                ) : this(
                    autoCollection,
                    customDueDate,
                    invoiceDate,
                    itemId,
                    markAsPaid,
                    memo,
                    netTerms,
                    paymentExternalId,
                    requireSuccessfulPayment,
                    mutableMapOf(),
                )

                /**
                 * Whether the credits purchase invoice should auto collect with the customer's
                 * saved payment method.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun autoCollection(): Boolean = autoCollection.getRequired("auto_collection")

                /**
                 * An optional custom due date for the invoice. If not set, the due date will be
                 * calculated based on the `net_terms` value.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if
                 *   the server responded with an unexpected value).
                 */
                fun customDueDate(): Optional<CustomDueDate> =
                    customDueDate.getOptional("custom_due_date")

                /**
                 * An ISO 8601 format date that denotes when this invoice should be dated in the
                 * customer's timezone. If not provided, the invoice date will default to the credit
                 * block's effective date.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if
                 *   the server responded with an unexpected value).
                 */
                fun invoiceDate(): Optional<InvoiceDate> = invoiceDate.getOptional("invoice_date")

                /**
                 * The ID of the Item to be used for the invoice line item. If not provided, a
                 * default 'Credits' item will be used.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if
                 *   the server responded with an unexpected value).
                 */
                fun itemId(): Optional<String> = itemId.getOptional("item_id")

                /**
                 * If true, the new credits purchase invoice will be marked as paid.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if
                 *   the server responded with an unexpected value).
                 */
                fun markAsPaid(): Optional<Boolean> = markAsPaid.getOptional("mark_as_paid")

                /**
                 * An optional memo to display on the invoice.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if
                 *   the server responded with an unexpected value).
                 */
                fun memo(): Optional<String> = memo.getOptional("memo")

                /**
                 * The number of days until the invoice is due, counting the start date as day 1, so
                 * net 30 from October 1 is due October 30. The account's
                 * [due date calculation method](/invoicing/payments#configuring-net-terms-and-collection-behavior)
                 * sets whether the start date is the invoice date or the issuance date. A value of
                 * '0' here represents that the invoice is due on issue. You must set either
                 * `net_terms` or `custom_due_date`, but not both.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if
                 *   the server responded with an unexpected value).
                 */
                fun netTerms(): Optional<Long> = netTerms.getOptional("net_terms")

                /**
                 * An optional external ID to associate with the payment. Only applicable when
                 * `mark_as_paid` is true.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if
                 *   the server responded with an unexpected value).
                 */
                fun paymentExternalId(): Optional<String> =
                    paymentExternalId.getOptional("payment_external_id")

                /**
                 * If true, the new credit block will require that the corresponding invoice is paid
                 * before it can be drawn down from.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if
                 *   the server responded with an unexpected value).
                 */
                fun requireSuccessfulPayment(): Optional<Boolean> =
                    requireSuccessfulPayment.getOptional("require_successful_payment")

                /**
                 * Returns the raw JSON value of [autoCollection].
                 *
                 * Unlike [autoCollection], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("auto_collection")
                @ExcludeMissing
                fun _autoCollection(): JsonField<Boolean> = autoCollection

                /**
                 * Returns the raw JSON value of [customDueDate].
                 *
                 * Unlike [customDueDate], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("custom_due_date")
                @ExcludeMissing
                fun _customDueDate(): JsonField<CustomDueDate> = customDueDate

                /**
                 * Returns the raw JSON value of [invoiceDate].
                 *
                 * Unlike [invoiceDate], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("invoice_date")
                @ExcludeMissing
                fun _invoiceDate(): JsonField<InvoiceDate> = invoiceDate

                /**
                 * Returns the raw JSON value of [itemId].
                 *
                 * Unlike [itemId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("item_id") @ExcludeMissing fun _itemId(): JsonField<String> = itemId

                /**
                 * Returns the raw JSON value of [markAsPaid].
                 *
                 * Unlike [markAsPaid], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("mark_as_paid")
                @ExcludeMissing
                fun _markAsPaid(): JsonField<Boolean> = markAsPaid

                /**
                 * Returns the raw JSON value of [memo].
                 *
                 * Unlike [memo], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("memo") @ExcludeMissing fun _memo(): JsonField<String> = memo

                /**
                 * Returns the raw JSON value of [netTerms].
                 *
                 * Unlike [netTerms], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("net_terms")
                @ExcludeMissing
                fun _netTerms(): JsonField<Long> = netTerms

                /**
                 * Returns the raw JSON value of [paymentExternalId].
                 *
                 * Unlike [paymentExternalId], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("payment_external_id")
                @ExcludeMissing
                fun _paymentExternalId(): JsonField<String> = paymentExternalId

                /**
                 * Returns the raw JSON value of [requireSuccessfulPayment].
                 *
                 * Unlike [requireSuccessfulPayment], this method doesn't throw if the JSON field
                 * has an unexpected type.
                 */
                @JsonProperty("require_successful_payment")
                @ExcludeMissing
                fun _requireSuccessfulPayment(): JsonField<Boolean> = requireSuccessfulPayment

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [InvoiceSettings].
                     *
                     * The following fields are required:
                     * ```java
                     * .autoCollection()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [InvoiceSettings]. */
                class Builder internal constructor() {

                    private var autoCollection: JsonField<Boolean>? = null
                    private var customDueDate: JsonField<CustomDueDate> = JsonMissing.of()
                    private var invoiceDate: JsonField<InvoiceDate> = JsonMissing.of()
                    private var itemId: JsonField<String> = JsonMissing.of()
                    private var markAsPaid: JsonField<Boolean> = JsonMissing.of()
                    private var memo: JsonField<String> = JsonMissing.of()
                    private var netTerms: JsonField<Long> = JsonMissing.of()
                    private var paymentExternalId: JsonField<String> = JsonMissing.of()
                    private var requireSuccessfulPayment: JsonField<Boolean> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(invoiceSettings: InvoiceSettings) = apply {
                        autoCollection = invoiceSettings.autoCollection
                        customDueDate = invoiceSettings.customDueDate
                        invoiceDate = invoiceSettings.invoiceDate
                        itemId = invoiceSettings.itemId
                        markAsPaid = invoiceSettings.markAsPaid
                        memo = invoiceSettings.memo
                        netTerms = invoiceSettings.netTerms
                        paymentExternalId = invoiceSettings.paymentExternalId
                        requireSuccessfulPayment = invoiceSettings.requireSuccessfulPayment
                        additionalProperties = invoiceSettings.additionalProperties.toMutableMap()
                    }

                    /**
                     * Whether the credits purchase invoice should auto collect with the customer's
                     * saved payment method.
                     */
                    fun autoCollection(autoCollection: Boolean) =
                        autoCollection(JsonField.of(autoCollection))

                    /**
                     * Sets [Builder.autoCollection] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.autoCollection] with a well-typed [Boolean]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun autoCollection(autoCollection: JsonField<Boolean>) = apply {
                        this.autoCollection = autoCollection
                    }

                    /**
                     * An optional custom due date for the invoice. If not set, the due date will be
                     * calculated based on the `net_terms` value.
                     */
                    fun customDueDate(customDueDate: CustomDueDate?) =
                        customDueDate(JsonField.ofNullable(customDueDate))

                    /**
                     * Alias for calling [Builder.customDueDate] with `customDueDate.orElse(null)`.
                     */
                    fun customDueDate(customDueDate: Optional<CustomDueDate>) =
                        customDueDate(customDueDate.getOrNull())

                    /**
                     * Sets [Builder.customDueDate] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.customDueDate] with a well-typed
                     * [CustomDueDate] value instead. This method is primarily for setting the field
                     * to an undocumented or not yet supported value.
                     */
                    fun customDueDate(customDueDate: JsonField<CustomDueDate>) = apply {
                        this.customDueDate = customDueDate
                    }

                    /** Alias for calling [customDueDate] with `CustomDueDate.ofDate(date)`. */
                    fun customDueDate(date: LocalDate) = customDueDate(CustomDueDate.ofDate(date))

                    /**
                     * Alias for calling [customDueDate] with `CustomDueDate.ofDateTime(dateTime)`.
                     */
                    fun customDueDate(dateTime: OffsetDateTime) =
                        customDueDate(CustomDueDate.ofDateTime(dateTime))

                    /**
                     * An ISO 8601 format date that denotes when this invoice should be dated in the
                     * customer's timezone. If not provided, the invoice date will default to the
                     * credit block's effective date.
                     */
                    fun invoiceDate(invoiceDate: InvoiceDate?) =
                        invoiceDate(JsonField.ofNullable(invoiceDate))

                    /** Alias for calling [Builder.invoiceDate] with `invoiceDate.orElse(null)`. */
                    fun invoiceDate(invoiceDate: Optional<InvoiceDate>) =
                        invoiceDate(invoiceDate.getOrNull())

                    /**
                     * Sets [Builder.invoiceDate] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.invoiceDate] with a well-typed [InvoiceDate]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun invoiceDate(invoiceDate: JsonField<InvoiceDate>) = apply {
                        this.invoiceDate = invoiceDate
                    }

                    /** Alias for calling [invoiceDate] with `InvoiceDate.ofDate(date)`. */
                    fun invoiceDate(date: LocalDate) = invoiceDate(InvoiceDate.ofDate(date))

                    /** Alias for calling [invoiceDate] with `InvoiceDate.ofDateTime(dateTime)`. */
                    fun invoiceDate(dateTime: OffsetDateTime) =
                        invoiceDate(InvoiceDate.ofDateTime(dateTime))

                    /**
                     * The ID of the Item to be used for the invoice line item. If not provided, a
                     * default 'Credits' item will be used.
                     */
                    fun itemId(itemId: String?) = itemId(JsonField.ofNullable(itemId))

                    /** Alias for calling [Builder.itemId] with `itemId.orElse(null)`. */
                    fun itemId(itemId: Optional<String>) = itemId(itemId.getOrNull())

                    /**
                     * Sets [Builder.itemId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.itemId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun itemId(itemId: JsonField<String>) = apply { this.itemId = itemId }

                    /** If true, the new credits purchase invoice will be marked as paid. */
                    fun markAsPaid(markAsPaid: Boolean) = markAsPaid(JsonField.of(markAsPaid))

                    /**
                     * Sets [Builder.markAsPaid] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.markAsPaid] with a well-typed [Boolean]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun markAsPaid(markAsPaid: JsonField<Boolean>) = apply {
                        this.markAsPaid = markAsPaid
                    }

                    /** An optional memo to display on the invoice. */
                    fun memo(memo: String?) = memo(JsonField.ofNullable(memo))

                    /** Alias for calling [Builder.memo] with `memo.orElse(null)`. */
                    fun memo(memo: Optional<String>) = memo(memo.getOrNull())

                    /**
                     * Sets [Builder.memo] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.memo] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun memo(memo: JsonField<String>) = apply { this.memo = memo }

                    /**
                     * The number of days until the invoice is due, counting the start date as day
                     * 1, so net 30 from October 1 is due October 30. The account's
                     * [due date calculation method](/invoicing/payments#configuring-net-terms-and-collection-behavior)
                     * sets whether the start date is the invoice date or the issuance date. A value
                     * of '0' here represents that the invoice is due on issue. You must set either
                     * `net_terms` or `custom_due_date`, but not both.
                     */
                    fun netTerms(netTerms: Long?) = netTerms(JsonField.ofNullable(netTerms))

                    /**
                     * Alias for [Builder.netTerms].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun netTerms(netTerms: Long) = netTerms(netTerms as Long?)

                    /** Alias for calling [Builder.netTerms] with `netTerms.orElse(null)`. */
                    fun netTerms(netTerms: Optional<Long>) = netTerms(netTerms.getOrNull())

                    /**
                     * Sets [Builder.netTerms] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.netTerms] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun netTerms(netTerms: JsonField<Long>) = apply { this.netTerms = netTerms }

                    /**
                     * An optional external ID to associate with the payment. Only applicable when
                     * `mark_as_paid` is true.
                     */
                    fun paymentExternalId(paymentExternalId: String?) =
                        paymentExternalId(JsonField.ofNullable(paymentExternalId))

                    /**
                     * Alias for calling [Builder.paymentExternalId] with
                     * `paymentExternalId.orElse(null)`.
                     */
                    fun paymentExternalId(paymentExternalId: Optional<String>) =
                        paymentExternalId(paymentExternalId.getOrNull())

                    /**
                     * Sets [Builder.paymentExternalId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.paymentExternalId] with a well-typed
                     * [String] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun paymentExternalId(paymentExternalId: JsonField<String>) = apply {
                        this.paymentExternalId = paymentExternalId
                    }

                    /**
                     * If true, the new credit block will require that the corresponding invoice is
                     * paid before it can be drawn down from.
                     */
                    fun requireSuccessfulPayment(requireSuccessfulPayment: Boolean) =
                        requireSuccessfulPayment(JsonField.of(requireSuccessfulPayment))

                    /**
                     * Sets [Builder.requireSuccessfulPayment] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.requireSuccessfulPayment] with a well-typed
                     * [Boolean] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun requireSuccessfulPayment(requireSuccessfulPayment: JsonField<Boolean>) =
                        apply {
                            this.requireSuccessfulPayment = requireSuccessfulPayment
                        }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [InvoiceSettings].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .autoCollection()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): InvoiceSettings =
                        InvoiceSettings(
                            checkRequired("autoCollection", autoCollection),
                            customDueDate,
                            invoiceDate,
                            itemId,
                            markAsPaid,
                            memo,
                            netTerms,
                            paymentExternalId,
                            requireSuccessfulPayment,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OrbInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): InvoiceSettings = apply {
                    if (validated) {
                        return@apply
                    }

                    autoCollection()
                    customDueDate().ifPresent { it.validate() }
                    invoiceDate().ifPresent { it.validate() }
                    itemId()
                    markAsPaid()
                    memo()
                    netTerms()
                    paymentExternalId()
                    requireSuccessfulPayment()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OrbInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (autoCollection.asKnown().isPresent) 1 else 0) +
                        (customDueDate.asKnown().getOrNull()?.validity() ?: 0) +
                        (invoiceDate.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (itemId.asKnown().isPresent) 1 else 0) +
                        (if (markAsPaid.asKnown().isPresent) 1 else 0) +
                        (if (memo.asKnown().isPresent) 1 else 0) +
                        (if (netTerms.asKnown().isPresent) 1 else 0) +
                        (if (paymentExternalId.asKnown().isPresent) 1 else 0) +
                        (if (requireSuccessfulPayment.asKnown().isPresent) 1 else 0)

                /**
                 * An optional custom due date for the invoice. If not set, the due date will be
                 * calculated based on the `net_terms` value.
                 */
                @JsonDeserialize(using = CustomDueDate.Deserializer::class)
                @JsonSerialize(using = CustomDueDate.Serializer::class)
                class CustomDueDate
                private constructor(
                    private val date: LocalDate? = null,
                    private val dateTime: OffsetDateTime? = null,
                    private val _json: JsonValue? = null,
                ) {

                    fun date(): Optional<LocalDate> = Optional.ofNullable(date)

                    fun dateTime(): Optional<OffsetDateTime> = Optional.ofNullable(dateTime)

                    fun isDate(): Boolean = date != null

                    fun isDateTime(): Boolean = dateTime != null

                    fun asDate(): LocalDate = date.getOrThrow("date")

                    fun asDateTime(): OffsetDateTime = dateTime.getOrThrow("dateTime")

                    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                    /**
                     * Maps this instance's current variant to a value of type [T] using the given
                     * [visitor].
                     *
                     * Note that this method is _not_ forwards compatible with new variants from the
                     * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not
                     * known to this version of the SDK gracefully, consider overriding
                     * [Visitor.unknown]:
                     * ```java
                     * import com.withorb.api.core.JsonValue;
                     * import java.util.Optional;
                     *
                     * Optional<String> result = customDueDate.accept(new CustomDueDate.Visitor<Optional<String>>() {
                     *     @Override
                     *     public Optional<String> visitDate(LocalDate date) {
                     *         return Optional.of(date.toString());
                     *     }
                     *
                     *     // ...
                     *
                     *     @Override
                     *     public Optional<String> unknown(JsonValue json) {
                     *         // Or inspect the `json`.
                     *         return Optional.empty();
                     *     }
                     * });
                     * ```
                     *
                     * @throws OrbInvalidDataException if [Visitor.unknown] is not overridden in
                     *   [visitor] and the current variant is unknown.
                     */
                    fun <T> accept(visitor: Visitor<T>): T =
                        when {
                            date != null -> visitor.visitDate(date)
                            dateTime != null -> visitor.visitDateTime(dateTime)
                            else -> visitor.unknown(_json)
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OrbInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): CustomDueDate = apply {
                        if (validated) {
                            return@apply
                        }

                        accept(
                            object : Visitor<Unit> {
                                override fun visitDate(date: LocalDate) {}

                                override fun visitDateTime(dateTime: OffsetDateTime) {}
                            }
                        )
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: OrbInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int =
                        accept(
                            object : Visitor<Int> {
                                override fun visitDate(date: LocalDate) = 1

                                override fun visitDateTime(dateTime: OffsetDateTime) = 1

                                override fun unknown(json: JsonValue?) = 0
                            }
                        )

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is CustomDueDate &&
                            date == other.date &&
                            dateTime == other.dateTime
                    }

                    override fun hashCode(): Int = Objects.hash(date, dateTime)

                    override fun toString(): String =
                        when {
                            date != null -> "CustomDueDate{date=$date}"
                            dateTime != null -> "CustomDueDate{dateTime=$dateTime}"
                            _json != null -> "CustomDueDate{_unknown=$_json}"
                            else -> throw IllegalStateException("Invalid CustomDueDate")
                        }

                    companion object {

                        @JvmStatic fun ofDate(date: LocalDate) = CustomDueDate(date = date)

                        @JvmStatic
                        fun ofDateTime(dateTime: OffsetDateTime) =
                            CustomDueDate(dateTime = dateTime)
                    }

                    /**
                     * An interface that defines how to map each variant of [CustomDueDate] to a
                     * value of type [T].
                     */
                    interface Visitor<out T> {

                        fun visitDate(date: LocalDate): T

                        fun visitDateTime(dateTime: OffsetDateTime): T

                        /**
                         * Maps an unknown variant of [CustomDueDate] to a value of type [T].
                         *
                         * An instance of [CustomDueDate] can contain an unknown variant if it was
                         * deserialized from data that doesn't match any known variant. For example,
                         * if the SDK is on an older version than the API, then the API may respond
                         * with new variants that the SDK is unaware of.
                         *
                         * @throws OrbInvalidDataException in the default implementation.
                         */
                        fun unknown(json: JsonValue?): T {
                            throw OrbInvalidDataException("Unknown CustomDueDate: $json")
                        }
                    }

                    internal class Deserializer :
                        BaseDeserializer<CustomDueDate>(CustomDueDate::class) {

                        override fun ObjectCodec.deserialize(node: JsonNode): CustomDueDate {
                            val json = JsonValue.fromJsonNode(node)

                            val bestMatches =
                                sequenceOf(
                                        tryDeserialize(node, jacksonTypeRef<LocalDate>())?.let {
                                            CustomDueDate(date = it, _json = json)
                                        },
                                        tryDeserialize(node, jacksonTypeRef<OffsetDateTime>())
                                            ?.let { CustomDueDate(dateTime = it, _json = json) },
                                    )
                                    .filterNotNull()
                                    .allMaxBy { it.validity() }
                                    .toList()
                            return when (bestMatches.size) {
                                // This can happen if what we're deserializing is completely
                                // incompatible with all the possible variants (e.g. deserializing
                                // from boolean).
                                0 -> CustomDueDate(_json = json)
                                1 -> bestMatches.single()
                                // If there's more than one match with the highest validity, then
                                // use the first completely valid match, or simply the first match
                                // if none are completely valid.
                                else ->
                                    bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                            }
                        }
                    }

                    internal class Serializer :
                        BaseSerializer<CustomDueDate>(CustomDueDate::class) {

                        override fun serialize(
                            value: CustomDueDate,
                            generator: JsonGenerator,
                            provider: SerializerProvider,
                        ) {
                            when {
                                value.date != null -> generator.writeObject(value.date)
                                value.dateTime != null -> generator.writeObject(value.dateTime)
                                value._json != null -> generator.writeObject(value._json)
                                else -> throw IllegalStateException("Invalid CustomDueDate")
                            }
                        }
                    }
                }

                /**
                 * An ISO 8601 format date that denotes when this invoice should be dated in the
                 * customer's timezone. If not provided, the invoice date will default to the credit
                 * block's effective date.
                 */
                @JsonDeserialize(using = InvoiceDate.Deserializer::class)
                @JsonSerialize(using = InvoiceDate.Serializer::class)
                class InvoiceDate
                private constructor(
                    private val date: LocalDate? = null,
                    private val dateTime: OffsetDateTime? = null,
                    private val _json: JsonValue? = null,
                ) {

                    fun date(): Optional<LocalDate> = Optional.ofNullable(date)

                    fun dateTime(): Optional<OffsetDateTime> = Optional.ofNullable(dateTime)

                    fun isDate(): Boolean = date != null

                    fun isDateTime(): Boolean = dateTime != null

                    fun asDate(): LocalDate = date.getOrThrow("date")

                    fun asDateTime(): OffsetDateTime = dateTime.getOrThrow("dateTime")

                    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                    /**
                     * Maps this instance's current variant to a value of type [T] using the given
                     * [visitor].
                     *
                     * Note that this method is _not_ forwards compatible with new variants from the
                     * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not
                     * known to this version of the SDK gracefully, consider overriding
                     * [Visitor.unknown]:
                     * ```java
                     * import com.withorb.api.core.JsonValue;
                     * import java.util.Optional;
                     *
                     * Optional<String> result = invoiceDate.accept(new InvoiceDate.Visitor<Optional<String>>() {
                     *     @Override
                     *     public Optional<String> visitDate(LocalDate date) {
                     *         return Optional.of(date.toString());
                     *     }
                     *
                     *     // ...
                     *
                     *     @Override
                     *     public Optional<String> unknown(JsonValue json) {
                     *         // Or inspect the `json`.
                     *         return Optional.empty();
                     *     }
                     * });
                     * ```
                     *
                     * @throws OrbInvalidDataException if [Visitor.unknown] is not overridden in
                     *   [visitor] and the current variant is unknown.
                     */
                    fun <T> accept(visitor: Visitor<T>): T =
                        when {
                            date != null -> visitor.visitDate(date)
                            dateTime != null -> visitor.visitDateTime(dateTime)
                            else -> visitor.unknown(_json)
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OrbInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): InvoiceDate = apply {
                        if (validated) {
                            return@apply
                        }

                        accept(
                            object : Visitor<Unit> {
                                override fun visitDate(date: LocalDate) {}

                                override fun visitDateTime(dateTime: OffsetDateTime) {}
                            }
                        )
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: OrbInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int =
                        accept(
                            object : Visitor<Int> {
                                override fun visitDate(date: LocalDate) = 1

                                override fun visitDateTime(dateTime: OffsetDateTime) = 1

                                override fun unknown(json: JsonValue?) = 0
                            }
                        )

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is InvoiceDate &&
                            date == other.date &&
                            dateTime == other.dateTime
                    }

                    override fun hashCode(): Int = Objects.hash(date, dateTime)

                    override fun toString(): String =
                        when {
                            date != null -> "InvoiceDate{date=$date}"
                            dateTime != null -> "InvoiceDate{dateTime=$dateTime}"
                            _json != null -> "InvoiceDate{_unknown=$_json}"
                            else -> throw IllegalStateException("Invalid InvoiceDate")
                        }

                    companion object {

                        @JvmStatic fun ofDate(date: LocalDate) = InvoiceDate(date = date)

                        @JvmStatic
                        fun ofDateTime(dateTime: OffsetDateTime) = InvoiceDate(dateTime = dateTime)
                    }

                    /**
                     * An interface that defines how to map each variant of [InvoiceDate] to a value
                     * of type [T].
                     */
                    interface Visitor<out T> {

                        fun visitDate(date: LocalDate): T

                        fun visitDateTime(dateTime: OffsetDateTime): T

                        /**
                         * Maps an unknown variant of [InvoiceDate] to a value of type [T].
                         *
                         * An instance of [InvoiceDate] can contain an unknown variant if it was
                         * deserialized from data that doesn't match any known variant. For example,
                         * if the SDK is on an older version than the API, then the API may respond
                         * with new variants that the SDK is unaware of.
                         *
                         * @throws OrbInvalidDataException in the default implementation.
                         */
                        fun unknown(json: JsonValue?): T {
                            throw OrbInvalidDataException("Unknown InvoiceDate: $json")
                        }
                    }

                    internal class Deserializer :
                        BaseDeserializer<InvoiceDate>(InvoiceDate::class) {

                        override fun ObjectCodec.deserialize(node: JsonNode): InvoiceDate {
                            val json = JsonValue.fromJsonNode(node)

                            val bestMatches =
                                sequenceOf(
                                        tryDeserialize(node, jacksonTypeRef<LocalDate>())?.let {
                                            InvoiceDate(date = it, _json = json)
                                        },
                                        tryDeserialize(node, jacksonTypeRef<OffsetDateTime>())
                                            ?.let { InvoiceDate(dateTime = it, _json = json) },
                                    )
                                    .filterNotNull()
                                    .allMaxBy { it.validity() }
                                    .toList()
                            return when (bestMatches.size) {
                                // This can happen if what we're deserializing is completely
                                // incompatible with all the possible variants (e.g. deserializing
                                // from boolean).
                                0 -> InvoiceDate(_json = json)
                                1 -> bestMatches.single()
                                // If there's more than one match with the highest validity, then
                                // use the first completely valid match, or simply the first match
                                // if none are completely valid.
                                else ->
                                    bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                            }
                        }
                    }

                    internal class Serializer : BaseSerializer<InvoiceDate>(InvoiceDate::class) {

                        override fun serialize(
                            value: InvoiceDate,
                            generator: JsonGenerator,
                            provider: SerializerProvider,
                        ) {
                            when {
                                value.date != null -> generator.writeObject(value.date)
                                value.dateTime != null -> generator.writeObject(value.dateTime)
                                value._json != null -> generator.writeObject(value._json)
                                else -> throw IllegalStateException("Invalid InvoiceDate")
                            }
                        }
                    }
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is InvoiceSettings &&
                        autoCollection == other.autoCollection &&
                        customDueDate == other.customDueDate &&
                        invoiceDate == other.invoiceDate &&
                        itemId == other.itemId &&
                        markAsPaid == other.markAsPaid &&
                        memo == other.memo &&
                        netTerms == other.netTerms &&
                        paymentExternalId == other.paymentExternalId &&
                        requireSuccessfulPayment == other.requireSuccessfulPayment &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        autoCollection,
                        customDueDate,
                        invoiceDate,
                        itemId,
                        markAsPaid,
                        memo,
                        netTerms,
                        paymentExternalId,
                        requireSuccessfulPayment,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "InvoiceSettings{autoCollection=$autoCollection, customDueDate=$customDueDate, invoiceDate=$invoiceDate, itemId=$itemId, markAsPaid=$markAsPaid, memo=$memo, netTerms=$netTerms, paymentExternalId=$paymentExternalId, requireSuccessfulPayment=$requireSuccessfulPayment, additionalProperties=$additionalProperties}"
            }

            /**
             * User-specified key/value pairs for the resource. Individual keys can be removed by
             * setting the value to `null`, and the entire metadata mapping can be cleared by
             * setting `metadata` to `null`.
             */
            class Metadata
            @JsonCreator
            private constructor(
                @com.fasterxml.jackson.annotation.JsonValue
                private val additionalProperties: Map<String, JsonValue>
            ) {

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /** Returns a mutable builder for constructing an instance of [Metadata]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Metadata]. */
                class Builder internal constructor() {

                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(metadata: Metadata) = apply {
                        additionalProperties = metadata.additionalProperties.toMutableMap()
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Metadata].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Metadata = Metadata(additionalProperties.toImmutable())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OrbInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Metadata = apply {
                    if (validated) {
                        return@apply
                    }

                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OrbInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    additionalProperties.count { (_, value) ->
                        !value.isNull() && !value.isMissing()
                    }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Metadata && additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() = "Metadata{additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Increment &&
                    amount == other.amount &&
                    entryType == other.entryType &&
                    currency == other.currency &&
                    description == other.description &&
                    effectiveDate == other.effectiveDate &&
                    expiryDate == other.expiryDate &&
                    filters == other.filters &&
                    invoiceSettings == other.invoiceSettings &&
                    metadata == other.metadata &&
                    perUnitCostBasis == other.perUnitCostBasis &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    amount,
                    entryType,
                    currency,
                    description,
                    effectiveDate,
                    expiryDate,
                    filters,
                    invoiceSettings,
                    metadata,
                    perUnitCostBasis,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Increment{amount=$amount, entryType=$entryType, currency=$currency, description=$description, effectiveDate=$effectiveDate, expiryDate=$expiryDate, filters=$filters, invoiceSettings=$invoiceSettings, metadata=$metadata, perUnitCostBasis=$perUnitCostBasis, additionalProperties=$additionalProperties}"
        }

        class Decrement
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val amount: JsonField<Double>,
            private val entryType: JsonValue,
            private val currency: JsonField<String>,
            private val description: JsonField<String>,
            private val metadata: JsonField<Metadata>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("amount")
                @ExcludeMissing
                amount: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("entry_type") @ExcludeMissing entryType: JsonValue = JsonMissing.of(),
                @JsonProperty("currency")
                @ExcludeMissing
                currency: JsonField<String> = JsonMissing.of(),
                @JsonProperty("description")
                @ExcludeMissing
                description: JsonField<String> = JsonMissing.of(),
                @JsonProperty("metadata")
                @ExcludeMissing
                metadata: JsonField<Metadata> = JsonMissing.of(),
            ) : this(amount, entryType, currency, description, metadata, mutableMapOf())

            /**
             * The number of credits to effect. Note that this is required for increment, decrement,
             * void, or undo operations.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun amount(): Double = amount.getRequired("amount")

            /**
             * Expected to always return the following:
             * ```java
             * JsonValue.from("decrement")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("entry_type") @ExcludeMissing fun _entryType(): JsonValue = entryType

            /**
             * The currency or custom pricing unit to use for this ledger entry. If this is a
             * real-world currency, it must match the customer's invoicing currency.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun currency(): Optional<String> = currency.getOptional("currency")

            /**
             * Optional metadata that can be specified when adding ledger results via the API. For
             * example, this can be used to note an increment refers to trial credits, or for noting
             * corrections as a result of an incident, etc.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun description(): Optional<String> = description.getOptional("description")

            /**
             * User-specified key/value pairs for the resource. Individual keys can be removed by
             * setting the value to `null`, and the entire metadata mapping can be cleared by
             * setting `metadata` to `null`.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

            /**
             * Returns the raw JSON value of [amount].
             *
             * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<Double> = amount

            /**
             * Returns the raw JSON value of [currency].
             *
             * Unlike [currency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

            /**
             * Returns the raw JSON value of [description].
             *
             * Unlike [description], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("description")
            @ExcludeMissing
            fun _description(): JsonField<String> = description

            /**
             * Returns the raw JSON value of [metadata].
             *
             * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("metadata")
            @ExcludeMissing
            fun _metadata(): JsonField<Metadata> = metadata

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [Decrement].
                 *
                 * The following fields are required:
                 * ```java
                 * .amount()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Decrement]. */
            class Builder internal constructor() {

                private var amount: JsonField<Double>? = null
                private var entryType: JsonValue = JsonValue.from("decrement")
                private var currency: JsonField<String> = JsonMissing.of()
                private var description: JsonField<String> = JsonMissing.of()
                private var metadata: JsonField<Metadata> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(decrement: Decrement) = apply {
                    amount = decrement.amount
                    entryType = decrement.entryType
                    currency = decrement.currency
                    description = decrement.description
                    metadata = decrement.metadata
                    additionalProperties = decrement.additionalProperties.toMutableMap()
                }

                /**
                 * The number of credits to effect. Note that this is required for increment,
                 * decrement, void, or undo operations.
                 */
                fun amount(amount: Double) = amount(JsonField.of(amount))

                /**
                 * Sets [Builder.amount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amount] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amount(amount: JsonField<Double>) = apply { this.amount = amount }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("decrement")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun entryType(entryType: JsonValue) = apply { this.entryType = entryType }

                /**
                 * The currency or custom pricing unit to use for this ledger entry. If this is a
                 * real-world currency, it must match the customer's invoicing currency.
                 */
                fun currency(currency: String?) = currency(JsonField.ofNullable(currency))

                /** Alias for calling [Builder.currency] with `currency.orElse(null)`. */
                fun currency(currency: Optional<String>) = currency(currency.getOrNull())

                /**
                 * Sets [Builder.currency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currency] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currency(currency: JsonField<String>) = apply { this.currency = currency }

                /**
                 * Optional metadata that can be specified when adding ledger results via the API.
                 * For example, this can be used to note an increment refers to trial credits, or
                 * for noting corrections as a result of an incident, etc.
                 */
                fun description(description: String?) =
                    description(JsonField.ofNullable(description))

                /** Alias for calling [Builder.description] with `description.orElse(null)`. */
                fun description(description: Optional<String>) =
                    description(description.getOrNull())

                /**
                 * Sets [Builder.description] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.description] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun description(description: JsonField<String>) = apply {
                    this.description = description
                }

                /**
                 * User-specified key/value pairs for the resource. Individual keys can be removed
                 * by setting the value to `null`, and the entire metadata mapping can be cleared by
                 * setting `metadata` to `null`.
                 */
                fun metadata(metadata: Metadata?) = metadata(JsonField.ofNullable(metadata))

                /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
                fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

                /**
                 * Sets [Builder.metadata] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.metadata] with a well-typed [Metadata] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Decrement].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .amount()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Decrement =
                    Decrement(
                        checkRequired("amount", amount),
                        entryType,
                        currency,
                        description,
                        metadata,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OrbInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Decrement = apply {
                if (validated) {
                    return@apply
                }

                amount()
                _entryType().let {
                    if (it != JsonValue.from("decrement")) {
                        throw OrbInvalidDataException("'entryType' is invalid, received $it")
                    }
                }
                currency()
                description()
                metadata().ifPresent { it.validate() }
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: OrbInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                (if (amount.asKnown().isPresent) 1 else 0) +
                    entryType.let { if (it == JsonValue.from("decrement")) 1 else 0 } +
                    (if (currency.asKnown().isPresent) 1 else 0) +
                    (if (description.asKnown().isPresent) 1 else 0) +
                    (metadata.asKnown().getOrNull()?.validity() ?: 0)

            /**
             * User-specified key/value pairs for the resource. Individual keys can be removed by
             * setting the value to `null`, and the entire metadata mapping can be cleared by
             * setting `metadata` to `null`.
             */
            class Metadata
            @JsonCreator
            private constructor(
                @com.fasterxml.jackson.annotation.JsonValue
                private val additionalProperties: Map<String, JsonValue>
            ) {

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /** Returns a mutable builder for constructing an instance of [Metadata]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Metadata]. */
                class Builder internal constructor() {

                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(metadata: Metadata) = apply {
                        additionalProperties = metadata.additionalProperties.toMutableMap()
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Metadata].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Metadata = Metadata(additionalProperties.toImmutable())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OrbInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Metadata = apply {
                    if (validated) {
                        return@apply
                    }

                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OrbInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    additionalProperties.count { (_, value) ->
                        !value.isNull() && !value.isMissing()
                    }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Metadata && additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() = "Metadata{additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Decrement &&
                    amount == other.amount &&
                    entryType == other.entryType &&
                    currency == other.currency &&
                    description == other.description &&
                    metadata == other.metadata &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    amount,
                    entryType,
                    currency,
                    description,
                    metadata,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Decrement{amount=$amount, entryType=$entryType, currency=$currency, description=$description, metadata=$metadata, additionalProperties=$additionalProperties}"
        }

        class ExpirationChange
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val entryType: JsonValue,
            private val targetExpiryDate: JsonField<LocalDate>,
            private val amount: JsonField<Double>,
            private val blockId: JsonField<String>,
            private val currency: JsonField<String>,
            private val description: JsonField<String>,
            private val expiryDate: JsonField<OffsetDateTime>,
            private val metadata: JsonField<Metadata>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("entry_type") @ExcludeMissing entryType: JsonValue = JsonMissing.of(),
                @JsonProperty("target_expiry_date")
                @ExcludeMissing
                targetExpiryDate: JsonField<LocalDate> = JsonMissing.of(),
                @JsonProperty("amount")
                @ExcludeMissing
                amount: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("block_id")
                @ExcludeMissing
                blockId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("currency")
                @ExcludeMissing
                currency: JsonField<String> = JsonMissing.of(),
                @JsonProperty("description")
                @ExcludeMissing
                description: JsonField<String> = JsonMissing.of(),
                @JsonProperty("expiry_date")
                @ExcludeMissing
                expiryDate: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("metadata")
                @ExcludeMissing
                metadata: JsonField<Metadata> = JsonMissing.of(),
            ) : this(
                entryType,
                targetExpiryDate,
                amount,
                blockId,
                currency,
                description,
                expiryDate,
                metadata,
                mutableMapOf(),
            )

            /**
             * Expected to always return the following:
             * ```java
             * JsonValue.from("expiration_change")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("entry_type") @ExcludeMissing fun _entryType(): JsonValue = entryType

            /**
             * A date (specified in YYYY-MM-DD format) used for expiration change, denoting when
             * credits transferred (as part of a partial block expiration) should expire. This date
             * must be on or after the effective date of the credit block.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun targetExpiryDate(): LocalDate = targetExpiryDate.getRequired("target_expiry_date")

            /**
             * The number of credits to effect. Note that this is required for increment, decrement,
             * void, or undo operations.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun amount(): Optional<Double> = amount.getOptional("amount")

            /**
             * The ID of the block affected by an expiration_change, used to differentiate between
             * multiple blocks with the same `expiry_date`.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun blockId(): Optional<String> = blockId.getOptional("block_id")

            /**
             * The currency or custom pricing unit to use for this ledger entry. If this is a
             * real-world currency, it must match the customer's invoicing currency.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun currency(): Optional<String> = currency.getOptional("currency")

            /**
             * Optional metadata that can be specified when adding ledger results via the API. For
             * example, this can be used to note an increment refers to trial credits, or for noting
             * corrections as a result of an incident, etc.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun description(): Optional<String> = description.getOptional("description")

            /**
             * An ISO 8601 format date that identifies the origination credit block to expire
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun expiryDate(): Optional<OffsetDateTime> = expiryDate.getOptional("expiry_date")

            /**
             * User-specified key/value pairs for the resource. Individual keys can be removed by
             * setting the value to `null`, and the entire metadata mapping can be cleared by
             * setting `metadata` to `null`.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

            /**
             * Returns the raw JSON value of [targetExpiryDate].
             *
             * Unlike [targetExpiryDate], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("target_expiry_date")
            @ExcludeMissing
            fun _targetExpiryDate(): JsonField<LocalDate> = targetExpiryDate

            /**
             * Returns the raw JSON value of [amount].
             *
             * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<Double> = amount

            /**
             * Returns the raw JSON value of [blockId].
             *
             * Unlike [blockId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("block_id") @ExcludeMissing fun _blockId(): JsonField<String> = blockId

            /**
             * Returns the raw JSON value of [currency].
             *
             * Unlike [currency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

            /**
             * Returns the raw JSON value of [description].
             *
             * Unlike [description], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("description")
            @ExcludeMissing
            fun _description(): JsonField<String> = description

            /**
             * Returns the raw JSON value of [expiryDate].
             *
             * Unlike [expiryDate], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("expiry_date")
            @ExcludeMissing
            fun _expiryDate(): JsonField<OffsetDateTime> = expiryDate

            /**
             * Returns the raw JSON value of [metadata].
             *
             * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("metadata")
            @ExcludeMissing
            fun _metadata(): JsonField<Metadata> = metadata

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [ExpirationChange].
                 *
                 * The following fields are required:
                 * ```java
                 * .targetExpiryDate()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ExpirationChange]. */
            class Builder internal constructor() {

                private var entryType: JsonValue = JsonValue.from("expiration_change")
                private var targetExpiryDate: JsonField<LocalDate>? = null
                private var amount: JsonField<Double> = JsonMissing.of()
                private var blockId: JsonField<String> = JsonMissing.of()
                private var currency: JsonField<String> = JsonMissing.of()
                private var description: JsonField<String> = JsonMissing.of()
                private var expiryDate: JsonField<OffsetDateTime> = JsonMissing.of()
                private var metadata: JsonField<Metadata> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(expirationChange: ExpirationChange) = apply {
                    entryType = expirationChange.entryType
                    targetExpiryDate = expirationChange.targetExpiryDate
                    amount = expirationChange.amount
                    blockId = expirationChange.blockId
                    currency = expirationChange.currency
                    description = expirationChange.description
                    expiryDate = expirationChange.expiryDate
                    metadata = expirationChange.metadata
                    additionalProperties = expirationChange.additionalProperties.toMutableMap()
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("expiration_change")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun entryType(entryType: JsonValue) = apply { this.entryType = entryType }

                /**
                 * A date (specified in YYYY-MM-DD format) used for expiration change, denoting when
                 * credits transferred (as part of a partial block expiration) should expire. This
                 * date must be on or after the effective date of the credit block.
                 */
                fun targetExpiryDate(targetExpiryDate: LocalDate) =
                    targetExpiryDate(JsonField.of(targetExpiryDate))

                /**
                 * Sets [Builder.targetExpiryDate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.targetExpiryDate] with a well-typed [LocalDate]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun targetExpiryDate(targetExpiryDate: JsonField<LocalDate>) = apply {
                    this.targetExpiryDate = targetExpiryDate
                }

                /**
                 * The number of credits to effect. Note that this is required for increment,
                 * decrement, void, or undo operations.
                 */
                fun amount(amount: Double?) = amount(JsonField.ofNullable(amount))

                /**
                 * Alias for [Builder.amount].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun amount(amount: Double) = amount(amount as Double?)

                /** Alias for calling [Builder.amount] with `amount.orElse(null)`. */
                fun amount(amount: Optional<Double>) = amount(amount.getOrNull())

                /**
                 * Sets [Builder.amount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amount] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amount(amount: JsonField<Double>) = apply { this.amount = amount }

                /**
                 * The ID of the block affected by an expiration_change, used to differentiate
                 * between multiple blocks with the same `expiry_date`.
                 */
                fun blockId(blockId: String?) = blockId(JsonField.ofNullable(blockId))

                /** Alias for calling [Builder.blockId] with `blockId.orElse(null)`. */
                fun blockId(blockId: Optional<String>) = blockId(blockId.getOrNull())

                /**
                 * Sets [Builder.blockId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.blockId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun blockId(blockId: JsonField<String>) = apply { this.blockId = blockId }

                /**
                 * The currency or custom pricing unit to use for this ledger entry. If this is a
                 * real-world currency, it must match the customer's invoicing currency.
                 */
                fun currency(currency: String?) = currency(JsonField.ofNullable(currency))

                /** Alias for calling [Builder.currency] with `currency.orElse(null)`. */
                fun currency(currency: Optional<String>) = currency(currency.getOrNull())

                /**
                 * Sets [Builder.currency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currency] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currency(currency: JsonField<String>) = apply { this.currency = currency }

                /**
                 * Optional metadata that can be specified when adding ledger results via the API.
                 * For example, this can be used to note an increment refers to trial credits, or
                 * for noting corrections as a result of an incident, etc.
                 */
                fun description(description: String?) =
                    description(JsonField.ofNullable(description))

                /** Alias for calling [Builder.description] with `description.orElse(null)`. */
                fun description(description: Optional<String>) =
                    description(description.getOrNull())

                /**
                 * Sets [Builder.description] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.description] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun description(description: JsonField<String>) = apply {
                    this.description = description
                }

                /**
                 * An ISO 8601 format date that identifies the origination credit block to expire
                 */
                fun expiryDate(expiryDate: OffsetDateTime?) =
                    expiryDate(JsonField.ofNullable(expiryDate))

                /** Alias for calling [Builder.expiryDate] with `expiryDate.orElse(null)`. */
                fun expiryDate(expiryDate: Optional<OffsetDateTime>) =
                    expiryDate(expiryDate.getOrNull())

                /**
                 * Sets [Builder.expiryDate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.expiryDate] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun expiryDate(expiryDate: JsonField<OffsetDateTime>) = apply {
                    this.expiryDate = expiryDate
                }

                /**
                 * User-specified key/value pairs for the resource. Individual keys can be removed
                 * by setting the value to `null`, and the entire metadata mapping can be cleared by
                 * setting `metadata` to `null`.
                 */
                fun metadata(metadata: Metadata?) = metadata(JsonField.ofNullable(metadata))

                /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
                fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

                /**
                 * Sets [Builder.metadata] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.metadata] with a well-typed [Metadata] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [ExpirationChange].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .targetExpiryDate()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ExpirationChange =
                    ExpirationChange(
                        entryType,
                        checkRequired("targetExpiryDate", targetExpiryDate),
                        amount,
                        blockId,
                        currency,
                        description,
                        expiryDate,
                        metadata,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OrbInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): ExpirationChange = apply {
                if (validated) {
                    return@apply
                }

                _entryType().let {
                    if (it != JsonValue.from("expiration_change")) {
                        throw OrbInvalidDataException("'entryType' is invalid, received $it")
                    }
                }
                targetExpiryDate()
                amount()
                blockId()
                currency()
                description()
                expiryDate()
                metadata().ifPresent { it.validate() }
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: OrbInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                entryType.let { if (it == JsonValue.from("expiration_change")) 1 else 0 } +
                    (if (targetExpiryDate.asKnown().isPresent) 1 else 0) +
                    (if (amount.asKnown().isPresent) 1 else 0) +
                    (if (blockId.asKnown().isPresent) 1 else 0) +
                    (if (currency.asKnown().isPresent) 1 else 0) +
                    (if (description.asKnown().isPresent) 1 else 0) +
                    (if (expiryDate.asKnown().isPresent) 1 else 0) +
                    (metadata.asKnown().getOrNull()?.validity() ?: 0)

            /**
             * User-specified key/value pairs for the resource. Individual keys can be removed by
             * setting the value to `null`, and the entire metadata mapping can be cleared by
             * setting `metadata` to `null`.
             */
            class Metadata
            @JsonCreator
            private constructor(
                @com.fasterxml.jackson.annotation.JsonValue
                private val additionalProperties: Map<String, JsonValue>
            ) {

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /** Returns a mutable builder for constructing an instance of [Metadata]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Metadata]. */
                class Builder internal constructor() {

                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(metadata: Metadata) = apply {
                        additionalProperties = metadata.additionalProperties.toMutableMap()
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Metadata].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Metadata = Metadata(additionalProperties.toImmutable())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OrbInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Metadata = apply {
                    if (validated) {
                        return@apply
                    }

                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OrbInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    additionalProperties.count { (_, value) ->
                        !value.isNull() && !value.isMissing()
                    }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Metadata && additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() = "Metadata{additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ExpirationChange &&
                    entryType == other.entryType &&
                    targetExpiryDate == other.targetExpiryDate &&
                    amount == other.amount &&
                    blockId == other.blockId &&
                    currency == other.currency &&
                    description == other.description &&
                    expiryDate == other.expiryDate &&
                    metadata == other.metadata &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    entryType,
                    targetExpiryDate,
                    amount,
                    blockId,
                    currency,
                    description,
                    expiryDate,
                    metadata,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ExpirationChange{entryType=$entryType, targetExpiryDate=$targetExpiryDate, amount=$amount, blockId=$blockId, currency=$currency, description=$description, expiryDate=$expiryDate, metadata=$metadata, additionalProperties=$additionalProperties}"
        }

        class Void
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val amount: JsonField<Double>,
            private val blockId: JsonField<String>,
            private val entryType: JsonValue,
            private val currency: JsonField<String>,
            private val description: JsonField<String>,
            private val metadata: JsonField<Metadata>,
            private val voidReason: JsonField<VoidReason>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("amount")
                @ExcludeMissing
                amount: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("block_id")
                @ExcludeMissing
                blockId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("entry_type") @ExcludeMissing entryType: JsonValue = JsonMissing.of(),
                @JsonProperty("currency")
                @ExcludeMissing
                currency: JsonField<String> = JsonMissing.of(),
                @JsonProperty("description")
                @ExcludeMissing
                description: JsonField<String> = JsonMissing.of(),
                @JsonProperty("metadata")
                @ExcludeMissing
                metadata: JsonField<Metadata> = JsonMissing.of(),
                @JsonProperty("void_reason")
                @ExcludeMissing
                voidReason: JsonField<VoidReason> = JsonMissing.of(),
            ) : this(
                amount,
                blockId,
                entryType,
                currency,
                description,
                metadata,
                voidReason,
                mutableMapOf(),
            )

            /**
             * The number of credits to effect. Note that this is required for increment, decrement,
             * void, or undo operations.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun amount(): Double = amount.getRequired("amount")

            /**
             * The ID of the block to void.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun blockId(): String = blockId.getRequired("block_id")

            /**
             * Expected to always return the following:
             * ```java
             * JsonValue.from("void")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("entry_type") @ExcludeMissing fun _entryType(): JsonValue = entryType

            /**
             * The currency or custom pricing unit to use for this ledger entry. If this is a
             * real-world currency, it must match the customer's invoicing currency.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun currency(): Optional<String> = currency.getOptional("currency")

            /**
             * Optional metadata that can be specified when adding ledger results via the API. For
             * example, this can be used to note an increment refers to trial credits, or for noting
             * corrections as a result of an incident, etc.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun description(): Optional<String> = description.getOptional("description")

            /**
             * User-specified key/value pairs for the resource. Individual keys can be removed by
             * setting the value to `null`, and the entire metadata mapping can be cleared by
             * setting `metadata` to `null`.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

            /**
             * Can only be specified when `entry_type=void`. The reason for the void.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun voidReason(): Optional<VoidReason> = voidReason.getOptional("void_reason")

            /**
             * Returns the raw JSON value of [amount].
             *
             * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<Double> = amount

            /**
             * Returns the raw JSON value of [blockId].
             *
             * Unlike [blockId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("block_id") @ExcludeMissing fun _blockId(): JsonField<String> = blockId

            /**
             * Returns the raw JSON value of [currency].
             *
             * Unlike [currency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

            /**
             * Returns the raw JSON value of [description].
             *
             * Unlike [description], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("description")
            @ExcludeMissing
            fun _description(): JsonField<String> = description

            /**
             * Returns the raw JSON value of [metadata].
             *
             * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("metadata")
            @ExcludeMissing
            fun _metadata(): JsonField<Metadata> = metadata

            /**
             * Returns the raw JSON value of [voidReason].
             *
             * Unlike [voidReason], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("void_reason")
            @ExcludeMissing
            fun _voidReason(): JsonField<VoidReason> = voidReason

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [Void].
                 *
                 * The following fields are required:
                 * ```java
                 * .amount()
                 * .blockId()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Void]. */
            class Builder internal constructor() {

                private var amount: JsonField<Double>? = null
                private var blockId: JsonField<String>? = null
                private var entryType: JsonValue = JsonValue.from("void")
                private var currency: JsonField<String> = JsonMissing.of()
                private var description: JsonField<String> = JsonMissing.of()
                private var metadata: JsonField<Metadata> = JsonMissing.of()
                private var voidReason: JsonField<VoidReason> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(void_: Void) = apply {
                    amount = void_.amount
                    blockId = void_.blockId
                    entryType = void_.entryType
                    currency = void_.currency
                    description = void_.description
                    metadata = void_.metadata
                    voidReason = void_.voidReason
                    additionalProperties = void_.additionalProperties.toMutableMap()
                }

                /**
                 * The number of credits to effect. Note that this is required for increment,
                 * decrement, void, or undo operations.
                 */
                fun amount(amount: Double) = amount(JsonField.of(amount))

                /**
                 * Sets [Builder.amount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amount] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amount(amount: JsonField<Double>) = apply { this.amount = amount }

                /** The ID of the block to void. */
                fun blockId(blockId: String) = blockId(JsonField.of(blockId))

                /**
                 * Sets [Builder.blockId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.blockId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun blockId(blockId: JsonField<String>) = apply { this.blockId = blockId }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("void")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun entryType(entryType: JsonValue) = apply { this.entryType = entryType }

                /**
                 * The currency or custom pricing unit to use for this ledger entry. If this is a
                 * real-world currency, it must match the customer's invoicing currency.
                 */
                fun currency(currency: String?) = currency(JsonField.ofNullable(currency))

                /** Alias for calling [Builder.currency] with `currency.orElse(null)`. */
                fun currency(currency: Optional<String>) = currency(currency.getOrNull())

                /**
                 * Sets [Builder.currency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currency] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currency(currency: JsonField<String>) = apply { this.currency = currency }

                /**
                 * Optional metadata that can be specified when adding ledger results via the API.
                 * For example, this can be used to note an increment refers to trial credits, or
                 * for noting corrections as a result of an incident, etc.
                 */
                fun description(description: String?) =
                    description(JsonField.ofNullable(description))

                /** Alias for calling [Builder.description] with `description.orElse(null)`. */
                fun description(description: Optional<String>) =
                    description(description.getOrNull())

                /**
                 * Sets [Builder.description] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.description] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun description(description: JsonField<String>) = apply {
                    this.description = description
                }

                /**
                 * User-specified key/value pairs for the resource. Individual keys can be removed
                 * by setting the value to `null`, and the entire metadata mapping can be cleared by
                 * setting `metadata` to `null`.
                 */
                fun metadata(metadata: Metadata?) = metadata(JsonField.ofNullable(metadata))

                /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
                fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

                /**
                 * Sets [Builder.metadata] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.metadata] with a well-typed [Metadata] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

                /** Can only be specified when `entry_type=void`. The reason for the void. */
                fun voidReason(voidReason: VoidReason?) =
                    voidReason(JsonField.ofNullable(voidReason))

                /** Alias for calling [Builder.voidReason] with `voidReason.orElse(null)`. */
                fun voidReason(voidReason: Optional<VoidReason>) =
                    voidReason(voidReason.getOrNull())

                /**
                 * Sets [Builder.voidReason] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.voidReason] with a well-typed [VoidReason] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun voidReason(voidReason: JsonField<VoidReason>) = apply {
                    this.voidReason = voidReason
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Void].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .amount()
                 * .blockId()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Void =
                    Void(
                        checkRequired("amount", amount),
                        checkRequired("blockId", blockId),
                        entryType,
                        currency,
                        description,
                        metadata,
                        voidReason,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OrbInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Void = apply {
                if (validated) {
                    return@apply
                }

                amount()
                blockId()
                _entryType().let {
                    if (it != JsonValue.from("void")) {
                        throw OrbInvalidDataException("'entryType' is invalid, received $it")
                    }
                }
                currency()
                description()
                metadata().ifPresent { it.validate() }
                voidReason().ifPresent { it.validate() }
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: OrbInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                (if (amount.asKnown().isPresent) 1 else 0) +
                    (if (blockId.asKnown().isPresent) 1 else 0) +
                    entryType.let { if (it == JsonValue.from("void")) 1 else 0 } +
                    (if (currency.asKnown().isPresent) 1 else 0) +
                    (if (description.asKnown().isPresent) 1 else 0) +
                    (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                    (voidReason.asKnown().getOrNull()?.validity() ?: 0)

            /**
             * User-specified key/value pairs for the resource. Individual keys can be removed by
             * setting the value to `null`, and the entire metadata mapping can be cleared by
             * setting `metadata` to `null`.
             */
            class Metadata
            @JsonCreator
            private constructor(
                @com.fasterxml.jackson.annotation.JsonValue
                private val additionalProperties: Map<String, JsonValue>
            ) {

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /** Returns a mutable builder for constructing an instance of [Metadata]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Metadata]. */
                class Builder internal constructor() {

                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(metadata: Metadata) = apply {
                        additionalProperties = metadata.additionalProperties.toMutableMap()
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Metadata].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Metadata = Metadata(additionalProperties.toImmutable())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OrbInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Metadata = apply {
                    if (validated) {
                        return@apply
                    }

                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OrbInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    additionalProperties.count { (_, value) ->
                        !value.isNull() && !value.isMissing()
                    }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Metadata && additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() = "Metadata{additionalProperties=$additionalProperties}"
            }

            /** Can only be specified when `entry_type=void`. The reason for the void. */
            class VoidReason
            @JsonCreator
            private constructor(private val value: JsonField<String>) : Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val REFUND = of("refund")

                    @JvmStatic fun of(value: String) = VoidReason(JsonField.of(value))
                }

                /** An enum containing [VoidReason]'s known values. */
                enum class Known {
                    REFUND
                }

                /**
                 * An enum containing [VoidReason]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [VoidReason] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    REFUND,
                    /**
                     * An enum member indicating that [VoidReason] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        REFUND -> Value.REFUND
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws OrbInvalidDataException if this class instance's value is a not a known
                 *   member.
                 */
                fun known(): Known =
                    when (this) {
                        REFUND -> Known.REFUND
                        else -> throw OrbInvalidDataException("Unknown VoidReason: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws OrbInvalidDataException if this class instance's value does not have the
                 *   expected primitive type.
                 */
                fun asString(): String =
                    _value().asString().orElseThrow {
                        OrbInvalidDataException("Value is not a String")
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OrbInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): VoidReason = apply {
                    if (validated) {
                        return@apply
                    }

                    known()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OrbInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is VoidReason && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Void &&
                    amount == other.amount &&
                    blockId == other.blockId &&
                    entryType == other.entryType &&
                    currency == other.currency &&
                    description == other.description &&
                    metadata == other.metadata &&
                    voidReason == other.voidReason &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    amount,
                    blockId,
                    entryType,
                    currency,
                    description,
                    metadata,
                    voidReason,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Void{amount=$amount, blockId=$blockId, entryType=$entryType, currency=$currency, description=$description, metadata=$metadata, voidReason=$voidReason, additionalProperties=$additionalProperties}"
        }

        class Amendment
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val amount: JsonField<Double>,
            private val blockId: JsonField<String>,
            private val entryType: JsonValue,
            private val currency: JsonField<String>,
            private val description: JsonField<String>,
            private val metadata: JsonField<Metadata>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("amount")
                @ExcludeMissing
                amount: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("block_id")
                @ExcludeMissing
                blockId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("entry_type") @ExcludeMissing entryType: JsonValue = JsonMissing.of(),
                @JsonProperty("currency")
                @ExcludeMissing
                currency: JsonField<String> = JsonMissing.of(),
                @JsonProperty("description")
                @ExcludeMissing
                description: JsonField<String> = JsonMissing.of(),
                @JsonProperty("metadata")
                @ExcludeMissing
                metadata: JsonField<Metadata> = JsonMissing.of(),
            ) : this(amount, blockId, entryType, currency, description, metadata, mutableMapOf())

            /**
             * The number of credits to effect. Note that this is required for increment, decrement
             * or void operations.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun amount(): Double = amount.getRequired("amount")

            /**
             * The ID of the block to reverse a decrement from.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun blockId(): String = blockId.getRequired("block_id")

            /**
             * Expected to always return the following:
             * ```java
             * JsonValue.from("amendment")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("entry_type") @ExcludeMissing fun _entryType(): JsonValue = entryType

            /**
             * The currency or custom pricing unit to use for this ledger entry. If this is a
             * real-world currency, it must match the customer's invoicing currency.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun currency(): Optional<String> = currency.getOptional("currency")

            /**
             * Optional metadata that can be specified when adding ledger results via the API. For
             * example, this can be used to note an increment refers to trial credits, or for noting
             * corrections as a result of an incident, etc.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun description(): Optional<String> = description.getOptional("description")

            /**
             * User-specified key/value pairs for the resource. Individual keys can be removed by
             * setting the value to `null`, and the entire metadata mapping can be cleared by
             * setting `metadata` to `null`.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

            /**
             * Returns the raw JSON value of [amount].
             *
             * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<Double> = amount

            /**
             * Returns the raw JSON value of [blockId].
             *
             * Unlike [blockId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("block_id") @ExcludeMissing fun _blockId(): JsonField<String> = blockId

            /**
             * Returns the raw JSON value of [currency].
             *
             * Unlike [currency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

            /**
             * Returns the raw JSON value of [description].
             *
             * Unlike [description], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("description")
            @ExcludeMissing
            fun _description(): JsonField<String> = description

            /**
             * Returns the raw JSON value of [metadata].
             *
             * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("metadata")
            @ExcludeMissing
            fun _metadata(): JsonField<Metadata> = metadata

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [Amendment].
                 *
                 * The following fields are required:
                 * ```java
                 * .amount()
                 * .blockId()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Amendment]. */
            class Builder internal constructor() {

                private var amount: JsonField<Double>? = null
                private var blockId: JsonField<String>? = null
                private var entryType: JsonValue = JsonValue.from("amendment")
                private var currency: JsonField<String> = JsonMissing.of()
                private var description: JsonField<String> = JsonMissing.of()
                private var metadata: JsonField<Metadata> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(amendment: Amendment) = apply {
                    amount = amendment.amount
                    blockId = amendment.blockId
                    entryType = amendment.entryType
                    currency = amendment.currency
                    description = amendment.description
                    metadata = amendment.metadata
                    additionalProperties = amendment.additionalProperties.toMutableMap()
                }

                /**
                 * The number of credits to effect. Note that this is required for increment,
                 * decrement or void operations.
                 */
                fun amount(amount: Double) = amount(JsonField.of(amount))

                /**
                 * Sets [Builder.amount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amount] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amount(amount: JsonField<Double>) = apply { this.amount = amount }

                /** The ID of the block to reverse a decrement from. */
                fun blockId(blockId: String) = blockId(JsonField.of(blockId))

                /**
                 * Sets [Builder.blockId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.blockId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun blockId(blockId: JsonField<String>) = apply { this.blockId = blockId }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("amendment")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun entryType(entryType: JsonValue) = apply { this.entryType = entryType }

                /**
                 * The currency or custom pricing unit to use for this ledger entry. If this is a
                 * real-world currency, it must match the customer's invoicing currency.
                 */
                fun currency(currency: String?) = currency(JsonField.ofNullable(currency))

                /** Alias for calling [Builder.currency] with `currency.orElse(null)`. */
                fun currency(currency: Optional<String>) = currency(currency.getOrNull())

                /**
                 * Sets [Builder.currency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currency] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currency(currency: JsonField<String>) = apply { this.currency = currency }

                /**
                 * Optional metadata that can be specified when adding ledger results via the API.
                 * For example, this can be used to note an increment refers to trial credits, or
                 * for noting corrections as a result of an incident, etc.
                 */
                fun description(description: String?) =
                    description(JsonField.ofNullable(description))

                /** Alias for calling [Builder.description] with `description.orElse(null)`. */
                fun description(description: Optional<String>) =
                    description(description.getOrNull())

                /**
                 * Sets [Builder.description] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.description] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun description(description: JsonField<String>) = apply {
                    this.description = description
                }

                /**
                 * User-specified key/value pairs for the resource. Individual keys can be removed
                 * by setting the value to `null`, and the entire metadata mapping can be cleared by
                 * setting `metadata` to `null`.
                 */
                fun metadata(metadata: Metadata?) = metadata(JsonField.ofNullable(metadata))

                /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
                fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

                /**
                 * Sets [Builder.metadata] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.metadata] with a well-typed [Metadata] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Amendment].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .amount()
                 * .blockId()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Amendment =
                    Amendment(
                        checkRequired("amount", amount),
                        checkRequired("blockId", blockId),
                        entryType,
                        currency,
                        description,
                        metadata,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OrbInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Amendment = apply {
                if (validated) {
                    return@apply
                }

                amount()
                blockId()
                _entryType().let {
                    if (it != JsonValue.from("amendment")) {
                        throw OrbInvalidDataException("'entryType' is invalid, received $it")
                    }
                }
                currency()
                description()
                metadata().ifPresent { it.validate() }
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: OrbInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                (if (amount.asKnown().isPresent) 1 else 0) +
                    (if (blockId.asKnown().isPresent) 1 else 0) +
                    entryType.let { if (it == JsonValue.from("amendment")) 1 else 0 } +
                    (if (currency.asKnown().isPresent) 1 else 0) +
                    (if (description.asKnown().isPresent) 1 else 0) +
                    (metadata.asKnown().getOrNull()?.validity() ?: 0)

            /**
             * User-specified key/value pairs for the resource. Individual keys can be removed by
             * setting the value to `null`, and the entire metadata mapping can be cleared by
             * setting `metadata` to `null`.
             */
            class Metadata
            @JsonCreator
            private constructor(
                @com.fasterxml.jackson.annotation.JsonValue
                private val additionalProperties: Map<String, JsonValue>
            ) {

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /** Returns a mutable builder for constructing an instance of [Metadata]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Metadata]. */
                class Builder internal constructor() {

                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(metadata: Metadata) = apply {
                        additionalProperties = metadata.additionalProperties.toMutableMap()
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Metadata].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Metadata = Metadata(additionalProperties.toImmutable())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OrbInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Metadata = apply {
                    if (validated) {
                        return@apply
                    }

                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OrbInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    additionalProperties.count { (_, value) ->
                        !value.isNull() && !value.isMissing()
                    }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Metadata && additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() = "Metadata{additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Amendment &&
                    amount == other.amount &&
                    blockId == other.blockId &&
                    entryType == other.entryType &&
                    currency == other.currency &&
                    description == other.description &&
                    metadata == other.metadata &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    amount,
                    blockId,
                    entryType,
                    currency,
                    description,
                    metadata,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Amendment{amount=$amount, blockId=$blockId, entryType=$entryType, currency=$currency, description=$description, metadata=$metadata, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CustomerCreditLedgerCreateEntryByExternalIdParams &&
            externalCustomerId == other.externalCustomerId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(externalCustomerId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "CustomerCreditLedgerCreateEntryByExternalIdParams{externalCustomerId=$externalCustomerId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
