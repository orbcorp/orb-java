// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.models

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.withorb.api.core.Enum
import com.withorb.api.core.ExcludeMissing
import com.withorb.api.core.JsonField
import com.withorb.api.core.JsonMissing
import com.withorb.api.core.JsonValue
import com.withorb.api.core.checkKnown
import com.withorb.api.core.checkRequired
import com.withorb.api.core.toImmutable
import com.withorb.api.errors.OrbInvalidDataException
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Issued when a dunning schedule is created for an invoice. */
class InvoiceDunningScheduleCreatedStandardWebhookEvent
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
         * [InvoiceDunningScheduleCreatedStandardWebhookEvent].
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

    /** A builder for [InvoiceDunningScheduleCreatedStandardWebhookEvent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var invoice: JsonField<Invoice>? = null
        private var payloadStyle: JsonField<PayloadStyle>? = null
        private var properties: JsonField<Properties>? = null
        private var type: JsonField<Type>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            invoiceDunningScheduleCreatedStandardWebhookEvent:
                InvoiceDunningScheduleCreatedStandardWebhookEvent
        ) = apply {
            id = invoiceDunningScheduleCreatedStandardWebhookEvent.id
            createdAt = invoiceDunningScheduleCreatedStandardWebhookEvent.createdAt
            invoice = invoiceDunningScheduleCreatedStandardWebhookEvent.invoice
            payloadStyle = invoiceDunningScheduleCreatedStandardWebhookEvent.payloadStyle
            properties = invoiceDunningScheduleCreatedStandardWebhookEvent.properties
            type = invoiceDunningScheduleCreatedStandardWebhookEvent.type
            additionalProperties =
                invoiceDunningScheduleCreatedStandardWebhookEvent.additionalProperties
                    .toMutableMap()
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
         * Returns an immutable instance of [InvoiceDunningScheduleCreatedStandardWebhookEvent].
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
        fun build(): InvoiceDunningScheduleCreatedStandardWebhookEvent =
            InvoiceDunningScheduleCreatedStandardWebhookEvent(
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
    fun validate(): InvoiceDunningScheduleCreatedStandardWebhookEvent = apply {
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
        private val dunningSchedule: JsonField<DunningSchedule>,
        private val dunningSteps: JsonField<List<DunningStep>>,
        private val source: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("dunning_schedule")
            @ExcludeMissing
            dunningSchedule: JsonField<DunningSchedule> = JsonMissing.of(),
            @JsonProperty("dunning_steps")
            @ExcludeMissing
            dunningSteps: JsonField<List<DunningStep>> = JsonMissing.of(),
            @JsonProperty("source") @ExcludeMissing source: JsonField<String> = JsonMissing.of(),
        ) : this(dunningSchedule, dunningSteps, source, mutableMapOf())

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun dunningSchedule(): DunningSchedule = dunningSchedule.getRequired("dunning_schedule")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun dunningSteps(): List<DunningStep> = dunningSteps.getRequired("dunning_steps")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun source(): String = source.getRequired("source")

        /**
         * Returns the raw JSON value of [dunningSchedule].
         *
         * Unlike [dunningSchedule], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("dunning_schedule")
        @ExcludeMissing
        fun _dunningSchedule(): JsonField<DunningSchedule> = dunningSchedule

        /**
         * Returns the raw JSON value of [dunningSteps].
         *
         * Unlike [dunningSteps], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("dunning_steps")
        @ExcludeMissing
        fun _dunningSteps(): JsonField<List<DunningStep>> = dunningSteps

        /**
         * Returns the raw JSON value of [source].
         *
         * Unlike [source], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("source") @ExcludeMissing fun _source(): JsonField<String> = source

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
             * .dunningSchedule()
             * .dunningSteps()
             * .source()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Properties]. */
        class Builder internal constructor() {

            private var dunningSchedule: JsonField<DunningSchedule>? = null
            private var dunningSteps: JsonField<MutableList<DunningStep>>? = null
            private var source: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(properties: Properties) = apply {
                dunningSchedule = properties.dunningSchedule
                dunningSteps = properties.dunningSteps.map { it.toMutableList() }
                source = properties.source
                additionalProperties = properties.additionalProperties.toMutableMap()
            }

            fun dunningSchedule(dunningSchedule: DunningSchedule) =
                dunningSchedule(JsonField.of(dunningSchedule))

            /**
             * Sets [Builder.dunningSchedule] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dunningSchedule] with a well-typed [DunningSchedule]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun dunningSchedule(dunningSchedule: JsonField<DunningSchedule>) = apply {
                this.dunningSchedule = dunningSchedule
            }

            fun dunningSteps(dunningSteps: List<DunningStep>) =
                dunningSteps(JsonField.of(dunningSteps))

            /**
             * Sets [Builder.dunningSteps] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dunningSteps] with a well-typed `List<DunningStep>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun dunningSteps(dunningSteps: JsonField<List<DunningStep>>) = apply {
                this.dunningSteps = dunningSteps.map { it.toMutableList() }
            }

            /**
             * Adds a single [DunningStep] to [dunningSteps].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addDunningStep(dunningStep: DunningStep) = apply {
                dunningSteps =
                    (dunningSteps ?: JsonField.of(mutableListOf())).also {
                        checkKnown("dunningSteps", it).add(dunningStep)
                    }
            }

            fun source(source: String) = source(JsonField.of(source))

            /**
             * Sets [Builder.source] to an arbitrary JSON value.
             *
             * You should usually call [Builder.source] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun source(source: JsonField<String>) = apply { this.source = source }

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
             * .dunningSchedule()
             * .dunningSteps()
             * .source()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Properties =
                Properties(
                    checkRequired("dunningSchedule", dunningSchedule),
                    checkRequired("dunningSteps", dunningSteps).map { it.toImmutable() },
                    checkRequired("source", source),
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

            dunningSchedule().validate()
            dunningSteps().forEach { it.validate() }
            source()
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
            (dunningSchedule.asKnown().getOrNull()?.validity() ?: 0) +
                (dunningSteps.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (source.asKnown().isPresent) 1 else 0)

        class DunningSchedule
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val completionTime: JsonField<OffsetDateTime>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val invoiceId: JsonField<String>,
            private val modifiedAt: JsonField<OffsetDateTime>,
            private val startTime: JsonField<OffsetDateTime>,
            private val status: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("completion_time")
                @ExcludeMissing
                completionTime: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("invoice_id")
                @ExcludeMissing
                invoiceId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("modified_at")
                @ExcludeMissing
                modifiedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("start_time")
                @ExcludeMissing
                startTime: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of(),
            ) : this(
                completionTime,
                createdAt,
                invoiceId,
                modifiedAt,
                startTime,
                status,
                mutableMapOf(),
            )

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun completionTime(): Optional<OffsetDateTime> =
                completionTime.getOptional("completion_time")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun invoiceId(): String = invoiceId.getRequired("invoice_id")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun modifiedAt(): Optional<OffsetDateTime> = modifiedAt.getOptional("modified_at")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun startTime(): Optional<OffsetDateTime> = startTime.getOptional("start_time")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun status(): String = status.getRequired("status")

            /**
             * Returns the raw JSON value of [completionTime].
             *
             * Unlike [completionTime], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("completion_time")
            @ExcludeMissing
            fun _completionTime(): JsonField<OffsetDateTime> = completionTime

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
             * Returns the raw JSON value of [invoiceId].
             *
             * Unlike [invoiceId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("invoice_id")
            @ExcludeMissing
            fun _invoiceId(): JsonField<String> = invoiceId

            /**
             * Returns the raw JSON value of [modifiedAt].
             *
             * Unlike [modifiedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("modified_at")
            @ExcludeMissing
            fun _modifiedAt(): JsonField<OffsetDateTime> = modifiedAt

            /**
             * Returns the raw JSON value of [startTime].
             *
             * Unlike [startTime], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("start_time")
            @ExcludeMissing
            fun _startTime(): JsonField<OffsetDateTime> = startTime

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<String> = status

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
                 * Returns a mutable builder for constructing an instance of [DunningSchedule].
                 *
                 * The following fields are required:
                 * ```java
                 * .completionTime()
                 * .createdAt()
                 * .invoiceId()
                 * .modifiedAt()
                 * .startTime()
                 * .status()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [DunningSchedule]. */
            class Builder internal constructor() {

                private var completionTime: JsonField<OffsetDateTime>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var invoiceId: JsonField<String>? = null
                private var modifiedAt: JsonField<OffsetDateTime>? = null
                private var startTime: JsonField<OffsetDateTime>? = null
                private var status: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(dunningSchedule: DunningSchedule) = apply {
                    completionTime = dunningSchedule.completionTime
                    createdAt = dunningSchedule.createdAt
                    invoiceId = dunningSchedule.invoiceId
                    modifiedAt = dunningSchedule.modifiedAt
                    startTime = dunningSchedule.startTime
                    status = dunningSchedule.status
                    additionalProperties = dunningSchedule.additionalProperties.toMutableMap()
                }

                fun completionTime(completionTime: OffsetDateTime?) =
                    completionTime(JsonField.ofNullable(completionTime))

                /**
                 * Alias for calling [Builder.completionTime] with `completionTime.orElse(null)`.
                 */
                fun completionTime(completionTime: Optional<OffsetDateTime>) =
                    completionTime(completionTime.getOrNull())

                /**
                 * Sets [Builder.completionTime] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.completionTime] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun completionTime(completionTime: JsonField<OffsetDateTime>) = apply {
                    this.completionTime = completionTime
                }

                fun createdAt(createdAt: OffsetDateTime?) =
                    createdAt(JsonField.ofNullable(createdAt))

                /** Alias for calling [Builder.createdAt] with `createdAt.orElse(null)`. */
                fun createdAt(createdAt: Optional<OffsetDateTime>) =
                    createdAt(createdAt.getOrNull())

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

                fun invoiceId(invoiceId: String) = invoiceId(JsonField.of(invoiceId))

                /**
                 * Sets [Builder.invoiceId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.invoiceId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun invoiceId(invoiceId: JsonField<String>) = apply { this.invoiceId = invoiceId }

                fun modifiedAt(modifiedAt: OffsetDateTime?) =
                    modifiedAt(JsonField.ofNullable(modifiedAt))

                /** Alias for calling [Builder.modifiedAt] with `modifiedAt.orElse(null)`. */
                fun modifiedAt(modifiedAt: Optional<OffsetDateTime>) =
                    modifiedAt(modifiedAt.getOrNull())

                /**
                 * Sets [Builder.modifiedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.modifiedAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun modifiedAt(modifiedAt: JsonField<OffsetDateTime>) = apply {
                    this.modifiedAt = modifiedAt
                }

                fun startTime(startTime: OffsetDateTime?) =
                    startTime(JsonField.ofNullable(startTime))

                /** Alias for calling [Builder.startTime] with `startTime.orElse(null)`. */
                fun startTime(startTime: Optional<OffsetDateTime>) =
                    startTime(startTime.getOrNull())

                /**
                 * Sets [Builder.startTime] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.startTime] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun startTime(startTime: JsonField<OffsetDateTime>) = apply {
                    this.startTime = startTime
                }

                fun status(status: String) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<String>) = apply { this.status = status }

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
                 * Returns an immutable instance of [DunningSchedule].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .completionTime()
                 * .createdAt()
                 * .invoiceId()
                 * .modifiedAt()
                 * .startTime()
                 * .status()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): DunningSchedule =
                    DunningSchedule(
                        checkRequired("completionTime", completionTime),
                        checkRequired("createdAt", createdAt),
                        checkRequired("invoiceId", invoiceId),
                        checkRequired("modifiedAt", modifiedAt),
                        checkRequired("startTime", startTime),
                        checkRequired("status", status),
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
            fun validate(): DunningSchedule = apply {
                if (validated) {
                    return@apply
                }

                completionTime()
                createdAt()
                invoiceId()
                modifiedAt()
                startTime()
                status()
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
                (if (completionTime.asKnown().isPresent) 1 else 0) +
                    (if (createdAt.asKnown().isPresent) 1 else 0) +
                    (if (invoiceId.asKnown().isPresent) 1 else 0) +
                    (if (modifiedAt.asKnown().isPresent) 1 else 0) +
                    (if (startTime.asKnown().isPresent) 1 else 0) +
                    (if (status.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is DunningSchedule &&
                    completionTime == other.completionTime &&
                    createdAt == other.createdAt &&
                    invoiceId == other.invoiceId &&
                    modifiedAt == other.modifiedAt &&
                    startTime == other.startTime &&
                    status == other.status &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    completionTime,
                    createdAt,
                    invoiceId,
                    modifiedAt,
                    startTime,
                    status,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "DunningSchedule{completionTime=$completionTime, createdAt=$createdAt, invoiceId=$invoiceId, modifiedAt=$modifiedAt, startTime=$startTime, status=$status, additionalProperties=$additionalProperties}"
        }

        class DunningStep
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val actions: JsonField<List<String>>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val executionTime: JsonField<OffsetDateTime>,
            private val manuallyTriggeredAt: JsonField<OffsetDateTime>,
            private val modifiedAt: JsonField<OffsetDateTime>,
            private val status: JsonField<String>,
            private val stepNumber: JsonField<Long>,
            private val timestamp: JsonField<OffsetDateTime>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("actions")
                @ExcludeMissing
                actions: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("execution_time")
                @ExcludeMissing
                executionTime: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("manually_triggered_at")
                @ExcludeMissing
                manuallyTriggeredAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("modified_at")
                @ExcludeMissing
                modifiedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("status")
                @ExcludeMissing
                status: JsonField<String> = JsonMissing.of(),
                @JsonProperty("step_number")
                @ExcludeMissing
                stepNumber: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("timestamp")
                @ExcludeMissing
                timestamp: JsonField<OffsetDateTime> = JsonMissing.of(),
            ) : this(
                actions,
                createdAt,
                executionTime,
                manuallyTriggeredAt,
                modifiedAt,
                status,
                stepNumber,
                timestamp,
                mutableMapOf(),
            )

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun actions(): List<String> = actions.getRequired("actions")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun executionTime(): Optional<OffsetDateTime> =
                executionTime.getOptional("execution_time")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun manuallyTriggeredAt(): Optional<OffsetDateTime> =
                manuallyTriggeredAt.getOptional("manually_triggered_at")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun modifiedAt(): Optional<OffsetDateTime> = modifiedAt.getOptional("modified_at")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun status(): String = status.getRequired("status")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun stepNumber(): Optional<Long> = stepNumber.getOptional("step_number")

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun timestamp(): Optional<OffsetDateTime> = timestamp.getOptional("timestamp")

            /**
             * Returns the raw JSON value of [actions].
             *
             * Unlike [actions], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("actions")
            @ExcludeMissing
            fun _actions(): JsonField<List<String>> = actions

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
             * Returns the raw JSON value of [executionTime].
             *
             * Unlike [executionTime], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("execution_time")
            @ExcludeMissing
            fun _executionTime(): JsonField<OffsetDateTime> = executionTime

            /**
             * Returns the raw JSON value of [manuallyTriggeredAt].
             *
             * Unlike [manuallyTriggeredAt], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("manually_triggered_at")
            @ExcludeMissing
            fun _manuallyTriggeredAt(): JsonField<OffsetDateTime> = manuallyTriggeredAt

            /**
             * Returns the raw JSON value of [modifiedAt].
             *
             * Unlike [modifiedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("modified_at")
            @ExcludeMissing
            fun _modifiedAt(): JsonField<OffsetDateTime> = modifiedAt

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<String> = status

            /**
             * Returns the raw JSON value of [stepNumber].
             *
             * Unlike [stepNumber], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("step_number")
            @ExcludeMissing
            fun _stepNumber(): JsonField<Long> = stepNumber

            /**
             * Returns the raw JSON value of [timestamp].
             *
             * Unlike [timestamp], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("timestamp")
            @ExcludeMissing
            fun _timestamp(): JsonField<OffsetDateTime> = timestamp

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
                 * Returns a mutable builder for constructing an instance of [DunningStep].
                 *
                 * The following fields are required:
                 * ```java
                 * .actions()
                 * .createdAt()
                 * .executionTime()
                 * .manuallyTriggeredAt()
                 * .modifiedAt()
                 * .status()
                 * .stepNumber()
                 * .timestamp()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [DunningStep]. */
            class Builder internal constructor() {

                private var actions: JsonField<MutableList<String>>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var executionTime: JsonField<OffsetDateTime>? = null
                private var manuallyTriggeredAt: JsonField<OffsetDateTime>? = null
                private var modifiedAt: JsonField<OffsetDateTime>? = null
                private var status: JsonField<String>? = null
                private var stepNumber: JsonField<Long>? = null
                private var timestamp: JsonField<OffsetDateTime>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(dunningStep: DunningStep) = apply {
                    actions = dunningStep.actions.map { it.toMutableList() }
                    createdAt = dunningStep.createdAt
                    executionTime = dunningStep.executionTime
                    manuallyTriggeredAt = dunningStep.manuallyTriggeredAt
                    modifiedAt = dunningStep.modifiedAt
                    status = dunningStep.status
                    stepNumber = dunningStep.stepNumber
                    timestamp = dunningStep.timestamp
                    additionalProperties = dunningStep.additionalProperties.toMutableMap()
                }

                fun actions(actions: List<String>) = actions(JsonField.of(actions))

                /**
                 * Sets [Builder.actions] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.actions] with a well-typed `List<String>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun actions(actions: JsonField<List<String>>) = apply {
                    this.actions = actions.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [actions].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addAction(action: String) = apply {
                    actions =
                        (actions ?: JsonField.of(mutableListOf())).also {
                            checkKnown("actions", it).add(action)
                        }
                }

                fun createdAt(createdAt: OffsetDateTime?) =
                    createdAt(JsonField.ofNullable(createdAt))

                /** Alias for calling [Builder.createdAt] with `createdAt.orElse(null)`. */
                fun createdAt(createdAt: Optional<OffsetDateTime>) =
                    createdAt(createdAt.getOrNull())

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

                fun executionTime(executionTime: OffsetDateTime?) =
                    executionTime(JsonField.ofNullable(executionTime))

                /** Alias for calling [Builder.executionTime] with `executionTime.orElse(null)`. */
                fun executionTime(executionTime: Optional<OffsetDateTime>) =
                    executionTime(executionTime.getOrNull())

                /**
                 * Sets [Builder.executionTime] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.executionTime] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun executionTime(executionTime: JsonField<OffsetDateTime>) = apply {
                    this.executionTime = executionTime
                }

                fun manuallyTriggeredAt(manuallyTriggeredAt: OffsetDateTime?) =
                    manuallyTriggeredAt(JsonField.ofNullable(manuallyTriggeredAt))

                /**
                 * Alias for calling [Builder.manuallyTriggeredAt] with
                 * `manuallyTriggeredAt.orElse(null)`.
                 */
                fun manuallyTriggeredAt(manuallyTriggeredAt: Optional<OffsetDateTime>) =
                    manuallyTriggeredAt(manuallyTriggeredAt.getOrNull())

                /**
                 * Sets [Builder.manuallyTriggeredAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.manuallyTriggeredAt] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun manuallyTriggeredAt(manuallyTriggeredAt: JsonField<OffsetDateTime>) = apply {
                    this.manuallyTriggeredAt = manuallyTriggeredAt
                }

                fun modifiedAt(modifiedAt: OffsetDateTime?) =
                    modifiedAt(JsonField.ofNullable(modifiedAt))

                /** Alias for calling [Builder.modifiedAt] with `modifiedAt.orElse(null)`. */
                fun modifiedAt(modifiedAt: Optional<OffsetDateTime>) =
                    modifiedAt(modifiedAt.getOrNull())

                /**
                 * Sets [Builder.modifiedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.modifiedAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun modifiedAt(modifiedAt: JsonField<OffsetDateTime>) = apply {
                    this.modifiedAt = modifiedAt
                }

                fun status(status: String) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<String>) = apply { this.status = status }

                fun stepNumber(stepNumber: Long?) = stepNumber(JsonField.ofNullable(stepNumber))

                /**
                 * Alias for [Builder.stepNumber].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun stepNumber(stepNumber: Long) = stepNumber(stepNumber as Long?)

                /** Alias for calling [Builder.stepNumber] with `stepNumber.orElse(null)`. */
                fun stepNumber(stepNumber: Optional<Long>) = stepNumber(stepNumber.getOrNull())

                /**
                 * Sets [Builder.stepNumber] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.stepNumber] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun stepNumber(stepNumber: JsonField<Long>) = apply { this.stepNumber = stepNumber }

                fun timestamp(timestamp: OffsetDateTime?) =
                    timestamp(JsonField.ofNullable(timestamp))

                /** Alias for calling [Builder.timestamp] with `timestamp.orElse(null)`. */
                fun timestamp(timestamp: Optional<OffsetDateTime>) =
                    timestamp(timestamp.getOrNull())

                /**
                 * Sets [Builder.timestamp] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.timestamp] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun timestamp(timestamp: JsonField<OffsetDateTime>) = apply {
                    this.timestamp = timestamp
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
                 * Returns an immutable instance of [DunningStep].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .actions()
                 * .createdAt()
                 * .executionTime()
                 * .manuallyTriggeredAt()
                 * .modifiedAt()
                 * .status()
                 * .stepNumber()
                 * .timestamp()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): DunningStep =
                    DunningStep(
                        checkRequired("actions", actions).map { it.toImmutable() },
                        checkRequired("createdAt", createdAt),
                        checkRequired("executionTime", executionTime),
                        checkRequired("manuallyTriggeredAt", manuallyTriggeredAt),
                        checkRequired("modifiedAt", modifiedAt),
                        checkRequired("status", status),
                        checkRequired("stepNumber", stepNumber),
                        checkRequired("timestamp", timestamp),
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
            fun validate(): DunningStep = apply {
                if (validated) {
                    return@apply
                }

                actions()
                createdAt()
                executionTime()
                manuallyTriggeredAt()
                modifiedAt()
                status()
                stepNumber()
                timestamp()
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
                (actions.asKnown().getOrNull()?.size ?: 0) +
                    (if (createdAt.asKnown().isPresent) 1 else 0) +
                    (if (executionTime.asKnown().isPresent) 1 else 0) +
                    (if (manuallyTriggeredAt.asKnown().isPresent) 1 else 0) +
                    (if (modifiedAt.asKnown().isPresent) 1 else 0) +
                    (if (status.asKnown().isPresent) 1 else 0) +
                    (if (stepNumber.asKnown().isPresent) 1 else 0) +
                    (if (timestamp.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is DunningStep &&
                    actions == other.actions &&
                    createdAt == other.createdAt &&
                    executionTime == other.executionTime &&
                    manuallyTriggeredAt == other.manuallyTriggeredAt &&
                    modifiedAt == other.modifiedAt &&
                    status == other.status &&
                    stepNumber == other.stepNumber &&
                    timestamp == other.timestamp &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    actions,
                    createdAt,
                    executionTime,
                    manuallyTriggeredAt,
                    modifiedAt,
                    status,
                    stepNumber,
                    timestamp,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "DunningStep{actions=$actions, createdAt=$createdAt, executionTime=$executionTime, manuallyTriggeredAt=$manuallyTriggeredAt, modifiedAt=$modifiedAt, status=$status, stepNumber=$stepNumber, timestamp=$timestamp, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Properties &&
                dunningSchedule == other.dunningSchedule &&
                dunningSteps == other.dunningSteps &&
                source == other.source &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(dunningSchedule, dunningSteps, source, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Properties{dunningSchedule=$dunningSchedule, dunningSteps=$dunningSteps, source=$source, additionalProperties=$additionalProperties}"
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

            @JvmField val INVOICE_DUNNING_SCHEDULE_CREATED = of("invoice.dunning_schedule_created")

            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            INVOICE_DUNNING_SCHEDULE_CREATED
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
            INVOICE_DUNNING_SCHEDULE_CREATED,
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
                INVOICE_DUNNING_SCHEDULE_CREATED -> Value.INVOICE_DUNNING_SCHEDULE_CREATED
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
                INVOICE_DUNNING_SCHEDULE_CREATED -> Known.INVOICE_DUNNING_SCHEDULE_CREATED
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

        return other is InvoiceDunningScheduleCreatedStandardWebhookEvent &&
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
        "InvoiceDunningScheduleCreatedStandardWebhookEvent{id=$id, createdAt=$createdAt, invoice=$invoice, payloadStyle=$payloadStyle, properties=$properties, type=$type, additionalProperties=$additionalProperties}"
}
