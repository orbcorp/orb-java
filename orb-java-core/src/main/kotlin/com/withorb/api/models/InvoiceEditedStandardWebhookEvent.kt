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
import com.withorb.api.core.checkKnown
import com.withorb.api.core.checkRequired
import com.withorb.api.core.getOrThrow
import com.withorb.api.core.toImmutable
import com.withorb.api.errors.OrbInvalidDataException
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Issued when a draft invoice has been edited. */
class InvoiceEditedStandardWebhookEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val invoice: JsonField<Invoice>,
    private val payloadStyle: JsonField<PayloadStyle>,
    private val properties: JsonField<Properties>,
    private val type: JsonField<Type>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("invoice") @ExcludeMissing invoice: JsonField<Invoice> = JsonMissing.of(),
        @JsonProperty("payload_style")
        @ExcludeMissing
        payloadStyle: JsonField<PayloadStyle> = JsonMissing.of(),
        @JsonProperty("properties")
        @ExcludeMissing
        properties: JsonField<Properties> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
    ) : this(id, createdAt, invoice, payloadStyle, properties, type, mutableMapOf())

    /**
     * The ID of this webhook event.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * The time at which this event was created, to the second.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * An invoice without its line items, subtotal, discounts, minimums or maximums. Fetch the
     * invoice for those.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun invoice(): Invoice = invoice.getRequired("invoice")

    /**
     * The serialization style this payload was rendered in, as configured on the endpoint.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun payloadStyle(): PayloadStyle = payloadStyle.getRequired("payload_style")

    /**
     * @throws OrbInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun properties(): Properties = properties.getRequired("properties")

    /**
     * The event this payload describes.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun type(): Type = type.getRequired("type")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [invoice].
     *
     * Unlike [invoice], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("invoice") @ExcludeMissing fun _invoice(): JsonField<Invoice> = invoice

    /**
     * Returns the raw JSON value of [payloadStyle].
     *
     * Unlike [payloadStyle], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("payload_style")
    @ExcludeMissing
    fun _payloadStyle(): JsonField<PayloadStyle> = payloadStyle

    /**
     * Returns the raw JSON value of [properties].
     *
     * Unlike [properties], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("properties")
    @ExcludeMissing
    fun _properties(): JsonField<Properties> = properties

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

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
         * Returns a mutable builder for constructing an instance of
         * [InvoiceEditedStandardWebhookEvent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .invoice()
         * .payloadStyle()
         * .properties()
         * .type()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [InvoiceEditedStandardWebhookEvent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var invoice: JsonField<Invoice>? = null
        private var payloadStyle: JsonField<PayloadStyle>? = null
        private var properties: JsonField<Properties>? = null
        private var type: JsonField<Type>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(invoiceEditedStandardWebhookEvent: InvoiceEditedStandardWebhookEvent) =
            apply {
                id = invoiceEditedStandardWebhookEvent.id
                createdAt = invoiceEditedStandardWebhookEvent.createdAt
                invoice = invoiceEditedStandardWebhookEvent.invoice
                payloadStyle = invoiceEditedStandardWebhookEvent.payloadStyle
                properties = invoiceEditedStandardWebhookEvent.properties
                type = invoiceEditedStandardWebhookEvent.type
                additionalProperties =
                    invoiceEditedStandardWebhookEvent.additionalProperties.toMutableMap()
            }

        /** The ID of this webhook event. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** The time at which this event was created, to the second. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /**
         * An invoice without its line items, subtotal, discounts, minimums or maximums. Fetch the
         * invoice for those.
         */
        fun invoice(invoice: Invoice) = invoice(JsonField.of(invoice))

        /**
         * Sets [Builder.invoice] to an arbitrary JSON value.
         *
         * You should usually call [Builder.invoice] with a well-typed [Invoice] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun invoice(invoice: JsonField<Invoice>) = apply { this.invoice = invoice }

        /** The serialization style this payload was rendered in, as configured on the endpoint. */
        fun payloadStyle(payloadStyle: PayloadStyle) = payloadStyle(JsonField.of(payloadStyle))

        /**
         * Sets [Builder.payloadStyle] to an arbitrary JSON value.
         *
         * You should usually call [Builder.payloadStyle] with a well-typed [PayloadStyle] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun payloadStyle(payloadStyle: JsonField<PayloadStyle>) = apply {
            this.payloadStyle = payloadStyle
        }

        fun properties(properties: Properties) = properties(JsonField.of(properties))

        /**
         * Sets [Builder.properties] to an arbitrary JSON value.
         *
         * You should usually call [Builder.properties] with a well-typed [Properties] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun properties(properties: JsonField<Properties>) = apply { this.properties = properties }

        /** The event this payload describes. */
        fun type(type: Type) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [Type] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun type(type: JsonField<Type>) = apply { this.type = type }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [InvoiceEditedStandardWebhookEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .invoice()
         * .payloadStyle()
         * .properties()
         * .type()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): InvoiceEditedStandardWebhookEvent =
            InvoiceEditedStandardWebhookEvent(
                checkRequired("id", id),
                checkRequired("createdAt", createdAt),
                checkRequired("invoice", invoice),
                checkRequired("payloadStyle", payloadStyle),
                checkRequired("properties", properties),
                checkRequired("type", type),
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws OrbInvalidDataException if any value type in this object doesn't match its expected
     *   type.
     */
    fun validate(): InvoiceEditedStandardWebhookEvent = apply {
        if (validated) {
            return@apply
        }

        id()
        createdAt()
        invoice().validate()
        payloadStyle().validate()
        properties().validate()
        type().validate()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (invoice.asKnown().getOrNull()?.validity() ?: 0) +
            (payloadStyle.asKnown().getOrNull()?.validity() ?: 0) +
            (properties.asKnown().getOrNull()?.validity() ?: 0) +
            (type.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * An invoice without its line items, subtotal, discounts, minimums or maximums. Fetch the
     * invoice for those.
     */
    class Invoice
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val amountDue: JsonField<String>,
        private val autoCollection: JsonField<AutoCollection>,
        private val billingAddress: JsonField<Address>,
        private val billingEntityId: JsonField<String>,
        private val createdAt: JsonField<OffsetDateTime>,
        private val creditNotes: JsonField<List<CreditNote>>,
        private val currency: JsonField<String>,
        private val customer: JsonField<CustomerMinified>,
        private val customerBalanceTransactions: JsonField<List<CustomerBalanceTransaction>>,
        private val customerTaxId: JsonField<CustomerTaxId>,
        private val customerTaxIds: JsonField<List<CustomerTaxId>>,
        private val dueDate: JsonField<OffsetDateTime>,
        private val eligibleToIssueAt: JsonField<OffsetDateTime>,
        private val hostedInvoiceUrl: JsonField<String>,
        private val invoiceDate: JsonField<OffsetDateTime>,
        private val invoiceNumber: JsonField<String>,
        private val invoicePdf: JsonField<String>,
        private val invoiceSource: JsonField<InvoiceSource>,
        private val issueFailedAt: JsonField<OffsetDateTime>,
        private val issuedAt: JsonField<OffsetDateTime>,
        private val memo: JsonField<String>,
        private val metadata: JsonField<Metadata>,
        private val paidAt: JsonField<OffsetDateTime>,
        private val paymentAttempts: JsonField<List<PaymentAttempt>>,
        private val paymentFailedAt: JsonField<OffsetDateTime>,
        private val paymentReceivedAt: JsonField<OffsetDateTime>,
        private val paymentStartedAt: JsonField<OffsetDateTime>,
        private val scheduledIssueAt: JsonField<OffsetDateTime>,
        private val servicePeriodEnd: JsonField<OffsetDateTime>,
        private val servicePeriodStart: JsonField<OffsetDateTime>,
        private val shippingAddress: JsonField<Address>,
        private val status: JsonField<Status>,
        private val subscription: JsonField<SubscriptionMinified>,
        private val syncFailedAt: JsonField<OffsetDateTime>,
        private val total: JsonField<String>,
        private val voidedAt: JsonField<OffsetDateTime>,
        private val willAutoIssue: JsonField<Boolean>,
        private val taxDate: JsonField<LocalDate>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("amount_due")
            @ExcludeMissing
            amountDue: JsonField<String> = JsonMissing.of(),
            @JsonProperty("auto_collection")
            @ExcludeMissing
            autoCollection: JsonField<AutoCollection> = JsonMissing.of(),
            @JsonProperty("billing_address")
            @ExcludeMissing
            billingAddress: JsonField<Address> = JsonMissing.of(),
            @JsonProperty("billing_entity_id")
            @ExcludeMissing
            billingEntityId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("created_at")
            @ExcludeMissing
            createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("credit_notes")
            @ExcludeMissing
            creditNotes: JsonField<List<CreditNote>> = JsonMissing.of(),
            @JsonProperty("currency")
            @ExcludeMissing
            currency: JsonField<String> = JsonMissing.of(),
            @JsonProperty("customer")
            @ExcludeMissing
            customer: JsonField<CustomerMinified> = JsonMissing.of(),
            @JsonProperty("customer_balance_transactions")
            @ExcludeMissing
            customerBalanceTransactions: JsonField<List<CustomerBalanceTransaction>> =
                JsonMissing.of(),
            @JsonProperty("customer_tax_id")
            @ExcludeMissing
            customerTaxId: JsonField<CustomerTaxId> = JsonMissing.of(),
            @JsonProperty("customer_tax_ids")
            @ExcludeMissing
            customerTaxIds: JsonField<List<CustomerTaxId>> = JsonMissing.of(),
            @JsonProperty("due_date")
            @ExcludeMissing
            dueDate: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("eligible_to_issue_at")
            @ExcludeMissing
            eligibleToIssueAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("hosted_invoice_url")
            @ExcludeMissing
            hostedInvoiceUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("invoice_date")
            @ExcludeMissing
            invoiceDate: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("invoice_number")
            @ExcludeMissing
            invoiceNumber: JsonField<String> = JsonMissing.of(),
            @JsonProperty("invoice_pdf")
            @ExcludeMissing
            invoicePdf: JsonField<String> = JsonMissing.of(),
            @JsonProperty("invoice_source")
            @ExcludeMissing
            invoiceSource: JsonField<InvoiceSource> = JsonMissing.of(),
            @JsonProperty("issue_failed_at")
            @ExcludeMissing
            issueFailedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("issued_at")
            @ExcludeMissing
            issuedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("memo") @ExcludeMissing memo: JsonField<String> = JsonMissing.of(),
            @JsonProperty("metadata")
            @ExcludeMissing
            metadata: JsonField<Metadata> = JsonMissing.of(),
            @JsonProperty("paid_at")
            @ExcludeMissing
            paidAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("payment_attempts")
            @ExcludeMissing
            paymentAttempts: JsonField<List<PaymentAttempt>> = JsonMissing.of(),
            @JsonProperty("payment_failed_at")
            @ExcludeMissing
            paymentFailedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("payment_received_at")
            @ExcludeMissing
            paymentReceivedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("payment_started_at")
            @ExcludeMissing
            paymentStartedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("scheduled_issue_at")
            @ExcludeMissing
            scheduledIssueAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("service_period_end")
            @ExcludeMissing
            servicePeriodEnd: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("service_period_start")
            @ExcludeMissing
            servicePeriodStart: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("shipping_address")
            @ExcludeMissing
            shippingAddress: JsonField<Address> = JsonMissing.of(),
            @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
            @JsonProperty("subscription")
            @ExcludeMissing
            subscription: JsonField<SubscriptionMinified> = JsonMissing.of(),
            @JsonProperty("sync_failed_at")
            @ExcludeMissing
            syncFailedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("total") @ExcludeMissing total: JsonField<String> = JsonMissing.of(),
            @JsonProperty("voided_at")
            @ExcludeMissing
            voidedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("will_auto_issue")
            @ExcludeMissing
            willAutoIssue: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("tax_date")
            @ExcludeMissing
            taxDate: JsonField<LocalDate> = JsonMissing.of(),
        ) : this(
            id,
            amountDue,
            autoCollection,
            billingAddress,
            billingEntityId,
            createdAt,
            creditNotes,
            currency,
            customer,
            customerBalanceTransactions,
            customerTaxId,
            customerTaxIds,
            dueDate,
            eligibleToIssueAt,
            hostedInvoiceUrl,
            invoiceDate,
            invoiceNumber,
            invoicePdf,
            invoiceSource,
            issueFailedAt,
            issuedAt,
            memo,
            metadata,
            paidAt,
            paymentAttempts,
            paymentFailedAt,
            paymentReceivedAt,
            paymentStartedAt,
            scheduledIssueAt,
            servicePeriodEnd,
            servicePeriodStart,
            shippingAddress,
            status,
            subscription,
            syncFailedAt,
            total,
            voidedAt,
            willAutoIssue,
            taxDate,
            mutableMapOf(),
        )

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun id(): String = id.getRequired("id")

        /**
         * This is the final amount required to be charged to the customer and reflects the
         * application of the customer balance to the `total` of the invoice.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun amountDue(): String = amountDue.getRequired("amount_due")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun autoCollection(): AutoCollection = autoCollection.getRequired("auto_collection")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun billingAddress(): Optional<Address> = billingAddress.getOptional("billing_address")

        /**
         * The id of the billing entity that issues this invoice.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun billingEntityId(): Optional<String> = billingEntityId.getOptional("billing_entity_id")

        /**
         * The creation time of the resource in Orb.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

        /**
         * A list of credit notes associated with the invoice
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun creditNotes(): List<CreditNote> = creditNotes.getRequired("credit_notes")

        /**
         * An ISO 4217 currency string or `credits`
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun currency(): String = currency.getRequired("currency")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun customer(): CustomerMinified = customer.getRequired("customer")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun customerBalanceTransactions(): List<CustomerBalanceTransaction> =
            customerBalanceTransactions.getRequired("customer_balance_transactions")

        /**
         * Tax IDs are commonly required to be displayed on customer invoices, which are added to
         * the headers of invoices.
         *
         * ### Supported Tax ID Countries and Types
         * |Country               |Type        |Description                                                                                            |
         * |----------------------|------------|-------------------------------------------------------------------------------------------------------|
         * |Albania               |`al_tin`    |Albania Tax Identification Number                                                                      |
         * |Andorra               |`ad_nrt`    |Andorran NRT Number                                                                                    |
         * |Angola                |`ao_tin`    |Angola Tax Identification Number                                                                       |
         * |Argentina             |`ar_cuit`   |Argentinian Tax ID Number                                                                              |
         * |Armenia               |`am_tin`    |Armenia Tax Identification Number                                                                      |
         * |Aruba                 |`aw_tin`    |Aruba Tax Identification Number                                                                        |
         * |Australia             |`au_abn`    |Australian Business Number (AU ABN)                                                                    |
         * |Australia             |`au_arn`    |Australian Taxation Office Reference Number                                                            |
         * |Austria               |`eu_vat`    |European VAT Number                                                                                    |
         * |Azerbaijan            |`az_tin`    |Azerbaijan Tax Identification Number                                                                   |
         * |Bahamas               |`bs_tin`    |Bahamas Tax Identification Number                                                                      |
         * |Bahrain               |`bh_vat`    |Bahraini VAT Number                                                                                    |
         * |Bangladesh            |`bd_bin`    |Bangladesh Business Identification Number                                                              |
         * |Barbados              |`bb_tin`    |Barbados Tax Identification Number                                                                     |
         * |Belarus               |`by_tin`    |Belarus TIN Number                                                                                     |
         * |Belgium               |`eu_vat`    |European VAT Number                                                                                    |
         * |Benin                 |`bj_ifu`    |Benin Tax Identification Number (Identifiant Fiscal Unique)                                            |
         * |Bolivia               |`bo_tin`    |Bolivian Tax ID                                                                                        |
         * |Bosnia and Herzegovina|`ba_tin`    |Bosnia and Herzegovina Tax Identification Number                                                       |
         * |Brazil                |`br_cnpj`   |Brazilian CNPJ Number                                                                                  |
         * |Brazil                |`br_cpf`    |Brazilian CPF Number                                                                                   |
         * |Bulgaria              |`bg_uic`    |Bulgaria Unified Identification Code                                                                   |
         * |Bulgaria              |`eu_vat`    |European VAT Number                                                                                    |
         * |Burkina Faso          |`bf_ifu`    |Burkina Faso Tax Identification Number (Numéro d'Identifiant Fiscal Unique)                            |
         * |Cambodia              |`kh_tin`    |Cambodia Tax Identification Number                                                                     |
         * |Cameroon              |`cm_niu`    |Cameroon Tax Identification Number (Numéro d'Identifiant fiscal Unique)                                |
         * |Canada                |`ca_bn`     |Canadian BN                                                                                            |
         * |Canada                |`ca_gst_hst`|Canadian GST/HST Number                                                                                |
         * |Canada                |`ca_pst_bc` |Canadian PST Number (British Columbia)                                                                 |
         * |Canada                |`ca_pst_mb` |Canadian PST Number (Manitoba)                                                                         |
         * |Canada                |`ca_pst_sk` |Canadian PST Number (Saskatchewan)                                                                     |
         * |Canada                |`ca_qst`    |Canadian QST Number (Québec)                                                                           |
         * |Cape Verde            |`cv_nif`    |Cape Verde Tax Identification Number (Número de Identificação Fiscal)                                  |
         * |Chile                 |`cl_tin`    |Chilean TIN                                                                                            |
         * |China                 |`cn_tin`    |Chinese Tax ID                                                                                         |
         * |Colombia              |`co_nit`    |Colombian NIT Number                                                                                   |
         * |Congo-Kinshasa        |`cd_nif`    |Congo (DR) Tax Identification Number (Número de Identificação Fiscal)                                  |
         * |Costa Rica            |`cr_tin`    |Costa Rican Tax ID                                                                                     |
         * |Croatia               |`eu_vat`    |European VAT Number                                                                                    |
         * |Croatia               |`hr_oib`    |Croatian Personal Identification Number (OIB)                                                          |
         * |Cyprus                |`eu_vat`    |European VAT Number                                                                                    |
         * |Czech Republic        |`eu_vat`    |European VAT Number                                                                                    |
         * |Denmark               |`eu_vat`    |European VAT Number                                                                                    |
         * |Dominican Republic    |`do_rcn`    |Dominican RCN Number                                                                                   |
         * |Ecuador               |`ec_ruc`    |Ecuadorian RUC Number                                                                                  |
         * |Egypt                 |`eg_tin`    |Egyptian Tax Identification Number                                                                     |
         * |El Salvador           |`sv_nit`    |El Salvadorian NIT Number                                                                              |
         * |Estonia               |`eu_vat`    |European VAT Number                                                                                    |
         * |Ethiopia              |`et_tin`    |Ethiopia Tax Identification Number                                                                     |
         * |European Union        |`eu_oss_vat`|European One Stop Shop VAT Number for non-Union scheme                                                 |
         * |Faroe Islands         |`fo_vat`    |Faroe Islands VAT Number                                                                               |
         * |Finland               |`eu_vat`    |European VAT Number                                                                                    |
         * |France                |`eu_vat`    |European VAT Number                                                                                    |
         * |Georgia               |`ge_vat`    |Georgian VAT                                                                                           |
         * |Germany               |`de_stn`    |German Tax Number (Steuernummer)                                                                       |
         * |Germany               |`eu_vat`    |European VAT Number                                                                                    |
         * |Gibraltar             |`gi_tin`    |Gibraltar Tax Identification Number                                                                    |
         * |Greece                |`eu_vat`    |European VAT Number                                                                                    |
         * |Guinea                |`gn_nif`    |Guinea Tax Identification Number (Número de Identificação Fiscal)                                      |
         * |Hong Kong             |`hk_br`     |Hong Kong BR Number                                                                                    |
         * |Hungary               |`eu_vat`    |European VAT Number                                                                                    |
         * |Hungary               |`hu_tin`    |Hungary Tax Number (adószám)                                                                           |
         * |Iceland               |`is_vat`    |Icelandic VAT                                                                                          |
         * |India                 |`in_gst`    |Indian GST Number                                                                                      |
         * |Indonesia             |`id_npwp`   |Indonesian NPWP Number                                                                                 |
         * |Ireland               |`eu_vat`    |European VAT Number                                                                                    |
         * |Israel                |`il_vat`    |Israel VAT                                                                                             |
         * |Italy                 |`eu_vat`    |European VAT Number                                                                                    |
         * |Italy                 |`it_cf`     |Italian Codice Fiscale Number                                                                          |
         * |Japan                 |`jp_cn`     |Japanese Corporate Number (*Hōjin Bangō*)                                                              |
         * |Japan                 |`jp_rn`     |Japanese Registered Foreign Businesses' Registration Number (*Tōroku Kokugai Jigyōsha no Tōroku Bangō*)|
         * |Japan                 |`jp_trn`    |Japanese Tax Registration Number (*Tōroku Bangō*)                                                      |
         * |Kazakhstan            |`kz_bin`    |Kazakhstani Business Identification Number                                                             |
         * |Kenya                 |`ke_pin`    |Kenya Revenue Authority Personal Identification Number                                                 |
         * |Kyrgyzstan            |`kg_tin`    |Kyrgyzstan Tax Identification Number                                                                   |
         * |Laos                  |`la_tin`    |Laos Tax Identification Number                                                                         |
         * |Latvia                |`eu_vat`    |European VAT Number                                                                                    |
         * |Liechtenstein         |`li_uid`    |Liechtensteinian UID Number                                                                            |
         * |Liechtenstein         |`li_vat`    |Liechtenstein VAT Number                                                                               |
         * |Lithuania             |`eu_vat`    |European VAT Number                                                                                    |
         * |Luxembourg            |`eu_vat`    |European VAT Number                                                                                    |
         * |Malaysia              |`my_frp`    |Malaysian FRP Number                                                                                   |
         * |Malaysia              |`my_itn`    |Malaysian ITN                                                                                          |
         * |Malaysia              |`my_sst`    |Malaysian SST Number                                                                                   |
         * |Malta                 |`eu_vat`    |European VAT Number                                                                                    |
         * |Mauritania            |`mr_nif`    |Mauritania Tax Identification Number (Número de Identificação Fiscal)                                  |
         * |Mexico                |`mx_rfc`    |Mexican RFC Number                                                                                     |
         * |Moldova               |`md_vat`    |Moldova VAT Number                                                                                     |
         * |Montenegro            |`me_pib`    |Montenegro PIB Number                                                                                  |
         * |Morocco               |`ma_vat`    |Morocco VAT Number                                                                                     |
         * |Nepal                 |`np_pan`    |Nepal PAN Number                                                                                       |
         * |Netherlands           |`eu_vat`    |European VAT Number                                                                                    |
         * |New Zealand           |`nz_gst`    |New Zealand GST Number                                                                                 |
         * |Nigeria               |`ng_tin`    |Nigerian Tax Identification Number                                                                     |
         * |North Macedonia       |`mk_vat`    |North Macedonia VAT Number                                                                             |
         * |Northern Ireland      |`eu_vat`    |Northern Ireland VAT Number                                                                            |
         * |Norway                |`no_vat`    |Norwegian VAT Number                                                                                   |
         * |Norway                |`no_voec`   |Norwegian VAT on e-commerce Number                                                                     |
         * |Oman                  |`om_vat`    |Omani VAT Number                                                                                       |
         * |Paraguay              |`py_ruc`    |Paraguayan RUC Number                                                                                  |
         * |Peru                  |`pe_ruc`    |Peruvian RUC Number                                                                                    |
         * |Philippines           |`ph_tin`    |Philippines Tax Identification Number                                                                  |
         * |Poland                |`eu_vat`    |European VAT Number                                                                                    |
         * |Poland                |`pl_nip`    |Polish Tax ID Number                                                                                   |
         * |Portugal              |`eu_vat`    |European VAT Number                                                                                    |
         * |Romania               |`eu_vat`    |European VAT Number                                                                                    |
         * |Romania               |`ro_tin`    |Romanian Tax ID Number                                                                                 |
         * |Russia                |`ru_inn`    |Russian INN                                                                                            |
         * |Russia                |`ru_kpp`    |Russian KPP                                                                                            |
         * |Saudi Arabia          |`sa_vat`    |Saudi Arabia VAT                                                                                       |
         * |Senegal               |`sn_ninea`  |Senegal NINEA Number                                                                                   |
         * |Serbia                |`rs_pib`    |Serbian PIB Number                                                                                     |
         * |Singapore             |`sg_gst`    |Singaporean GST                                                                                        |
         * |Singapore             |`sg_uen`    |Singaporean UEN                                                                                        |
         * |Slovakia              |`eu_vat`    |European VAT Number                                                                                    |
         * |Slovenia              |`eu_vat`    |European VAT Number                                                                                    |
         * |Slovenia              |`si_tin`    |Slovenia Tax Number (davčna številka)                                                                  |
         * |South Africa          |`za_vat`    |South African VAT Number                                                                               |
         * |South Korea           |`kr_brn`    |Korean BRN                                                                                             |
         * |Spain                 |`es_cif`    |Spanish NIF Number (previously Spanish CIF Number)                                                     |
         * |Spain                 |`eu_vat`    |European VAT Number                                                                                    |
         * |Sri Lanka             |`lk_vat`    |Sri Lanka VAT Number                                                                                   |
         * |Suriname              |`sr_fin`    |Suriname FIN Number                                                                                    |
         * |Sweden                |`eu_vat`    |European VAT Number                                                                                    |
         * |Switzerland           |`ch_uid`    |Switzerland UID Number                                                                                 |
         * |Switzerland           |`ch_vat`    |Switzerland VAT Number                                                                                 |
         * |Taiwan                |`tw_vat`    |Taiwanese VAT                                                                                          |
         * |Tajikistan            |`tj_tin`    |Tajikistan Tax Identification Number                                                                   |
         * |Tanzania              |`tz_vat`    |Tanzania VAT Number                                                                                    |
         * |Thailand              |`th_vat`    |Thai VAT                                                                                               |
         * |Turkey                |`tr_tin`    |Turkish Tax Identification Number                                                                      |
         * |Uganda                |`ug_tin`    |Uganda Tax Identification Number                                                                       |
         * |Ukraine               |`ua_vat`    |Ukrainian VAT                                                                                          |
         * |United Arab Emirates  |`ae_trn`    |United Arab Emirates TRN                                                                               |
         * |United Kingdom        |`gb_vat`    |United Kingdom VAT Number                                                                              |
         * |United States         |`us_ein`    |United States EIN                                                                                      |
         * |Uruguay               |`uy_ruc`    |Uruguayan RUC Number                                                                                   |
         * |Uzbekistan            |`uz_tin`    |Uzbekistan TIN Number                                                                                  |
         * |Uzbekistan            |`uz_vat`    |Uzbekistan VAT Number                                                                                  |
         * |Venezuela             |`ve_rif`    |Venezuelan RIF Number                                                                                  |
         * |Vietnam               |`vn_tin`    |Vietnamese Tax ID Number                                                                               |
         * |Zambia                |`zm_tin`    |Zambia Tax Identification Number                                                                       |
         * |Zimbabwe              |`zw_tin`    |Zimbabwe Tax Identification Number                                                                     |
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun customerTaxId(): Optional<CustomerTaxId> = customerTaxId.getOptional("customer_tax_id")

        /**
         * Every customer tax ID on the invoice. `customer_tax_id` is the first of these by code.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun customerTaxIds(): List<CustomerTaxId> = customerTaxIds.getRequired("customer_tax_ids")

        /**
         * When the invoice payment is due. The due date is null if the invoice is not yet
         * finalized.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun dueDate(): Optional<OffsetDateTime> = dueDate.getOptional("due_date")

        /**
         * If the invoice has a status of `draft`, this will be the time that the invoice will be
         * eligible to be issued, otherwise it will be `null`. If `auto-issue` is true, the invoice
         * will automatically begin issuing at this time.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun eligibleToIssueAt(): Optional<OffsetDateTime> =
            eligibleToIssueAt.getOptional("eligible_to_issue_at")

        /**
         * A URL for the customer-facing invoice portal. This URL expires 60 days after the link is
         * generated, or 30 days after the invoice's due date — whichever is later.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun hostedInvoiceUrl(): Optional<String> =
            hostedInvoiceUrl.getOptional("hosted_invoice_url")

        /**
         * The scheduled date of the invoice
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun invoiceDate(): OffsetDateTime = invoiceDate.getRequired("invoice_date")

        /**
         * Automatically generated invoice number to help track and reconcile invoices. Invoice
         * numbers have a prefix such as `RFOBWG`. These can be sequential per account or customer.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun invoiceNumber(): String = invoiceNumber.getRequired("invoice_number")

        /**
         * The link to download the PDF representation of the `Invoice`.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun invoicePdf(): Optional<String> = invoicePdf.getOptional("invoice_pdf")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun invoiceSource(): InvoiceSource = invoiceSource.getRequired("invoice_source")

        /**
         * If the invoice failed to issue, this will be the last time it failed to issue (even if it
         * is now in a different state.)
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun issueFailedAt(): Optional<OffsetDateTime> = issueFailedAt.getOptional("issue_failed_at")

        /**
         * If the invoice has been issued, this will be the time it transitioned to `issued` (even
         * if it is now in a different state.)
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun issuedAt(): Optional<OffsetDateTime> = issuedAt.getOptional("issued_at")

        /**
         * Free-form text which is available on the invoice PDF and the Orb invoice portal.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun memo(): Optional<String> = memo.getOptional("memo")

        /**
         * User specified key-value pairs for the resource. If not present, this defaults to an
         * empty dictionary. Individual keys can be removed by setting the value to `null`, and the
         * entire metadata mapping can be cleared by setting `metadata` to `null`.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun metadata(): Metadata = metadata.getRequired("metadata")

        /**
         * If the invoice has a status of `paid`, this gives a timestamp when the invoice was paid.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun paidAt(): Optional<OffsetDateTime> = paidAt.getOptional("paid_at")

        /**
         * A list of payment attempts associated with the invoice
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun paymentAttempts(): List<PaymentAttempt> =
            paymentAttempts.getRequired("payment_attempts")

        /**
         * If payment was attempted on this invoice but failed, this will be the time of the most
         * recent attempt.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun paymentFailedAt(): Optional<OffsetDateTime> =
            paymentFailedAt.getOptional("payment_failed_at")

        /**
         * When payment for this invoice was received. For an invoice manually marked as paid, this
         * is the `payment_received_date` that was supplied. For an invoice paid through a payment
         * provider, this is the settlement time reported by that provider. It is `null` for an
         * invoice that became `paid` without a payment, such as a $0 invoice or one fully covered
         * by credit notes. By contrast, `paid_at` is when the invoice reached the `paid` status in
         * Orb.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun paymentReceivedAt(): Optional<OffsetDateTime> =
            paymentReceivedAt.getOptional("payment_received_at")

        /**
         * If payment was attempted on this invoice, this will be the start time of the most recent
         * attempt. This field is especially useful for delayed-notification payment mechanisms
         * (like bank transfers), where payment can take 3 days or more.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun paymentStartedAt(): Optional<OffsetDateTime> =
            paymentStartedAt.getOptional("payment_started_at")

        /**
         * If the invoice is in draft, this timestamp will reflect when the invoice is scheduled to
         * be issued.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun scheduledIssueAt(): Optional<OffsetDateTime> =
            scheduledIssueAt.getOptional("scheduled_issue_at")

        /**
         * The latest `end_date` of the invoice's line items, including any line items hidden
         * because they have zero quantity. This is `null` when the invoice has no line items.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun servicePeriodEnd(): Optional<OffsetDateTime> =
            servicePeriodEnd.getOptional("service_period_end")

        /**
         * The earliest `start_date` of the invoice's line items, including any line items hidden
         * because they have zero quantity. This is `null` when the invoice has no line items.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun servicePeriodStart(): Optional<OffsetDateTime> =
            servicePeriodStart.getOptional("service_period_start")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun shippingAddress(): Optional<Address> = shippingAddress.getOptional("shipping_address")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun status(): Status = status.getRequired("status")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun subscription(): Optional<SubscriptionMinified> =
            subscription.getOptional("subscription")

        /**
         * If the invoice failed to sync, this will be the last time an external invoicing provider
         * sync was attempted. This field will always be `null` for invoices using Orb Invoicing.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun syncFailedAt(): Optional<OffsetDateTime> = syncFailedAt.getOptional("sync_failed_at")

        /**
         * The total after any minimums and discounts have been applied.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun total(): String = total.getRequired("total")

        /**
         * If the invoice has a status of `void`, this gives a timestamp when the invoice was
         * voided.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun voidedAt(): Optional<OffsetDateTime> = voidedAt.getOptional("voided_at")

        /**
         * This is true if the invoice will be automatically issued in the future, and false
         * otherwise.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun willAutoIssue(): Boolean = willAutoIssue.getRequired("will_auto_issue")

        /**
         * The date tax is calculated as of, when it differs from the invoice date. `null` means the
         * invoice date.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun taxDate(): Optional<LocalDate> = taxDate.getOptional("tax_date")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [amountDue].
         *
         * Unlike [amountDue], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("amount_due") @ExcludeMissing fun _amountDue(): JsonField<String> = amountDue

        /**
         * Returns the raw JSON value of [autoCollection].
         *
         * Unlike [autoCollection], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("auto_collection")
        @ExcludeMissing
        fun _autoCollection(): JsonField<AutoCollection> = autoCollection

        /**
         * Returns the raw JSON value of [billingAddress].
         *
         * Unlike [billingAddress], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("billing_address")
        @ExcludeMissing
        fun _billingAddress(): JsonField<Address> = billingAddress

        /**
         * Returns the raw JSON value of [billingEntityId].
         *
         * Unlike [billingEntityId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("billing_entity_id")
        @ExcludeMissing
        fun _billingEntityId(): JsonField<String> = billingEntityId

        /**
         * Returns the raw JSON value of [createdAt].
         *
         * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("created_at")
        @ExcludeMissing
        fun _createdAt(): JsonField<OffsetDateTime> = createdAt

        /**
         * Returns the raw JSON value of [creditNotes].
         *
         * Unlike [creditNotes], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("credit_notes")
        @ExcludeMissing
        fun _creditNotes(): JsonField<List<CreditNote>> = creditNotes

        /**
         * Returns the raw JSON value of [currency].
         *
         * Unlike [currency], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

        /**
         * Returns the raw JSON value of [customer].
         *
         * Unlike [customer], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("customer")
        @ExcludeMissing
        fun _customer(): JsonField<CustomerMinified> = customer

        /**
         * Returns the raw JSON value of [customerBalanceTransactions].
         *
         * Unlike [customerBalanceTransactions], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("customer_balance_transactions")
        @ExcludeMissing
        fun _customerBalanceTransactions(): JsonField<List<CustomerBalanceTransaction>> =
            customerBalanceTransactions

        /**
         * Returns the raw JSON value of [customerTaxId].
         *
         * Unlike [customerTaxId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("customer_tax_id")
        @ExcludeMissing
        fun _customerTaxId(): JsonField<CustomerTaxId> = customerTaxId

        /**
         * Returns the raw JSON value of [customerTaxIds].
         *
         * Unlike [customerTaxIds], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("customer_tax_ids")
        @ExcludeMissing
        fun _customerTaxIds(): JsonField<List<CustomerTaxId>> = customerTaxIds

        /**
         * Returns the raw JSON value of [dueDate].
         *
         * Unlike [dueDate], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("due_date")
        @ExcludeMissing
        fun _dueDate(): JsonField<OffsetDateTime> = dueDate

        /**
         * Returns the raw JSON value of [eligibleToIssueAt].
         *
         * Unlike [eligibleToIssueAt], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("eligible_to_issue_at")
        @ExcludeMissing
        fun _eligibleToIssueAt(): JsonField<OffsetDateTime> = eligibleToIssueAt

        /**
         * Returns the raw JSON value of [hostedInvoiceUrl].
         *
         * Unlike [hostedInvoiceUrl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("hosted_invoice_url")
        @ExcludeMissing
        fun _hostedInvoiceUrl(): JsonField<String> = hostedInvoiceUrl

        /**
         * Returns the raw JSON value of [invoiceDate].
         *
         * Unlike [invoiceDate], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("invoice_date")
        @ExcludeMissing
        fun _invoiceDate(): JsonField<OffsetDateTime> = invoiceDate

        /**
         * Returns the raw JSON value of [invoiceNumber].
         *
         * Unlike [invoiceNumber], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("invoice_number")
        @ExcludeMissing
        fun _invoiceNumber(): JsonField<String> = invoiceNumber

        /**
         * Returns the raw JSON value of [invoicePdf].
         *
         * Unlike [invoicePdf], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("invoice_pdf")
        @ExcludeMissing
        fun _invoicePdf(): JsonField<String> = invoicePdf

        /**
         * Returns the raw JSON value of [invoiceSource].
         *
         * Unlike [invoiceSource], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("invoice_source")
        @ExcludeMissing
        fun _invoiceSource(): JsonField<InvoiceSource> = invoiceSource

        /**
         * Returns the raw JSON value of [issueFailedAt].
         *
         * Unlike [issueFailedAt], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("issue_failed_at")
        @ExcludeMissing
        fun _issueFailedAt(): JsonField<OffsetDateTime> = issueFailedAt

        /**
         * Returns the raw JSON value of [issuedAt].
         *
         * Unlike [issuedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("issued_at")
        @ExcludeMissing
        fun _issuedAt(): JsonField<OffsetDateTime> = issuedAt

        /**
         * Returns the raw JSON value of [memo].
         *
         * Unlike [memo], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("memo") @ExcludeMissing fun _memo(): JsonField<String> = memo

        /**
         * Returns the raw JSON value of [metadata].
         *
         * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

        /**
         * Returns the raw JSON value of [paidAt].
         *
         * Unlike [paidAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("paid_at") @ExcludeMissing fun _paidAt(): JsonField<OffsetDateTime> = paidAt

        /**
         * Returns the raw JSON value of [paymentAttempts].
         *
         * Unlike [paymentAttempts], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("payment_attempts")
        @ExcludeMissing
        fun _paymentAttempts(): JsonField<List<PaymentAttempt>> = paymentAttempts

        /**
         * Returns the raw JSON value of [paymentFailedAt].
         *
         * Unlike [paymentFailedAt], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("payment_failed_at")
        @ExcludeMissing
        fun _paymentFailedAt(): JsonField<OffsetDateTime> = paymentFailedAt

        /**
         * Returns the raw JSON value of [paymentReceivedAt].
         *
         * Unlike [paymentReceivedAt], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("payment_received_at")
        @ExcludeMissing
        fun _paymentReceivedAt(): JsonField<OffsetDateTime> = paymentReceivedAt

        /**
         * Returns the raw JSON value of [paymentStartedAt].
         *
         * Unlike [paymentStartedAt], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("payment_started_at")
        @ExcludeMissing
        fun _paymentStartedAt(): JsonField<OffsetDateTime> = paymentStartedAt

        /**
         * Returns the raw JSON value of [scheduledIssueAt].
         *
         * Unlike [scheduledIssueAt], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("scheduled_issue_at")
        @ExcludeMissing
        fun _scheduledIssueAt(): JsonField<OffsetDateTime> = scheduledIssueAt

        /**
         * Returns the raw JSON value of [servicePeriodEnd].
         *
         * Unlike [servicePeriodEnd], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("service_period_end")
        @ExcludeMissing
        fun _servicePeriodEnd(): JsonField<OffsetDateTime> = servicePeriodEnd

        /**
         * Returns the raw JSON value of [servicePeriodStart].
         *
         * Unlike [servicePeriodStart], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("service_period_start")
        @ExcludeMissing
        fun _servicePeriodStart(): JsonField<OffsetDateTime> = servicePeriodStart

        /**
         * Returns the raw JSON value of [shippingAddress].
         *
         * Unlike [shippingAddress], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("shipping_address")
        @ExcludeMissing
        fun _shippingAddress(): JsonField<Address> = shippingAddress

        /**
         * Returns the raw JSON value of [status].
         *
         * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

        /**
         * Returns the raw JSON value of [subscription].
         *
         * Unlike [subscription], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("subscription")
        @ExcludeMissing
        fun _subscription(): JsonField<SubscriptionMinified> = subscription

        /**
         * Returns the raw JSON value of [syncFailedAt].
         *
         * Unlike [syncFailedAt], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("sync_failed_at")
        @ExcludeMissing
        fun _syncFailedAt(): JsonField<OffsetDateTime> = syncFailedAt

        /**
         * Returns the raw JSON value of [total].
         *
         * Unlike [total], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("total") @ExcludeMissing fun _total(): JsonField<String> = total

        /**
         * Returns the raw JSON value of [voidedAt].
         *
         * Unlike [voidedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("voided_at")
        @ExcludeMissing
        fun _voidedAt(): JsonField<OffsetDateTime> = voidedAt

        /**
         * Returns the raw JSON value of [willAutoIssue].
         *
         * Unlike [willAutoIssue], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("will_auto_issue")
        @ExcludeMissing
        fun _willAutoIssue(): JsonField<Boolean> = willAutoIssue

        /**
         * Returns the raw JSON value of [taxDate].
         *
         * Unlike [taxDate], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tax_date") @ExcludeMissing fun _taxDate(): JsonField<LocalDate> = taxDate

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
             * Returns a mutable builder for constructing an instance of [Invoice].
             *
             * The following fields are required:
             * ```java
             * .id()
             * .amountDue()
             * .autoCollection()
             * .billingAddress()
             * .billingEntityId()
             * .createdAt()
             * .creditNotes()
             * .currency()
             * .customer()
             * .customerBalanceTransactions()
             * .customerTaxId()
             * .customerTaxIds()
             * .dueDate()
             * .eligibleToIssueAt()
             * .hostedInvoiceUrl()
             * .invoiceDate()
             * .invoiceNumber()
             * .invoicePdf()
             * .invoiceSource()
             * .issueFailedAt()
             * .issuedAt()
             * .memo()
             * .metadata()
             * .paidAt()
             * .paymentAttempts()
             * .paymentFailedAt()
             * .paymentReceivedAt()
             * .paymentStartedAt()
             * .scheduledIssueAt()
             * .servicePeriodEnd()
             * .servicePeriodStart()
             * .shippingAddress()
             * .status()
             * .subscription()
             * .syncFailedAt()
             * .total()
             * .voidedAt()
             * .willAutoIssue()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Invoice]. */
        class Builder internal constructor() {

            private var id: JsonField<String>? = null
            private var amountDue: JsonField<String>? = null
            private var autoCollection: JsonField<AutoCollection>? = null
            private var billingAddress: JsonField<Address>? = null
            private var billingEntityId: JsonField<String>? = null
            private var createdAt: JsonField<OffsetDateTime>? = null
            private var creditNotes: JsonField<MutableList<CreditNote>>? = null
            private var currency: JsonField<String>? = null
            private var customer: JsonField<CustomerMinified>? = null
            private var customerBalanceTransactions:
                JsonField<MutableList<CustomerBalanceTransaction>>? =
                null
            private var customerTaxId: JsonField<CustomerTaxId>? = null
            private var customerTaxIds: JsonField<MutableList<CustomerTaxId>>? = null
            private var dueDate: JsonField<OffsetDateTime>? = null
            private var eligibleToIssueAt: JsonField<OffsetDateTime>? = null
            private var hostedInvoiceUrl: JsonField<String>? = null
            private var invoiceDate: JsonField<OffsetDateTime>? = null
            private var invoiceNumber: JsonField<String>? = null
            private var invoicePdf: JsonField<String>? = null
            private var invoiceSource: JsonField<InvoiceSource>? = null
            private var issueFailedAt: JsonField<OffsetDateTime>? = null
            private var issuedAt: JsonField<OffsetDateTime>? = null
            private var memo: JsonField<String>? = null
            private var metadata: JsonField<Metadata>? = null
            private var paidAt: JsonField<OffsetDateTime>? = null
            private var paymentAttempts: JsonField<MutableList<PaymentAttempt>>? = null
            private var paymentFailedAt: JsonField<OffsetDateTime>? = null
            private var paymentReceivedAt: JsonField<OffsetDateTime>? = null
            private var paymentStartedAt: JsonField<OffsetDateTime>? = null
            private var scheduledIssueAt: JsonField<OffsetDateTime>? = null
            private var servicePeriodEnd: JsonField<OffsetDateTime>? = null
            private var servicePeriodStart: JsonField<OffsetDateTime>? = null
            private var shippingAddress: JsonField<Address>? = null
            private var status: JsonField<Status>? = null
            private var subscription: JsonField<SubscriptionMinified>? = null
            private var syncFailedAt: JsonField<OffsetDateTime>? = null
            private var total: JsonField<String>? = null
            private var voidedAt: JsonField<OffsetDateTime>? = null
            private var willAutoIssue: JsonField<Boolean>? = null
            private var taxDate: JsonField<LocalDate> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(invoice: Invoice) = apply {
                id = invoice.id
                amountDue = invoice.amountDue
                autoCollection = invoice.autoCollection
                billingAddress = invoice.billingAddress
                billingEntityId = invoice.billingEntityId
                createdAt = invoice.createdAt
                creditNotes = invoice.creditNotes.map { it.toMutableList() }
                currency = invoice.currency
                customer = invoice.customer
                customerBalanceTransactions =
                    invoice.customerBalanceTransactions.map { it.toMutableList() }
                customerTaxId = invoice.customerTaxId
                customerTaxIds = invoice.customerTaxIds.map { it.toMutableList() }
                dueDate = invoice.dueDate
                eligibleToIssueAt = invoice.eligibleToIssueAt
                hostedInvoiceUrl = invoice.hostedInvoiceUrl
                invoiceDate = invoice.invoiceDate
                invoiceNumber = invoice.invoiceNumber
                invoicePdf = invoice.invoicePdf
                invoiceSource = invoice.invoiceSource
                issueFailedAt = invoice.issueFailedAt
                issuedAt = invoice.issuedAt
                memo = invoice.memo
                metadata = invoice.metadata
                paidAt = invoice.paidAt
                paymentAttempts = invoice.paymentAttempts.map { it.toMutableList() }
                paymentFailedAt = invoice.paymentFailedAt
                paymentReceivedAt = invoice.paymentReceivedAt
                paymentStartedAt = invoice.paymentStartedAt
                scheduledIssueAt = invoice.scheduledIssueAt
                servicePeriodEnd = invoice.servicePeriodEnd
                servicePeriodStart = invoice.servicePeriodStart
                shippingAddress = invoice.shippingAddress
                status = invoice.status
                subscription = invoice.subscription
                syncFailedAt = invoice.syncFailedAt
                total = invoice.total
                voidedAt = invoice.voidedAt
                willAutoIssue = invoice.willAutoIssue
                taxDate = invoice.taxDate
                additionalProperties = invoice.additionalProperties.toMutableMap()
            }

            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            /**
             * This is the final amount required to be charged to the customer and reflects the
             * application of the customer balance to the `total` of the invoice.
             */
            fun amountDue(amountDue: String) = amountDue(JsonField.of(amountDue))

            /**
             * Sets [Builder.amountDue] to an arbitrary JSON value.
             *
             * You should usually call [Builder.amountDue] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun amountDue(amountDue: JsonField<String>) = apply { this.amountDue = amountDue }

            fun autoCollection(autoCollection: AutoCollection) =
                autoCollection(JsonField.of(autoCollection))

            /**
             * Sets [Builder.autoCollection] to an arbitrary JSON value.
             *
             * You should usually call [Builder.autoCollection] with a well-typed [AutoCollection]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun autoCollection(autoCollection: JsonField<AutoCollection>) = apply {
                this.autoCollection = autoCollection
            }

            fun billingAddress(billingAddress: Address?) =
                billingAddress(JsonField.ofNullable(billingAddress))

            /** Alias for calling [Builder.billingAddress] with `billingAddress.orElse(null)`. */
            fun billingAddress(billingAddress: Optional<Address>) =
                billingAddress(billingAddress.getOrNull())

            /**
             * Sets [Builder.billingAddress] to an arbitrary JSON value.
             *
             * You should usually call [Builder.billingAddress] with a well-typed [Address] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun billingAddress(billingAddress: JsonField<Address>) = apply {
                this.billingAddress = billingAddress
            }

            /** The id of the billing entity that issues this invoice. */
            fun billingEntityId(billingEntityId: String?) =
                billingEntityId(JsonField.ofNullable(billingEntityId))

            /** Alias for calling [Builder.billingEntityId] with `billingEntityId.orElse(null)`. */
            fun billingEntityId(billingEntityId: Optional<String>) =
                billingEntityId(billingEntityId.getOrNull())

            /**
             * Sets [Builder.billingEntityId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.billingEntityId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun billingEntityId(billingEntityId: JsonField<String>) = apply {
                this.billingEntityId = billingEntityId
            }

            /** The creation time of the resource in Orb. */
            fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

            /**
             * Sets [Builder.createdAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                this.createdAt = createdAt
            }

            /** A list of credit notes associated with the invoice */
            fun creditNotes(creditNotes: List<CreditNote>) = creditNotes(JsonField.of(creditNotes))

            /**
             * Sets [Builder.creditNotes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.creditNotes] with a well-typed `List<CreditNote>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun creditNotes(creditNotes: JsonField<List<CreditNote>>) = apply {
                this.creditNotes = creditNotes.map { it.toMutableList() }
            }

            /**
             * Adds a single [CreditNote] to [creditNotes].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCreditNote(creditNote: CreditNote) = apply {
                creditNotes =
                    (creditNotes ?: JsonField.of(mutableListOf())).also {
                        checkKnown("creditNotes", it).add(creditNote)
                    }
            }

            /** An ISO 4217 currency string or `credits` */
            fun currency(currency: String) = currency(JsonField.of(currency))

            /**
             * Sets [Builder.currency] to an arbitrary JSON value.
             *
             * You should usually call [Builder.currency] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun currency(currency: JsonField<String>) = apply { this.currency = currency }

            fun customer(customer: CustomerMinified) = customer(JsonField.of(customer))

            /**
             * Sets [Builder.customer] to an arbitrary JSON value.
             *
             * You should usually call [Builder.customer] with a well-typed [CustomerMinified] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun customer(customer: JsonField<CustomerMinified>) = apply { this.customer = customer }

            fun customerBalanceTransactions(
                customerBalanceTransactions: List<CustomerBalanceTransaction>
            ) = customerBalanceTransactions(JsonField.of(customerBalanceTransactions))

            /**
             * Sets [Builder.customerBalanceTransactions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.customerBalanceTransactions] with a well-typed
             * `List<CustomerBalanceTransaction>` value instead. This method is primarily for
             * setting the field to an undocumented or not yet supported value.
             */
            fun customerBalanceTransactions(
                customerBalanceTransactions: JsonField<List<CustomerBalanceTransaction>>
            ) = apply {
                this.customerBalanceTransactions =
                    customerBalanceTransactions.map { it.toMutableList() }
            }

            /**
             * Adds a single [CustomerBalanceTransaction] to [customerBalanceTransactions].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCustomerBalanceTransaction(
                customerBalanceTransaction: CustomerBalanceTransaction
            ) = apply {
                customerBalanceTransactions =
                    (customerBalanceTransactions ?: JsonField.of(mutableListOf())).also {
                        checkKnown("customerBalanceTransactions", it)
                            .add(customerBalanceTransaction)
                    }
            }

            /**
             * Tax IDs are commonly required to be displayed on customer invoices, which are added
             * to the headers of invoices.
             *
             * ### Supported Tax ID Countries and Types
             * |Country               |Type        |Description                                                                                            |
             * |----------------------|------------|-------------------------------------------------------------------------------------------------------|
             * |Albania               |`al_tin`    |Albania Tax Identification Number                                                                      |
             * |Andorra               |`ad_nrt`    |Andorran NRT Number                                                                                    |
             * |Angola                |`ao_tin`    |Angola Tax Identification Number                                                                       |
             * |Argentina             |`ar_cuit`   |Argentinian Tax ID Number                                                                              |
             * |Armenia               |`am_tin`    |Armenia Tax Identification Number                                                                      |
             * |Aruba                 |`aw_tin`    |Aruba Tax Identification Number                                                                        |
             * |Australia             |`au_abn`    |Australian Business Number (AU ABN)                                                                    |
             * |Australia             |`au_arn`    |Australian Taxation Office Reference Number                                                            |
             * |Austria               |`eu_vat`    |European VAT Number                                                                                    |
             * |Azerbaijan            |`az_tin`    |Azerbaijan Tax Identification Number                                                                   |
             * |Bahamas               |`bs_tin`    |Bahamas Tax Identification Number                                                                      |
             * |Bahrain               |`bh_vat`    |Bahraini VAT Number                                                                                    |
             * |Bangladesh            |`bd_bin`    |Bangladesh Business Identification Number                                                              |
             * |Barbados              |`bb_tin`    |Barbados Tax Identification Number                                                                     |
             * |Belarus               |`by_tin`    |Belarus TIN Number                                                                                     |
             * |Belgium               |`eu_vat`    |European VAT Number                                                                                    |
             * |Benin                 |`bj_ifu`    |Benin Tax Identification Number (Identifiant Fiscal Unique)                                            |
             * |Bolivia               |`bo_tin`    |Bolivian Tax ID                                                                                        |
             * |Bosnia and Herzegovina|`ba_tin`    |Bosnia and Herzegovina Tax Identification Number                                                       |
             * |Brazil                |`br_cnpj`   |Brazilian CNPJ Number                                                                                  |
             * |Brazil                |`br_cpf`    |Brazilian CPF Number                                                                                   |
             * |Bulgaria              |`bg_uic`    |Bulgaria Unified Identification Code                                                                   |
             * |Bulgaria              |`eu_vat`    |European VAT Number                                                                                    |
             * |Burkina Faso          |`bf_ifu`    |Burkina Faso Tax Identification Number (Numéro d'Identifiant Fiscal Unique)                            |
             * |Cambodia              |`kh_tin`    |Cambodia Tax Identification Number                                                                     |
             * |Cameroon              |`cm_niu`    |Cameroon Tax Identification Number (Numéro d'Identifiant fiscal Unique)                                |
             * |Canada                |`ca_bn`     |Canadian BN                                                                                            |
             * |Canada                |`ca_gst_hst`|Canadian GST/HST Number                                                                                |
             * |Canada                |`ca_pst_bc` |Canadian PST Number (British Columbia)                                                                 |
             * |Canada                |`ca_pst_mb` |Canadian PST Number (Manitoba)                                                                         |
             * |Canada                |`ca_pst_sk` |Canadian PST Number (Saskatchewan)                                                                     |
             * |Canada                |`ca_qst`    |Canadian QST Number (Québec)                                                                           |
             * |Cape Verde            |`cv_nif`    |Cape Verde Tax Identification Number (Número de Identificação Fiscal)                                  |
             * |Chile                 |`cl_tin`    |Chilean TIN                                                                                            |
             * |China                 |`cn_tin`    |Chinese Tax ID                                                                                         |
             * |Colombia              |`co_nit`    |Colombian NIT Number                                                                                   |
             * |Congo-Kinshasa        |`cd_nif`    |Congo (DR) Tax Identification Number (Número de Identificação Fiscal)                                  |
             * |Costa Rica            |`cr_tin`    |Costa Rican Tax ID                                                                                     |
             * |Croatia               |`eu_vat`    |European VAT Number                                                                                    |
             * |Croatia               |`hr_oib`    |Croatian Personal Identification Number (OIB)                                                          |
             * |Cyprus                |`eu_vat`    |European VAT Number                                                                                    |
             * |Czech Republic        |`eu_vat`    |European VAT Number                                                                                    |
             * |Denmark               |`eu_vat`    |European VAT Number                                                                                    |
             * |Dominican Republic    |`do_rcn`    |Dominican RCN Number                                                                                   |
             * |Ecuador               |`ec_ruc`    |Ecuadorian RUC Number                                                                                  |
             * |Egypt                 |`eg_tin`    |Egyptian Tax Identification Number                                                                     |
             * |El Salvador           |`sv_nit`    |El Salvadorian NIT Number                                                                              |
             * |Estonia               |`eu_vat`    |European VAT Number                                                                                    |
             * |Ethiopia              |`et_tin`    |Ethiopia Tax Identification Number                                                                     |
             * |European Union        |`eu_oss_vat`|European One Stop Shop VAT Number for non-Union scheme                                                 |
             * |Faroe Islands         |`fo_vat`    |Faroe Islands VAT Number                                                                               |
             * |Finland               |`eu_vat`    |European VAT Number                                                                                    |
             * |France                |`eu_vat`    |European VAT Number                                                                                    |
             * |Georgia               |`ge_vat`    |Georgian VAT                                                                                           |
             * |Germany               |`de_stn`    |German Tax Number (Steuernummer)                                                                       |
             * |Germany               |`eu_vat`    |European VAT Number                                                                                    |
             * |Gibraltar             |`gi_tin`    |Gibraltar Tax Identification Number                                                                    |
             * |Greece                |`eu_vat`    |European VAT Number                                                                                    |
             * |Guinea                |`gn_nif`    |Guinea Tax Identification Number (Número de Identificação Fiscal)                                      |
             * |Hong Kong             |`hk_br`     |Hong Kong BR Number                                                                                    |
             * |Hungary               |`eu_vat`    |European VAT Number                                                                                    |
             * |Hungary               |`hu_tin`    |Hungary Tax Number (adószám)                                                                           |
             * |Iceland               |`is_vat`    |Icelandic VAT                                                                                          |
             * |India                 |`in_gst`    |Indian GST Number                                                                                      |
             * |Indonesia             |`id_npwp`   |Indonesian NPWP Number                                                                                 |
             * |Ireland               |`eu_vat`    |European VAT Number                                                                                    |
             * |Israel                |`il_vat`    |Israel VAT                                                                                             |
             * |Italy                 |`eu_vat`    |European VAT Number                                                                                    |
             * |Italy                 |`it_cf`     |Italian Codice Fiscale Number                                                                          |
             * |Japan                 |`jp_cn`     |Japanese Corporate Number (*Hōjin Bangō*)                                                              |
             * |Japan                 |`jp_rn`     |Japanese Registered Foreign Businesses' Registration Number (*Tōroku Kokugai Jigyōsha no Tōroku Bangō*)|
             * |Japan                 |`jp_trn`    |Japanese Tax Registration Number (*Tōroku Bangō*)                                                      |
             * |Kazakhstan            |`kz_bin`    |Kazakhstani Business Identification Number                                                             |
             * |Kenya                 |`ke_pin`    |Kenya Revenue Authority Personal Identification Number                                                 |
             * |Kyrgyzstan            |`kg_tin`    |Kyrgyzstan Tax Identification Number                                                                   |
             * |Laos                  |`la_tin`    |Laos Tax Identification Number                                                                         |
             * |Latvia                |`eu_vat`    |European VAT Number                                                                                    |
             * |Liechtenstein         |`li_uid`    |Liechtensteinian UID Number                                                                            |
             * |Liechtenstein         |`li_vat`    |Liechtenstein VAT Number                                                                               |
             * |Lithuania             |`eu_vat`    |European VAT Number                                                                                    |
             * |Luxembourg            |`eu_vat`    |European VAT Number                                                                                    |
             * |Malaysia              |`my_frp`    |Malaysian FRP Number                                                                                   |
             * |Malaysia              |`my_itn`    |Malaysian ITN                                                                                          |
             * |Malaysia              |`my_sst`    |Malaysian SST Number                                                                                   |
             * |Malta                 |`eu_vat`    |European VAT Number                                                                                    |
             * |Mauritania            |`mr_nif`    |Mauritania Tax Identification Number (Número de Identificação Fiscal)                                  |
             * |Mexico                |`mx_rfc`    |Mexican RFC Number                                                                                     |
             * |Moldova               |`md_vat`    |Moldova VAT Number                                                                                     |
             * |Montenegro            |`me_pib`    |Montenegro PIB Number                                                                                  |
             * |Morocco               |`ma_vat`    |Morocco VAT Number                                                                                     |
             * |Nepal                 |`np_pan`    |Nepal PAN Number                                                                                       |
             * |Netherlands           |`eu_vat`    |European VAT Number                                                                                    |
             * |New Zealand           |`nz_gst`    |New Zealand GST Number                                                                                 |
             * |Nigeria               |`ng_tin`    |Nigerian Tax Identification Number                                                                     |
             * |North Macedonia       |`mk_vat`    |North Macedonia VAT Number                                                                             |
             * |Northern Ireland      |`eu_vat`    |Northern Ireland VAT Number                                                                            |
             * |Norway                |`no_vat`    |Norwegian VAT Number                                                                                   |
             * |Norway                |`no_voec`   |Norwegian VAT on e-commerce Number                                                                     |
             * |Oman                  |`om_vat`    |Omani VAT Number                                                                                       |
             * |Paraguay              |`py_ruc`    |Paraguayan RUC Number                                                                                  |
             * |Peru                  |`pe_ruc`    |Peruvian RUC Number                                                                                    |
             * |Philippines           |`ph_tin`    |Philippines Tax Identification Number                                                                  |
             * |Poland                |`eu_vat`    |European VAT Number                                                                                    |
             * |Poland                |`pl_nip`    |Polish Tax ID Number                                                                                   |
             * |Portugal              |`eu_vat`    |European VAT Number                                                                                    |
             * |Romania               |`eu_vat`    |European VAT Number                                                                                    |
             * |Romania               |`ro_tin`    |Romanian Tax ID Number                                                                                 |
             * |Russia                |`ru_inn`    |Russian INN                                                                                            |
             * |Russia                |`ru_kpp`    |Russian KPP                                                                                            |
             * |Saudi Arabia          |`sa_vat`    |Saudi Arabia VAT                                                                                       |
             * |Senegal               |`sn_ninea`  |Senegal NINEA Number                                                                                   |
             * |Serbia                |`rs_pib`    |Serbian PIB Number                                                                                     |
             * |Singapore             |`sg_gst`    |Singaporean GST                                                                                        |
             * |Singapore             |`sg_uen`    |Singaporean UEN                                                                                        |
             * |Slovakia              |`eu_vat`    |European VAT Number                                                                                    |
             * |Slovenia              |`eu_vat`    |European VAT Number                                                                                    |
             * |Slovenia              |`si_tin`    |Slovenia Tax Number (davčna številka)                                                                  |
             * |South Africa          |`za_vat`    |South African VAT Number                                                                               |
             * |South Korea           |`kr_brn`    |Korean BRN                                                                                             |
             * |Spain                 |`es_cif`    |Spanish NIF Number (previously Spanish CIF Number)                                                     |
             * |Spain                 |`eu_vat`    |European VAT Number                                                                                    |
             * |Sri Lanka             |`lk_vat`    |Sri Lanka VAT Number                                                                                   |
             * |Suriname              |`sr_fin`    |Suriname FIN Number                                                                                    |
             * |Sweden                |`eu_vat`    |European VAT Number                                                                                    |
             * |Switzerland           |`ch_uid`    |Switzerland UID Number                                                                                 |
             * |Switzerland           |`ch_vat`    |Switzerland VAT Number                                                                                 |
             * |Taiwan                |`tw_vat`    |Taiwanese VAT                                                                                          |
             * |Tajikistan            |`tj_tin`    |Tajikistan Tax Identification Number                                                                   |
             * |Tanzania              |`tz_vat`    |Tanzania VAT Number                                                                                    |
             * |Thailand              |`th_vat`    |Thai VAT                                                                                               |
             * |Turkey                |`tr_tin`    |Turkish Tax Identification Number                                                                      |
             * |Uganda                |`ug_tin`    |Uganda Tax Identification Number                                                                       |
             * |Ukraine               |`ua_vat`    |Ukrainian VAT                                                                                          |
             * |United Arab Emirates  |`ae_trn`    |United Arab Emirates TRN                                                                               |
             * |United Kingdom        |`gb_vat`    |United Kingdom VAT Number                                                                              |
             * |United States         |`us_ein`    |United States EIN                                                                                      |
             * |Uruguay               |`uy_ruc`    |Uruguayan RUC Number                                                                                   |
             * |Uzbekistan            |`uz_tin`    |Uzbekistan TIN Number                                                                                  |
             * |Uzbekistan            |`uz_vat`    |Uzbekistan VAT Number                                                                                  |
             * |Venezuela             |`ve_rif`    |Venezuelan RIF Number                                                                                  |
             * |Vietnam               |`vn_tin`    |Vietnamese Tax ID Number                                                                               |
             * |Zambia                |`zm_tin`    |Zambia Tax Identification Number                                                                       |
             * |Zimbabwe              |`zw_tin`    |Zimbabwe Tax Identification Number                                                                     |
             */
            fun customerTaxId(customerTaxId: CustomerTaxId?) =
                customerTaxId(JsonField.ofNullable(customerTaxId))

            /** Alias for calling [Builder.customerTaxId] with `customerTaxId.orElse(null)`. */
            fun customerTaxId(customerTaxId: Optional<CustomerTaxId>) =
                customerTaxId(customerTaxId.getOrNull())

            /**
             * Sets [Builder.customerTaxId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.customerTaxId] with a well-typed [CustomerTaxId]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun customerTaxId(customerTaxId: JsonField<CustomerTaxId>) = apply {
                this.customerTaxId = customerTaxId
            }

            /**
             * Every customer tax ID on the invoice. `customer_tax_id` is the first of these by
             * code.
             */
            fun customerTaxIds(customerTaxIds: List<CustomerTaxId>) =
                customerTaxIds(JsonField.of(customerTaxIds))

            /**
             * Sets [Builder.customerTaxIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.customerTaxIds] with a well-typed
             * `List<CustomerTaxId>` value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun customerTaxIds(customerTaxIds: JsonField<List<CustomerTaxId>>) = apply {
                this.customerTaxIds = customerTaxIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [CustomerTaxId] to [customerTaxIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCustomerTaxId(customerTaxId: CustomerTaxId) = apply {
                customerTaxIds =
                    (customerTaxIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("customerTaxIds", it).add(customerTaxId)
                    }
            }

            /**
             * When the invoice payment is due. The due date is null if the invoice is not yet
             * finalized.
             */
            fun dueDate(dueDate: OffsetDateTime?) = dueDate(JsonField.ofNullable(dueDate))

            /** Alias for calling [Builder.dueDate] with `dueDate.orElse(null)`. */
            fun dueDate(dueDate: Optional<OffsetDateTime>) = dueDate(dueDate.getOrNull())

            /**
             * Sets [Builder.dueDate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dueDate] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun dueDate(dueDate: JsonField<OffsetDateTime>) = apply { this.dueDate = dueDate }

            /**
             * If the invoice has a status of `draft`, this will be the time that the invoice will
             * be eligible to be issued, otherwise it will be `null`. If `auto-issue` is true, the
             * invoice will automatically begin issuing at this time.
             */
            fun eligibleToIssueAt(eligibleToIssueAt: OffsetDateTime?) =
                eligibleToIssueAt(JsonField.ofNullable(eligibleToIssueAt))

            /**
             * Alias for calling [Builder.eligibleToIssueAt] with `eligibleToIssueAt.orElse(null)`.
             */
            fun eligibleToIssueAt(eligibleToIssueAt: Optional<OffsetDateTime>) =
                eligibleToIssueAt(eligibleToIssueAt.getOrNull())

            /**
             * Sets [Builder.eligibleToIssueAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eligibleToIssueAt] with a well-typed
             * [OffsetDateTime] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun eligibleToIssueAt(eligibleToIssueAt: JsonField<OffsetDateTime>) = apply {
                this.eligibleToIssueAt = eligibleToIssueAt
            }

            /**
             * A URL for the customer-facing invoice portal. This URL expires 60 days after the link
             * is generated, or 30 days after the invoice's due date — whichever is later.
             */
            fun hostedInvoiceUrl(hostedInvoiceUrl: String?) =
                hostedInvoiceUrl(JsonField.ofNullable(hostedInvoiceUrl))

            /**
             * Alias for calling [Builder.hostedInvoiceUrl] with `hostedInvoiceUrl.orElse(null)`.
             */
            fun hostedInvoiceUrl(hostedInvoiceUrl: Optional<String>) =
                hostedInvoiceUrl(hostedInvoiceUrl.getOrNull())

            /**
             * Sets [Builder.hostedInvoiceUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.hostedInvoiceUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun hostedInvoiceUrl(hostedInvoiceUrl: JsonField<String>) = apply {
                this.hostedInvoiceUrl = hostedInvoiceUrl
            }

            /** The scheduled date of the invoice */
            fun invoiceDate(invoiceDate: OffsetDateTime) = invoiceDate(JsonField.of(invoiceDate))

            /**
             * Sets [Builder.invoiceDate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.invoiceDate] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun invoiceDate(invoiceDate: JsonField<OffsetDateTime>) = apply {
                this.invoiceDate = invoiceDate
            }

            /**
             * Automatically generated invoice number to help track and reconcile invoices. Invoice
             * numbers have a prefix such as `RFOBWG`. These can be sequential per account or
             * customer.
             */
            fun invoiceNumber(invoiceNumber: String) = invoiceNumber(JsonField.of(invoiceNumber))

            /**
             * Sets [Builder.invoiceNumber] to an arbitrary JSON value.
             *
             * You should usually call [Builder.invoiceNumber] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun invoiceNumber(invoiceNumber: JsonField<String>) = apply {
                this.invoiceNumber = invoiceNumber
            }

            /** The link to download the PDF representation of the `Invoice`. */
            fun invoicePdf(invoicePdf: String?) = invoicePdf(JsonField.ofNullable(invoicePdf))

            /** Alias for calling [Builder.invoicePdf] with `invoicePdf.orElse(null)`. */
            fun invoicePdf(invoicePdf: Optional<String>) = invoicePdf(invoicePdf.getOrNull())

            /**
             * Sets [Builder.invoicePdf] to an arbitrary JSON value.
             *
             * You should usually call [Builder.invoicePdf] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun invoicePdf(invoicePdf: JsonField<String>) = apply { this.invoicePdf = invoicePdf }

            fun invoiceSource(invoiceSource: InvoiceSource) =
                invoiceSource(JsonField.of(invoiceSource))

            /**
             * Sets [Builder.invoiceSource] to an arbitrary JSON value.
             *
             * You should usually call [Builder.invoiceSource] with a well-typed [InvoiceSource]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun invoiceSource(invoiceSource: JsonField<InvoiceSource>) = apply {
                this.invoiceSource = invoiceSource
            }

            /**
             * If the invoice failed to issue, this will be the last time it failed to issue (even
             * if it is now in a different state.)
             */
            fun issueFailedAt(issueFailedAt: OffsetDateTime?) =
                issueFailedAt(JsonField.ofNullable(issueFailedAt))

            /** Alias for calling [Builder.issueFailedAt] with `issueFailedAt.orElse(null)`. */
            fun issueFailedAt(issueFailedAt: Optional<OffsetDateTime>) =
                issueFailedAt(issueFailedAt.getOrNull())

            /**
             * Sets [Builder.issueFailedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.issueFailedAt] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun issueFailedAt(issueFailedAt: JsonField<OffsetDateTime>) = apply {
                this.issueFailedAt = issueFailedAt
            }

            /**
             * If the invoice has been issued, this will be the time it transitioned to `issued`
             * (even if it is now in a different state.)
             */
            fun issuedAt(issuedAt: OffsetDateTime?) = issuedAt(JsonField.ofNullable(issuedAt))

            /** Alias for calling [Builder.issuedAt] with `issuedAt.orElse(null)`. */
            fun issuedAt(issuedAt: Optional<OffsetDateTime>) = issuedAt(issuedAt.getOrNull())

            /**
             * Sets [Builder.issuedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.issuedAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun issuedAt(issuedAt: JsonField<OffsetDateTime>) = apply { this.issuedAt = issuedAt }

            /** Free-form text which is available on the invoice PDF and the Orb invoice portal. */
            fun memo(memo: String?) = memo(JsonField.ofNullable(memo))

            /** Alias for calling [Builder.memo] with `memo.orElse(null)`. */
            fun memo(memo: Optional<String>) = memo(memo.getOrNull())

            /**
             * Sets [Builder.memo] to an arbitrary JSON value.
             *
             * You should usually call [Builder.memo] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun memo(memo: JsonField<String>) = apply { this.memo = memo }

            /**
             * User specified key-value pairs for the resource. If not present, this defaults to an
             * empty dictionary. Individual keys can be removed by setting the value to `null`, and
             * the entire metadata mapping can be cleared by setting `metadata` to `null`.
             */
            fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

            /**
             * Sets [Builder.metadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.metadata] with a well-typed [Metadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

            /**
             * If the invoice has a status of `paid`, this gives a timestamp when the invoice was
             * paid.
             */
            fun paidAt(paidAt: OffsetDateTime?) = paidAt(JsonField.ofNullable(paidAt))

            /** Alias for calling [Builder.paidAt] with `paidAt.orElse(null)`. */
            fun paidAt(paidAt: Optional<OffsetDateTime>) = paidAt(paidAt.getOrNull())

            /**
             * Sets [Builder.paidAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.paidAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun paidAt(paidAt: JsonField<OffsetDateTime>) = apply { this.paidAt = paidAt }

            /** A list of payment attempts associated with the invoice */
            fun paymentAttempts(paymentAttempts: List<PaymentAttempt>) =
                paymentAttempts(JsonField.of(paymentAttempts))

            /**
             * Sets [Builder.paymentAttempts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.paymentAttempts] with a well-typed
             * `List<PaymentAttempt>` value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun paymentAttempts(paymentAttempts: JsonField<List<PaymentAttempt>>) = apply {
                this.paymentAttempts = paymentAttempts.map { it.toMutableList() }
            }

            /**
             * Adds a single [PaymentAttempt] to [paymentAttempts].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addPaymentAttempt(paymentAttempt: PaymentAttempt) = apply {
                paymentAttempts =
                    (paymentAttempts ?: JsonField.of(mutableListOf())).also {
                        checkKnown("paymentAttempts", it).add(paymentAttempt)
                    }
            }

            /**
             * If payment was attempted on this invoice but failed, this will be the time of the
             * most recent attempt.
             */
            fun paymentFailedAt(paymentFailedAt: OffsetDateTime?) =
                paymentFailedAt(JsonField.ofNullable(paymentFailedAt))

            /** Alias for calling [Builder.paymentFailedAt] with `paymentFailedAt.orElse(null)`. */
            fun paymentFailedAt(paymentFailedAt: Optional<OffsetDateTime>) =
                paymentFailedAt(paymentFailedAt.getOrNull())

            /**
             * Sets [Builder.paymentFailedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.paymentFailedAt] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun paymentFailedAt(paymentFailedAt: JsonField<OffsetDateTime>) = apply {
                this.paymentFailedAt = paymentFailedAt
            }

            /**
             * When payment for this invoice was received. For an invoice manually marked as paid,
             * this is the `payment_received_date` that was supplied. For an invoice paid through a
             * payment provider, this is the settlement time reported by that provider. It is `null`
             * for an invoice that became `paid` without a payment, such as a $0 invoice or one
             * fully covered by credit notes. By contrast, `paid_at` is when the invoice reached the
             * `paid` status in Orb.
             */
            fun paymentReceivedAt(paymentReceivedAt: OffsetDateTime?) =
                paymentReceivedAt(JsonField.ofNullable(paymentReceivedAt))

            /**
             * Alias for calling [Builder.paymentReceivedAt] with `paymentReceivedAt.orElse(null)`.
             */
            fun paymentReceivedAt(paymentReceivedAt: Optional<OffsetDateTime>) =
                paymentReceivedAt(paymentReceivedAt.getOrNull())

            /**
             * Sets [Builder.paymentReceivedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.paymentReceivedAt] with a well-typed
             * [OffsetDateTime] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun paymentReceivedAt(paymentReceivedAt: JsonField<OffsetDateTime>) = apply {
                this.paymentReceivedAt = paymentReceivedAt
            }

            /**
             * If payment was attempted on this invoice, this will be the start time of the most
             * recent attempt. This field is especially useful for delayed-notification payment
             * mechanisms (like bank transfers), where payment can take 3 days or more.
             */
            fun paymentStartedAt(paymentStartedAt: OffsetDateTime?) =
                paymentStartedAt(JsonField.ofNullable(paymentStartedAt))

            /**
             * Alias for calling [Builder.paymentStartedAt] with `paymentStartedAt.orElse(null)`.
             */
            fun paymentStartedAt(paymentStartedAt: Optional<OffsetDateTime>) =
                paymentStartedAt(paymentStartedAt.getOrNull())

            /**
             * Sets [Builder.paymentStartedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.paymentStartedAt] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun paymentStartedAt(paymentStartedAt: JsonField<OffsetDateTime>) = apply {
                this.paymentStartedAt = paymentStartedAt
            }

            /**
             * If the invoice is in draft, this timestamp will reflect when the invoice is scheduled
             * to be issued.
             */
            fun scheduledIssueAt(scheduledIssueAt: OffsetDateTime?) =
                scheduledIssueAt(JsonField.ofNullable(scheduledIssueAt))

            /**
             * Alias for calling [Builder.scheduledIssueAt] with `scheduledIssueAt.orElse(null)`.
             */
            fun scheduledIssueAt(scheduledIssueAt: Optional<OffsetDateTime>) =
                scheduledIssueAt(scheduledIssueAt.getOrNull())

            /**
             * Sets [Builder.scheduledIssueAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.scheduledIssueAt] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun scheduledIssueAt(scheduledIssueAt: JsonField<OffsetDateTime>) = apply {
                this.scheduledIssueAt = scheduledIssueAt
            }

            /**
             * The latest `end_date` of the invoice's line items, including any line items hidden
             * because they have zero quantity. This is `null` when the invoice has no line items.
             */
            fun servicePeriodEnd(servicePeriodEnd: OffsetDateTime?) =
                servicePeriodEnd(JsonField.ofNullable(servicePeriodEnd))

            /**
             * Alias for calling [Builder.servicePeriodEnd] with `servicePeriodEnd.orElse(null)`.
             */
            fun servicePeriodEnd(servicePeriodEnd: Optional<OffsetDateTime>) =
                servicePeriodEnd(servicePeriodEnd.getOrNull())

            /**
             * Sets [Builder.servicePeriodEnd] to an arbitrary JSON value.
             *
             * You should usually call [Builder.servicePeriodEnd] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun servicePeriodEnd(servicePeriodEnd: JsonField<OffsetDateTime>) = apply {
                this.servicePeriodEnd = servicePeriodEnd
            }

            /**
             * The earliest `start_date` of the invoice's line items, including any line items
             * hidden because they have zero quantity. This is `null` when the invoice has no line
             * items.
             */
            fun servicePeriodStart(servicePeriodStart: OffsetDateTime?) =
                servicePeriodStart(JsonField.ofNullable(servicePeriodStart))

            /**
             * Alias for calling [Builder.servicePeriodStart] with
             * `servicePeriodStart.orElse(null)`.
             */
            fun servicePeriodStart(servicePeriodStart: Optional<OffsetDateTime>) =
                servicePeriodStart(servicePeriodStart.getOrNull())

            /**
             * Sets [Builder.servicePeriodStart] to an arbitrary JSON value.
             *
             * You should usually call [Builder.servicePeriodStart] with a well-typed
             * [OffsetDateTime] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun servicePeriodStart(servicePeriodStart: JsonField<OffsetDateTime>) = apply {
                this.servicePeriodStart = servicePeriodStart
            }

            fun shippingAddress(shippingAddress: Address?) =
                shippingAddress(JsonField.ofNullable(shippingAddress))

            /** Alias for calling [Builder.shippingAddress] with `shippingAddress.orElse(null)`. */
            fun shippingAddress(shippingAddress: Optional<Address>) =
                shippingAddress(shippingAddress.getOrNull())

            /**
             * Sets [Builder.shippingAddress] to an arbitrary JSON value.
             *
             * You should usually call [Builder.shippingAddress] with a well-typed [Address] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun shippingAddress(shippingAddress: JsonField<Address>) = apply {
                this.shippingAddress = shippingAddress
            }

            fun status(status: Status) = status(JsonField.of(status))

            /**
             * Sets [Builder.status] to an arbitrary JSON value.
             *
             * You should usually call [Builder.status] with a well-typed [Status] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun status(status: JsonField<Status>) = apply { this.status = status }

            fun subscription(subscription: SubscriptionMinified?) =
                subscription(JsonField.ofNullable(subscription))

            /** Alias for calling [Builder.subscription] with `subscription.orElse(null)`. */
            fun subscription(subscription: Optional<SubscriptionMinified>) =
                subscription(subscription.getOrNull())

            /**
             * Sets [Builder.subscription] to an arbitrary JSON value.
             *
             * You should usually call [Builder.subscription] with a well-typed
             * [SubscriptionMinified] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun subscription(subscription: JsonField<SubscriptionMinified>) = apply {
                this.subscription = subscription
            }

            /**
             * If the invoice failed to sync, this will be the last time an external invoicing
             * provider sync was attempted. This field will always be `null` for invoices using Orb
             * Invoicing.
             */
            fun syncFailedAt(syncFailedAt: OffsetDateTime?) =
                syncFailedAt(JsonField.ofNullable(syncFailedAt))

            /** Alias for calling [Builder.syncFailedAt] with `syncFailedAt.orElse(null)`. */
            fun syncFailedAt(syncFailedAt: Optional<OffsetDateTime>) =
                syncFailedAt(syncFailedAt.getOrNull())

            /**
             * Sets [Builder.syncFailedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.syncFailedAt] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun syncFailedAt(syncFailedAt: JsonField<OffsetDateTime>) = apply {
                this.syncFailedAt = syncFailedAt
            }

            /** The total after any minimums and discounts have been applied. */
            fun total(total: String) = total(JsonField.of(total))

            /**
             * Sets [Builder.total] to an arbitrary JSON value.
             *
             * You should usually call [Builder.total] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun total(total: JsonField<String>) = apply { this.total = total }

            /**
             * If the invoice has a status of `void`, this gives a timestamp when the invoice was
             * voided.
             */
            fun voidedAt(voidedAt: OffsetDateTime?) = voidedAt(JsonField.ofNullable(voidedAt))

            /** Alias for calling [Builder.voidedAt] with `voidedAt.orElse(null)`. */
            fun voidedAt(voidedAt: Optional<OffsetDateTime>) = voidedAt(voidedAt.getOrNull())

            /**
             * Sets [Builder.voidedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.voidedAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun voidedAt(voidedAt: JsonField<OffsetDateTime>) = apply { this.voidedAt = voidedAt }

            /**
             * This is true if the invoice will be automatically issued in the future, and false
             * otherwise.
             */
            fun willAutoIssue(willAutoIssue: Boolean) = willAutoIssue(JsonField.of(willAutoIssue))

            /**
             * Sets [Builder.willAutoIssue] to an arbitrary JSON value.
             *
             * You should usually call [Builder.willAutoIssue] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun willAutoIssue(willAutoIssue: JsonField<Boolean>) = apply {
                this.willAutoIssue = willAutoIssue
            }

            /**
             * The date tax is calculated as of, when it differs from the invoice date. `null` means
             * the invoice date.
             */
            fun taxDate(taxDate: LocalDate?) = taxDate(JsonField.ofNullable(taxDate))

            /** Alias for calling [Builder.taxDate] with `taxDate.orElse(null)`. */
            fun taxDate(taxDate: Optional<LocalDate>) = taxDate(taxDate.getOrNull())

            /**
             * Sets [Builder.taxDate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.taxDate] with a well-typed [LocalDate] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun taxDate(taxDate: JsonField<LocalDate>) = apply { this.taxDate = taxDate }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Invoice].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .id()
             * .amountDue()
             * .autoCollection()
             * .billingAddress()
             * .billingEntityId()
             * .createdAt()
             * .creditNotes()
             * .currency()
             * .customer()
             * .customerBalanceTransactions()
             * .customerTaxId()
             * .customerTaxIds()
             * .dueDate()
             * .eligibleToIssueAt()
             * .hostedInvoiceUrl()
             * .invoiceDate()
             * .invoiceNumber()
             * .invoicePdf()
             * .invoiceSource()
             * .issueFailedAt()
             * .issuedAt()
             * .memo()
             * .metadata()
             * .paidAt()
             * .paymentAttempts()
             * .paymentFailedAt()
             * .paymentReceivedAt()
             * .paymentStartedAt()
             * .scheduledIssueAt()
             * .servicePeriodEnd()
             * .servicePeriodStart()
             * .shippingAddress()
             * .status()
             * .subscription()
             * .syncFailedAt()
             * .total()
             * .voidedAt()
             * .willAutoIssue()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Invoice =
                Invoice(
                    checkRequired("id", id),
                    checkRequired("amountDue", amountDue),
                    checkRequired("autoCollection", autoCollection),
                    checkRequired("billingAddress", billingAddress),
                    checkRequired("billingEntityId", billingEntityId),
                    checkRequired("createdAt", createdAt),
                    checkRequired("creditNotes", creditNotes).map { it.toImmutable() },
                    checkRequired("currency", currency),
                    checkRequired("customer", customer),
                    checkRequired("customerBalanceTransactions", customerBalanceTransactions).map {
                        it.toImmutable()
                    },
                    checkRequired("customerTaxId", customerTaxId),
                    checkRequired("customerTaxIds", customerTaxIds).map { it.toImmutable() },
                    checkRequired("dueDate", dueDate),
                    checkRequired("eligibleToIssueAt", eligibleToIssueAt),
                    checkRequired("hostedInvoiceUrl", hostedInvoiceUrl),
                    checkRequired("invoiceDate", invoiceDate),
                    checkRequired("invoiceNumber", invoiceNumber),
                    checkRequired("invoicePdf", invoicePdf),
                    checkRequired("invoiceSource", invoiceSource),
                    checkRequired("issueFailedAt", issueFailedAt),
                    checkRequired("issuedAt", issuedAt),
                    checkRequired("memo", memo),
                    checkRequired("metadata", metadata),
                    checkRequired("paidAt", paidAt),
                    checkRequired("paymentAttempts", paymentAttempts).map { it.toImmutable() },
                    checkRequired("paymentFailedAt", paymentFailedAt),
                    checkRequired("paymentReceivedAt", paymentReceivedAt),
                    checkRequired("paymentStartedAt", paymentStartedAt),
                    checkRequired("scheduledIssueAt", scheduledIssueAt),
                    checkRequired("servicePeriodEnd", servicePeriodEnd),
                    checkRequired("servicePeriodStart", servicePeriodStart),
                    checkRequired("shippingAddress", shippingAddress),
                    checkRequired("status", status),
                    checkRequired("subscription", subscription),
                    checkRequired("syncFailedAt", syncFailedAt),
                    checkRequired("total", total),
                    checkRequired("voidedAt", voidedAt),
                    checkRequired("willAutoIssue", willAutoIssue),
                    taxDate,
                    additionalProperties.toMutableMap(),
                )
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
        fun validate(): Invoice = apply {
            if (validated) {
                return@apply
            }

            id()
            amountDue()
            autoCollection().validate()
            billingAddress().ifPresent { it.validate() }
            billingEntityId()
            createdAt()
            creditNotes().forEach { it.validate() }
            currency()
            customer().validate()
            customerBalanceTransactions().forEach { it.validate() }
            customerTaxId().ifPresent { it.validate() }
            customerTaxIds().forEach { it.validate() }
            dueDate()
            eligibleToIssueAt()
            hostedInvoiceUrl()
            invoiceDate()
            invoiceNumber()
            invoicePdf()
            invoiceSource().validate()
            issueFailedAt()
            issuedAt()
            memo()
            metadata().validate()
            paidAt()
            paymentAttempts().forEach { it.validate() }
            paymentFailedAt()
            paymentReceivedAt()
            paymentStartedAt()
            scheduledIssueAt()
            servicePeriodEnd()
            servicePeriodStart()
            shippingAddress().ifPresent { it.validate() }
            status().validate()
            subscription().ifPresent { it.validate() }
            syncFailedAt()
            total()
            voidedAt()
            willAutoIssue()
            taxDate()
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
            (if (id.asKnown().isPresent) 1 else 0) +
                (if (amountDue.asKnown().isPresent) 1 else 0) +
                (autoCollection.asKnown().getOrNull()?.validity() ?: 0) +
                (billingAddress.asKnown().getOrNull()?.validity() ?: 0) +
                (if (billingEntityId.asKnown().isPresent) 1 else 0) +
                (if (createdAt.asKnown().isPresent) 1 else 0) +
                (creditNotes.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (currency.asKnown().isPresent) 1 else 0) +
                (customer.asKnown().getOrNull()?.validity() ?: 0) +
                (customerBalanceTransactions.asKnown().getOrNull()?.sumOf { it.validity().toInt() }
                    ?: 0) +
                (customerTaxId.asKnown().getOrNull()?.validity() ?: 0) +
                (customerTaxIds.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (dueDate.asKnown().isPresent) 1 else 0) +
                (if (eligibleToIssueAt.asKnown().isPresent) 1 else 0) +
                (if (hostedInvoiceUrl.asKnown().isPresent) 1 else 0) +
                (if (invoiceDate.asKnown().isPresent) 1 else 0) +
                (if (invoiceNumber.asKnown().isPresent) 1 else 0) +
                (if (invoicePdf.asKnown().isPresent) 1 else 0) +
                (invoiceSource.asKnown().getOrNull()?.validity() ?: 0) +
                (if (issueFailedAt.asKnown().isPresent) 1 else 0) +
                (if (issuedAt.asKnown().isPresent) 1 else 0) +
                (if (memo.asKnown().isPresent) 1 else 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (if (paidAt.asKnown().isPresent) 1 else 0) +
                (paymentAttempts.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (paymentFailedAt.asKnown().isPresent) 1 else 0) +
                (if (paymentReceivedAt.asKnown().isPresent) 1 else 0) +
                (if (paymentStartedAt.asKnown().isPresent) 1 else 0) +
                (if (scheduledIssueAt.asKnown().isPresent) 1 else 0) +
                (if (servicePeriodEnd.asKnown().isPresent) 1 else 0) +
                (if (servicePeriodStart.asKnown().isPresent) 1 else 0) +
                (shippingAddress.asKnown().getOrNull()?.validity() ?: 0) +
                (status.asKnown().getOrNull()?.validity() ?: 0) +
                (subscription.asKnown().getOrNull()?.validity() ?: 0) +
                (if (syncFailedAt.asKnown().isPresent) 1 else 0) +
                (if (total.asKnown().isPresent) 1 else 0) +
                (if (voidedAt.asKnown().isPresent) 1 else 0) +
                (if (willAutoIssue.asKnown().isPresent) 1 else 0) +
                (if (taxDate.asKnown().isPresent) 1 else 0)

        class AutoCollection
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val enabled: JsonField<Boolean>,
            private val nextAttemptAt: JsonField<OffsetDateTime>,
            private val numAttempts: JsonField<Long>,
            private val previouslyAttemptedAt: JsonField<OffsetDateTime>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("enabled")
                @ExcludeMissing
                enabled: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("next_attempt_at")
                @ExcludeMissing
                nextAttemptAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("num_attempts")
                @ExcludeMissing
                numAttempts: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("previously_attempted_at")
                @ExcludeMissing
                previouslyAttemptedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            ) : this(enabled, nextAttemptAt, numAttempts, previouslyAttemptedAt, mutableMapOf())

            /**
             * True only if auto-collection is enabled for this invoice.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun enabled(): Optional<Boolean> = enabled.getOptional("enabled")

            /**
             * If the invoice is scheduled for auto-collection, this field will reflect when the
             * next attempt will occur. If dunning has been exhausted, or auto-collection is not
             * enabled for this invoice, this field will be `null`.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun nextAttemptAt(): Optional<OffsetDateTime> =
                nextAttemptAt.getOptional("next_attempt_at")

            /**
             * Number of auto-collection payment attempts.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun numAttempts(): Optional<Long> = numAttempts.getOptional("num_attempts")

            /**
             * If Orb has ever attempted payment auto-collection for this invoice, this field will
             * reflect when that attempt occurred. In conjunction with `next_attempt_at`, this can
             * be used to tell whether the invoice is currently in dunning (that is,
             * `previously_attempted_at` is non-null, and `next_attempt_at` is non-null), or if
             * dunning has been exhausted (`previously_attempted_at` is non-null, but
             * `next_attempt_at` is null).
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun previouslyAttemptedAt(): Optional<OffsetDateTime> =
                previouslyAttemptedAt.getOptional("previously_attempted_at")

            /**
             * Returns the raw JSON value of [enabled].
             *
             * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

            /**
             * Returns the raw JSON value of [nextAttemptAt].
             *
             * Unlike [nextAttemptAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("next_attempt_at")
            @ExcludeMissing
            fun _nextAttemptAt(): JsonField<OffsetDateTime> = nextAttemptAt

            /**
             * Returns the raw JSON value of [numAttempts].
             *
             * Unlike [numAttempts], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("num_attempts")
            @ExcludeMissing
            fun _numAttempts(): JsonField<Long> = numAttempts

            /**
             * Returns the raw JSON value of [previouslyAttemptedAt].
             *
             * Unlike [previouslyAttemptedAt], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("previously_attempted_at")
            @ExcludeMissing
            fun _previouslyAttemptedAt(): JsonField<OffsetDateTime> = previouslyAttemptedAt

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
                 * Returns a mutable builder for constructing an instance of [AutoCollection].
                 *
                 * The following fields are required:
                 * ```java
                 * .enabled()
                 * .nextAttemptAt()
                 * .numAttempts()
                 * .previouslyAttemptedAt()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [AutoCollection]. */
            class Builder internal constructor() {

                private var enabled: JsonField<Boolean>? = null
                private var nextAttemptAt: JsonField<OffsetDateTime>? = null
                private var numAttempts: JsonField<Long>? = null
                private var previouslyAttemptedAt: JsonField<OffsetDateTime>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(autoCollection: AutoCollection) = apply {
                    enabled = autoCollection.enabled
                    nextAttemptAt = autoCollection.nextAttemptAt
                    numAttempts = autoCollection.numAttempts
                    previouslyAttemptedAt = autoCollection.previouslyAttemptedAt
                    additionalProperties = autoCollection.additionalProperties.toMutableMap()
                }

                /** True only if auto-collection is enabled for this invoice. */
                fun enabled(enabled: Boolean?) = enabled(JsonField.ofNullable(enabled))

                /**
                 * Alias for [Builder.enabled].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun enabled(enabled: Boolean) = enabled(enabled as Boolean?)

                /** Alias for calling [Builder.enabled] with `enabled.orElse(null)`. */
                fun enabled(enabled: Optional<Boolean>) = enabled(enabled.getOrNull())

                /**
                 * Sets [Builder.enabled] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.enabled] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

                /**
                 * If the invoice is scheduled for auto-collection, this field will reflect when the
                 * next attempt will occur. If dunning has been exhausted, or auto-collection is not
                 * enabled for this invoice, this field will be `null`.
                 */
                fun nextAttemptAt(nextAttemptAt: OffsetDateTime?) =
                    nextAttemptAt(JsonField.ofNullable(nextAttemptAt))

                /** Alias for calling [Builder.nextAttemptAt] with `nextAttemptAt.orElse(null)`. */
                fun nextAttemptAt(nextAttemptAt: Optional<OffsetDateTime>) =
                    nextAttemptAt(nextAttemptAt.getOrNull())

                /**
                 * Sets [Builder.nextAttemptAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.nextAttemptAt] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun nextAttemptAt(nextAttemptAt: JsonField<OffsetDateTime>) = apply {
                    this.nextAttemptAt = nextAttemptAt
                }

                /** Number of auto-collection payment attempts. */
                fun numAttempts(numAttempts: Long?) = numAttempts(JsonField.ofNullable(numAttempts))

                /**
                 * Alias for [Builder.numAttempts].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun numAttempts(numAttempts: Long) = numAttempts(numAttempts as Long?)

                /** Alias for calling [Builder.numAttempts] with `numAttempts.orElse(null)`. */
                fun numAttempts(numAttempts: Optional<Long>) = numAttempts(numAttempts.getOrNull())

                /**
                 * Sets [Builder.numAttempts] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.numAttempts] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun numAttempts(numAttempts: JsonField<Long>) = apply {
                    this.numAttempts = numAttempts
                }

                /**
                 * If Orb has ever attempted payment auto-collection for this invoice, this field
                 * will reflect when that attempt occurred. In conjunction with `next_attempt_at`,
                 * this can be used to tell whether the invoice is currently in dunning (that is,
                 * `previously_attempted_at` is non-null, and `next_attempt_at` is non-null), or if
                 * dunning has been exhausted (`previously_attempted_at` is non-null, but
                 * `next_attempt_at` is null).
                 */
                fun previouslyAttemptedAt(previouslyAttemptedAt: OffsetDateTime?) =
                    previouslyAttemptedAt(JsonField.ofNullable(previouslyAttemptedAt))

                /**
                 * Alias for calling [Builder.previouslyAttemptedAt] with
                 * `previouslyAttemptedAt.orElse(null)`.
                 */
                fun previouslyAttemptedAt(previouslyAttemptedAt: Optional<OffsetDateTime>) =
                    previouslyAttemptedAt(previouslyAttemptedAt.getOrNull())

                /**
                 * Sets [Builder.previouslyAttemptedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.previouslyAttemptedAt] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun previouslyAttemptedAt(previouslyAttemptedAt: JsonField<OffsetDateTime>) =
                    apply {
                        this.previouslyAttemptedAt = previouslyAttemptedAt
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
                 * Returns an immutable instance of [AutoCollection].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .enabled()
                 * .nextAttemptAt()
                 * .numAttempts()
                 * .previouslyAttemptedAt()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): AutoCollection =
                    AutoCollection(
                        checkRequired("enabled", enabled),
                        checkRequired("nextAttemptAt", nextAttemptAt),
                        checkRequired("numAttempts", numAttempts),
                        checkRequired("previouslyAttemptedAt", previouslyAttemptedAt),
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
            fun validate(): AutoCollection = apply {
                if (validated) {
                    return@apply
                }

                enabled()
                nextAttemptAt()
                numAttempts()
                previouslyAttemptedAt()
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
                (if (enabled.asKnown().isPresent) 1 else 0) +
                    (if (nextAttemptAt.asKnown().isPresent) 1 else 0) +
                    (if (numAttempts.asKnown().isPresent) 1 else 0) +
                    (if (previouslyAttemptedAt.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is AutoCollection &&
                    enabled == other.enabled &&
                    nextAttemptAt == other.nextAttemptAt &&
                    numAttempts == other.numAttempts &&
                    previouslyAttemptedAt == other.previouslyAttemptedAt &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    enabled,
                    nextAttemptAt,
                    numAttempts,
                    previouslyAttemptedAt,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "AutoCollection{enabled=$enabled, nextAttemptAt=$nextAttemptAt, numAttempts=$numAttempts, previouslyAttemptedAt=$previouslyAttemptedAt, additionalProperties=$additionalProperties}"
        }

        class CreditNote
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val creditNoteNumber: JsonField<String>,
            private val memo: JsonField<String>,
            private val reason: JsonField<String>,
            private val total: JsonField<String>,
            private val type: JsonField<String>,
            private val voidedAt: JsonField<OffsetDateTime>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("credit_note_number")
                @ExcludeMissing
                creditNoteNumber: JsonField<String> = JsonMissing.of(),
                @JsonProperty("memo") @ExcludeMissing memo: JsonField<String> = JsonMissing.of(),
                @JsonProperty("reason")
                @ExcludeMissing
                reason: JsonField<String> = JsonMissing.of(),
                @JsonProperty("total") @ExcludeMissing total: JsonField<String> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
                @JsonProperty("voided_at")
                @ExcludeMissing
                voidedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            ) : this(id, creditNoteNumber, memo, reason, total, type, voidedAt, mutableMapOf())

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun id(): String = id.getRequired("id")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun creditNoteNumber(): String = creditNoteNumber.getRequired("credit_note_number")

            /**
             * An optional memo supplied on the credit note.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun memo(): Optional<String> = memo.getOptional("memo")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun reason(): String = reason.getRequired("reason")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun total(): String = total.getRequired("total")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun type(): String = type.getRequired("type")

            /**
             * If the credit note has a status of `void`, this gives a timestamp when the credit
             * note was voided.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun voidedAt(): Optional<OffsetDateTime> = voidedAt.getOptional("voided_at")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [creditNoteNumber].
             *
             * Unlike [creditNoteNumber], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("credit_note_number")
            @ExcludeMissing
            fun _creditNoteNumber(): JsonField<String> = creditNoteNumber

            /**
             * Returns the raw JSON value of [memo].
             *
             * Unlike [memo], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("memo") @ExcludeMissing fun _memo(): JsonField<String> = memo

            /**
             * Returns the raw JSON value of [reason].
             *
             * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<String> = reason

            /**
             * Returns the raw JSON value of [total].
             *
             * Unlike [total], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("total") @ExcludeMissing fun _total(): JsonField<String> = total

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<String> = type

            /**
             * Returns the raw JSON value of [voidedAt].
             *
             * Unlike [voidedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("voided_at")
            @ExcludeMissing
            fun _voidedAt(): JsonField<OffsetDateTime> = voidedAt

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
                 * Returns a mutable builder for constructing an instance of [CreditNote].
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .creditNoteNumber()
                 * .memo()
                 * .reason()
                 * .total()
                 * .type()
                 * .voidedAt()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [CreditNote]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var creditNoteNumber: JsonField<String>? = null
                private var memo: JsonField<String>? = null
                private var reason: JsonField<String>? = null
                private var total: JsonField<String>? = null
                private var type: JsonField<String>? = null
                private var voidedAt: JsonField<OffsetDateTime>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(creditNote: CreditNote) = apply {
                    id = creditNote.id
                    creditNoteNumber = creditNote.creditNoteNumber
                    memo = creditNote.memo
                    reason = creditNote.reason
                    total = creditNote.total
                    type = creditNote.type
                    voidedAt = creditNote.voidedAt
                    additionalProperties = creditNote.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun creditNoteNumber(creditNoteNumber: String) =
                    creditNoteNumber(JsonField.of(creditNoteNumber))

                /**
                 * Sets [Builder.creditNoteNumber] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.creditNoteNumber] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun creditNoteNumber(creditNoteNumber: JsonField<String>) = apply {
                    this.creditNoteNumber = creditNoteNumber
                }

                /** An optional memo supplied on the credit note. */
                fun memo(memo: String?) = memo(JsonField.ofNullable(memo))

                /** Alias for calling [Builder.memo] with `memo.orElse(null)`. */
                fun memo(memo: Optional<String>) = memo(memo.getOrNull())

                /**
                 * Sets [Builder.memo] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.memo] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun memo(memo: JsonField<String>) = apply { this.memo = memo }

                fun reason(reason: String) = reason(JsonField.of(reason))

                /**
                 * Sets [Builder.reason] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.reason] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun reason(reason: JsonField<String>) = apply { this.reason = reason }

                fun total(total: String) = total(JsonField.of(total))

                /**
                 * Sets [Builder.total] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.total] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun total(total: JsonField<String>) = apply { this.total = total }

                fun type(type: String) = type(JsonField.of(type))

                /**
                 * Sets [Builder.type] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.type] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonField<String>) = apply { this.type = type }

                /**
                 * If the credit note has a status of `void`, this gives a timestamp when the credit
                 * note was voided.
                 */
                fun voidedAt(voidedAt: OffsetDateTime?) = voidedAt(JsonField.ofNullable(voidedAt))

                /** Alias for calling [Builder.voidedAt] with `voidedAt.orElse(null)`. */
                fun voidedAt(voidedAt: Optional<OffsetDateTime>) = voidedAt(voidedAt.getOrNull())

                /**
                 * Sets [Builder.voidedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.voidedAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun voidedAt(voidedAt: JsonField<OffsetDateTime>) = apply {
                    this.voidedAt = voidedAt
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
                 * Returns an immutable instance of [CreditNote].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .creditNoteNumber()
                 * .memo()
                 * .reason()
                 * .total()
                 * .type()
                 * .voidedAt()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): CreditNote =
                    CreditNote(
                        checkRequired("id", id),
                        checkRequired("creditNoteNumber", creditNoteNumber),
                        checkRequired("memo", memo),
                        checkRequired("reason", reason),
                        checkRequired("total", total),
                        checkRequired("type", type),
                        checkRequired("voidedAt", voidedAt),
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
            fun validate(): CreditNote = apply {
                if (validated) {
                    return@apply
                }

                id()
                creditNoteNumber()
                memo()
                reason()
                total()
                type()
                voidedAt()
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
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (creditNoteNumber.asKnown().isPresent) 1 else 0) +
                    (if (memo.asKnown().isPresent) 1 else 0) +
                    (if (reason.asKnown().isPresent) 1 else 0) +
                    (if (total.asKnown().isPresent) 1 else 0) +
                    (if (type.asKnown().isPresent) 1 else 0) +
                    (if (voidedAt.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is CreditNote &&
                    id == other.id &&
                    creditNoteNumber == other.creditNoteNumber &&
                    memo == other.memo &&
                    reason == other.reason &&
                    total == other.total &&
                    type == other.type &&
                    voidedAt == other.voidedAt &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    creditNoteNumber,
                    memo,
                    reason,
                    total,
                    type,
                    voidedAt,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "CreditNote{id=$id, creditNoteNumber=$creditNoteNumber, memo=$memo, reason=$reason, total=$total, type=$type, voidedAt=$voidedAt, additionalProperties=$additionalProperties}"
        }

        class CustomerBalanceTransaction
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val action: JsonField<Action>,
            private val amount: JsonField<String>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val creditNote: JsonField<CreditNoteTiny>,
            private val description: JsonField<String>,
            private val endingBalance: JsonField<String>,
            private val invoice: JsonField<InvoiceTiny>,
            private val startingBalance: JsonField<String>,
            private val type: JsonField<Type>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("action")
                @ExcludeMissing
                action: JsonField<Action> = JsonMissing.of(),
                @JsonProperty("amount")
                @ExcludeMissing
                amount: JsonField<String> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("credit_note")
                @ExcludeMissing
                creditNote: JsonField<CreditNoteTiny> = JsonMissing.of(),
                @JsonProperty("description")
                @ExcludeMissing
                description: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ending_balance")
                @ExcludeMissing
                endingBalance: JsonField<String> = JsonMissing.of(),
                @JsonProperty("invoice")
                @ExcludeMissing
                invoice: JsonField<InvoiceTiny> = JsonMissing.of(),
                @JsonProperty("starting_balance")
                @ExcludeMissing
                startingBalance: JsonField<String> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
            ) : this(
                id,
                action,
                amount,
                createdAt,
                creditNote,
                description,
                endingBalance,
                invoice,
                startingBalance,
                type,
                mutableMapOf(),
            )

            /**
             * A unique id for this transaction.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun id(): String = id.getRequired("id")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun action(): Action = action.getRequired("action")

            /**
             * The value of the amount changed in the transaction.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun amount(): String = amount.getRequired("amount")

            /**
             * The creation time of this transaction.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun creditNote(): Optional<CreditNoteTiny> = creditNote.getOptional("credit_note")

            /**
             * An optional description provided for manual customer balance adjustments.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun description(): Optional<String> = description.getOptional("description")

            /**
             * The new value of the customer's balance prior to the transaction, in the customer's
             * currency.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun endingBalance(): String = endingBalance.getRequired("ending_balance")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun invoice(): Optional<InvoiceTiny> = invoice.getOptional("invoice")

            /**
             * The original value of the customer's balance prior to the transaction, in the
             * customer's currency.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun startingBalance(): String = startingBalance.getRequired("starting_balance")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun type(): Type = type.getRequired("type")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [action].
             *
             * Unlike [action], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("action") @ExcludeMissing fun _action(): JsonField<Action> = action

            /**
             * Returns the raw JSON value of [amount].
             *
             * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<String> = amount

            /**
             * Returns the raw JSON value of [createdAt].
             *
             * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("created_at")
            @ExcludeMissing
            fun _createdAt(): JsonField<OffsetDateTime> = createdAt

            /**
             * Returns the raw JSON value of [creditNote].
             *
             * Unlike [creditNote], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("credit_note")
            @ExcludeMissing
            fun _creditNote(): JsonField<CreditNoteTiny> = creditNote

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
             * Returns the raw JSON value of [endingBalance].
             *
             * Unlike [endingBalance], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("ending_balance")
            @ExcludeMissing
            fun _endingBalance(): JsonField<String> = endingBalance

            /**
             * Returns the raw JSON value of [invoice].
             *
             * Unlike [invoice], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("invoice")
            @ExcludeMissing
            fun _invoice(): JsonField<InvoiceTiny> = invoice

            /**
             * Returns the raw JSON value of [startingBalance].
             *
             * Unlike [startingBalance], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("starting_balance")
            @ExcludeMissing
            fun _startingBalance(): JsonField<String> = startingBalance

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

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
                 * Returns a mutable builder for constructing an instance of
                 * [CustomerBalanceTransaction].
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .action()
                 * .amount()
                 * .createdAt()
                 * .creditNote()
                 * .description()
                 * .endingBalance()
                 * .invoice()
                 * .startingBalance()
                 * .type()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [CustomerBalanceTransaction]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var action: JsonField<Action>? = null
                private var amount: JsonField<String>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var creditNote: JsonField<CreditNoteTiny>? = null
                private var description: JsonField<String>? = null
                private var endingBalance: JsonField<String>? = null
                private var invoice: JsonField<InvoiceTiny>? = null
                private var startingBalance: JsonField<String>? = null
                private var type: JsonField<Type>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(customerBalanceTransaction: CustomerBalanceTransaction) = apply {
                    id = customerBalanceTransaction.id
                    action = customerBalanceTransaction.action
                    amount = customerBalanceTransaction.amount
                    createdAt = customerBalanceTransaction.createdAt
                    creditNote = customerBalanceTransaction.creditNote
                    description = customerBalanceTransaction.description
                    endingBalance = customerBalanceTransaction.endingBalance
                    invoice = customerBalanceTransaction.invoice
                    startingBalance = customerBalanceTransaction.startingBalance
                    type = customerBalanceTransaction.type
                    additionalProperties =
                        customerBalanceTransaction.additionalProperties.toMutableMap()
                }

                /** A unique id for this transaction. */
                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun action(action: Action) = action(JsonField.of(action))

                /**
                 * Sets [Builder.action] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.action] with a well-typed [Action] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun action(action: JsonField<Action>) = apply { this.action = action }

                /** The value of the amount changed in the transaction. */
                fun amount(amount: String) = amount(JsonField.of(amount))

                /**
                 * Sets [Builder.amount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amount] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amount(amount: JsonField<String>) = apply { this.amount = amount }

                /** The creation time of this transaction. */
                fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

                /**
                 * Sets [Builder.createdAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                    this.createdAt = createdAt
                }

                fun creditNote(creditNote: CreditNoteTiny?) =
                    creditNote(JsonField.ofNullable(creditNote))

                /** Alias for calling [Builder.creditNote] with `creditNote.orElse(null)`. */
                fun creditNote(creditNote: Optional<CreditNoteTiny>) =
                    creditNote(creditNote.getOrNull())

                /**
                 * Sets [Builder.creditNote] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.creditNote] with a well-typed [CreditNoteTiny]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun creditNote(creditNote: JsonField<CreditNoteTiny>) = apply {
                    this.creditNote = creditNote
                }

                /** An optional description provided for manual customer balance adjustments. */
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
                 * The new value of the customer's balance prior to the transaction, in the
                 * customer's currency.
                 */
                fun endingBalance(endingBalance: String) =
                    endingBalance(JsonField.of(endingBalance))

                /**
                 * Sets [Builder.endingBalance] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.endingBalance] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun endingBalance(endingBalance: JsonField<String>) = apply {
                    this.endingBalance = endingBalance
                }

                fun invoice(invoice: InvoiceTiny?) = invoice(JsonField.ofNullable(invoice))

                /** Alias for calling [Builder.invoice] with `invoice.orElse(null)`. */
                fun invoice(invoice: Optional<InvoiceTiny>) = invoice(invoice.getOrNull())

                /**
                 * Sets [Builder.invoice] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.invoice] with a well-typed [InvoiceTiny] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun invoice(invoice: JsonField<InvoiceTiny>) = apply { this.invoice = invoice }

                /**
                 * The original value of the customer's balance prior to the transaction, in the
                 * customer's currency.
                 */
                fun startingBalance(startingBalance: String) =
                    startingBalance(JsonField.of(startingBalance))

                /**
                 * Sets [Builder.startingBalance] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.startingBalance] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun startingBalance(startingBalance: JsonField<String>) = apply {
                    this.startingBalance = startingBalance
                }

                fun type(type: Type) = type(JsonField.of(type))

                /**
                 * Sets [Builder.type] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.type] with a well-typed [Type] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonField<Type>) = apply { this.type = type }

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
                 * Returns an immutable instance of [CustomerBalanceTransaction].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .action()
                 * .amount()
                 * .createdAt()
                 * .creditNote()
                 * .description()
                 * .endingBalance()
                 * .invoice()
                 * .startingBalance()
                 * .type()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): CustomerBalanceTransaction =
                    CustomerBalanceTransaction(
                        checkRequired("id", id),
                        checkRequired("action", action),
                        checkRequired("amount", amount),
                        checkRequired("createdAt", createdAt),
                        checkRequired("creditNote", creditNote),
                        checkRequired("description", description),
                        checkRequired("endingBalance", endingBalance),
                        checkRequired("invoice", invoice),
                        checkRequired("startingBalance", startingBalance),
                        checkRequired("type", type),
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
            fun validate(): CustomerBalanceTransaction = apply {
                if (validated) {
                    return@apply
                }

                id()
                action().validate()
                amount()
                createdAt()
                creditNote().ifPresent { it.validate() }
                description()
                endingBalance()
                invoice().ifPresent { it.validate() }
                startingBalance()
                type().validate()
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
                (if (id.asKnown().isPresent) 1 else 0) +
                    (action.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (amount.asKnown().isPresent) 1 else 0) +
                    (if (createdAt.asKnown().isPresent) 1 else 0) +
                    (creditNote.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (description.asKnown().isPresent) 1 else 0) +
                    (if (endingBalance.asKnown().isPresent) 1 else 0) +
                    (invoice.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (startingBalance.asKnown().isPresent) 1 else 0) +
                    (type.asKnown().getOrNull()?.validity() ?: 0)

            class Action @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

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

                    @JvmField val APPLIED_TO_INVOICE = of("applied_to_invoice")

                    @JvmField val MANUAL_ADJUSTMENT = of("manual_adjustment")

                    @JvmField val PRORATED_REFUND = of("prorated_refund")

                    @JvmField val REVERT_PRORATED_REFUND = of("revert_prorated_refund")

                    @JvmField val RETURN_FROM_VOIDING = of("return_from_voiding")

                    @JvmField val CREDIT_NOTE_APPLIED = of("credit_note_applied")

                    @JvmField val CREDIT_NOTE_VOIDED = of("credit_note_voided")

                    @JvmField val OVERPAYMENT_REFUND = of("overpayment_refund")

                    @JvmField val EXTERNAL_PAYMENT = of("external_payment")

                    @JvmField val SMALL_INVOICE_CARRYOVER = of("small_invoice_carryover")

                    @JvmField val PREPAID_COMMIT_CANCEL = of("prepaid_commit_cancel")

                    @JvmStatic fun of(value: String) = Action(JsonField.of(value))
                }

                /** An enum containing [Action]'s known values. */
                enum class Known {
                    APPLIED_TO_INVOICE,
                    MANUAL_ADJUSTMENT,
                    PRORATED_REFUND,
                    REVERT_PRORATED_REFUND,
                    RETURN_FROM_VOIDING,
                    CREDIT_NOTE_APPLIED,
                    CREDIT_NOTE_VOIDED,
                    OVERPAYMENT_REFUND,
                    EXTERNAL_PAYMENT,
                    SMALL_INVOICE_CARRYOVER,
                    PREPAID_COMMIT_CANCEL,
                }

                /**
                 * An enum containing [Action]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Action] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    APPLIED_TO_INVOICE,
                    MANUAL_ADJUSTMENT,
                    PRORATED_REFUND,
                    REVERT_PRORATED_REFUND,
                    RETURN_FROM_VOIDING,
                    CREDIT_NOTE_APPLIED,
                    CREDIT_NOTE_VOIDED,
                    OVERPAYMENT_REFUND,
                    EXTERNAL_PAYMENT,
                    SMALL_INVOICE_CARRYOVER,
                    PREPAID_COMMIT_CANCEL,
                    /**
                     * An enum member indicating that [Action] was instantiated with an unknown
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
                        APPLIED_TO_INVOICE -> Value.APPLIED_TO_INVOICE
                        MANUAL_ADJUSTMENT -> Value.MANUAL_ADJUSTMENT
                        PRORATED_REFUND -> Value.PRORATED_REFUND
                        REVERT_PRORATED_REFUND -> Value.REVERT_PRORATED_REFUND
                        RETURN_FROM_VOIDING -> Value.RETURN_FROM_VOIDING
                        CREDIT_NOTE_APPLIED -> Value.CREDIT_NOTE_APPLIED
                        CREDIT_NOTE_VOIDED -> Value.CREDIT_NOTE_VOIDED
                        OVERPAYMENT_REFUND -> Value.OVERPAYMENT_REFUND
                        EXTERNAL_PAYMENT -> Value.EXTERNAL_PAYMENT
                        SMALL_INVOICE_CARRYOVER -> Value.SMALL_INVOICE_CARRYOVER
                        PREPAID_COMMIT_CANCEL -> Value.PREPAID_COMMIT_CANCEL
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
                        APPLIED_TO_INVOICE -> Known.APPLIED_TO_INVOICE
                        MANUAL_ADJUSTMENT -> Known.MANUAL_ADJUSTMENT
                        PRORATED_REFUND -> Known.PRORATED_REFUND
                        REVERT_PRORATED_REFUND -> Known.REVERT_PRORATED_REFUND
                        RETURN_FROM_VOIDING -> Known.RETURN_FROM_VOIDING
                        CREDIT_NOTE_APPLIED -> Known.CREDIT_NOTE_APPLIED
                        CREDIT_NOTE_VOIDED -> Known.CREDIT_NOTE_VOIDED
                        OVERPAYMENT_REFUND -> Known.OVERPAYMENT_REFUND
                        EXTERNAL_PAYMENT -> Known.EXTERNAL_PAYMENT
                        SMALL_INVOICE_CARRYOVER -> Known.SMALL_INVOICE_CARRYOVER
                        PREPAID_COMMIT_CANCEL -> Known.PREPAID_COMMIT_CANCEL
                        else -> throw OrbInvalidDataException("Unknown Action: $value")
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
                fun validate(): Action = apply {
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

                    return other is Action && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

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

                    @JvmField val INCREMENT = of("increment")

                    @JvmField val DECREMENT = of("decrement")

                    @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                }

                /** An enum containing [Type]'s known values. */
                enum class Known {
                    INCREMENT,
                    DECREMENT,
                }

                /**
                 * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Type] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    INCREMENT,
                    DECREMENT,
                    /**
                     * An enum member indicating that [Type] was instantiated with an unknown value.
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
                        INCREMENT -> Value.INCREMENT
                        DECREMENT -> Value.DECREMENT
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
                        INCREMENT -> Known.INCREMENT
                        DECREMENT -> Known.DECREMENT
                        else -> throw OrbInvalidDataException("Unknown Type: $value")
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
                fun validate(): Type = apply {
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

                    return other is Type && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is CustomerBalanceTransaction &&
                    id == other.id &&
                    action == other.action &&
                    amount == other.amount &&
                    createdAt == other.createdAt &&
                    creditNote == other.creditNote &&
                    description == other.description &&
                    endingBalance == other.endingBalance &&
                    invoice == other.invoice &&
                    startingBalance == other.startingBalance &&
                    type == other.type &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    action,
                    amount,
                    createdAt,
                    creditNote,
                    description,
                    endingBalance,
                    invoice,
                    startingBalance,
                    type,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "CustomerBalanceTransaction{id=$id, action=$action, amount=$amount, createdAt=$createdAt, creditNote=$creditNote, description=$description, endingBalance=$endingBalance, invoice=$invoice, startingBalance=$startingBalance, type=$type, additionalProperties=$additionalProperties}"
        }

        class InvoiceSource @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val SUBSCRIPTION = of("subscription")

                @JvmField val PARTIAL = of("partial")

                @JvmField val ONE_OFF = of("one_off")

                @JvmStatic fun of(value: String) = InvoiceSource(JsonField.of(value))
            }

            /** An enum containing [InvoiceSource]'s known values. */
            enum class Known {
                SUBSCRIPTION,
                PARTIAL,
                ONE_OFF,
            }

            /**
             * An enum containing [InvoiceSource]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [InvoiceSource] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                SUBSCRIPTION,
                PARTIAL,
                ONE_OFF,
                /**
                 * An enum member indicating that [InvoiceSource] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    SUBSCRIPTION -> Value.SUBSCRIPTION
                    PARTIAL -> Value.PARTIAL
                    ONE_OFF -> Value.ONE_OFF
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
                    SUBSCRIPTION -> Known.SUBSCRIPTION
                    PARTIAL -> Known.PARTIAL
                    ONE_OFF -> Known.ONE_OFF
                    else -> throw OrbInvalidDataException("Unknown InvoiceSource: $value")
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
                _value().asString().orElseThrow { OrbInvalidDataException("Value is not a String") }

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
            fun validate(): InvoiceSource = apply {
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

                return other is InvoiceSource && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * User specified key-value pairs for the resource. If not present, this defaults to an
         * empty dictionary. Individual keys can be removed by setting the value to `null`, and the
         * entire metadata mapping can be cleared by setting `metadata` to `null`.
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
             * @throws OrbInvalidDataException if any value type in this object doesn't match its
             *   expected type.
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
                additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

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

        class PaymentAttempt
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val amount: JsonField<String>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val paymentProvider: JsonField<PaymentProvider>,
            private val paymentProviderId: JsonField<String>,
            private val receiptPdf: JsonField<String>,
            private val succeeded: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("amount")
                @ExcludeMissing
                amount: JsonField<String> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("payment_provider")
                @ExcludeMissing
                paymentProvider: JsonField<PaymentProvider> = JsonMissing.of(),
                @JsonProperty("payment_provider_id")
                @ExcludeMissing
                paymentProviderId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("receipt_pdf")
                @ExcludeMissing
                receiptPdf: JsonField<String> = JsonMissing.of(),
                @JsonProperty("succeeded")
                @ExcludeMissing
                succeeded: JsonField<Boolean> = JsonMissing.of(),
            ) : this(
                id,
                amount,
                createdAt,
                paymentProvider,
                paymentProviderId,
                receiptPdf,
                succeeded,
                mutableMapOf(),
            )

            /**
             * The ID of the payment attempt.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun id(): String = id.getRequired("id")

            /**
             * The amount of the payment attempt.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun amount(): String = amount.getRequired("amount")

            /**
             * The time at which the payment attempt was created.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

            /**
             * The payment provider that attempted to collect the payment.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun paymentProvider(): Optional<PaymentProvider> =
                paymentProvider.getOptional("payment_provider")

            /**
             * The ID of the payment attempt in the payment provider.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun paymentProviderId(): Optional<String> =
                paymentProviderId.getOptional("payment_provider_id")

            /**
             * URL to the downloadable PDF version of the receipt. This field will be `null` for
             * payment attempts that did not succeed.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun receiptPdf(): Optional<String> = receiptPdf.getOptional("receipt_pdf")

            /**
             * Whether the payment attempt succeeded.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun succeeded(): Boolean = succeeded.getRequired("succeeded")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [amount].
             *
             * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<String> = amount

            /**
             * Returns the raw JSON value of [createdAt].
             *
             * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("created_at")
            @ExcludeMissing
            fun _createdAt(): JsonField<OffsetDateTime> = createdAt

            /**
             * Returns the raw JSON value of [paymentProvider].
             *
             * Unlike [paymentProvider], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payment_provider")
            @ExcludeMissing
            fun _paymentProvider(): JsonField<PaymentProvider> = paymentProvider

            /**
             * Returns the raw JSON value of [paymentProviderId].
             *
             * Unlike [paymentProviderId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payment_provider_id")
            @ExcludeMissing
            fun _paymentProviderId(): JsonField<String> = paymentProviderId

            /**
             * Returns the raw JSON value of [receiptPdf].
             *
             * Unlike [receiptPdf], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("receipt_pdf")
            @ExcludeMissing
            fun _receiptPdf(): JsonField<String> = receiptPdf

            /**
             * Returns the raw JSON value of [succeeded].
             *
             * Unlike [succeeded], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("succeeded")
            @ExcludeMissing
            fun _succeeded(): JsonField<Boolean> = succeeded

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
                 * Returns a mutable builder for constructing an instance of [PaymentAttempt].
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .amount()
                 * .createdAt()
                 * .paymentProvider()
                 * .paymentProviderId()
                 * .receiptPdf()
                 * .succeeded()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [PaymentAttempt]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var amount: JsonField<String>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var paymentProvider: JsonField<PaymentProvider>? = null
                private var paymentProviderId: JsonField<String>? = null
                private var receiptPdf: JsonField<String>? = null
                private var succeeded: JsonField<Boolean>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(paymentAttempt: PaymentAttempt) = apply {
                    id = paymentAttempt.id
                    amount = paymentAttempt.amount
                    createdAt = paymentAttempt.createdAt
                    paymentProvider = paymentAttempt.paymentProvider
                    paymentProviderId = paymentAttempt.paymentProviderId
                    receiptPdf = paymentAttempt.receiptPdf
                    succeeded = paymentAttempt.succeeded
                    additionalProperties = paymentAttempt.additionalProperties.toMutableMap()
                }

                /** The ID of the payment attempt. */
                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                /** The amount of the payment attempt. */
                fun amount(amount: String) = amount(JsonField.of(amount))

                /**
                 * Sets [Builder.amount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amount] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amount(amount: JsonField<String>) = apply { this.amount = amount }

                /** The time at which the payment attempt was created. */
                fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

                /**
                 * Sets [Builder.createdAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                    this.createdAt = createdAt
                }

                /** The payment provider that attempted to collect the payment. */
                fun paymentProvider(paymentProvider: PaymentProvider?) =
                    paymentProvider(JsonField.ofNullable(paymentProvider))

                /**
                 * Alias for calling [Builder.paymentProvider] with `paymentProvider.orElse(null)`.
                 */
                fun paymentProvider(paymentProvider: Optional<PaymentProvider>) =
                    paymentProvider(paymentProvider.getOrNull())

                /**
                 * Sets [Builder.paymentProvider] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentProvider] with a well-typed
                 * [PaymentProvider] value instead. This method is primarily for setting the field
                 * to an undocumented or not yet supported value.
                 */
                fun paymentProvider(paymentProvider: JsonField<PaymentProvider>) = apply {
                    this.paymentProvider = paymentProvider
                }

                /** The ID of the payment attempt in the payment provider. */
                fun paymentProviderId(paymentProviderId: String?) =
                    paymentProviderId(JsonField.ofNullable(paymentProviderId))

                /**
                 * Alias for calling [Builder.paymentProviderId] with
                 * `paymentProviderId.orElse(null)`.
                 */
                fun paymentProviderId(paymentProviderId: Optional<String>) =
                    paymentProviderId(paymentProviderId.getOrNull())

                /**
                 * Sets [Builder.paymentProviderId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentProviderId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun paymentProviderId(paymentProviderId: JsonField<String>) = apply {
                    this.paymentProviderId = paymentProviderId
                }

                /**
                 * URL to the downloadable PDF version of the receipt. This field will be `null` for
                 * payment attempts that did not succeed.
                 */
                fun receiptPdf(receiptPdf: String?) = receiptPdf(JsonField.ofNullable(receiptPdf))

                /** Alias for calling [Builder.receiptPdf] with `receiptPdf.orElse(null)`. */
                fun receiptPdf(receiptPdf: Optional<String>) = receiptPdf(receiptPdf.getOrNull())

                /**
                 * Sets [Builder.receiptPdf] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.receiptPdf] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun receiptPdf(receiptPdf: JsonField<String>) = apply {
                    this.receiptPdf = receiptPdf
                }

                /** Whether the payment attempt succeeded. */
                fun succeeded(succeeded: Boolean) = succeeded(JsonField.of(succeeded))

                /**
                 * Sets [Builder.succeeded] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.succeeded] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun succeeded(succeeded: JsonField<Boolean>) = apply { this.succeeded = succeeded }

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
                 * Returns an immutable instance of [PaymentAttempt].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .amount()
                 * .createdAt()
                 * .paymentProvider()
                 * .paymentProviderId()
                 * .receiptPdf()
                 * .succeeded()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): PaymentAttempt =
                    PaymentAttempt(
                        checkRequired("id", id),
                        checkRequired("amount", amount),
                        checkRequired("createdAt", createdAt),
                        checkRequired("paymentProvider", paymentProvider),
                        checkRequired("paymentProviderId", paymentProviderId),
                        checkRequired("receiptPdf", receiptPdf),
                        checkRequired("succeeded", succeeded),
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
            fun validate(): PaymentAttempt = apply {
                if (validated) {
                    return@apply
                }

                id()
                amount()
                createdAt()
                paymentProvider().ifPresent { it.validate() }
                paymentProviderId()
                receiptPdf()
                succeeded()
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
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (amount.asKnown().isPresent) 1 else 0) +
                    (if (createdAt.asKnown().isPresent) 1 else 0) +
                    (paymentProvider.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (paymentProviderId.asKnown().isPresent) 1 else 0) +
                    (if (receiptPdf.asKnown().isPresent) 1 else 0) +
                    (if (succeeded.asKnown().isPresent) 1 else 0)

            /** The payment provider that attempted to collect the payment. */
            class PaymentProvider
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

                    @JvmField val STRIPE = of("stripe")

                    @JvmField val ADYEN = of("adyen")

                    @JvmStatic fun of(value: String) = PaymentProvider(JsonField.of(value))
                }

                /** An enum containing [PaymentProvider]'s known values. */
                enum class Known {
                    STRIPE,
                    ADYEN,
                }

                /**
                 * An enum containing [PaymentProvider]'s known values, as well as an [_UNKNOWN]
                 * member.
                 *
                 * An instance of [PaymentProvider] can contain an unknown value in a couple of
                 * cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    STRIPE,
                    ADYEN,
                    /**
                     * An enum member indicating that [PaymentProvider] was instantiated with an
                     * unknown value.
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
                        STRIPE -> Value.STRIPE
                        ADYEN -> Value.ADYEN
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
                        STRIPE -> Known.STRIPE
                        ADYEN -> Known.ADYEN
                        else -> throw OrbInvalidDataException("Unknown PaymentProvider: $value")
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
                fun validate(): PaymentProvider = apply {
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

                    return other is PaymentProvider && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is PaymentAttempt &&
                    id == other.id &&
                    amount == other.amount &&
                    createdAt == other.createdAt &&
                    paymentProvider == other.paymentProvider &&
                    paymentProviderId == other.paymentProviderId &&
                    receiptPdf == other.receiptPdf &&
                    succeeded == other.succeeded &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    amount,
                    createdAt,
                    paymentProvider,
                    paymentProviderId,
                    receiptPdf,
                    succeeded,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "PaymentAttempt{id=$id, amount=$amount, createdAt=$createdAt, paymentProvider=$paymentProvider, paymentProviderId=$paymentProviderId, receiptPdf=$receiptPdf, succeeded=$succeeded, additionalProperties=$additionalProperties}"
        }

        class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ISSUED = of("issued")

                @JvmField val PAID = of("paid")

                @JvmField val SYNCED = of("synced")

                @JvmField val VOID = of("void")

                @JvmField val DRAFT = of("draft")

                @JvmStatic fun of(value: String) = Status(JsonField.of(value))
            }

            /** An enum containing [Status]'s known values. */
            enum class Known {
                ISSUED,
                PAID,
                SYNCED,
                VOID,
                DRAFT,
            }

            /**
             * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Status] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ISSUED,
                PAID,
                SYNCED,
                VOID,
                DRAFT,
                /**
                 * An enum member indicating that [Status] was instantiated with an unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ISSUED -> Value.ISSUED
                    PAID -> Value.PAID
                    SYNCED -> Value.SYNCED
                    VOID -> Value.VOID
                    DRAFT -> Value.DRAFT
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
                    ISSUED -> Known.ISSUED
                    PAID -> Known.PAID
                    SYNCED -> Known.SYNCED
                    VOID -> Known.VOID
                    DRAFT -> Known.DRAFT
                    else -> throw OrbInvalidDataException("Unknown Status: $value")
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
                _value().asString().orElseThrow { OrbInvalidDataException("Value is not a String") }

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
            fun validate(): Status = apply {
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

                return other is Status && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Invoice &&
                id == other.id &&
                amountDue == other.amountDue &&
                autoCollection == other.autoCollection &&
                billingAddress == other.billingAddress &&
                billingEntityId == other.billingEntityId &&
                createdAt == other.createdAt &&
                creditNotes == other.creditNotes &&
                currency == other.currency &&
                customer == other.customer &&
                customerBalanceTransactions == other.customerBalanceTransactions &&
                customerTaxId == other.customerTaxId &&
                customerTaxIds == other.customerTaxIds &&
                dueDate == other.dueDate &&
                eligibleToIssueAt == other.eligibleToIssueAt &&
                hostedInvoiceUrl == other.hostedInvoiceUrl &&
                invoiceDate == other.invoiceDate &&
                invoiceNumber == other.invoiceNumber &&
                invoicePdf == other.invoicePdf &&
                invoiceSource == other.invoiceSource &&
                issueFailedAt == other.issueFailedAt &&
                issuedAt == other.issuedAt &&
                memo == other.memo &&
                metadata == other.metadata &&
                paidAt == other.paidAt &&
                paymentAttempts == other.paymentAttempts &&
                paymentFailedAt == other.paymentFailedAt &&
                paymentReceivedAt == other.paymentReceivedAt &&
                paymentStartedAt == other.paymentStartedAt &&
                scheduledIssueAt == other.scheduledIssueAt &&
                servicePeriodEnd == other.servicePeriodEnd &&
                servicePeriodStart == other.servicePeriodStart &&
                shippingAddress == other.shippingAddress &&
                status == other.status &&
                subscription == other.subscription &&
                syncFailedAt == other.syncFailedAt &&
                total == other.total &&
                voidedAt == other.voidedAt &&
                willAutoIssue == other.willAutoIssue &&
                taxDate == other.taxDate &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                amountDue,
                autoCollection,
                billingAddress,
                billingEntityId,
                createdAt,
                creditNotes,
                currency,
                customer,
                customerBalanceTransactions,
                customerTaxId,
                customerTaxIds,
                dueDate,
                eligibleToIssueAt,
                hostedInvoiceUrl,
                invoiceDate,
                invoiceNumber,
                invoicePdf,
                invoiceSource,
                issueFailedAt,
                issuedAt,
                memo,
                metadata,
                paidAt,
                paymentAttempts,
                paymentFailedAt,
                paymentReceivedAt,
                paymentStartedAt,
                scheduledIssueAt,
                servicePeriodEnd,
                servicePeriodStart,
                shippingAddress,
                status,
                subscription,
                syncFailedAt,
                total,
                voidedAt,
                willAutoIssue,
                taxDate,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Invoice{id=$id, amountDue=$amountDue, autoCollection=$autoCollection, billingAddress=$billingAddress, billingEntityId=$billingEntityId, createdAt=$createdAt, creditNotes=$creditNotes, currency=$currency, customer=$customer, customerBalanceTransactions=$customerBalanceTransactions, customerTaxId=$customerTaxId, customerTaxIds=$customerTaxIds, dueDate=$dueDate, eligibleToIssueAt=$eligibleToIssueAt, hostedInvoiceUrl=$hostedInvoiceUrl, invoiceDate=$invoiceDate, invoiceNumber=$invoiceNumber, invoicePdf=$invoicePdf, invoiceSource=$invoiceSource, issueFailedAt=$issueFailedAt, issuedAt=$issuedAt, memo=$memo, metadata=$metadata, paidAt=$paidAt, paymentAttempts=$paymentAttempts, paymentFailedAt=$paymentFailedAt, paymentReceivedAt=$paymentReceivedAt, paymentStartedAt=$paymentStartedAt, scheduledIssueAt=$scheduledIssueAt, servicePeriodEnd=$servicePeriodEnd, servicePeriodStart=$servicePeriodStart, shippingAddress=$shippingAddress, status=$status, subscription=$subscription, syncFailedAt=$syncFailedAt, total=$total, voidedAt=$voidedAt, willAutoIssue=$willAutoIssue, taxDate=$taxDate, additionalProperties=$additionalProperties}"
    }

    /** The serialization style this payload was rendered in, as configured on the endpoint. */
    class PayloadStyle @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val EXPANDED = of("expanded")

            @JvmField val STANDARD = of("standard")

            @JvmStatic fun of(value: String) = PayloadStyle(JsonField.of(value))
        }

        /** An enum containing [PayloadStyle]'s known values. */
        enum class Known {
            EXPANDED,
            STANDARD,
        }

        /**
         * An enum containing [PayloadStyle]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [PayloadStyle] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            EXPANDED,
            STANDARD,
            /**
             * An enum member indicating that [PayloadStyle] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                EXPANDED -> Value.EXPANDED
                STANDARD -> Value.STANDARD
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws OrbInvalidDataException if this class instance's value is a not a known member.
         */
        fun known(): Known =
            when (this) {
                EXPANDED -> Known.EXPANDED
                STANDARD -> Known.STANDARD
                else -> throw OrbInvalidDataException("Unknown PayloadStyle: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws OrbInvalidDataException if this class instance's value does not have the expected
         *   primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { OrbInvalidDataException("Value is not a String") }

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
        fun validate(): PayloadStyle = apply {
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

            return other is PayloadStyle && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class Properties
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val previousAttributes: JsonField<PreviousAttributes>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("previous_attributes")
            @ExcludeMissing
            previousAttributes: JsonField<PreviousAttributes> = JsonMissing.of()
        ) : this(previousAttributes, mutableMapOf())

        /**
         * `due_date` is an ISO-8601 string rather than a datetime: the untyped message called
         * `.isoformat()` on it, so it keeps microseconds where the webhook JSON provider would have
         * truncated them.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun previousAttributes(): PreviousAttributes =
            previousAttributes.getRequired("previous_attributes")

        /**
         * Returns the raw JSON value of [previousAttributes].
         *
         * Unlike [previousAttributes], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("previous_attributes")
        @ExcludeMissing
        fun _previousAttributes(): JsonField<PreviousAttributes> = previousAttributes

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
             * Returns a mutable builder for constructing an instance of [Properties].
             *
             * The following fields are required:
             * ```java
             * .previousAttributes()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Properties]. */
        class Builder internal constructor() {

            private var previousAttributes: JsonField<PreviousAttributes>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(properties: Properties) = apply {
                previousAttributes = properties.previousAttributes
                additionalProperties = properties.additionalProperties.toMutableMap()
            }

            /**
             * `due_date` is an ISO-8601 string rather than a datetime: the untyped message called
             * `.isoformat()` on it, so it keeps microseconds where the webhook JSON provider would
             * have truncated them.
             */
            fun previousAttributes(previousAttributes: PreviousAttributes) =
                previousAttributes(JsonField.of(previousAttributes))

            /**
             * Sets [Builder.previousAttributes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.previousAttributes] with a well-typed
             * [PreviousAttributes] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun previousAttributes(previousAttributes: JsonField<PreviousAttributes>) = apply {
                this.previousAttributes = previousAttributes
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Properties].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .previousAttributes()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Properties =
                Properties(
                    checkRequired("previousAttributes", previousAttributes),
                    additionalProperties.toMutableMap(),
                )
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
        fun validate(): Properties = apply {
            if (validated) {
                return@apply
            }

            previousAttributes().validate()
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
        internal fun validity(): Int = (previousAttributes.asKnown().getOrNull()?.validity() ?: 0)

        /**
         * `due_date` is an ISO-8601 string rather than a datetime: the untyped message called
         * `.isoformat()` on it, so it keeps microseconds where the webhook JSON provider would have
         * truncated them.
         */
        class PreviousAttributes
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val amountDue: JsonField<String>,
            private val discounts: JsonField<List<InvoiceLevelDiscount>>,
            private val dueDate: JsonField<String>,
            private val lineItems: JsonField<List<LineItem>>,
            private val maximum: JsonField<Maximum>,
            private val metadata: JsonField<Metadata>,
            private val minimum: JsonField<Minimum>,
            private val netTerms: JsonField<Long>,
            private val subtotal: JsonField<String>,
            private val total: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("amount_due")
                @ExcludeMissing
                amountDue: JsonField<String> = JsonMissing.of(),
                @JsonProperty("discounts")
                @ExcludeMissing
                discounts: JsonField<List<InvoiceLevelDiscount>> = JsonMissing.of(),
                @JsonProperty("due_date")
                @ExcludeMissing
                dueDate: JsonField<String> = JsonMissing.of(),
                @JsonProperty("line_items")
                @ExcludeMissing
                lineItems: JsonField<List<LineItem>> = JsonMissing.of(),
                @JsonProperty("maximum")
                @ExcludeMissing
                maximum: JsonField<Maximum> = JsonMissing.of(),
                @JsonProperty("metadata")
                @ExcludeMissing
                metadata: JsonField<Metadata> = JsonMissing.of(),
                @JsonProperty("minimum")
                @ExcludeMissing
                minimum: JsonField<Minimum> = JsonMissing.of(),
                @JsonProperty("net_terms")
                @ExcludeMissing
                netTerms: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("subtotal")
                @ExcludeMissing
                subtotal: JsonField<String> = JsonMissing.of(),
                @JsonProperty("total") @ExcludeMissing total: JsonField<String> = JsonMissing.of(),
            ) : this(
                amountDue,
                discounts,
                dueDate,
                lineItems,
                maximum,
                metadata,
                minimum,
                netTerms,
                subtotal,
                total,
                mutableMapOf(),
            )

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun amountDue(): Optional<String> = amountDue.getOptional("amount_due")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun discounts(): Optional<List<InvoiceLevelDiscount>> =
                discounts.getOptional("discounts")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun dueDate(): Optional<String> = dueDate.getOptional("due_date")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun lineItems(): Optional<List<LineItem>> = lineItems.getOptional("line_items")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun maximum(): Optional<Maximum> = maximum.getOptional("maximum")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun minimum(): Optional<Minimum> = minimum.getOptional("minimum")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun netTerms(): Optional<Long> = netTerms.getOptional("net_terms")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun subtotal(): Optional<String> = subtotal.getOptional("subtotal")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun total(): Optional<String> = total.getOptional("total")

            /**
             * Returns the raw JSON value of [amountDue].
             *
             * Unlike [amountDue], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("amount_due")
            @ExcludeMissing
            fun _amountDue(): JsonField<String> = amountDue

            /**
             * Returns the raw JSON value of [discounts].
             *
             * Unlike [discounts], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("discounts")
            @ExcludeMissing
            fun _discounts(): JsonField<List<InvoiceLevelDiscount>> = discounts

            /**
             * Returns the raw JSON value of [dueDate].
             *
             * Unlike [dueDate], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("due_date") @ExcludeMissing fun _dueDate(): JsonField<String> = dueDate

            /**
             * Returns the raw JSON value of [lineItems].
             *
             * Unlike [lineItems], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("line_items")
            @ExcludeMissing
            fun _lineItems(): JsonField<List<LineItem>> = lineItems

            /**
             * Returns the raw JSON value of [maximum].
             *
             * Unlike [maximum], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("maximum") @ExcludeMissing fun _maximum(): JsonField<Maximum> = maximum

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
             * Returns the raw JSON value of [minimum].
             *
             * Unlike [minimum], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("minimum") @ExcludeMissing fun _minimum(): JsonField<Minimum> = minimum

            /**
             * Returns the raw JSON value of [netTerms].
             *
             * Unlike [netTerms], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("net_terms") @ExcludeMissing fun _netTerms(): JsonField<Long> = netTerms

            /**
             * Returns the raw JSON value of [subtotal].
             *
             * Unlike [subtotal], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("subtotal") @ExcludeMissing fun _subtotal(): JsonField<String> = subtotal

            /**
             * Returns the raw JSON value of [total].
             *
             * Unlike [total], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("total") @ExcludeMissing fun _total(): JsonField<String> = total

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
                 * Returns a mutable builder for constructing an instance of [PreviousAttributes].
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [PreviousAttributes]. */
            class Builder internal constructor() {

                private var amountDue: JsonField<String> = JsonMissing.of()
                private var discounts: JsonField<MutableList<InvoiceLevelDiscount>>? = null
                private var dueDate: JsonField<String> = JsonMissing.of()
                private var lineItems: JsonField<MutableList<LineItem>>? = null
                private var maximum: JsonField<Maximum> = JsonMissing.of()
                private var metadata: JsonField<Metadata> = JsonMissing.of()
                private var minimum: JsonField<Minimum> = JsonMissing.of()
                private var netTerms: JsonField<Long> = JsonMissing.of()
                private var subtotal: JsonField<String> = JsonMissing.of()
                private var total: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(previousAttributes: PreviousAttributes) = apply {
                    amountDue = previousAttributes.amountDue
                    discounts = previousAttributes.discounts.map { it.toMutableList() }
                    dueDate = previousAttributes.dueDate
                    lineItems = previousAttributes.lineItems.map { it.toMutableList() }
                    maximum = previousAttributes.maximum
                    metadata = previousAttributes.metadata
                    minimum = previousAttributes.minimum
                    netTerms = previousAttributes.netTerms
                    subtotal = previousAttributes.subtotal
                    total = previousAttributes.total
                    additionalProperties = previousAttributes.additionalProperties.toMutableMap()
                }

                fun amountDue(amountDue: String?) = amountDue(JsonField.ofNullable(amountDue))

                /** Alias for calling [Builder.amountDue] with `amountDue.orElse(null)`. */
                fun amountDue(amountDue: Optional<String>) = amountDue(amountDue.getOrNull())

                /**
                 * Sets [Builder.amountDue] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amountDue] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amountDue(amountDue: JsonField<String>) = apply { this.amountDue = amountDue }

                fun discounts(discounts: List<InvoiceLevelDiscount>?) =
                    discounts(JsonField.ofNullable(discounts))

                /** Alias for calling [Builder.discounts] with `discounts.orElse(null)`. */
                fun discounts(discounts: Optional<List<InvoiceLevelDiscount>>) =
                    discounts(discounts.getOrNull())

                /**
                 * Sets [Builder.discounts] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.discounts] with a well-typed
                 * `List<InvoiceLevelDiscount>` value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun discounts(discounts: JsonField<List<InvoiceLevelDiscount>>) = apply {
                    this.discounts = discounts.map { it.toMutableList() }
                }

                /**
                 * Adds a single [InvoiceLevelDiscount] to [discounts].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addDiscount(discount: InvoiceLevelDiscount) = apply {
                    discounts =
                        (discounts ?: JsonField.of(mutableListOf())).also {
                            checkKnown("discounts", it).add(discount)
                        }
                }

                /**
                 * Alias for calling [addDiscount] with
                 * `InvoiceLevelDiscount.ofPercentage(percentage)`.
                 */
                fun addDiscount(percentage: PercentageDiscount) =
                    addDiscount(InvoiceLevelDiscount.ofPercentage(percentage))

                /**
                 * Alias for calling [addDiscount] with the following:
                 * ```java
                 * PercentageDiscount.builder()
                 *     .discountType(PercentageDiscount.DiscountType.PERCENTAGE)
                 *     .percentageDiscount(percentageDiscount)
                 *     .build()
                 * ```
                 */
                fun addPercentageDiscount(percentageDiscount: Double) =
                    addDiscount(
                        PercentageDiscount.builder()
                            .discountType(PercentageDiscount.DiscountType.PERCENTAGE)
                            .percentageDiscount(percentageDiscount)
                            .build()
                    )

                /** Alias for calling [addDiscount] with `InvoiceLevelDiscount.ofAmount(amount)`. */
                fun addDiscount(amount: AmountDiscount) =
                    addDiscount(InvoiceLevelDiscount.ofAmount(amount))

                /**
                 * Alias for calling [addDiscount] with the following:
                 * ```java
                 * AmountDiscount.builder()
                 *     .discountType(AmountDiscount.DiscountType.AMOUNT)
                 *     .amountDiscount(amountDiscount)
                 *     .build()
                 * ```
                 */
                fun addAmountDiscount(amountDiscount: String) =
                    addDiscount(
                        AmountDiscount.builder()
                            .discountType(AmountDiscount.DiscountType.AMOUNT)
                            .amountDiscount(amountDiscount)
                            .build()
                    )

                /** Alias for calling [addDiscount] with `InvoiceLevelDiscount.ofTrial(trial)`. */
                fun addDiscount(trial: TrialDiscount) =
                    addDiscount(InvoiceLevelDiscount.ofTrial(trial))

                /**
                 * Alias for calling [addDiscount] with
                 * `InvoiceLevelDiscount.ofTieredPercentage(tieredPercentage)`.
                 */
                fun addDiscount(tieredPercentage: InvoiceLevelDiscount.TieredPercentage) =
                    addDiscount(InvoiceLevelDiscount.ofTieredPercentage(tieredPercentage))

                /**
                 * Alias for calling [addDiscount] with the following:
                 * ```java
                 * InvoiceLevelDiscount.TieredPercentage.builder()
                 *     .tiers(tiers)
                 *     .build()
                 * ```
                 */
                fun addTieredPercentageDiscount(
                    tiers: List<InvoiceLevelDiscount.TieredPercentage.Tier>
                ) =
                    addDiscount(
                        InvoiceLevelDiscount.TieredPercentage.builder().tiers(tiers).build()
                    )

                fun dueDate(dueDate: String?) = dueDate(JsonField.ofNullable(dueDate))

                /** Alias for calling [Builder.dueDate] with `dueDate.orElse(null)`. */
                fun dueDate(dueDate: Optional<String>) = dueDate(dueDate.getOrNull())

                /**
                 * Sets [Builder.dueDate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.dueDate] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun dueDate(dueDate: JsonField<String>) = apply { this.dueDate = dueDate }

                fun lineItems(lineItems: List<LineItem>?) =
                    lineItems(JsonField.ofNullable(lineItems))

                /** Alias for calling [Builder.lineItems] with `lineItems.orElse(null)`. */
                fun lineItems(lineItems: Optional<List<LineItem>>) =
                    lineItems(lineItems.getOrNull())

                /**
                 * Sets [Builder.lineItems] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.lineItems] with a well-typed `List<LineItem>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun lineItems(lineItems: JsonField<List<LineItem>>) = apply {
                    this.lineItems = lineItems.map { it.toMutableList() }
                }

                /**
                 * Adds a single [LineItem] to [lineItems].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addLineItem(lineItem: LineItem) = apply {
                    lineItems =
                        (lineItems ?: JsonField.of(mutableListOf())).also {
                            checkKnown("lineItems", it).add(lineItem)
                        }
                }

                fun maximum(maximum: Maximum?) = maximum(JsonField.ofNullable(maximum))

                /** Alias for calling [Builder.maximum] with `maximum.orElse(null)`. */
                fun maximum(maximum: Optional<Maximum>) = maximum(maximum.getOrNull())

                /**
                 * Sets [Builder.maximum] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.maximum] with a well-typed [Maximum] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun maximum(maximum: JsonField<Maximum>) = apply { this.maximum = maximum }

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

                fun minimum(minimum: Minimum?) = minimum(JsonField.ofNullable(minimum))

                /** Alias for calling [Builder.minimum] with `minimum.orElse(null)`. */
                fun minimum(minimum: Optional<Minimum>) = minimum(minimum.getOrNull())

                /**
                 * Sets [Builder.minimum] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.minimum] with a well-typed [Minimum] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun minimum(minimum: JsonField<Minimum>) = apply { this.minimum = minimum }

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
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun netTerms(netTerms: JsonField<Long>) = apply { this.netTerms = netTerms }

                fun subtotal(subtotal: String?) = subtotal(JsonField.ofNullable(subtotal))

                /** Alias for calling [Builder.subtotal] with `subtotal.orElse(null)`. */
                fun subtotal(subtotal: Optional<String>) = subtotal(subtotal.getOrNull())

                /**
                 * Sets [Builder.subtotal] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subtotal] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun subtotal(subtotal: JsonField<String>) = apply { this.subtotal = subtotal }

                fun total(total: String?) = total(JsonField.ofNullable(total))

                /** Alias for calling [Builder.total] with `total.orElse(null)`. */
                fun total(total: Optional<String>) = total(total.getOrNull())

                /**
                 * Sets [Builder.total] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.total] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun total(total: JsonField<String>) = apply { this.total = total }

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
                 * Returns an immutable instance of [PreviousAttributes].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): PreviousAttributes =
                    PreviousAttributes(
                        amountDue,
                        (discounts ?: JsonMissing.of()).map { it.toImmutable() },
                        dueDate,
                        (lineItems ?: JsonMissing.of()).map { it.toImmutable() },
                        maximum,
                        metadata,
                        minimum,
                        netTerms,
                        subtotal,
                        total,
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
            fun validate(): PreviousAttributes = apply {
                if (validated) {
                    return@apply
                }

                amountDue()
                discounts().ifPresent { it.forEach { it.validate() } }
                dueDate()
                lineItems().ifPresent { it.forEach { it.validate() } }
                maximum().ifPresent { it.validate() }
                metadata().ifPresent { it.validate() }
                minimum().ifPresent { it.validate() }
                netTerms()
                subtotal()
                total()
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
                (if (amountDue.asKnown().isPresent) 1 else 0) +
                    (discounts.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (dueDate.asKnown().isPresent) 1 else 0) +
                    (lineItems.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                    (maximum.asKnown().getOrNull()?.validity() ?: 0) +
                    (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                    (minimum.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (netTerms.asKnown().isPresent) 1 else 0) +
                    (if (subtotal.asKnown().isPresent) 1 else 0) +
                    (if (total.asKnown().isPresent) 1 else 0)

            class LineItem
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val id: JsonField<String>,
                private val adjustedSubtotal: JsonField<String>,
                private val adjustments: JsonField<List<Adjustment>>,
                private val amount: JsonField<String>,
                private val creditsApplied: JsonField<String>,
                private val endDate: JsonField<OffsetDateTime>,
                private val filter: JsonField<String>,
                private val grouping: JsonField<String>,
                private val name: JsonField<String>,
                private val partiallyInvoicedAmount: JsonField<String>,
                private val price: JsonField<Price>,
                private val quantity: JsonField<Double>,
                private val startDate: JsonField<OffsetDateTime>,
                private val subLineItems: JsonField<List<SubLineItem>>,
                private val subtotal: JsonField<String>,
                private val taxAmounts: JsonField<List<TaxAmount>>,
                private val usageCustomerIds: JsonField<List<String>>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("adjusted_subtotal")
                    @ExcludeMissing
                    adjustedSubtotal: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("adjustments")
                    @ExcludeMissing
                    adjustments: JsonField<List<Adjustment>> = JsonMissing.of(),
                    @JsonProperty("amount")
                    @ExcludeMissing
                    amount: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("credits_applied")
                    @ExcludeMissing
                    creditsApplied: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("end_date")
                    @ExcludeMissing
                    endDate: JsonField<OffsetDateTime> = JsonMissing.of(),
                    @JsonProperty("filter")
                    @ExcludeMissing
                    filter: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("grouping")
                    @ExcludeMissing
                    grouping: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("name")
                    @ExcludeMissing
                    name: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("partially_invoiced_amount")
                    @ExcludeMissing
                    partiallyInvoicedAmount: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("price")
                    @ExcludeMissing
                    price: JsonField<Price> = JsonMissing.of(),
                    @JsonProperty("quantity")
                    @ExcludeMissing
                    quantity: JsonField<Double> = JsonMissing.of(),
                    @JsonProperty("start_date")
                    @ExcludeMissing
                    startDate: JsonField<OffsetDateTime> = JsonMissing.of(),
                    @JsonProperty("sub_line_items")
                    @ExcludeMissing
                    subLineItems: JsonField<List<SubLineItem>> = JsonMissing.of(),
                    @JsonProperty("subtotal")
                    @ExcludeMissing
                    subtotal: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("tax_amounts")
                    @ExcludeMissing
                    taxAmounts: JsonField<List<TaxAmount>> = JsonMissing.of(),
                    @JsonProperty("usage_customer_ids")
                    @ExcludeMissing
                    usageCustomerIds: JsonField<List<String>> = JsonMissing.of(),
                ) : this(
                    id,
                    adjustedSubtotal,
                    adjustments,
                    amount,
                    creditsApplied,
                    endDate,
                    filter,
                    grouping,
                    name,
                    partiallyInvoicedAmount,
                    price,
                    quantity,
                    startDate,
                    subLineItems,
                    subtotal,
                    taxAmounts,
                    usageCustomerIds,
                    mutableMapOf(),
                )

                /**
                 * A unique ID for this line item.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun id(): String = id.getRequired("id")

                /**
                 * The line amount after any adjustments and before overage conversion, credits and
                 * partial invoicing. Unlike `subtotal` and `amount`, this is not rounded to the
                 * currency's precision, so it matches the `adjusted_subtotal` in data exports. To
                 * find the effect of adjustments, use `adjustments` rather than the difference
                 * between `subtotal` and `adjusted_subtotal`. Each adjustment amount is rounded to
                 * the currency's precision, so a sub-cent adjustment can show as zero.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun adjustedSubtotal(): String = adjustedSubtotal.getRequired("adjusted_subtotal")

                /**
                 * All adjustments applied to the line item in the order they were applied based on
                 * invoice calculations (ie. usage discounts -> amount discounts -> percentage
                 * discounts -> minimums -> maximums).
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun adjustments(): List<Adjustment> = adjustments.getRequired("adjustments")

                /**
                 * The final amount for a line item after all adjustments and pre paid credits have
                 * been applied.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun amount(): String = amount.getRequired("amount")

                /**
                 * The number of prepaid credits applied.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun creditsApplied(): String = creditsApplied.getRequired("credits_applied")

                /**
                 * The end date of the range of time applied for this line item's price.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun endDate(): OffsetDateTime = endDate.getRequired("end_date")

                /**
                 * An additional filter that was used to calculate the usage for this line item.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if
                 *   the server responded with an unexpected value).
                 */
                fun filter(): Optional<String> = filter.getOptional("filter")

                /**
                 * [DEPRECATED] For configured prices that are split by a grouping key, this will be
                 * populated with the key and a value. The `amount` and `subtotal` will be the
                 * values for this particular grouping.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if
                 *   the server responded with an unexpected value).
                 */
                fun grouping(): Optional<String> = grouping.getOptional("grouping")

                /**
                 * The name of the price associated with this line item.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun name(): String = name.getRequired("name")

                /**
                 * Any amount applied from a partial invoice
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun partiallyInvoicedAmount(): String =
                    partiallyInvoicedAmount.getRequired("partially_invoiced_amount")

                /**
                 * The Price resource represents a price that can be billed on a subscription,
                 * resulting in a charge on an invoice in the form of an invoice line item. Prices
                 * take a quantity and determine an amount to bill.
                 *
                 * Orb supports a few different pricing models out of the box. Each of these models
                 * is serialized differently in a given Price object. The model_type field
                 * determines the key for the configuration object that is present.
                 *
                 * For more on the types of prices, see
                 * [the core concepts documentation](/core-concepts#plan-and-price)
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun price(): Price = price.getRequired("price")

                /**
                 * Either the fixed fee quantity or the usage during the service period.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun quantity(): Double = quantity.getRequired("quantity")

                /**
                 * The start date of the range of time applied for this line item's price.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun startDate(): OffsetDateTime = startDate.getRequired("start_date")

                /**
                 * For complex pricing structures, the line item can be broken down further in
                 * `sub_line_items`.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun subLineItems(): List<SubLineItem> = subLineItems.getRequired("sub_line_items")

                /**
                 * The line amount before any adjustments, rounded to the invoicing currency's
                 * precision.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun subtotal(): String = subtotal.getRequired("subtotal")

                /**
                 * An array of tax rates and their incurred tax amounts. Empty if no tax integration
                 * is configured.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun taxAmounts(): List<TaxAmount> = taxAmounts.getRequired("tax_amounts")

                /**
                 * A list of customer ids that were used to calculate the usage for this line item.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if
                 *   the server responded with an unexpected value).
                 */
                fun usageCustomerIds(): Optional<List<String>> =
                    usageCustomerIds.getOptional("usage_customer_ids")

                /**
                 * Returns the raw JSON value of [id].
                 *
                 * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

                /**
                 * Returns the raw JSON value of [adjustedSubtotal].
                 *
                 * Unlike [adjustedSubtotal], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("adjusted_subtotal")
                @ExcludeMissing
                fun _adjustedSubtotal(): JsonField<String> = adjustedSubtotal

                /**
                 * Returns the raw JSON value of [adjustments].
                 *
                 * Unlike [adjustments], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("adjustments")
                @ExcludeMissing
                fun _adjustments(): JsonField<List<Adjustment>> = adjustments

                /**
                 * Returns the raw JSON value of [amount].
                 *
                 * Unlike [amount], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<String> = amount

                /**
                 * Returns the raw JSON value of [creditsApplied].
                 *
                 * Unlike [creditsApplied], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("credits_applied")
                @ExcludeMissing
                fun _creditsApplied(): JsonField<String> = creditsApplied

                /**
                 * Returns the raw JSON value of [endDate].
                 *
                 * Unlike [endDate], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("end_date")
                @ExcludeMissing
                fun _endDate(): JsonField<OffsetDateTime> = endDate

                /**
                 * Returns the raw JSON value of [filter].
                 *
                 * Unlike [filter], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("filter") @ExcludeMissing fun _filter(): JsonField<String> = filter

                /**
                 * Returns the raw JSON value of [grouping].
                 *
                 * Unlike [grouping], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("grouping")
                @ExcludeMissing
                fun _grouping(): JsonField<String> = grouping

                /**
                 * Returns the raw JSON value of [name].
                 *
                 * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

                /**
                 * Returns the raw JSON value of [partiallyInvoicedAmount].
                 *
                 * Unlike [partiallyInvoicedAmount], this method doesn't throw if the JSON field has
                 * an unexpected type.
                 */
                @JsonProperty("partially_invoiced_amount")
                @ExcludeMissing
                fun _partiallyInvoicedAmount(): JsonField<String> = partiallyInvoicedAmount

                /**
                 * Returns the raw JSON value of [price].
                 *
                 * Unlike [price], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("price") @ExcludeMissing fun _price(): JsonField<Price> = price

                /**
                 * Returns the raw JSON value of [quantity].
                 *
                 * Unlike [quantity], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("quantity")
                @ExcludeMissing
                fun _quantity(): JsonField<Double> = quantity

                /**
                 * Returns the raw JSON value of [startDate].
                 *
                 * Unlike [startDate], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("start_date")
                @ExcludeMissing
                fun _startDate(): JsonField<OffsetDateTime> = startDate

                /**
                 * Returns the raw JSON value of [subLineItems].
                 *
                 * Unlike [subLineItems], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("sub_line_items")
                @ExcludeMissing
                fun _subLineItems(): JsonField<List<SubLineItem>> = subLineItems

                /**
                 * Returns the raw JSON value of [subtotal].
                 *
                 * Unlike [subtotal], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("subtotal")
                @ExcludeMissing
                fun _subtotal(): JsonField<String> = subtotal

                /**
                 * Returns the raw JSON value of [taxAmounts].
                 *
                 * Unlike [taxAmounts], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("tax_amounts")
                @ExcludeMissing
                fun _taxAmounts(): JsonField<List<TaxAmount>> = taxAmounts

                /**
                 * Returns the raw JSON value of [usageCustomerIds].
                 *
                 * Unlike [usageCustomerIds], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("usage_customer_ids")
                @ExcludeMissing
                fun _usageCustomerIds(): JsonField<List<String>> = usageCustomerIds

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
                     * Returns a mutable builder for constructing an instance of [LineItem].
                     *
                     * The following fields are required:
                     * ```java
                     * .id()
                     * .adjustedSubtotal()
                     * .adjustments()
                     * .amount()
                     * .creditsApplied()
                     * .endDate()
                     * .filter()
                     * .grouping()
                     * .name()
                     * .partiallyInvoicedAmount()
                     * .price()
                     * .quantity()
                     * .startDate()
                     * .subLineItems()
                     * .subtotal()
                     * .taxAmounts()
                     * .usageCustomerIds()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [LineItem]. */
                class Builder internal constructor() {

                    private var id: JsonField<String>? = null
                    private var adjustedSubtotal: JsonField<String>? = null
                    private var adjustments: JsonField<MutableList<Adjustment>>? = null
                    private var amount: JsonField<String>? = null
                    private var creditsApplied: JsonField<String>? = null
                    private var endDate: JsonField<OffsetDateTime>? = null
                    private var filter: JsonField<String>? = null
                    private var grouping: JsonField<String>? = null
                    private var name: JsonField<String>? = null
                    private var partiallyInvoicedAmount: JsonField<String>? = null
                    private var price: JsonField<Price>? = null
                    private var quantity: JsonField<Double>? = null
                    private var startDate: JsonField<OffsetDateTime>? = null
                    private var subLineItems: JsonField<MutableList<SubLineItem>>? = null
                    private var subtotal: JsonField<String>? = null
                    private var taxAmounts: JsonField<MutableList<TaxAmount>>? = null
                    private var usageCustomerIds: JsonField<MutableList<String>>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(lineItem: LineItem) = apply {
                        id = lineItem.id
                        adjustedSubtotal = lineItem.adjustedSubtotal
                        adjustments = lineItem.adjustments.map { it.toMutableList() }
                        amount = lineItem.amount
                        creditsApplied = lineItem.creditsApplied
                        endDate = lineItem.endDate
                        filter = lineItem.filter
                        grouping = lineItem.grouping
                        name = lineItem.name
                        partiallyInvoicedAmount = lineItem.partiallyInvoicedAmount
                        price = lineItem.price
                        quantity = lineItem.quantity
                        startDate = lineItem.startDate
                        subLineItems = lineItem.subLineItems.map { it.toMutableList() }
                        subtotal = lineItem.subtotal
                        taxAmounts = lineItem.taxAmounts.map { it.toMutableList() }
                        usageCustomerIds = lineItem.usageCustomerIds.map { it.toMutableList() }
                        additionalProperties = lineItem.additionalProperties.toMutableMap()
                    }

                    /** A unique ID for this line item. */
                    fun id(id: String) = id(JsonField.of(id))

                    /**
                     * Sets [Builder.id] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.id] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun id(id: JsonField<String>) = apply { this.id = id }

                    /**
                     * The line amount after any adjustments and before overage conversion, credits
                     * and partial invoicing. Unlike `subtotal` and `amount`, this is not rounded to
                     * the currency's precision, so it matches the `adjusted_subtotal` in data
                     * exports. To find the effect of adjustments, use `adjustments` rather than the
                     * difference between `subtotal` and `adjusted_subtotal`. Each adjustment amount
                     * is rounded to the currency's precision, so a sub-cent adjustment can show as
                     * zero.
                     */
                    fun adjustedSubtotal(adjustedSubtotal: String) =
                        adjustedSubtotal(JsonField.of(adjustedSubtotal))

                    /**
                     * Sets [Builder.adjustedSubtotal] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.adjustedSubtotal] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun adjustedSubtotal(adjustedSubtotal: JsonField<String>) = apply {
                        this.adjustedSubtotal = adjustedSubtotal
                    }

                    /**
                     * All adjustments applied to the line item in the order they were applied based
                     * on invoice calculations (ie. usage discounts -> amount discounts ->
                     * percentage discounts -> minimums -> maximums).
                     */
                    fun adjustments(adjustments: List<Adjustment>) =
                        adjustments(JsonField.of(adjustments))

                    /**
                     * Sets [Builder.adjustments] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.adjustments] with a well-typed
                     * `List<Adjustment>` value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun adjustments(adjustments: JsonField<List<Adjustment>>) = apply {
                        this.adjustments = adjustments.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [Adjustment] to [adjustments].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addAdjustment(adjustment: Adjustment) = apply {
                        adjustments =
                            (adjustments ?: JsonField.of(mutableListOf())).also {
                                checkKnown("adjustments", it).add(adjustment)
                            }
                    }

                    /**
                     * Alias for calling [addAdjustment] with
                     * `Adjustment.ofUsageDiscount(usageDiscount)`.
                     */
                    fun addAdjustment(usageDiscount: MonetaryUsageDiscountAdjustment) =
                        addAdjustment(Adjustment.ofUsageDiscount(usageDiscount))

                    /**
                     * Alias for calling [addAdjustment] with
                     * `Adjustment.ofAmountDiscount(amountDiscount)`.
                     */
                    fun addAdjustment(amountDiscount: MonetaryAmountDiscountAdjustment) =
                        addAdjustment(Adjustment.ofAmountDiscount(amountDiscount))

                    /**
                     * Alias for calling [addAdjustment] with
                     * `Adjustment.ofPercentageDiscount(percentageDiscount)`.
                     */
                    fun addAdjustment(percentageDiscount: MonetaryPercentageDiscountAdjustment) =
                        addAdjustment(Adjustment.ofPercentageDiscount(percentageDiscount))

                    /**
                     * Alias for calling [addAdjustment] with
                     * `Adjustment.ofTieredPercentageDiscount(tieredPercentageDiscount)`.
                     */
                    fun addAdjustment(
                        tieredPercentageDiscount: Adjustment.TieredPercentageDiscount
                    ) =
                        addAdjustment(
                            Adjustment.ofTieredPercentageDiscount(tieredPercentageDiscount)
                        )

                    /** Alias for calling [addAdjustment] with `Adjustment.ofMinimum(minimum)`. */
                    fun addAdjustment(minimum: MonetaryMinimumAdjustment) =
                        addAdjustment(Adjustment.ofMinimum(minimum))

                    /** Alias for calling [addAdjustment] with `Adjustment.ofMaximum(maximum)`. */
                    fun addAdjustment(maximum: MonetaryMaximumAdjustment) =
                        addAdjustment(Adjustment.ofMaximum(maximum))

                    /**
                     * The final amount for a line item after all adjustments and pre paid credits
                     * have been applied.
                     */
                    fun amount(amount: String) = amount(JsonField.of(amount))

                    /**
                     * Sets [Builder.amount] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.amount] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun amount(amount: JsonField<String>) = apply { this.amount = amount }

                    /** The number of prepaid credits applied. */
                    fun creditsApplied(creditsApplied: String) =
                        creditsApplied(JsonField.of(creditsApplied))

                    /**
                     * Sets [Builder.creditsApplied] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.creditsApplied] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun creditsApplied(creditsApplied: JsonField<String>) = apply {
                        this.creditsApplied = creditsApplied
                    }

                    /** The end date of the range of time applied for this line item's price. */
                    fun endDate(endDate: OffsetDateTime) = endDate(JsonField.of(endDate))

                    /**
                     * Sets [Builder.endDate] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.endDate] with a well-typed [OffsetDateTime]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun endDate(endDate: JsonField<OffsetDateTime>) = apply {
                        this.endDate = endDate
                    }

                    /**
                     * An additional filter that was used to calculate the usage for this line item.
                     */
                    fun filter(filter: String?) = filter(JsonField.ofNullable(filter))

                    /** Alias for calling [Builder.filter] with `filter.orElse(null)`. */
                    fun filter(filter: Optional<String>) = filter(filter.getOrNull())

                    /**
                     * Sets [Builder.filter] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.filter] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun filter(filter: JsonField<String>) = apply { this.filter = filter }

                    /**
                     * [DEPRECATED] For configured prices that are split by a grouping key, this
                     * will be populated with the key and a value. The `amount` and `subtotal` will
                     * be the values for this particular grouping.
                     */
                    fun grouping(grouping: String?) = grouping(JsonField.ofNullable(grouping))

                    /** Alias for calling [Builder.grouping] with `grouping.orElse(null)`. */
                    fun grouping(grouping: Optional<String>) = grouping(grouping.getOrNull())

                    /**
                     * Sets [Builder.grouping] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.grouping] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun grouping(grouping: JsonField<String>) = apply { this.grouping = grouping }

                    /** The name of the price associated with this line item. */
                    fun name(name: String) = name(JsonField.of(name))

                    /**
                     * Sets [Builder.name] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.name] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun name(name: JsonField<String>) = apply { this.name = name }

                    /** Any amount applied from a partial invoice */
                    fun partiallyInvoicedAmount(partiallyInvoicedAmount: String) =
                        partiallyInvoicedAmount(JsonField.of(partiallyInvoicedAmount))

                    /**
                     * Sets [Builder.partiallyInvoicedAmount] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.partiallyInvoicedAmount] with a well-typed
                     * [String] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun partiallyInvoicedAmount(partiallyInvoicedAmount: JsonField<String>) =
                        apply {
                            this.partiallyInvoicedAmount = partiallyInvoicedAmount
                        }

                    /**
                     * The Price resource represents a price that can be billed on a subscription,
                     * resulting in a charge on an invoice in the form of an invoice line item.
                     * Prices take a quantity and determine an amount to bill.
                     *
                     * Orb supports a few different pricing models out of the box. Each of these
                     * models is serialized differently in a given Price object. The model_type
                     * field determines the key for the configuration object that is present.
                     *
                     * For more on the types of prices, see
                     * [the core concepts documentation](/core-concepts#plan-and-price)
                     */
                    fun price(price: Price) = price(JsonField.of(price))

                    /**
                     * Sets [Builder.price] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.price] with a well-typed [Price] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun price(price: JsonField<Price>) = apply { this.price = price }

                    /** Alias for calling [price] with `Price.ofUnit(unit)`. */
                    fun price(unit: Price.UnitPrice) = price(Price.ofUnit(unit))

                    /** Alias for calling [price] with `Price.ofTiered(tiered)`. */
                    fun price(tiered: Price.Tiered) = price(Price.ofTiered(tiered))

                    /** Alias for calling [price] with `Price.ofBulk(bulk)`. */
                    fun price(bulk: Price.Bulk) = price(Price.ofBulk(bulk))

                    /**
                     * Alias for calling [price] with `Price.ofBulkWithFilters(bulkWithFilters)`.
                     */
                    fun price(bulkWithFilters: Price.BulkWithFilters) =
                        price(Price.ofBulkWithFilters(bulkWithFilters))

                    /** Alias for calling [price] with `Price.ofPackage(package_)`. */
                    fun price(package_: Price.Package) = price(Price.ofPackage(package_))

                    /** Alias for calling [price] with `Price.ofMatrix(matrix)`. */
                    fun price(matrix: Price.Matrix) = price(Price.ofMatrix(matrix))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofThresholdTotalAmount(thresholdTotalAmount)`.
                     */
                    fun price(thresholdTotalAmount: Price.ThresholdTotalAmount) =
                        price(Price.ofThresholdTotalAmount(thresholdTotalAmount))

                    /** Alias for calling [price] with `Price.ofTieredPackage(tieredPackage)`. */
                    fun price(tieredPackage: Price.TieredPackage) =
                        price(Price.ofTieredPackage(tieredPackage))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofTieredWithMinimum(tieredWithMinimum)`.
                     */
                    fun price(tieredWithMinimum: Price.TieredWithMinimum) =
                        price(Price.ofTieredWithMinimum(tieredWithMinimum))

                    /** Alias for calling [price] with `Price.ofGroupedTiered(groupedTiered)`. */
                    fun price(groupedTiered: Price.GroupedTiered) =
                        price(Price.ofGroupedTiered(groupedTiered))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofGroupedTieredMatrix(groupedTieredMatrix)`.
                     */
                    fun price(groupedTieredMatrix: Price.GroupedTieredMatrix) =
                        price(Price.ofGroupedTieredMatrix(groupedTieredMatrix))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofTieredPackageWithMinimum(tieredPackageWithMinimum)`.
                     */
                    fun price(tieredPackageWithMinimum: Price.TieredPackageWithMinimum) =
                        price(Price.ofTieredPackageWithMinimum(tieredPackageWithMinimum))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofPackageWithAllocation(packageWithAllocation)`.
                     */
                    fun price(packageWithAllocation: Price.PackageWithAllocation) =
                        price(Price.ofPackageWithAllocation(packageWithAllocation))

                    /**
                     * Alias for calling [price] with `Price.ofUnitWithPercent(unitWithPercent)`.
                     */
                    fun price(unitWithPercent: Price.UnitWithPercent) =
                        price(Price.ofUnitWithPercent(unitWithPercent))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofMatrixWithAllocation(matrixWithAllocation)`.
                     */
                    fun price(matrixWithAllocation: Price.MatrixWithAllocation) =
                        price(Price.ofMatrixWithAllocation(matrixWithAllocation))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofTieredMatrixWithAllocation(tieredMatrixWithAllocation)`.
                     */
                    fun price(tieredMatrixWithAllocation: Price.TieredMatrixWithAllocation) =
                        price(Price.ofTieredMatrixWithAllocation(tieredMatrixWithAllocation))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofMatrixWithThresholdDiscounts(matrixWithThresholdDiscounts)`.
                     */
                    fun price(matrixWithThresholdDiscounts: Price.MatrixWithThresholdDiscounts) =
                        price(Price.ofMatrixWithThresholdDiscounts(matrixWithThresholdDiscounts))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofTieredWithProration(tieredWithProration)`.
                     */
                    fun price(tieredWithProration: Price.TieredWithProration) =
                        price(Price.ofTieredWithProration(tieredWithProration))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofUnitWithProration(unitWithProration)`.
                     */
                    fun price(unitWithProration: Price.UnitWithProration) =
                        price(Price.ofUnitWithProration(unitWithProration))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofGroupedAllocation(groupedAllocation)`.
                     */
                    fun price(groupedAllocation: Price.GroupedAllocation) =
                        price(Price.ofGroupedAllocation(groupedAllocation))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofBulkWithProration(bulkWithProration)`.
                     */
                    fun price(bulkWithProration: Price.BulkWithProration) =
                        price(Price.ofBulkWithProration(bulkWithProration))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofGroupedWithProratedMinimum(groupedWithProratedMinimum)`.
                     */
                    fun price(groupedWithProratedMinimum: Price.GroupedWithProratedMinimum) =
                        price(Price.ofGroupedWithProratedMinimum(groupedWithProratedMinimum))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofGroupedWithMeteredMinimum(groupedWithMeteredMinimum)`.
                     */
                    fun price(groupedWithMeteredMinimum: Price.GroupedWithMeteredMinimum) =
                        price(Price.ofGroupedWithMeteredMinimum(groupedWithMeteredMinimum))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofGroupedWithMinMaxThresholds(groupedWithMinMaxThresholds)`.
                     */
                    fun price(groupedWithMinMaxThresholds: Price.GroupedWithMinMaxThresholds) =
                        price(Price.ofGroupedWithMinMaxThresholds(groupedWithMinMaxThresholds))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofMatrixWithDisplayName(matrixWithDisplayName)`.
                     */
                    fun price(matrixWithDisplayName: Price.MatrixWithDisplayName) =
                        price(Price.ofMatrixWithDisplayName(matrixWithDisplayName))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofGroupedTieredPackage(groupedTieredPackage)`.
                     */
                    fun price(groupedTieredPackage: Price.GroupedTieredPackage) =
                        price(Price.ofGroupedTieredPackage(groupedTieredPackage))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofMaxGroupTieredPackage(maxGroupTieredPackage)`.
                     */
                    fun price(maxGroupTieredPackage: Price.MaxGroupTieredPackage) =
                        price(Price.ofMaxGroupTieredPackage(maxGroupTieredPackage))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofScalableMatrixWithUnitPricing(scalableMatrixWithUnitPricing)`.
                     */
                    fun price(scalableMatrixWithUnitPricing: Price.ScalableMatrixWithUnitPricing) =
                        price(Price.ofScalableMatrixWithUnitPricing(scalableMatrixWithUnitPricing))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofScalableMatrixWithTieredPricing(scalableMatrixWithTieredPricing)`.
                     */
                    fun price(
                        scalableMatrixWithTieredPricing: Price.ScalableMatrixWithTieredPricing
                    ) =
                        price(
                            Price.ofScalableMatrixWithTieredPricing(scalableMatrixWithTieredPricing)
                        )

                    /**
                     * Alias for calling [price] with
                     * `Price.ofCumulativeGroupedBulk(cumulativeGroupedBulk)`.
                     */
                    fun price(cumulativeGroupedBulk: Price.CumulativeGroupedBulk) =
                        price(Price.ofCumulativeGroupedBulk(cumulativeGroupedBulk))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofCumulativeGroupedAllocation(cumulativeGroupedAllocation)`.
                     */
                    fun price(cumulativeGroupedAllocation: Price.CumulativeGroupedAllocation) =
                        price(Price.ofCumulativeGroupedAllocation(cumulativeGroupedAllocation))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofDailyCreditAllowance(dailyCreditAllowance)`.
                     */
                    fun price(dailyCreditAllowance: Price.DailyCreditAllowance) =
                        price(Price.ofDailyCreditAllowance(dailyCreditAllowance))

                    /**
                     * Alias for calling [price] with `Price.ofMeteredAllowance(meteredAllowance)`.
                     */
                    fun price(meteredAllowance: Price.MeteredAllowance) =
                        price(Price.ofMeteredAllowance(meteredAllowance))

                    /**
                     * Alias for calling [price] with `Price.ofMinimumComposite(minimumComposite)`.
                     */
                    fun price(minimumComposite: Price.MinimumComposite) =
                        price(Price.ofMinimumComposite(minimumComposite))

                    /** Alias for calling [price] with `Price.ofPercent(percent)`. */
                    fun price(percent: Price.Percent) = price(Price.ofPercent(percent))

                    /** Alias for calling [price] with `Price.ofEventOutput(eventOutput)`. */
                    fun price(eventOutput: Price.EventOutput) =
                        price(Price.ofEventOutput(eventOutput))

                    /**
                     * Alias for calling [price] with
                     * `Price.ofUnitWithMultiplier(unitWithMultiplier)`.
                     */
                    fun price(unitWithMultiplier: Price.UnitWithMultiplier) =
                        price(Price.ofUnitWithMultiplier(unitWithMultiplier))

                    /** Either the fixed fee quantity or the usage during the service period. */
                    fun quantity(quantity: Double) = quantity(JsonField.of(quantity))

                    /**
                     * Sets [Builder.quantity] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.quantity] with a well-typed [Double] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun quantity(quantity: JsonField<Double>) = apply { this.quantity = quantity }

                    /** The start date of the range of time applied for this line item's price. */
                    fun startDate(startDate: OffsetDateTime) = startDate(JsonField.of(startDate))

                    /**
                     * Sets [Builder.startDate] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.startDate] with a well-typed
                     * [OffsetDateTime] value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun startDate(startDate: JsonField<OffsetDateTime>) = apply {
                        this.startDate = startDate
                    }

                    /**
                     * For complex pricing structures, the line item can be broken down further in
                     * `sub_line_items`.
                     */
                    fun subLineItems(subLineItems: List<SubLineItem>) =
                        subLineItems(JsonField.of(subLineItems))

                    /**
                     * Sets [Builder.subLineItems] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.subLineItems] with a well-typed
                     * `List<SubLineItem>` value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun subLineItems(subLineItems: JsonField<List<SubLineItem>>) = apply {
                        this.subLineItems = subLineItems.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [SubLineItem] to [subLineItems].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addSubLineItem(subLineItem: SubLineItem) = apply {
                        subLineItems =
                            (subLineItems ?: JsonField.of(mutableListOf())).also {
                                checkKnown("subLineItems", it).add(subLineItem)
                            }
                    }

                    /** Alias for calling [addSubLineItem] with `SubLineItem.ofMatrix(matrix)`. */
                    fun addSubLineItem(matrix: MatrixSubLineItem) =
                        addSubLineItem(SubLineItem.ofMatrix(matrix))

                    /** Alias for calling [addSubLineItem] with `SubLineItem.ofTier(tier)`. */
                    fun addSubLineItem(tier: TierSubLineItem) =
                        addSubLineItem(SubLineItem.ofTier(tier))

                    /** Alias for calling [addSubLineItem] with `SubLineItem.ofNull(null_)`. */
                    fun addSubLineItem(null_: OtherSubLineItem) =
                        addSubLineItem(SubLineItem.ofNull(null_))

                    /**
                     * The line amount before any adjustments, rounded to the invoicing currency's
                     * precision.
                     */
                    fun subtotal(subtotal: String) = subtotal(JsonField.of(subtotal))

                    /**
                     * Sets [Builder.subtotal] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.subtotal] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun subtotal(subtotal: JsonField<String>) = apply { this.subtotal = subtotal }

                    /**
                     * An array of tax rates and their incurred tax amounts. Empty if no tax
                     * integration is configured.
                     */
                    fun taxAmounts(taxAmounts: List<TaxAmount>) =
                        taxAmounts(JsonField.of(taxAmounts))

                    /**
                     * Sets [Builder.taxAmounts] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.taxAmounts] with a well-typed
                     * `List<TaxAmount>` value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun taxAmounts(taxAmounts: JsonField<List<TaxAmount>>) = apply {
                        this.taxAmounts = taxAmounts.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [TaxAmount] to [taxAmounts].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addTaxAmount(taxAmount: TaxAmount) = apply {
                        taxAmounts =
                            (taxAmounts ?: JsonField.of(mutableListOf())).also {
                                checkKnown("taxAmounts", it).add(taxAmount)
                            }
                    }

                    /**
                     * A list of customer ids that were used to calculate the usage for this line
                     * item.
                     */
                    fun usageCustomerIds(usageCustomerIds: List<String>?) =
                        usageCustomerIds(JsonField.ofNullable(usageCustomerIds))

                    /**
                     * Alias for calling [Builder.usageCustomerIds] with
                     * `usageCustomerIds.orElse(null)`.
                     */
                    fun usageCustomerIds(usageCustomerIds: Optional<List<String>>) =
                        usageCustomerIds(usageCustomerIds.getOrNull())

                    /**
                     * Sets [Builder.usageCustomerIds] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.usageCustomerIds] with a well-typed
                     * `List<String>` value instead. This method is primarily for setting the field
                     * to an undocumented or not yet supported value.
                     */
                    fun usageCustomerIds(usageCustomerIds: JsonField<List<String>>) = apply {
                        this.usageCustomerIds = usageCustomerIds.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [String] to [usageCustomerIds].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addUsageCustomerId(usageCustomerId: String) = apply {
                        usageCustomerIds =
                            (usageCustomerIds ?: JsonField.of(mutableListOf())).also {
                                checkKnown("usageCustomerIds", it).add(usageCustomerId)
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
                     * Returns an immutable instance of [LineItem].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .id()
                     * .adjustedSubtotal()
                     * .adjustments()
                     * .amount()
                     * .creditsApplied()
                     * .endDate()
                     * .filter()
                     * .grouping()
                     * .name()
                     * .partiallyInvoicedAmount()
                     * .price()
                     * .quantity()
                     * .startDate()
                     * .subLineItems()
                     * .subtotal()
                     * .taxAmounts()
                     * .usageCustomerIds()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): LineItem =
                        LineItem(
                            checkRequired("id", id),
                            checkRequired("adjustedSubtotal", adjustedSubtotal),
                            checkRequired("adjustments", adjustments).map { it.toImmutable() },
                            checkRequired("amount", amount),
                            checkRequired("creditsApplied", creditsApplied),
                            checkRequired("endDate", endDate),
                            checkRequired("filter", filter),
                            checkRequired("grouping", grouping),
                            checkRequired("name", name),
                            checkRequired("partiallyInvoicedAmount", partiallyInvoicedAmount),
                            checkRequired("price", price),
                            checkRequired("quantity", quantity),
                            checkRequired("startDate", startDate),
                            checkRequired("subLineItems", subLineItems).map { it.toImmutable() },
                            checkRequired("subtotal", subtotal),
                            checkRequired("taxAmounts", taxAmounts).map { it.toImmutable() },
                            checkRequired("usageCustomerIds", usageCustomerIds).map {
                                it.toImmutable()
                            },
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
                fun validate(): LineItem = apply {
                    if (validated) {
                        return@apply
                    }

                    id()
                    adjustedSubtotal()
                    adjustments().forEach { it.validate() }
                    amount()
                    creditsApplied()
                    endDate()
                    filter()
                    grouping()
                    name()
                    partiallyInvoicedAmount()
                    price().validate()
                    quantity()
                    startDate()
                    subLineItems().forEach { it.validate() }
                    subtotal()
                    taxAmounts().forEach { it.validate() }
                    usageCustomerIds()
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
                    (if (id.asKnown().isPresent) 1 else 0) +
                        (if (adjustedSubtotal.asKnown().isPresent) 1 else 0) +
                        (adjustments.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                        (if (amount.asKnown().isPresent) 1 else 0) +
                        (if (creditsApplied.asKnown().isPresent) 1 else 0) +
                        (if (endDate.asKnown().isPresent) 1 else 0) +
                        (if (filter.asKnown().isPresent) 1 else 0) +
                        (if (grouping.asKnown().isPresent) 1 else 0) +
                        (if (name.asKnown().isPresent) 1 else 0) +
                        (if (partiallyInvoicedAmount.asKnown().isPresent) 1 else 0) +
                        (price.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (quantity.asKnown().isPresent) 1 else 0) +
                        (if (startDate.asKnown().isPresent) 1 else 0) +
                        (subLineItems.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                        (if (subtotal.asKnown().isPresent) 1 else 0) +
                        (taxAmounts.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                        (usageCustomerIds.asKnown().getOrNull()?.size ?: 0)

                @JsonDeserialize(using = Adjustment.Deserializer::class)
                @JsonSerialize(using = Adjustment.Serializer::class)
                class Adjustment
                private constructor(
                    private val usageDiscount: MonetaryUsageDiscountAdjustment? = null,
                    private val amountDiscount: MonetaryAmountDiscountAdjustment? = null,
                    private val percentageDiscount: MonetaryPercentageDiscountAdjustment? = null,
                    private val tieredPercentageDiscount: TieredPercentageDiscount? = null,
                    private val minimum: MonetaryMinimumAdjustment? = null,
                    private val maximum: MonetaryMaximumAdjustment? = null,
                    private val _json: JsonValue? = null,
                ) {

                    fun usageDiscount(): Optional<MonetaryUsageDiscountAdjustment> =
                        Optional.ofNullable(usageDiscount)

                    fun amountDiscount(): Optional<MonetaryAmountDiscountAdjustment> =
                        Optional.ofNullable(amountDiscount)

                    fun percentageDiscount(): Optional<MonetaryPercentageDiscountAdjustment> =
                        Optional.ofNullable(percentageDiscount)

                    fun tieredPercentageDiscount(): Optional<TieredPercentageDiscount> =
                        Optional.ofNullable(tieredPercentageDiscount)

                    fun minimum(): Optional<MonetaryMinimumAdjustment> =
                        Optional.ofNullable(minimum)

                    fun maximum(): Optional<MonetaryMaximumAdjustment> =
                        Optional.ofNullable(maximum)

                    fun isUsageDiscount(): Boolean = usageDiscount != null

                    fun isAmountDiscount(): Boolean = amountDiscount != null

                    fun isPercentageDiscount(): Boolean = percentageDiscount != null

                    fun isTieredPercentageDiscount(): Boolean = tieredPercentageDiscount != null

                    fun isMinimum(): Boolean = minimum != null

                    fun isMaximum(): Boolean = maximum != null

                    fun asUsageDiscount(): MonetaryUsageDiscountAdjustment =
                        usageDiscount.getOrThrow("usageDiscount")

                    fun asAmountDiscount(): MonetaryAmountDiscountAdjustment =
                        amountDiscount.getOrThrow("amountDiscount")

                    fun asPercentageDiscount(): MonetaryPercentageDiscountAdjustment =
                        percentageDiscount.getOrThrow("percentageDiscount")

                    fun asTieredPercentageDiscount(): TieredPercentageDiscount =
                        tieredPercentageDiscount.getOrThrow("tieredPercentageDiscount")

                    fun asMinimum(): MonetaryMinimumAdjustment = minimum.getOrThrow("minimum")

                    fun asMaximum(): MonetaryMaximumAdjustment = maximum.getOrThrow("maximum")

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
                     * Optional<String> result = adjustment.accept(new Adjustment.Visitor<Optional<String>>() {
                     *     @Override
                     *     public Optional<String> visitUsageDiscount(MonetaryUsageDiscountAdjustment usageDiscount) {
                     *         return Optional.of(usageDiscount.toString());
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
                            usageDiscount != null -> visitor.visitUsageDiscount(usageDiscount)
                            amountDiscount != null -> visitor.visitAmountDiscount(amountDiscount)
                            percentageDiscount != null ->
                                visitor.visitPercentageDiscount(percentageDiscount)
                            tieredPercentageDiscount != null ->
                                visitor.visitTieredPercentageDiscount(tieredPercentageDiscount)
                            minimum != null -> visitor.visitMinimum(minimum)
                            maximum != null -> visitor.visitMaximum(maximum)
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
                    fun validate(): Adjustment = apply {
                        if (validated) {
                            return@apply
                        }

                        accept(
                            object : Visitor<Unit> {
                                override fun visitUsageDiscount(
                                    usageDiscount: MonetaryUsageDiscountAdjustment
                                ) {
                                    usageDiscount.validate()
                                }

                                override fun visitAmountDiscount(
                                    amountDiscount: MonetaryAmountDiscountAdjustment
                                ) {
                                    amountDiscount.validate()
                                }

                                override fun visitPercentageDiscount(
                                    percentageDiscount: MonetaryPercentageDiscountAdjustment
                                ) {
                                    percentageDiscount.validate()
                                }

                                override fun visitTieredPercentageDiscount(
                                    tieredPercentageDiscount: TieredPercentageDiscount
                                ) {
                                    tieredPercentageDiscount.validate()
                                }

                                override fun visitMinimum(minimum: MonetaryMinimumAdjustment) {
                                    minimum.validate()
                                }

                                override fun visitMaximum(maximum: MonetaryMaximumAdjustment) {
                                    maximum.validate()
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
                                override fun visitUsageDiscount(
                                    usageDiscount: MonetaryUsageDiscountAdjustment
                                ) = usageDiscount.validity()

                                override fun visitAmountDiscount(
                                    amountDiscount: MonetaryAmountDiscountAdjustment
                                ) = amountDiscount.validity()

                                override fun visitPercentageDiscount(
                                    percentageDiscount: MonetaryPercentageDiscountAdjustment
                                ) = percentageDiscount.validity()

                                override fun visitTieredPercentageDiscount(
                                    tieredPercentageDiscount: TieredPercentageDiscount
                                ) = tieredPercentageDiscount.validity()

                                override fun visitMinimum(minimum: MonetaryMinimumAdjustment) =
                                    minimum.validity()

                                override fun visitMaximum(maximum: MonetaryMaximumAdjustment) =
                                    maximum.validity()

                                override fun unknown(json: JsonValue?) = 0
                            }
                        )

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Adjustment &&
                            usageDiscount == other.usageDiscount &&
                            amountDiscount == other.amountDiscount &&
                            percentageDiscount == other.percentageDiscount &&
                            tieredPercentageDiscount == other.tieredPercentageDiscount &&
                            minimum == other.minimum &&
                            maximum == other.maximum
                    }

                    override fun hashCode(): Int =
                        Objects.hash(
                            usageDiscount,
                            amountDiscount,
                            percentageDiscount,
                            tieredPercentageDiscount,
                            minimum,
                            maximum,
                        )

                    override fun toString(): String =
                        when {
                            usageDiscount != null -> "Adjustment{usageDiscount=$usageDiscount}"
                            amountDiscount != null -> "Adjustment{amountDiscount=$amountDiscount}"
                            percentageDiscount != null ->
                                "Adjustment{percentageDiscount=$percentageDiscount}"
                            tieredPercentageDiscount != null ->
                                "Adjustment{tieredPercentageDiscount=$tieredPercentageDiscount}"
                            minimum != null -> "Adjustment{minimum=$minimum}"
                            maximum != null -> "Adjustment{maximum=$maximum}"
                            _json != null -> "Adjustment{_unknown=$_json}"
                            else -> throw IllegalStateException("Invalid Adjustment")
                        }

                    companion object {

                        @JvmStatic
                        fun ofUsageDiscount(usageDiscount: MonetaryUsageDiscountAdjustment) =
                            Adjustment(usageDiscount = usageDiscount)

                        @JvmStatic
                        fun ofAmountDiscount(amountDiscount: MonetaryAmountDiscountAdjustment) =
                            Adjustment(amountDiscount = amountDiscount)

                        @JvmStatic
                        fun ofPercentageDiscount(
                            percentageDiscount: MonetaryPercentageDiscountAdjustment
                        ) = Adjustment(percentageDiscount = percentageDiscount)

                        @JvmStatic
                        fun ofTieredPercentageDiscount(
                            tieredPercentageDiscount: TieredPercentageDiscount
                        ) = Adjustment(tieredPercentageDiscount = tieredPercentageDiscount)

                        @JvmStatic
                        fun ofMinimum(minimum: MonetaryMinimumAdjustment) =
                            Adjustment(minimum = minimum)

                        @JvmStatic
                        fun ofMaximum(maximum: MonetaryMaximumAdjustment) =
                            Adjustment(maximum = maximum)
                    }

                    /**
                     * An interface that defines how to map each variant of [Adjustment] to a value
                     * of type [T].
                     */
                    interface Visitor<out T> {

                        fun visitUsageDiscount(usageDiscount: MonetaryUsageDiscountAdjustment): T

                        fun visitAmountDiscount(amountDiscount: MonetaryAmountDiscountAdjustment): T

                        fun visitPercentageDiscount(
                            percentageDiscount: MonetaryPercentageDiscountAdjustment
                        ): T

                        fun visitTieredPercentageDiscount(
                            tieredPercentageDiscount: TieredPercentageDiscount
                        ): T

                        fun visitMinimum(minimum: MonetaryMinimumAdjustment): T

                        fun visitMaximum(maximum: MonetaryMaximumAdjustment): T

                        /**
                         * Maps an unknown variant of [Adjustment] to a value of type [T].
                         *
                         * An instance of [Adjustment] can contain an unknown variant if it was
                         * deserialized from data that doesn't match any known variant. For example,
                         * if the SDK is on an older version than the API, then the API may respond
                         * with new variants that the SDK is unaware of.
                         *
                         * @throws OrbInvalidDataException in the default implementation.
                         */
                        fun unknown(json: JsonValue?): T {
                            throw OrbInvalidDataException("Unknown Adjustment: $json")
                        }
                    }

                    internal class Deserializer : BaseDeserializer<Adjustment>(Adjustment::class) {

                        override fun ObjectCodec.deserialize(node: JsonNode): Adjustment {
                            val json = JsonValue.fromJsonNode(node)
                            val adjustmentType =
                                json
                                    .asObject()
                                    .getOrNull()
                                    ?.get("adjustment_type")
                                    ?.asString()
                                    ?.getOrNull()

                            when (adjustmentType) {
                                "usage_discount" -> {
                                    return tryDeserialize(
                                            node,
                                            jacksonTypeRef<MonetaryUsageDiscountAdjustment>(),
                                        )
                                        ?.let { Adjustment(usageDiscount = it, _json = json) }
                                        ?: Adjustment(_json = json)
                                }
                                "amount_discount" -> {
                                    return tryDeserialize(
                                            node,
                                            jacksonTypeRef<MonetaryAmountDiscountAdjustment>(),
                                        )
                                        ?.let { Adjustment(amountDiscount = it, _json = json) }
                                        ?: Adjustment(_json = json)
                                }
                                "percentage_discount" -> {
                                    return tryDeserialize(
                                            node,
                                            jacksonTypeRef<MonetaryPercentageDiscountAdjustment>(),
                                        )
                                        ?.let { Adjustment(percentageDiscount = it, _json = json) }
                                        ?: Adjustment(_json = json)
                                }
                                "tiered_percentage_discount" -> {
                                    return tryDeserialize(
                                            node,
                                            jacksonTypeRef<TieredPercentageDiscount>(),
                                        )
                                        ?.let {
                                            Adjustment(tieredPercentageDiscount = it, _json = json)
                                        } ?: Adjustment(_json = json)
                                }
                                "minimum" -> {
                                    return tryDeserialize(
                                            node,
                                            jacksonTypeRef<MonetaryMinimumAdjustment>(),
                                        )
                                        ?.let { Adjustment(minimum = it, _json = json) }
                                        ?: Adjustment(_json = json)
                                }
                                "maximum" -> {
                                    return tryDeserialize(
                                            node,
                                            jacksonTypeRef<MonetaryMaximumAdjustment>(),
                                        )
                                        ?.let { Adjustment(maximum = it, _json = json) }
                                        ?: Adjustment(_json = json)
                                }
                            }

                            return Adjustment(_json = json)
                        }
                    }

                    internal class Serializer : BaseSerializer<Adjustment>(Adjustment::class) {

                        override fun serialize(
                            value: Adjustment,
                            generator: JsonGenerator,
                            provider: SerializerProvider,
                        ) {
                            when {
                                value.usageDiscount != null ->
                                    generator.writeObject(value.usageDiscount)
                                value.amountDiscount != null ->
                                    generator.writeObject(value.amountDiscount)
                                value.percentageDiscount != null ->
                                    generator.writeObject(value.percentageDiscount)
                                value.tieredPercentageDiscount != null ->
                                    generator.writeObject(value.tieredPercentageDiscount)
                                value.minimum != null -> generator.writeObject(value.minimum)
                                value.maximum != null -> generator.writeObject(value.maximum)
                                value._json != null -> generator.writeObject(value._json)
                                else -> throw IllegalStateException("Invalid Adjustment")
                            }
                        }
                    }

                    class TieredPercentageDiscount
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val id: JsonField<String>,
                        private val adjustmentType: JsonValue,
                        private val amount: JsonField<String>,
                        private val appliesToPriceIds: JsonField<List<String>>,
                        private val filters: JsonField<List<Filter>>,
                        private val isInvoiceLevel: JsonField<Boolean>,
                        private val reason: JsonField<String>,
                        private val replacesAdjustmentId: JsonField<String>,
                        private val tiers: JsonField<List<Tier>>,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("id")
                            @ExcludeMissing
                            id: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("adjustment_type")
                            @ExcludeMissing
                            adjustmentType: JsonValue = JsonMissing.of(),
                            @JsonProperty("amount")
                            @ExcludeMissing
                            amount: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("applies_to_price_ids")
                            @ExcludeMissing
                            appliesToPriceIds: JsonField<List<String>> = JsonMissing.of(),
                            @JsonProperty("filters")
                            @ExcludeMissing
                            filters: JsonField<List<Filter>> = JsonMissing.of(),
                            @JsonProperty("is_invoice_level")
                            @ExcludeMissing
                            isInvoiceLevel: JsonField<Boolean> = JsonMissing.of(),
                            @JsonProperty("reason")
                            @ExcludeMissing
                            reason: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("replaces_adjustment_id")
                            @ExcludeMissing
                            replacesAdjustmentId: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("tiers")
                            @ExcludeMissing
                            tiers: JsonField<List<Tier>> = JsonMissing.of(),
                        ) : this(
                            id,
                            adjustmentType,
                            amount,
                            appliesToPriceIds,
                            filters,
                            isInvoiceLevel,
                            reason,
                            replacesAdjustmentId,
                            tiers,
                            mutableMapOf(),
                        )

                        /**
                         * @throws OrbInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun id(): String = id.getRequired("id")

                        /**
                         * Expected to always return the following:
                         * ```java
                         * JsonValue.from("tiered_percentage_discount")
                         * ```
                         *
                         * However, this method can be useful for debugging and logging (e.g. if the
                         * server responded with an unexpected value).
                         */
                        @JsonProperty("adjustment_type")
                        @ExcludeMissing
                        fun _adjustmentType(): JsonValue = adjustmentType

                        /**
                         * The value applied by an adjustment.
                         *
                         * @throws OrbInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun amount(): String = amount.getRequired("amount")

                        /**
                         * The price IDs that this adjustment applies to.
                         *
                         * @throws OrbInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        @Deprecated("deprecated")
                        fun appliesToPriceIds(): List<String> =
                            appliesToPriceIds.getRequired("applies_to_price_ids")

                        /**
                         * The filters that determine which prices to apply this adjustment to.
                         *
                         * @throws OrbInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun filters(): List<Filter> = filters.getRequired("filters")

                        /**
                         * True for adjustments that apply to an entire invoice, false for
                         * adjustments that apply to only one price.
                         *
                         * @throws OrbInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun isInvoiceLevel(): Boolean =
                            isInvoiceLevel.getRequired("is_invoice_level")

                        /**
                         * The reason for the adjustment.
                         *
                         * @throws OrbInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun reason(): Optional<String> = reason.getOptional("reason")

                        /**
                         * The adjustment id this adjustment replaces. This adjustment will take the
                         * place of the replaced adjustment in plan version migrations.
                         *
                         * @throws OrbInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun replacesAdjustmentId(): Optional<String> =
                            replacesAdjustmentId.getOptional("replaces_adjustment_id")

                        /**
                         * The ordered, contiguous bands of cumulative eligible spend, each
                         * discounted at its own percentage (progressive fill-a-tier), applied to
                         * the prices this adjustment covers in a given billing period.
                         *
                         * @throws OrbInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun tiers(): List<Tier> = tiers.getRequired("tiers")

                        /**
                         * Returns the raw JSON value of [id].
                         *
                         * Unlike [id], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

                        /**
                         * Returns the raw JSON value of [amount].
                         *
                         * Unlike [amount], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("amount")
                        @ExcludeMissing
                        fun _amount(): JsonField<String> = amount

                        /**
                         * Returns the raw JSON value of [appliesToPriceIds].
                         *
                         * Unlike [appliesToPriceIds], this method doesn't throw if the JSON field
                         * has an unexpected type.
                         */
                        @Deprecated("deprecated")
                        @JsonProperty("applies_to_price_ids")
                        @ExcludeMissing
                        fun _appliesToPriceIds(): JsonField<List<String>> = appliesToPriceIds

                        /**
                         * Returns the raw JSON value of [filters].
                         *
                         * Unlike [filters], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("filters")
                        @ExcludeMissing
                        fun _filters(): JsonField<List<Filter>> = filters

                        /**
                         * Returns the raw JSON value of [isInvoiceLevel].
                         *
                         * Unlike [isInvoiceLevel], this method doesn't throw if the JSON field has
                         * an unexpected type.
                         */
                        @JsonProperty("is_invoice_level")
                        @ExcludeMissing
                        fun _isInvoiceLevel(): JsonField<Boolean> = isInvoiceLevel

                        /**
                         * Returns the raw JSON value of [reason].
                         *
                         * Unlike [reason], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("reason")
                        @ExcludeMissing
                        fun _reason(): JsonField<String> = reason

                        /**
                         * Returns the raw JSON value of [replacesAdjustmentId].
                         *
                         * Unlike [replacesAdjustmentId], this method doesn't throw if the JSON
                         * field has an unexpected type.
                         */
                        @JsonProperty("replaces_adjustment_id")
                        @ExcludeMissing
                        fun _replacesAdjustmentId(): JsonField<String> = replacesAdjustmentId

                        /**
                         * Returns the raw JSON value of [tiers].
                         *
                         * Unlike [tiers], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("tiers")
                        @ExcludeMissing
                        fun _tiers(): JsonField<List<Tier>> = tiers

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
                             * Returns a mutable builder for constructing an instance of
                             * [TieredPercentageDiscount].
                             *
                             * The following fields are required:
                             * ```java
                             * .id()
                             * .amount()
                             * .appliesToPriceIds()
                             * .filters()
                             * .isInvoiceLevel()
                             * .reason()
                             * .replacesAdjustmentId()
                             * .tiers()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [TieredPercentageDiscount]. */
                        class Builder internal constructor() {

                            private var id: JsonField<String>? = null
                            private var adjustmentType: JsonValue =
                                JsonValue.from("tiered_percentage_discount")
                            private var amount: JsonField<String>? = null
                            private var appliesToPriceIds: JsonField<MutableList<String>>? = null
                            private var filters: JsonField<MutableList<Filter>>? = null
                            private var isInvoiceLevel: JsonField<Boolean>? = null
                            private var reason: JsonField<String>? = null
                            private var replacesAdjustmentId: JsonField<String>? = null
                            private var tiers: JsonField<MutableList<Tier>>? = null
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(tieredPercentageDiscount: TieredPercentageDiscount) =
                                apply {
                                    id = tieredPercentageDiscount.id
                                    adjustmentType = tieredPercentageDiscount.adjustmentType
                                    amount = tieredPercentageDiscount.amount
                                    appliesToPriceIds =
                                        tieredPercentageDiscount.appliesToPriceIds.map {
                                            it.toMutableList()
                                        }
                                    filters =
                                        tieredPercentageDiscount.filters.map { it.toMutableList() }
                                    isInvoiceLevel = tieredPercentageDiscount.isInvoiceLevel
                                    reason = tieredPercentageDiscount.reason
                                    replacesAdjustmentId =
                                        tieredPercentageDiscount.replacesAdjustmentId
                                    tiers =
                                        tieredPercentageDiscount.tiers.map { it.toMutableList() }
                                    additionalProperties =
                                        tieredPercentageDiscount.additionalProperties.toMutableMap()
                                }

                            fun id(id: String) = id(JsonField.of(id))

                            /**
                             * Sets [Builder.id] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.id] with a well-typed [String] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun id(id: JsonField<String>) = apply { this.id = id }

                            /**
                             * Sets the field to an arbitrary JSON value.
                             *
                             * It is usually unnecessary to call this method because the field
                             * defaults to the following:
                             * ```java
                             * JsonValue.from("tiered_percentage_discount")
                             * ```
                             *
                             * This method is primarily for setting the field to an undocumented or
                             * not yet supported value.
                             */
                            fun adjustmentType(adjustmentType: JsonValue) = apply {
                                this.adjustmentType = adjustmentType
                            }

                            /** The value applied by an adjustment. */
                            fun amount(amount: String) = amount(JsonField.of(amount))

                            /**
                             * Sets [Builder.amount] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.amount] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun amount(amount: JsonField<String>) = apply { this.amount = amount }

                            /** The price IDs that this adjustment applies to. */
                            @Deprecated("deprecated")
                            fun appliesToPriceIds(appliesToPriceIds: List<String>) =
                                appliesToPriceIds(JsonField.of(appliesToPriceIds))

                            /**
                             * Sets [Builder.appliesToPriceIds] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.appliesToPriceIds] with a well-typed
                             * `List<String>` value instead. This method is primarily for setting
                             * the field to an undocumented or not yet supported value.
                             */
                            @Deprecated("deprecated")
                            fun appliesToPriceIds(appliesToPriceIds: JsonField<List<String>>) =
                                apply {
                                    this.appliesToPriceIds =
                                        appliesToPriceIds.map { it.toMutableList() }
                                }

                            /**
                             * Adds a single [String] to [appliesToPriceIds].
                             *
                             * @throws IllegalStateException if the field was previously set to a
                             *   non-list.
                             */
                            @Deprecated("deprecated")
                            fun addAppliesToPriceId(appliesToPriceId: String) = apply {
                                appliesToPriceIds =
                                    (appliesToPriceIds ?: JsonField.of(mutableListOf())).also {
                                        checkKnown("appliesToPriceIds", it).add(appliesToPriceId)
                                    }
                            }

                            /**
                             * The filters that determine which prices to apply this adjustment to.
                             */
                            fun filters(filters: List<Filter>) = filters(JsonField.of(filters))

                            /**
                             * Sets [Builder.filters] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.filters] with a well-typed
                             * `List<Filter>` value instead. This method is primarily for setting
                             * the field to an undocumented or not yet supported value.
                             */
                            fun filters(filters: JsonField<List<Filter>>) = apply {
                                this.filters = filters.map { it.toMutableList() }
                            }

                            /**
                             * Adds a single [Filter] to [filters].
                             *
                             * @throws IllegalStateException if the field was previously set to a
                             *   non-list.
                             */
                            fun addFilter(filter: Filter) = apply {
                                filters =
                                    (filters ?: JsonField.of(mutableListOf())).also {
                                        checkKnown("filters", it).add(filter)
                                    }
                            }

                            /**
                             * True for adjustments that apply to an entire invoice, false for
                             * adjustments that apply to only one price.
                             */
                            fun isInvoiceLevel(isInvoiceLevel: Boolean) =
                                isInvoiceLevel(JsonField.of(isInvoiceLevel))

                            /**
                             * Sets [Builder.isInvoiceLevel] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.isInvoiceLevel] with a well-typed
                             * [Boolean] value instead. This method is primarily for setting the
                             * field to an undocumented or not yet supported value.
                             */
                            fun isInvoiceLevel(isInvoiceLevel: JsonField<Boolean>) = apply {
                                this.isInvoiceLevel = isInvoiceLevel
                            }

                            /** The reason for the adjustment. */
                            fun reason(reason: String?) = reason(JsonField.ofNullable(reason))

                            /** Alias for calling [Builder.reason] with `reason.orElse(null)`. */
                            fun reason(reason: Optional<String>) = reason(reason.getOrNull())

                            /**
                             * Sets [Builder.reason] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.reason] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun reason(reason: JsonField<String>) = apply { this.reason = reason }

                            /**
                             * The adjustment id this adjustment replaces. This adjustment will take
                             * the place of the replaced adjustment in plan version migrations.
                             */
                            fun replacesAdjustmentId(replacesAdjustmentId: String?) =
                                replacesAdjustmentId(JsonField.ofNullable(replacesAdjustmentId))

                            /**
                             * Alias for calling [Builder.replacesAdjustmentId] with
                             * `replacesAdjustmentId.orElse(null)`.
                             */
                            fun replacesAdjustmentId(replacesAdjustmentId: Optional<String>) =
                                replacesAdjustmentId(replacesAdjustmentId.getOrNull())

                            /**
                             * Sets [Builder.replacesAdjustmentId] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.replacesAdjustmentId] with a
                             * well-typed [String] value instead. This method is primarily for
                             * setting the field to an undocumented or not yet supported value.
                             */
                            fun replacesAdjustmentId(replacesAdjustmentId: JsonField<String>) =
                                apply {
                                    this.replacesAdjustmentId = replacesAdjustmentId
                                }

                            /**
                             * The ordered, contiguous bands of cumulative eligible spend, each
                             * discounted at its own percentage (progressive fill-a-tier), applied
                             * to the prices this adjustment covers in a given billing period.
                             */
                            fun tiers(tiers: List<Tier>) = tiers(JsonField.of(tiers))

                            /**
                             * Sets [Builder.tiers] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.tiers] with a well-typed
                             * `List<Tier>` value instead. This method is primarily for setting the
                             * field to an undocumented or not yet supported value.
                             */
                            fun tiers(tiers: JsonField<List<Tier>>) = apply {
                                this.tiers = tiers.map { it.toMutableList() }
                            }

                            /**
                             * Adds a single [Tier] to [tiers].
                             *
                             * @throws IllegalStateException if the field was previously set to a
                             *   non-list.
                             */
                            fun addTier(tier: Tier) = apply {
                                tiers =
                                    (tiers ?: JsonField.of(mutableListOf())).also {
                                        checkKnown("tiers", it).add(tier)
                                    }
                            }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [TieredPercentageDiscount].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .id()
                             * .amount()
                             * .appliesToPriceIds()
                             * .filters()
                             * .isInvoiceLevel()
                             * .reason()
                             * .replacesAdjustmentId()
                             * .tiers()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): TieredPercentageDiscount =
                                TieredPercentageDiscount(
                                    checkRequired("id", id),
                                    adjustmentType,
                                    checkRequired("amount", amount),
                                    checkRequired("appliesToPriceIds", appliesToPriceIds).map {
                                        it.toImmutable()
                                    },
                                    checkRequired("filters", filters).map { it.toImmutable() },
                                    checkRequired("isInvoiceLevel", isInvoiceLevel),
                                    checkRequired("reason", reason),
                                    checkRequired("replacesAdjustmentId", replacesAdjustmentId),
                                    checkRequired("tiers", tiers).map { it.toImmutable() },
                                    additionalProperties.toMutableMap(),
                                )
                        }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws OrbInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): TieredPercentageDiscount = apply {
                            if (validated) {
                                return@apply
                            }

                            id()
                            _adjustmentType().let {
                                if (it != JsonValue.from("tiered_percentage_discount")) {
                                    throw OrbInvalidDataException(
                                        "'adjustmentType' is invalid, received $it"
                                    )
                                }
                            }
                            amount()
                            appliesToPriceIds()
                            filters().forEach { it.validate() }
                            isInvoiceLevel()
                            reason()
                            replacesAdjustmentId()
                            tiers().forEach { it.validate() }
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            (if (id.asKnown().isPresent) 1 else 0) +
                                adjustmentType.let {
                                    if (it == JsonValue.from("tiered_percentage_discount")) 1 else 0
                                } +
                                (if (amount.asKnown().isPresent) 1 else 0) +
                                (appliesToPriceIds.asKnown().getOrNull()?.size ?: 0) +
                                (filters.asKnown().getOrNull()?.sumOf { it.validity().toInt() }
                                    ?: 0) +
                                (if (isInvoiceLevel.asKnown().isPresent) 1 else 0) +
                                (if (reason.asKnown().isPresent) 1 else 0) +
                                (if (replacesAdjustmentId.asKnown().isPresent) 1 else 0) +
                                (tiers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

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
                             * The property of the price to filter on.
                             *
                             * @throws OrbInvalidDataException if the JSON field has an unexpected
                             *   type or is unexpectedly missing or null (e.g. if the server
                             *   responded with an unexpected value).
                             */
                            fun field(): Field = field.getRequired("field")

                            /**
                             * Should prices that match the filter be included or excluded.
                             *
                             * @throws OrbInvalidDataException if the JSON field has an unexpected
                             *   type or is unexpectedly missing or null (e.g. if the server
                             *   responded with an unexpected value).
                             */
                            fun operator(): Operator = operator.getRequired("operator")

                            /**
                             * The IDs or values that match this filter.
                             *
                             * @throws OrbInvalidDataException if the JSON field has an unexpected
                             *   type or is unexpectedly missing or null (e.g. if the server
                             *   responded with an unexpected value).
                             */
                            fun values(): List<String> = values.getRequired("values")

                            /**
                             * Returns the raw JSON value of [field].
                             *
                             * Unlike [field], this method doesn't throw if the JSON field has an
                             * unexpected type.
                             */
                            @JsonProperty("field")
                            @ExcludeMissing
                            fun _field(): JsonField<Field> = field

                            /**
                             * Returns the raw JSON value of [operator].
                             *
                             * Unlike [operator], this method doesn't throw if the JSON field has an
                             * unexpected type.
                             */
                            @JsonProperty("operator")
                            @ExcludeMissing
                            fun _operator(): JsonField<Operator> = operator

                            /**
                             * Returns the raw JSON value of [values].
                             *
                             * Unlike [values], this method doesn't throw if the JSON field has an
                             * unexpected type.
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
                                 * Returns a mutable builder for constructing an instance of
                                 * [Filter].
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
                                private var additionalProperties: MutableMap<String, JsonValue> =
                                    mutableMapOf()

                                @JvmSynthetic
                                internal fun from(filter: Filter) = apply {
                                    field = filter.field
                                    operator = filter.operator
                                    values = filter.values.map { it.toMutableList() }
                                    additionalProperties =
                                        filter.additionalProperties.toMutableMap()
                                }

                                /** The property of the price to filter on. */
                                fun field(field: Field) = field(JsonField.of(field))

                                /**
                                 * Sets [Builder.field] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.field] with a well-typed [Field]
                                 * value instead. This method is primarily for setting the field to
                                 * an undocumented or not yet supported value.
                                 */
                                fun field(field: JsonField<Field>) = apply { this.field = field }

                                /** Should prices that match the filter be included or excluded. */
                                fun operator(operator: Operator) = operator(JsonField.of(operator))

                                /**
                                 * Sets [Builder.operator] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.operator] with a well-typed
                                 * [Operator] value instead. This method is primarily for setting
                                 * the field to an undocumented or not yet supported value.
                                 */
                                fun operator(operator: JsonField<Operator>) = apply {
                                    this.operator = operator
                                }

                                /** The IDs or values that match this filter. */
                                fun values(values: List<String>) = values(JsonField.of(values))

                                /**
                                 * Sets [Builder.values] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.values] with a well-typed
                                 * `List<String>` value instead. This method is primarily for
                                 * setting the field to an undocumented or not yet supported value.
                                 */
                                fun values(values: JsonField<List<String>>) = apply {
                                    this.values = values.map { it.toMutableList() }
                                }

                                /**
                                 * Adds a single [String] to [values].
                                 *
                                 * @throws IllegalStateException if the field was previously set to
                                 *   a non-list.
                                 */
                                fun addValue(value: String) = apply {
                                    values =
                                        (values ?: JsonField.of(mutableListOf())).also {
                                            checkKnown("values", it).add(value)
                                        }
                                }

                                fun additionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                    additionalProperties.put(key, value)
                                }

                                fun putAllAdditionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply { this.additionalProperties.putAll(additionalProperties) }

                                fun removeAdditionalProperty(key: String) = apply {
                                    additionalProperties.remove(key)
                                }

                                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                    keys.forEach(::removeAdditionalProperty)
                                }

                                /**
                                 * Returns an immutable instance of [Filter].
                                 *
                                 * Further updates to this [Builder] will not mutate the returned
                                 * instance.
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
                             * Validates that the types of all values in this object match their
                             * expected types recursively.
                             *
                             * This method is _not_ forwards compatible with new types from the API
                             * for existing fields.
                             *
                             * @throws OrbInvalidDataException if any value type in this object
                             *   doesn't match its expected type.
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int =
                                (field.asKnown().getOrNull()?.validity() ?: 0) +
                                    (operator.asKnown().getOrNull()?.validity() ?: 0) +
                                    (values.asKnown().getOrNull()?.size ?: 0)

                            /** The property of the price to filter on. */
                            class Field
                            @JsonCreator
                            private constructor(private val value: JsonField<String>) : Enum {

                                /**
                                 * Returns this class instance's raw value.
                                 *
                                 * This is usually only useful if this instance was deserialized
                                 * from data that doesn't match any known member, and you want to
                                 * know that value. For example, if the SDK is on an older version
                                 * than the API, then the API may respond with new members that the
                                 * SDK is unaware of.
                                 */
                                @com.fasterxml.jackson.annotation.JsonValue
                                fun _value(): JsonField<String> = value

                                companion object {

                                    @JvmField val PRICE_ID = of("price_id")

                                    @JvmField val ITEM_ID = of("item_id")

                                    @JvmField val PRICE_TYPE = of("price_type")

                                    @JvmField val CURRENCY = of("currency")

                                    @JvmField val PRICING_UNIT_ID = of("pricing_unit_id")

                                    @JvmStatic fun of(value: String) = Field(JsonField.of(value))
                                }

                                /** An enum containing [Field]'s known values. */
                                enum class Known {
                                    PRICE_ID,
                                    ITEM_ID,
                                    PRICE_TYPE,
                                    CURRENCY,
                                    PRICING_UNIT_ID,
                                }

                                /**
                                 * An enum containing [Field]'s known values, as well as an
                                 * [_UNKNOWN] member.
                                 *
                                 * An instance of [Field] can contain an unknown value in a couple
                                 * of cases:
                                 * - It was deserialized from data that doesn't match any known
                                 *   member. For example, if the SDK is on an older version than the
                                 *   API, then the API may respond with new members that the SDK is
                                 *   unaware of.
                                 * - It was constructed with an arbitrary value using the [of]
                                 *   method.
                                 */
                                enum class Value {
                                    PRICE_ID,
                                    ITEM_ID,
                                    PRICE_TYPE,
                                    CURRENCY,
                                    PRICING_UNIT_ID,
                                    /**
                                     * An enum member indicating that [Field] was instantiated with
                                     * an unknown value.
                                     */
                                    _UNKNOWN,
                                }

                                /**
                                 * Returns an enum member corresponding to this class instance's
                                 * value, or [Value._UNKNOWN] if the class was instantiated with an
                                 * unknown value.
                                 *
                                 * Use the [known] method instead if you're certain the value is
                                 * always known or if you want to throw for the unknown case.
                                 */
                                fun value(): Value =
                                    when (this) {
                                        PRICE_ID -> Value.PRICE_ID
                                        ITEM_ID -> Value.ITEM_ID
                                        PRICE_TYPE -> Value.PRICE_TYPE
                                        CURRENCY -> Value.CURRENCY
                                        PRICING_UNIT_ID -> Value.PRICING_UNIT_ID
                                        else -> Value._UNKNOWN
                                    }

                                /**
                                 * Returns an enum member corresponding to this class instance's
                                 * value.
                                 *
                                 * Use the [value] method instead if you're uncertain the value is
                                 * always known and don't want to throw for the unknown case.
                                 *
                                 * @throws OrbInvalidDataException if this class instance's value is
                                 *   a not a known member.
                                 */
                                fun known(): Known =
                                    when (this) {
                                        PRICE_ID -> Known.PRICE_ID
                                        ITEM_ID -> Known.ITEM_ID
                                        PRICE_TYPE -> Known.PRICE_TYPE
                                        CURRENCY -> Known.CURRENCY
                                        PRICING_UNIT_ID -> Known.PRICING_UNIT_ID
                                        else ->
                                            throw OrbInvalidDataException("Unknown Field: $value")
                                    }

                                /**
                                 * Returns this class instance's primitive wire representation.
                                 *
                                 * This differs from the [toString] method because that method is
                                 * primarily for debugging and generally doesn't throw.
                                 *
                                 * @throws OrbInvalidDataException if this class instance's value
                                 *   does not have the expected primitive type.
                                 */
                                fun asString(): String =
                                    _value().asString().orElseThrow {
                                        OrbInvalidDataException("Value is not a String")
                                    }

                                private var validated: Boolean = false

                                /**
                                 * Validates that the types of all values in this object match their
                                 * expected types recursively.
                                 *
                                 * This method is _not_ forwards compatible with new types from the
                                 * API for existing fields.
                                 *
                                 * @throws OrbInvalidDataException if any value type in this object
                                 *   doesn't match its expected type.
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
                                 * Returns a score indicating how many valid values are contained in
                                 * this object recursively.
                                 *
                                 * Used for best match union deserialization.
                                 */
                                @JvmSynthetic
                                internal fun validity(): Int =
                                    if (value() == Value._UNKNOWN) 0 else 1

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
                                 * This is usually only useful if this instance was deserialized
                                 * from data that doesn't match any known member, and you want to
                                 * know that value. For example, if the SDK is on an older version
                                 * than the API, then the API may respond with new members that the
                                 * SDK is unaware of.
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
                                 * An enum containing [Operator]'s known values, as well as an
                                 * [_UNKNOWN] member.
                                 *
                                 * An instance of [Operator] can contain an unknown value in a
                                 * couple of cases:
                                 * - It was deserialized from data that doesn't match any known
                                 *   member. For example, if the SDK is on an older version than the
                                 *   API, then the API may respond with new members that the SDK is
                                 *   unaware of.
                                 * - It was constructed with an arbitrary value using the [of]
                                 *   method.
                                 */
                                enum class Value {
                                    INCLUDES,
                                    EXCLUDES,
                                    /**
                                     * An enum member indicating that [Operator] was instantiated
                                     * with an unknown value.
                                     */
                                    _UNKNOWN,
                                }

                                /**
                                 * Returns an enum member corresponding to this class instance's
                                 * value, or [Value._UNKNOWN] if the class was instantiated with an
                                 * unknown value.
                                 *
                                 * Use the [known] method instead if you're certain the value is
                                 * always known or if you want to throw for the unknown case.
                                 */
                                fun value(): Value =
                                    when (this) {
                                        INCLUDES -> Value.INCLUDES
                                        EXCLUDES -> Value.EXCLUDES
                                        else -> Value._UNKNOWN
                                    }

                                /**
                                 * Returns an enum member corresponding to this class instance's
                                 * value.
                                 *
                                 * Use the [value] method instead if you're uncertain the value is
                                 * always known and don't want to throw for the unknown case.
                                 *
                                 * @throws OrbInvalidDataException if this class instance's value is
                                 *   a not a known member.
                                 */
                                fun known(): Known =
                                    when (this) {
                                        INCLUDES -> Known.INCLUDES
                                        EXCLUDES -> Known.EXCLUDES
                                        else ->
                                            throw OrbInvalidDataException(
                                                "Unknown Operator: $value"
                                            )
                                    }

                                /**
                                 * Returns this class instance's primitive wire representation.
                                 *
                                 * This differs from the [toString] method because that method is
                                 * primarily for debugging and generally doesn't throw.
                                 *
                                 * @throws OrbInvalidDataException if this class instance's value
                                 *   does not have the expected primitive type.
                                 */
                                fun asString(): String =
                                    _value().asString().orElseThrow {
                                        OrbInvalidDataException("Value is not a String")
                                    }

                                private var validated: Boolean = false

                                /**
                                 * Validates that the types of all values in this object match their
                                 * expected types recursively.
                                 *
                                 * This method is _not_ forwards compatible with new types from the
                                 * API for existing fields.
                                 *
                                 * @throws OrbInvalidDataException if any value type in this object
                                 *   doesn't match its expected type.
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
                                 * Returns a score indicating how many valid values are contained in
                                 * this object recursively.
                                 *
                                 * Used for best match union deserialization.
                                 */
                                @JvmSynthetic
                                internal fun validity(): Int =
                                    if (value() == Value._UNKNOWN) 0 else 1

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
                         * One band of a tiered percentage discount. Bounds are denominated in the
                         * discount's currency. `lower_bound` is the exclusive start of the band and
                         * `upper_bound` is the inclusive end; `upper_bound` is null only for the
                         * open-ended final tier.
                         */
                        class Tier
                        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                        private constructor(
                            private val lowerBound: JsonField<Double>,
                            private val percentage: JsonField<Double>,
                            private val upperBound: JsonField<Double>,
                            private val additionalProperties: MutableMap<String, JsonValue>,
                        ) {

                            @JsonCreator
                            private constructor(
                                @JsonProperty("lower_bound")
                                @ExcludeMissing
                                lowerBound: JsonField<Double> = JsonMissing.of(),
                                @JsonProperty("percentage")
                                @ExcludeMissing
                                percentage: JsonField<Double> = JsonMissing.of(),
                                @JsonProperty("upper_bound")
                                @ExcludeMissing
                                upperBound: JsonField<Double> = JsonMissing.of(),
                            ) : this(lowerBound, percentage, upperBound, mutableMapOf())

                            /**
                             * Exclusive lower bound of cumulative spend for this tier.
                             *
                             * @throws OrbInvalidDataException if the JSON field has an unexpected
                             *   type or is unexpectedly missing or null (e.g. if the server
                             *   responded with an unexpected value).
                             */
                            fun lowerBound(): Double = lowerBound.getRequired("lower_bound")

                            /**
                             * The percentage (between 0 and 1) discounted from spend that falls
                             * within this tier.
                             *
                             * @throws OrbInvalidDataException if the JSON field has an unexpected
                             *   type or is unexpectedly missing or null (e.g. if the server
                             *   responded with an unexpected value).
                             */
                            fun percentage(): Double = percentage.getRequired("percentage")

                            /**
                             * Inclusive upper bound of cumulative spend for this tier; null for the
                             * final open-ended tier.
                             *
                             * @throws OrbInvalidDataException if the JSON field has an unexpected
                             *   type (e.g. if the server responded with an unexpected value).
                             */
                            fun upperBound(): Optional<Double> =
                                upperBound.getOptional("upper_bound")

                            /**
                             * Returns the raw JSON value of [lowerBound].
                             *
                             * Unlike [lowerBound], this method doesn't throw if the JSON field has
                             * an unexpected type.
                             */
                            @JsonProperty("lower_bound")
                            @ExcludeMissing
                            fun _lowerBound(): JsonField<Double> = lowerBound

                            /**
                             * Returns the raw JSON value of [percentage].
                             *
                             * Unlike [percentage], this method doesn't throw if the JSON field has
                             * an unexpected type.
                             */
                            @JsonProperty("percentage")
                            @ExcludeMissing
                            fun _percentage(): JsonField<Double> = percentage

                            /**
                             * Returns the raw JSON value of [upperBound].
                             *
                             * Unlike [upperBound], this method doesn't throw if the JSON field has
                             * an unexpected type.
                             */
                            @JsonProperty("upper_bound")
                            @ExcludeMissing
                            fun _upperBound(): JsonField<Double> = upperBound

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
                                 * Returns a mutable builder for constructing an instance of [Tier].
                                 *
                                 * The following fields are required:
                                 * ```java
                                 * .lowerBound()
                                 * .percentage()
                                 * ```
                                 */
                                @JvmStatic fun builder() = Builder()
                            }

                            /** A builder for [Tier]. */
                            class Builder internal constructor() {

                                private var lowerBound: JsonField<Double>? = null
                                private var percentage: JsonField<Double>? = null
                                private var upperBound: JsonField<Double> = JsonMissing.of()
                                private var additionalProperties: MutableMap<String, JsonValue> =
                                    mutableMapOf()

                                @JvmSynthetic
                                internal fun from(tier: Tier) = apply {
                                    lowerBound = tier.lowerBound
                                    percentage = tier.percentage
                                    upperBound = tier.upperBound
                                    additionalProperties = tier.additionalProperties.toMutableMap()
                                }

                                /** Exclusive lower bound of cumulative spend for this tier. */
                                fun lowerBound(lowerBound: Double) =
                                    lowerBound(JsonField.of(lowerBound))

                                /**
                                 * Sets [Builder.lowerBound] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.lowerBound] with a well-typed
                                 * [Double] value instead. This method is primarily for setting the
                                 * field to an undocumented or not yet supported value.
                                 */
                                fun lowerBound(lowerBound: JsonField<Double>) = apply {
                                    this.lowerBound = lowerBound
                                }

                                /**
                                 * The percentage (between 0 and 1) discounted from spend that falls
                                 * within this tier.
                                 */
                                fun percentage(percentage: Double) =
                                    percentage(JsonField.of(percentage))

                                /**
                                 * Sets [Builder.percentage] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.percentage] with a well-typed
                                 * [Double] value instead. This method is primarily for setting the
                                 * field to an undocumented or not yet supported value.
                                 */
                                fun percentage(percentage: JsonField<Double>) = apply {
                                    this.percentage = percentage
                                }

                                /**
                                 * Inclusive upper bound of cumulative spend for this tier; null for
                                 * the final open-ended tier.
                                 */
                                fun upperBound(upperBound: Double?) =
                                    upperBound(JsonField.ofNullable(upperBound))

                                /**
                                 * Alias for [Builder.upperBound].
                                 *
                                 * This unboxed primitive overload exists for backwards
                                 * compatibility.
                                 */
                                fun upperBound(upperBound: Double) =
                                    upperBound(upperBound as Double?)

                                /**
                                 * Alias for calling [Builder.upperBound] with
                                 * `upperBound.orElse(null)`.
                                 */
                                fun upperBound(upperBound: Optional<Double>) =
                                    upperBound(upperBound.getOrNull())

                                /**
                                 * Sets [Builder.upperBound] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.upperBound] with a well-typed
                                 * [Double] value instead. This method is primarily for setting the
                                 * field to an undocumented or not yet supported value.
                                 */
                                fun upperBound(upperBound: JsonField<Double>) = apply {
                                    this.upperBound = upperBound
                                }

                                fun additionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                    additionalProperties.put(key, value)
                                }

                                fun putAllAdditionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply { this.additionalProperties.putAll(additionalProperties) }

                                fun removeAdditionalProperty(key: String) = apply {
                                    additionalProperties.remove(key)
                                }

                                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                    keys.forEach(::removeAdditionalProperty)
                                }

                                /**
                                 * Returns an immutable instance of [Tier].
                                 *
                                 * Further updates to this [Builder] will not mutate the returned
                                 * instance.
                                 *
                                 * The following fields are required:
                                 * ```java
                                 * .lowerBound()
                                 * .percentage()
                                 * ```
                                 *
                                 * @throws IllegalStateException if any required field is unset.
                                 */
                                fun build(): Tier =
                                    Tier(
                                        checkRequired("lowerBound", lowerBound),
                                        checkRequired("percentage", percentage),
                                        upperBound,
                                        additionalProperties.toMutableMap(),
                                    )
                            }

                            private var validated: Boolean = false

                            /**
                             * Validates that the types of all values in this object match their
                             * expected types recursively.
                             *
                             * This method is _not_ forwards compatible with new types from the API
                             * for existing fields.
                             *
                             * @throws OrbInvalidDataException if any value type in this object
                             *   doesn't match its expected type.
                             */
                            fun validate(): Tier = apply {
                                if (validated) {
                                    return@apply
                                }

                                lowerBound()
                                percentage()
                                upperBound()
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int =
                                (if (lowerBound.asKnown().isPresent) 1 else 0) +
                                    (if (percentage.asKnown().isPresent) 1 else 0) +
                                    (if (upperBound.asKnown().isPresent) 1 else 0)

                            override fun equals(other: Any?): Boolean {
                                if (this === other) {
                                    return true
                                }

                                return other is Tier &&
                                    lowerBound == other.lowerBound &&
                                    percentage == other.percentage &&
                                    upperBound == other.upperBound &&
                                    additionalProperties == other.additionalProperties
                            }

                            private val hashCode: Int by lazy {
                                Objects.hash(
                                    lowerBound,
                                    percentage,
                                    upperBound,
                                    additionalProperties,
                                )
                            }

                            override fun hashCode(): Int = hashCode

                            override fun toString() =
                                "Tier{lowerBound=$lowerBound, percentage=$percentage, upperBound=$upperBound, additionalProperties=$additionalProperties}"
                        }

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is TieredPercentageDiscount &&
                                id == other.id &&
                                adjustmentType == other.adjustmentType &&
                                amount == other.amount &&
                                appliesToPriceIds == other.appliesToPriceIds &&
                                filters == other.filters &&
                                isInvoiceLevel == other.isInvoiceLevel &&
                                reason == other.reason &&
                                replacesAdjustmentId == other.replacesAdjustmentId &&
                                tiers == other.tiers &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(
                                id,
                                adjustmentType,
                                amount,
                                appliesToPriceIds,
                                filters,
                                isInvoiceLevel,
                                reason,
                                replacesAdjustmentId,
                                tiers,
                                additionalProperties,
                            )
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "TieredPercentageDiscount{id=$id, adjustmentType=$adjustmentType, amount=$amount, appliesToPriceIds=$appliesToPriceIds, filters=$filters, isInvoiceLevel=$isInvoiceLevel, reason=$reason, replacesAdjustmentId=$replacesAdjustmentId, tiers=$tiers, additionalProperties=$additionalProperties}"
                    }
                }

                @JsonDeserialize(using = SubLineItem.Deserializer::class)
                @JsonSerialize(using = SubLineItem.Serializer::class)
                class SubLineItem
                private constructor(
                    private val matrix: MatrixSubLineItem? = null,
                    private val tier: TierSubLineItem? = null,
                    private val null_: OtherSubLineItem? = null,
                    private val _json: JsonValue? = null,
                ) {

                    fun matrix(): Optional<MatrixSubLineItem> = Optional.ofNullable(matrix)

                    fun tier(): Optional<TierSubLineItem> = Optional.ofNullable(tier)

                    fun null_(): Optional<OtherSubLineItem> = Optional.ofNullable(null_)

                    fun isMatrix(): Boolean = matrix != null

                    fun isTier(): Boolean = tier != null

                    fun isNull(): Boolean = null_ != null

                    fun asMatrix(): MatrixSubLineItem = matrix.getOrThrow("matrix")

                    fun asTier(): TierSubLineItem = tier.getOrThrow("tier")

                    fun asNull(): OtherSubLineItem = null_.getOrThrow("null_")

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
                     * Optional<String> result = subLineItem.accept(new SubLineItem.Visitor<Optional<String>>() {
                     *     @Override
                     *     public Optional<String> visitMatrix(MatrixSubLineItem matrix) {
                     *         return Optional.of(matrix.toString());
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
                            matrix != null -> visitor.visitMatrix(matrix)
                            tier != null -> visitor.visitTier(tier)
                            null_ != null -> visitor.visitNull(null_)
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
                    fun validate(): SubLineItem = apply {
                        if (validated) {
                            return@apply
                        }

                        accept(
                            object : Visitor<Unit> {
                                override fun visitMatrix(matrix: MatrixSubLineItem) {
                                    matrix.validate()
                                }

                                override fun visitTier(tier: TierSubLineItem) {
                                    tier.validate()
                                }

                                override fun visitNull(null_: OtherSubLineItem) {
                                    null_.validate()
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
                                override fun visitMatrix(matrix: MatrixSubLineItem) =
                                    matrix.validity()

                                override fun visitTier(tier: TierSubLineItem) = tier.validity()

                                override fun visitNull(null_: OtherSubLineItem) = null_.validity()

                                override fun unknown(json: JsonValue?) = 0
                            }
                        )

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is SubLineItem &&
                            matrix == other.matrix &&
                            tier == other.tier &&
                            null_ == other.null_
                    }

                    override fun hashCode(): Int = Objects.hash(matrix, tier, null_)

                    override fun toString(): String =
                        when {
                            matrix != null -> "SubLineItem{matrix=$matrix}"
                            tier != null -> "SubLineItem{tier=$tier}"
                            null_ != null -> "SubLineItem{null_=$null_}"
                            _json != null -> "SubLineItem{_unknown=$_json}"
                            else -> throw IllegalStateException("Invalid SubLineItem")
                        }

                    companion object {

                        @JvmStatic
                        fun ofMatrix(matrix: MatrixSubLineItem) = SubLineItem(matrix = matrix)

                        @JvmStatic fun ofTier(tier: TierSubLineItem) = SubLineItem(tier = tier)

                        @JvmStatic fun ofNull(null_: OtherSubLineItem) = SubLineItem(null_ = null_)
                    }

                    /**
                     * An interface that defines how to map each variant of [SubLineItem] to a value
                     * of type [T].
                     */
                    interface Visitor<out T> {

                        fun visitMatrix(matrix: MatrixSubLineItem): T

                        fun visitTier(tier: TierSubLineItem): T

                        fun visitNull(null_: OtherSubLineItem): T

                        /**
                         * Maps an unknown variant of [SubLineItem] to a value of type [T].
                         *
                         * An instance of [SubLineItem] can contain an unknown variant if it was
                         * deserialized from data that doesn't match any known variant. For example,
                         * if the SDK is on an older version than the API, then the API may respond
                         * with new variants that the SDK is unaware of.
                         *
                         * @throws OrbInvalidDataException in the default implementation.
                         */
                        fun unknown(json: JsonValue?): T {
                            throw OrbInvalidDataException("Unknown SubLineItem: $json")
                        }
                    }

                    internal class Deserializer :
                        BaseDeserializer<SubLineItem>(SubLineItem::class) {

                        override fun ObjectCodec.deserialize(node: JsonNode): SubLineItem {
                            val json = JsonValue.fromJsonNode(node)
                            val type =
                                json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                            when (type) {
                                "matrix" -> {
                                    return tryDeserialize(node, jacksonTypeRef<MatrixSubLineItem>())
                                        ?.let { SubLineItem(matrix = it, _json = json) }
                                        ?: SubLineItem(_json = json)
                                }
                                "tier" -> {
                                    return tryDeserialize(node, jacksonTypeRef<TierSubLineItem>())
                                        ?.let { SubLineItem(tier = it, _json = json) }
                                        ?: SubLineItem(_json = json)
                                }
                                "'null'" -> {
                                    return tryDeserialize(node, jacksonTypeRef<OtherSubLineItem>())
                                        ?.let { SubLineItem(null_ = it, _json = json) }
                                        ?: SubLineItem(_json = json)
                                }
                            }

                            return SubLineItem(_json = json)
                        }
                    }

                    internal class Serializer : BaseSerializer<SubLineItem>(SubLineItem::class) {

                        override fun serialize(
                            value: SubLineItem,
                            generator: JsonGenerator,
                            provider: SerializerProvider,
                        ) {
                            when {
                                value.matrix != null -> generator.writeObject(value.matrix)
                                value.tier != null -> generator.writeObject(value.tier)
                                value.null_ != null -> generator.writeObject(value.null_)
                                value._json != null -> generator.writeObject(value._json)
                                else -> throw IllegalStateException("Invalid SubLineItem")
                            }
                        }
                    }
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is LineItem &&
                        id == other.id &&
                        adjustedSubtotal == other.adjustedSubtotal &&
                        adjustments == other.adjustments &&
                        amount == other.amount &&
                        creditsApplied == other.creditsApplied &&
                        endDate == other.endDate &&
                        filter == other.filter &&
                        grouping == other.grouping &&
                        name == other.name &&
                        partiallyInvoicedAmount == other.partiallyInvoicedAmount &&
                        price == other.price &&
                        quantity == other.quantity &&
                        startDate == other.startDate &&
                        subLineItems == other.subLineItems &&
                        subtotal == other.subtotal &&
                        taxAmounts == other.taxAmounts &&
                        usageCustomerIds == other.usageCustomerIds &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        id,
                        adjustedSubtotal,
                        adjustments,
                        amount,
                        creditsApplied,
                        endDate,
                        filter,
                        grouping,
                        name,
                        partiallyInvoicedAmount,
                        price,
                        quantity,
                        startDate,
                        subLineItems,
                        subtotal,
                        taxAmounts,
                        usageCustomerIds,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "LineItem{id=$id, adjustedSubtotal=$adjustedSubtotal, adjustments=$adjustments, amount=$amount, creditsApplied=$creditsApplied, endDate=$endDate, filter=$filter, grouping=$grouping, name=$name, partiallyInvoicedAmount=$partiallyInvoicedAmount, price=$price, quantity=$quantity, startDate=$startDate, subLineItems=$subLineItems, subtotal=$subtotal, taxAmounts=$taxAmounts, usageCustomerIds=$usageCustomerIds, additionalProperties=$additionalProperties}"
            }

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

                return other is PreviousAttributes &&
                    amountDue == other.amountDue &&
                    discounts == other.discounts &&
                    dueDate == other.dueDate &&
                    lineItems == other.lineItems &&
                    maximum == other.maximum &&
                    metadata == other.metadata &&
                    minimum == other.minimum &&
                    netTerms == other.netTerms &&
                    subtotal == other.subtotal &&
                    total == other.total &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    amountDue,
                    discounts,
                    dueDate,
                    lineItems,
                    maximum,
                    metadata,
                    minimum,
                    netTerms,
                    subtotal,
                    total,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "PreviousAttributes{amountDue=$amountDue, discounts=$discounts, dueDate=$dueDate, lineItems=$lineItems, maximum=$maximum, metadata=$metadata, minimum=$minimum, netTerms=$netTerms, subtotal=$subtotal, total=$total, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Properties &&
                previousAttributes == other.previousAttributes &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(previousAttributes, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Properties{previousAttributes=$previousAttributes, additionalProperties=$additionalProperties}"
    }

    /** The event this payload describes. */
    class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val INVOICE_EDITED = of("invoice.edited")

            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            INVOICE_EDITED
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            INVOICE_EDITED,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                INVOICE_EDITED -> Value.INVOICE_EDITED
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws OrbInvalidDataException if this class instance's value is a not a known member.
         */
        fun known(): Known =
            when (this) {
                INVOICE_EDITED -> Known.INVOICE_EDITED
                else -> throw OrbInvalidDataException("Unknown Type: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws OrbInvalidDataException if this class instance's value does not have the expected
         *   primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { OrbInvalidDataException("Value is not a String") }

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
        fun validate(): Type = apply {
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

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is InvoiceEditedStandardWebhookEvent &&
            id == other.id &&
            createdAt == other.createdAt &&
            invoice == other.invoice &&
            payloadStyle == other.payloadStyle &&
            properties == other.properties &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(id, createdAt, invoice, payloadStyle, properties, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "InvoiceEditedStandardWebhookEvent{id=$id, createdAt=$createdAt, invoice=$invoice, payloadStyle=$payloadStyle, properties=$properties, type=$type, additionalProperties=$additionalProperties}"
}
