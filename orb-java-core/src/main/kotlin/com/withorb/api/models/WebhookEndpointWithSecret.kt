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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** A newly created webhook endpoint, along with the secret used to sign its webhook events. */
class WebhookEndpointWithSecret
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val enabled: JsonField<Boolean>,
    private val enabledEventTypes: JsonField<List<String>>,
    private val payloadStyle: JsonField<PayloadStyle>,
    private val secret: JsonField<String>,
    private val url: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("enabled") @ExcludeMissing enabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("enabled_event_types")
        @ExcludeMissing
        enabledEventTypes: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("payload_style")
        @ExcludeMissing
        payloadStyle: JsonField<PayloadStyle> = JsonMissing.of(),
        @JsonProperty("secret") @ExcludeMissing secret: JsonField<String> = JsonMissing.of(),
        @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
    ) : this(id, createdAt, enabled, enabledEventTypes, payloadStyle, secret, url, mutableMapOf())

    /**
     * The Orb-assigned unique identifier for the webhook endpoint.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * The time the webhook endpoint was created.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * Whether Orb sends webhook events to this endpoint.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun enabled(): Boolean = enabled.getRequired("enabled")

    /**
     * The webhook event types sent to this endpoint. An endpoint created without a list is
     * subscribed to every event type available to the account when it's created. Event types Orb
     * adds later aren't sent to it until you add them with the update endpoint.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun enabledEventTypes(): Optional<List<String>> =
        enabledEventTypes.getOptional("enabled_event_types")

    /**
     * The payload style of the webhook events sent to this endpoint. `standard` payloads include
     * each object's own fields and references to related objects, without invoice line items or
     * subscription price intervals. `expanded` payloads include every object fully expanded.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun payloadStyle(): PayloadStyle = payloadStyle.getRequired("payload_style")

    /**
     * The secret used to sign the webhook events sent to this endpoint. Only returned when the
     * endpoint is created.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun secret(): String = secret.getRequired("secret")

    /**
     * The HTTPS URL that Orb sends webhook events to.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun url(): String = url.getRequired("url")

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
     * Returns the raw JSON value of [enabled].
     *
     * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

    /**
     * Returns the raw JSON value of [enabledEventTypes].
     *
     * Unlike [enabledEventTypes], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("enabled_event_types")
    @ExcludeMissing
    fun _enabledEventTypes(): JsonField<List<String>> = enabledEventTypes

    /**
     * Returns the raw JSON value of [payloadStyle].
     *
     * Unlike [payloadStyle], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("payload_style")
    @ExcludeMissing
    fun _payloadStyle(): JsonField<PayloadStyle> = payloadStyle

    /**
     * Returns the raw JSON value of [secret].
     *
     * Unlike [secret], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("secret") @ExcludeMissing fun _secret(): JsonField<String> = secret

    /**
     * Returns the raw JSON value of [url].
     *
     * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<String> = url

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
         * Returns a mutable builder for constructing an instance of [WebhookEndpointWithSecret].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .enabled()
         * .enabledEventTypes()
         * .payloadStyle()
         * .secret()
         * .url()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [WebhookEndpointWithSecret]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var enabled: JsonField<Boolean>? = null
        private var enabledEventTypes: JsonField<MutableList<String>>? = null
        private var payloadStyle: JsonField<PayloadStyle>? = null
        private var secret: JsonField<String>? = null
        private var url: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(webhookEndpointWithSecret: WebhookEndpointWithSecret) = apply {
            id = webhookEndpointWithSecret.id
            createdAt = webhookEndpointWithSecret.createdAt
            enabled = webhookEndpointWithSecret.enabled
            enabledEventTypes =
                webhookEndpointWithSecret.enabledEventTypes.map { it.toMutableList() }
            payloadStyle = webhookEndpointWithSecret.payloadStyle
            secret = webhookEndpointWithSecret.secret
            url = webhookEndpointWithSecret.url
            additionalProperties = webhookEndpointWithSecret.additionalProperties.toMutableMap()
        }

        /** The Orb-assigned unique identifier for the webhook endpoint. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** The time the webhook endpoint was created. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** Whether Orb sends webhook events to this endpoint. */
        fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

        /**
         * Sets [Builder.enabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

        /**
         * The webhook event types sent to this endpoint. An endpoint created without a list is
         * subscribed to every event type available to the account when it's created. Event types
         * Orb adds later aren't sent to it until you add them with the update endpoint.
         */
        fun enabledEventTypes(enabledEventTypes: List<String>?) =
            enabledEventTypes(JsonField.ofNullable(enabledEventTypes))

        /** Alias for calling [Builder.enabledEventTypes] with `enabledEventTypes.orElse(null)`. */
        fun enabledEventTypes(enabledEventTypes: Optional<List<String>>) =
            enabledEventTypes(enabledEventTypes.getOrNull())

        /**
         * Sets [Builder.enabledEventTypes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabledEventTypes] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun enabledEventTypes(enabledEventTypes: JsonField<List<String>>) = apply {
            this.enabledEventTypes = enabledEventTypes.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [enabledEventTypes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEnabledEventType(enabledEventType: String) = apply {
            enabledEventTypes =
                (enabledEventTypes ?: JsonField.of(mutableListOf())).also {
                    checkKnown("enabledEventTypes", it).add(enabledEventType)
                }
        }

        /**
         * The payload style of the webhook events sent to this endpoint. `standard` payloads
         * include each object's own fields and references to related objects, without invoice line
         * items or subscription price intervals. `expanded` payloads include every object fully
         * expanded.
         */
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

        /**
         * The secret used to sign the webhook events sent to this endpoint. Only returned when the
         * endpoint is created.
         */
        fun secret(secret: String) = secret(JsonField.of(secret))

        /**
         * Sets [Builder.secret] to an arbitrary JSON value.
         *
         * You should usually call [Builder.secret] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun secret(secret: JsonField<String>) = apply { this.secret = secret }

        /** The HTTPS URL that Orb sends webhook events to. */
        fun url(url: String) = url(JsonField.of(url))

        /**
         * Sets [Builder.url] to an arbitrary JSON value.
         *
         * You should usually call [Builder.url] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun url(url: JsonField<String>) = apply { this.url = url }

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
         * Returns an immutable instance of [WebhookEndpointWithSecret].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .enabled()
         * .enabledEventTypes()
         * .payloadStyle()
         * .secret()
         * .url()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): WebhookEndpointWithSecret =
            WebhookEndpointWithSecret(
                checkRequired("id", id),
                checkRequired("createdAt", createdAt),
                checkRequired("enabled", enabled),
                checkRequired("enabledEventTypes", enabledEventTypes).map { it.toImmutable() },
                checkRequired("payloadStyle", payloadStyle),
                checkRequired("secret", secret),
                checkRequired("url", url),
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
    fun validate(): WebhookEndpointWithSecret = apply {
        if (validated) {
            return@apply
        }

        id()
        createdAt()
        enabled()
        enabledEventTypes()
        payloadStyle().validate()
        secret()
        url()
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
            (if (enabled.asKnown().isPresent) 1 else 0) +
            (enabledEventTypes.asKnown().getOrNull()?.size ?: 0) +
            (payloadStyle.asKnown().getOrNull()?.validity() ?: 0) +
            (if (secret.asKnown().isPresent) 1 else 0) +
            (if (url.asKnown().isPresent) 1 else 0)

    /**
     * The payload style of the webhook events sent to this endpoint. `standard` payloads include
     * each object's own fields and references to related objects, without invoice line items or
     * subscription price intervals. `expanded` payloads include every object fully expanded.
     */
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

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is WebhookEndpointWithSecret &&
            id == other.id &&
            createdAt == other.createdAt &&
            enabled == other.enabled &&
            enabledEventTypes == other.enabledEventTypes &&
            payloadStyle == other.payloadStyle &&
            secret == other.secret &&
            url == other.url &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            createdAt,
            enabled,
            enabledEventTypes,
            payloadStyle,
            secret,
            url,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "WebhookEndpointWithSecret{id=$id, createdAt=$createdAt, enabled=$enabled, enabledEventTypes=$enabledEventTypes, payloadStyle=$payloadStyle, secret=$secret, url=$url, additionalProperties=$additionalProperties}"
}
