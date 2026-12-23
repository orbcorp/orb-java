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
import com.withorb.api.core.checkKnown
import com.withorb.api.core.checkRequired
import com.withorb.api.core.getOrThrow
import com.withorb.api.core.http.Headers
import com.withorb.api.core.http.QueryParams
import com.withorb.api.core.toImmutable
import com.withorb.api.errors.OrbInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * This endpoint can be used to update the `payment_provider`, `payment_provider_id`, `name`,
 * `email`, `email_delivery`, `tax_id`, `auto_collection`, `metadata`, `shipping_address`,
 * `billing_address`, `additional_emails`, and `currency` of an existing customer. `currency` can
 * only be set if it has not already been set on the customer. Other fields on a customer are
 * currently immutable.
 */
class CustomerUpdateParams
private constructor(
    private val customerId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun customerId(): Optional<String> = Optional.ofNullable(customerId)

    /**
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun accountingSyncConfiguration(): Optional<NewAccountingSyncConfiguration> =
        body.accountingSyncConfiguration()

    /**
     * Additional email addresses for this customer. If populated, these email addresses will be
     * CC'd for customer communications. The total number of email addresses (including the primary
     * email) cannot exceed 50.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun additionalEmails(): Optional<List<String>> = body.additionalEmails()

    /**
     * Used to determine if invoices for this customer will automatically attempt to charge a saved
     * payment method, if available. This parameter defaults to `True` when a payment provider is
     * provided on customer creation.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun autoCollection(): Optional<Boolean> = body.autoCollection()

    /**
     * Used to determine if invoices for this customer will be automatically issued. If true,
     * invoices will be automatically issued. If false, invoices will require manual approval.If
     * `null` is specified, the customer's auto issuance setting will be inherited from the
     * account-level setting.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun autoIssuance(): Optional<Boolean> = body.autoIssuance()

    /**
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun billingAddress(): Optional<AddressInput> = body.billingAddress()

    /**
     * The Orb ID of the active billing entity to set as this customer's default entity. Pass `null`
     * to clear it.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun billingEntityId(): Optional<String> = body.billingEntityId()

    /**
     * An ISO 4217 currency string used for the customer's invoices and balance. This can only be
     * set if the customer does not already have a currency configured. If not set at creation or
     * update time, it will be set at subscription creation time.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun currency(): Optional<String> = body.currency()

    /**
     * The Orb ID of the payment method to set as this customer's default. Pass `null` to clear the
     * customer's default payment method.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun defaultPaymentMethodId(): Optional<String> = body.defaultPaymentMethodId()

    /**
     * A valid customer email, to be used for invoicing and notifications.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun email(): Optional<String> = body.email()

    /**
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun emailDelivery(): Optional<Boolean> = body.emailDelivery()

    /**
     * The external customer ID. This can only be set if the customer has no existing external
     * customer ID. Since this action may change usage quantities for all existing subscriptions, it
     * is disallowed if the customer has issued invoices with usage line items and subject to the
     * same restrictions as backdated subscription creation.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun externalCustomerId(): Optional<String> = body.externalCustomerId()

    /**
     * The hierarchical relationships for this customer.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun hierarchy(): Optional<CustomerHierarchyConfig> = body.hierarchy()

    /**
     * Settings Orb passes to a third-party invoicing provider (currently Stripe Invoicing) when it
     * creates this customer's invoices there. Only used when the customer's `payment_provider` is
     * `stripe_invoice`; it has no effect on invoices issued through Orb Invoicing. Applies to
     * invoices synced after it's set. To limit the payment methods Orb uses when it collects
     * payment itself, use `payment_configuration`. Replaces the customer's current invoicing
     * provider configuration; pass `null` to clear it.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun invoicingProviderConfiguration(): Optional<InvoicingProviderConfiguration> =
        body.invoicingProviderConfiguration()

    /**
     * User-specified key/value pairs for the resource. Individual keys can be removed by setting
     * the value to `null`, and the entire metadata mapping can be cleared by setting `metadata` to
     * `null`.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun metadata(): Optional<Metadata> = body.metadata()

    /**
     * The full name of the customer
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * Payment configuration for the customer, applicable when using Orb Invoicing with a supported
     * payment provider such as Stripe.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun paymentConfiguration(): Optional<PaymentConfiguration> = body.paymentConfiguration()

    /**
     * This is used for creating charges or invoices in an external system via Orb. When not in test
     * mode:
     * - the connection must first be configured in the Orb webapp.
     * - if the provider is an invoicing provider (`stripe_invoice`, `quickbooks`, `bill.com`,
     *   `netsuite`), any product mappings must first be configured with the Orb team.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun paymentProvider(): Optional<PaymentProvider> = body.paymentProvider()

    /**
     * The ID of this customer in an external payments solution, such as Stripe. This is used for
     * creating charges or invoices in the external system via Orb.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun paymentProviderId(): Optional<String> = body.paymentProviderId()

    /**
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun reportingConfiguration(): Optional<NewReportingConfiguration> =
        body.reportingConfiguration()

    /**
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun shippingAddress(): Optional<AddressInput> = body.shippingAddress()

    /**
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun taxConfiguration(): Optional<TaxConfiguration> = body.taxConfiguration()

    /**
     * Tax IDs are commonly required to be displayed on customer invoices, which are added to the
     * headers of invoices.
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
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun taxId(): Optional<CustomerTaxId> = body.taxId()

    /**
     * Every tax ID for a customer that holds more than one, for example a federal and a provincial
     * registration. Replaces all of the customer's tax IDs when sent; can't be sent with `tax_id`.
     *
     * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun taxIds(): Optional<List<CustomerTaxId>> = body.taxIds()

    /**
     * Returns the raw JSON value of [accountingSyncConfiguration].
     *
     * Unlike [accountingSyncConfiguration], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _accountingSyncConfiguration(): JsonField<NewAccountingSyncConfiguration> =
        body._accountingSyncConfiguration()

    /**
     * Returns the raw JSON value of [additionalEmails].
     *
     * Unlike [additionalEmails], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _additionalEmails(): JsonField<List<String>> = body._additionalEmails()

    /**
     * Returns the raw JSON value of [autoCollection].
     *
     * Unlike [autoCollection], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _autoCollection(): JsonField<Boolean> = body._autoCollection()

    /**
     * Returns the raw JSON value of [autoIssuance].
     *
     * Unlike [autoIssuance], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _autoIssuance(): JsonField<Boolean> = body._autoIssuance()

    /**
     * Returns the raw JSON value of [billingAddress].
     *
     * Unlike [billingAddress], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _billingAddress(): JsonField<AddressInput> = body._billingAddress()

    /**
     * Returns the raw JSON value of [billingEntityId].
     *
     * Unlike [billingEntityId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _billingEntityId(): JsonField<String> = body._billingEntityId()

    /**
     * Returns the raw JSON value of [currency].
     *
     * Unlike [currency], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _currency(): JsonField<String> = body._currency()

    /**
     * Returns the raw JSON value of [defaultPaymentMethodId].
     *
     * Unlike [defaultPaymentMethodId], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _defaultPaymentMethodId(): JsonField<String> = body._defaultPaymentMethodId()

    /**
     * Returns the raw JSON value of [email].
     *
     * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _email(): JsonField<String> = body._email()

    /**
     * Returns the raw JSON value of [emailDelivery].
     *
     * Unlike [emailDelivery], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _emailDelivery(): JsonField<Boolean> = body._emailDelivery()

    /**
     * Returns the raw JSON value of [externalCustomerId].
     *
     * Unlike [externalCustomerId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _externalCustomerId(): JsonField<String> = body._externalCustomerId()

    /**
     * Returns the raw JSON value of [hierarchy].
     *
     * Unlike [hierarchy], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _hierarchy(): JsonField<CustomerHierarchyConfig> = body._hierarchy()

    /**
     * Returns the raw JSON value of [invoicingProviderConfiguration].
     *
     * Unlike [invoicingProviderConfiguration], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _invoicingProviderConfiguration(): JsonField<InvoicingProviderConfiguration> =
        body._invoicingProviderConfiguration()

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _metadata(): JsonField<Metadata> = body._metadata()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [paymentConfiguration].
     *
     * Unlike [paymentConfiguration], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _paymentConfiguration(): JsonField<PaymentConfiguration> = body._paymentConfiguration()

    /**
     * Returns the raw JSON value of [paymentProvider].
     *
     * Unlike [paymentProvider], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _paymentProvider(): JsonField<PaymentProvider> = body._paymentProvider()

    /**
     * Returns the raw JSON value of [paymentProviderId].
     *
     * Unlike [paymentProviderId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _paymentProviderId(): JsonField<String> = body._paymentProviderId()

    /**
     * Returns the raw JSON value of [reportingConfiguration].
     *
     * Unlike [reportingConfiguration], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _reportingConfiguration(): JsonField<NewReportingConfiguration> =
        body._reportingConfiguration()

    /**
     * Returns the raw JSON value of [shippingAddress].
     *
     * Unlike [shippingAddress], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _shippingAddress(): JsonField<AddressInput> = body._shippingAddress()

    /**
     * Returns the raw JSON value of [taxConfiguration].
     *
     * Unlike [taxConfiguration], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _taxConfiguration(): JsonField<TaxConfiguration> = body._taxConfiguration()

    /**
     * Returns the raw JSON value of [taxId].
     *
     * Unlike [taxId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _taxId(): JsonField<CustomerTaxId> = body._taxId()

    /**
     * Returns the raw JSON value of [taxIds].
     *
     * Unlike [taxIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _taxIds(): JsonField<List<CustomerTaxId>> = body._taxIds()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): CustomerUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [CustomerUpdateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CustomerUpdateParams]. */
    class Builder internal constructor() {

        private var customerId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(customerUpdateParams: CustomerUpdateParams) = apply {
            customerId = customerUpdateParams.customerId
            body = customerUpdateParams.body.toBuilder()
            additionalHeaders = customerUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = customerUpdateParams.additionalQueryParams.toBuilder()
        }

        fun customerId(customerId: String?) = apply { this.customerId = customerId }

        /** Alias for calling [Builder.customerId] with `customerId.orElse(null)`. */
        fun customerId(customerId: Optional<String>) = customerId(customerId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [accountingSyncConfiguration]
         * - [additionalEmails]
         * - [autoCollection]
         * - [autoIssuance]
         * - [billingAddress]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun accountingSyncConfiguration(
            accountingSyncConfiguration: NewAccountingSyncConfiguration?
        ) = apply { body.accountingSyncConfiguration(accountingSyncConfiguration) }

        /**
         * Alias for calling [Builder.accountingSyncConfiguration] with
         * `accountingSyncConfiguration.orElse(null)`.
         */
        fun accountingSyncConfiguration(
            accountingSyncConfiguration: Optional<NewAccountingSyncConfiguration>
        ) = accountingSyncConfiguration(accountingSyncConfiguration.getOrNull())

        /**
         * Sets [Builder.accountingSyncConfiguration] to an arbitrary JSON value.
         *
         * You should usually call [Builder.accountingSyncConfiguration] with a well-typed
         * [NewAccountingSyncConfiguration] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun accountingSyncConfiguration(
            accountingSyncConfiguration: JsonField<NewAccountingSyncConfiguration>
        ) = apply { body.accountingSyncConfiguration(accountingSyncConfiguration) }

        /**
         * Additional email addresses for this customer. If populated, these email addresses will be
         * CC'd for customer communications. The total number of email addresses (including the
         * primary email) cannot exceed 50.
         */
        fun additionalEmails(additionalEmails: List<String>?) = apply {
            body.additionalEmails(additionalEmails)
        }

        /** Alias for calling [Builder.additionalEmails] with `additionalEmails.orElse(null)`. */
        fun additionalEmails(additionalEmails: Optional<List<String>>) =
            additionalEmails(additionalEmails.getOrNull())

        /**
         * Sets [Builder.additionalEmails] to an arbitrary JSON value.
         *
         * You should usually call [Builder.additionalEmails] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun additionalEmails(additionalEmails: JsonField<List<String>>) = apply {
            body.additionalEmails(additionalEmails)
        }

        /**
         * Adds a single [String] to [additionalEmails].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAdditionalEmail(additionalEmail: String) = apply {
            body.addAdditionalEmail(additionalEmail)
        }

        /**
         * Used to determine if invoices for this customer will automatically attempt to charge a
         * saved payment method, if available. This parameter defaults to `True` when a payment
         * provider is provided on customer creation.
         */
        fun autoCollection(autoCollection: Boolean?) = apply { body.autoCollection(autoCollection) }

        /**
         * Alias for [Builder.autoCollection].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun autoCollection(autoCollection: Boolean) = autoCollection(autoCollection as Boolean?)

        /** Alias for calling [Builder.autoCollection] with `autoCollection.orElse(null)`. */
        fun autoCollection(autoCollection: Optional<Boolean>) =
            autoCollection(autoCollection.getOrNull())

        /**
         * Sets [Builder.autoCollection] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoCollection] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun autoCollection(autoCollection: JsonField<Boolean>) = apply {
            body.autoCollection(autoCollection)
        }

        /**
         * Used to determine if invoices for this customer will be automatically issued. If true,
         * invoices will be automatically issued. If false, invoices will require manual approval.If
         * `null` is specified, the customer's auto issuance setting will be inherited from the
         * account-level setting.
         */
        fun autoIssuance(autoIssuance: Boolean?) = apply { body.autoIssuance(autoIssuance) }

        /**
         * Alias for [Builder.autoIssuance].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun autoIssuance(autoIssuance: Boolean) = autoIssuance(autoIssuance as Boolean?)

        /** Alias for calling [Builder.autoIssuance] with `autoIssuance.orElse(null)`. */
        fun autoIssuance(autoIssuance: Optional<Boolean>) = autoIssuance(autoIssuance.getOrNull())

        /**
         * Sets [Builder.autoIssuance] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoIssuance] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun autoIssuance(autoIssuance: JsonField<Boolean>) = apply {
            body.autoIssuance(autoIssuance)
        }

        fun billingAddress(billingAddress: AddressInput?) = apply {
            body.billingAddress(billingAddress)
        }

        /** Alias for calling [Builder.billingAddress] with `billingAddress.orElse(null)`. */
        fun billingAddress(billingAddress: Optional<AddressInput>) =
            billingAddress(billingAddress.getOrNull())

        /**
         * Sets [Builder.billingAddress] to an arbitrary JSON value.
         *
         * You should usually call [Builder.billingAddress] with a well-typed [AddressInput] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun billingAddress(billingAddress: JsonField<AddressInput>) = apply {
            body.billingAddress(billingAddress)
        }

        /**
         * The Orb ID of the active billing entity to set as this customer's default entity. Pass
         * `null` to clear it.
         */
        fun billingEntityId(billingEntityId: String?) = apply {
            body.billingEntityId(billingEntityId)
        }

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
            body.billingEntityId(billingEntityId)
        }

        /**
         * An ISO 4217 currency string used for the customer's invoices and balance. This can only
         * be set if the customer does not already have a currency configured. If not set at
         * creation or update time, it will be set at subscription creation time.
         */
        fun currency(currency: String?) = apply { body.currency(currency) }

        /** Alias for calling [Builder.currency] with `currency.orElse(null)`. */
        fun currency(currency: Optional<String>) = currency(currency.getOrNull())

        /**
         * Sets [Builder.currency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currency] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun currency(currency: JsonField<String>) = apply { body.currency(currency) }

        /**
         * The Orb ID of the payment method to set as this customer's default. Pass `null` to clear
         * the customer's default payment method.
         */
        fun defaultPaymentMethodId(defaultPaymentMethodId: String?) = apply {
            body.defaultPaymentMethodId(defaultPaymentMethodId)
        }

        /**
         * Alias for calling [Builder.defaultPaymentMethodId] with
         * `defaultPaymentMethodId.orElse(null)`.
         */
        fun defaultPaymentMethodId(defaultPaymentMethodId: Optional<String>) =
            defaultPaymentMethodId(defaultPaymentMethodId.getOrNull())

        /**
         * Sets [Builder.defaultPaymentMethodId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.defaultPaymentMethodId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun defaultPaymentMethodId(defaultPaymentMethodId: JsonField<String>) = apply {
            body.defaultPaymentMethodId(defaultPaymentMethodId)
        }

        /** A valid customer email, to be used for invoicing and notifications. */
        fun email(email: String?) = apply { body.email(email) }

        /** Alias for calling [Builder.email] with `email.orElse(null)`. */
        fun email(email: Optional<String>) = email(email.getOrNull())

        /**
         * Sets [Builder.email] to an arbitrary JSON value.
         *
         * You should usually call [Builder.email] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun email(email: JsonField<String>) = apply { body.email(email) }

        fun emailDelivery(emailDelivery: Boolean?) = apply { body.emailDelivery(emailDelivery) }

        /**
         * Alias for [Builder.emailDelivery].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun emailDelivery(emailDelivery: Boolean) = emailDelivery(emailDelivery as Boolean?)

        /** Alias for calling [Builder.emailDelivery] with `emailDelivery.orElse(null)`. */
        fun emailDelivery(emailDelivery: Optional<Boolean>) =
            emailDelivery(emailDelivery.getOrNull())

        /**
         * Sets [Builder.emailDelivery] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emailDelivery] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun emailDelivery(emailDelivery: JsonField<Boolean>) = apply {
            body.emailDelivery(emailDelivery)
        }

        /**
         * The external customer ID. This can only be set if the customer has no existing external
         * customer ID. Since this action may change usage quantities for all existing
         * subscriptions, it is disallowed if the customer has issued invoices with usage line items
         * and subject to the same restrictions as backdated subscription creation.
         */
        fun externalCustomerId(externalCustomerId: String?) = apply {
            body.externalCustomerId(externalCustomerId)
        }

        /**
         * Alias for calling [Builder.externalCustomerId] with `externalCustomerId.orElse(null)`.
         */
        fun externalCustomerId(externalCustomerId: Optional<String>) =
            externalCustomerId(externalCustomerId.getOrNull())

        /**
         * Sets [Builder.externalCustomerId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.externalCustomerId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun externalCustomerId(externalCustomerId: JsonField<String>) = apply {
            body.externalCustomerId(externalCustomerId)
        }

        /** The hierarchical relationships for this customer. */
        fun hierarchy(hierarchy: CustomerHierarchyConfig?) = apply { body.hierarchy(hierarchy) }

        /** Alias for calling [Builder.hierarchy] with `hierarchy.orElse(null)`. */
        fun hierarchy(hierarchy: Optional<CustomerHierarchyConfig>) =
            hierarchy(hierarchy.getOrNull())

        /**
         * Sets [Builder.hierarchy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hierarchy] with a well-typed [CustomerHierarchyConfig]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun hierarchy(hierarchy: JsonField<CustomerHierarchyConfig>) = apply {
            body.hierarchy(hierarchy)
        }

        /**
         * Settings Orb passes to a third-party invoicing provider (currently Stripe Invoicing) when
         * it creates this customer's invoices there. Only used when the customer's
         * `payment_provider` is `stripe_invoice`; it has no effect on invoices issued through Orb
         * Invoicing. Applies to invoices synced after it's set. To limit the payment methods Orb
         * uses when it collects payment itself, use `payment_configuration`. Replaces the
         * customer's current invoicing provider configuration; pass `null` to clear it.
         */
        fun invoicingProviderConfiguration(
            invoicingProviderConfiguration: InvoicingProviderConfiguration?
        ) = apply { body.invoicingProviderConfiguration(invoicingProviderConfiguration) }

        /**
         * Alias for calling [Builder.invoicingProviderConfiguration] with
         * `invoicingProviderConfiguration.orElse(null)`.
         */
        fun invoicingProviderConfiguration(
            invoicingProviderConfiguration: Optional<InvoicingProviderConfiguration>
        ) = invoicingProviderConfiguration(invoicingProviderConfiguration.getOrNull())

        /**
         * Sets [Builder.invoicingProviderConfiguration] to an arbitrary JSON value.
         *
         * You should usually call [Builder.invoicingProviderConfiguration] with a well-typed
         * [InvoicingProviderConfiguration] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun invoicingProviderConfiguration(
            invoicingProviderConfiguration: JsonField<InvoicingProviderConfiguration>
        ) = apply { body.invoicingProviderConfiguration(invoicingProviderConfiguration) }

        /**
         * User-specified key/value pairs for the resource. Individual keys can be removed by
         * setting the value to `null`, and the entire metadata mapping can be cleared by setting
         * `metadata` to `null`.
         */
        fun metadata(metadata: Metadata?) = apply { body.metadata(metadata) }

        /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
        fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { body.metadata(metadata) }

        /** The full name of the customer */
        fun name(name: String?) = apply { body.name(name) }

        /** Alias for calling [Builder.name] with `name.orElse(null)`. */
        fun name(name: Optional<String>) = name(name.getOrNull())

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /**
         * Payment configuration for the customer, applicable when using Orb Invoicing with a
         * supported payment provider such as Stripe.
         */
        fun paymentConfiguration(paymentConfiguration: PaymentConfiguration?) = apply {
            body.paymentConfiguration(paymentConfiguration)
        }

        /**
         * Alias for calling [Builder.paymentConfiguration] with
         * `paymentConfiguration.orElse(null)`.
         */
        fun paymentConfiguration(paymentConfiguration: Optional<PaymentConfiguration>) =
            paymentConfiguration(paymentConfiguration.getOrNull())

        /**
         * Sets [Builder.paymentConfiguration] to an arbitrary JSON value.
         *
         * You should usually call [Builder.paymentConfiguration] with a well-typed
         * [PaymentConfiguration] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun paymentConfiguration(paymentConfiguration: JsonField<PaymentConfiguration>) = apply {
            body.paymentConfiguration(paymentConfiguration)
        }

        /**
         * This is used for creating charges or invoices in an external system via Orb. When not in
         * test mode:
         * - the connection must first be configured in the Orb webapp.
         * - if the provider is an invoicing provider (`stripe_invoice`, `quickbooks`, `bill.com`,
         *   `netsuite`), any product mappings must first be configured with the Orb team.
         */
        fun paymentProvider(paymentProvider: PaymentProvider?) = apply {
            body.paymentProvider(paymentProvider)
        }

        /** Alias for calling [Builder.paymentProvider] with `paymentProvider.orElse(null)`. */
        fun paymentProvider(paymentProvider: Optional<PaymentProvider>) =
            paymentProvider(paymentProvider.getOrNull())

        /**
         * Sets [Builder.paymentProvider] to an arbitrary JSON value.
         *
         * You should usually call [Builder.paymentProvider] with a well-typed [PaymentProvider]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun paymentProvider(paymentProvider: JsonField<PaymentProvider>) = apply {
            body.paymentProvider(paymentProvider)
        }

        /**
         * The ID of this customer in an external payments solution, such as Stripe. This is used
         * for creating charges or invoices in the external system via Orb.
         */
        fun paymentProviderId(paymentProviderId: String?) = apply {
            body.paymentProviderId(paymentProviderId)
        }

        /** Alias for calling [Builder.paymentProviderId] with `paymentProviderId.orElse(null)`. */
        fun paymentProviderId(paymentProviderId: Optional<String>) =
            paymentProviderId(paymentProviderId.getOrNull())

        /**
         * Sets [Builder.paymentProviderId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.paymentProviderId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun paymentProviderId(paymentProviderId: JsonField<String>) = apply {
            body.paymentProviderId(paymentProviderId)
        }

        fun reportingConfiguration(reportingConfiguration: NewReportingConfiguration?) = apply {
            body.reportingConfiguration(reportingConfiguration)
        }

        /**
         * Alias for calling [Builder.reportingConfiguration] with
         * `reportingConfiguration.orElse(null)`.
         */
        fun reportingConfiguration(reportingConfiguration: Optional<NewReportingConfiguration>) =
            reportingConfiguration(reportingConfiguration.getOrNull())

        /**
         * Sets [Builder.reportingConfiguration] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reportingConfiguration] with a well-typed
         * [NewReportingConfiguration] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun reportingConfiguration(reportingConfiguration: JsonField<NewReportingConfiguration>) =
            apply {
                body.reportingConfiguration(reportingConfiguration)
            }

        fun shippingAddress(shippingAddress: AddressInput?) = apply {
            body.shippingAddress(shippingAddress)
        }

        /** Alias for calling [Builder.shippingAddress] with `shippingAddress.orElse(null)`. */
        fun shippingAddress(shippingAddress: Optional<AddressInput>) =
            shippingAddress(shippingAddress.getOrNull())

        /**
         * Sets [Builder.shippingAddress] to an arbitrary JSON value.
         *
         * You should usually call [Builder.shippingAddress] with a well-typed [AddressInput] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun shippingAddress(shippingAddress: JsonField<AddressInput>) = apply {
            body.shippingAddress(shippingAddress)
        }

        fun taxConfiguration(taxConfiguration: TaxConfiguration?) = apply {
            body.taxConfiguration(taxConfiguration)
        }

        /** Alias for calling [Builder.taxConfiguration] with `taxConfiguration.orElse(null)`. */
        fun taxConfiguration(taxConfiguration: Optional<TaxConfiguration>) =
            taxConfiguration(taxConfiguration.getOrNull())

        /**
         * Sets [Builder.taxConfiguration] to an arbitrary JSON value.
         *
         * You should usually call [Builder.taxConfiguration] with a well-typed [TaxConfiguration]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun taxConfiguration(taxConfiguration: JsonField<TaxConfiguration>) = apply {
            body.taxConfiguration(taxConfiguration)
        }

        /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofAvalara(avalara)`. */
        fun taxConfiguration(avalara: NewAvalaraTaxConfiguration) = apply {
            body.taxConfiguration(avalara)
        }

        /**
         * Alias for calling [taxConfiguration] with the following:
         * ```java
         * NewAvalaraTaxConfiguration.builder()
         *     .taxProvider(NewAvalaraTaxConfiguration.TaxProvider.AVALARA)
         *     .taxExempt(taxExempt)
         *     .build()
         * ```
         */
        fun avalaraTaxConfiguration(taxExempt: Boolean) = apply {
            body.avalaraTaxConfiguration(taxExempt)
        }

        /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofTaxjar(taxjar)`. */
        fun taxConfiguration(taxjar: NewTaxJarConfiguration) = apply {
            body.taxConfiguration(taxjar)
        }

        /**
         * Alias for calling [taxConfiguration] with the following:
         * ```java
         * NewTaxJarConfiguration.builder()
         *     .taxProvider(NewTaxJarConfiguration.TaxProvider.TAXJAR)
         *     .taxExempt(taxExempt)
         *     .build()
         * ```
         */
        fun taxjarTaxConfiguration(taxExempt: Boolean) = apply {
            body.taxjarTaxConfiguration(taxExempt)
        }

        /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofSphere(sphere)`. */
        fun taxConfiguration(sphere: NewSphereConfiguration) = apply {
            body.taxConfiguration(sphere)
        }

        /**
         * Alias for calling [taxConfiguration] with the following:
         * ```java
         * NewSphereConfiguration.builder()
         *     .taxProvider(NewSphereConfiguration.TaxProvider.SPHERE)
         *     .taxExempt(taxExempt)
         *     .build()
         * ```
         */
        fun sphereTaxConfiguration(taxExempt: Boolean) = apply {
            body.sphereTaxConfiguration(taxExempt)
        }

        /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofNumeral(numeral)`. */
        fun taxConfiguration(numeral: TaxConfiguration.Numeral) = apply {
            body.taxConfiguration(numeral)
        }

        /**
         * Alias for calling [taxConfiguration] with the following:
         * ```java
         * TaxConfiguration.Numeral.builder()
         *     .taxExempt(taxExempt)
         *     .build()
         * ```
         */
        fun numeralTaxConfiguration(taxExempt: Boolean) = apply {
            body.numeralTaxConfiguration(taxExempt)
        }

        /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofAnrok(anrok)`. */
        fun taxConfiguration(anrok: TaxConfiguration.Anrok) = apply { body.taxConfiguration(anrok) }

        /**
         * Alias for calling [taxConfiguration] with the following:
         * ```java
         * TaxConfiguration.Anrok.builder()
         *     .taxExempt(taxExempt)
         *     .build()
         * ```
         */
        fun anrokTaxConfiguration(taxExempt: Boolean) = apply {
            body.anrokTaxConfiguration(taxExempt)
        }

        /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofStripe(stripe)`. */
        fun taxConfiguration(stripe: TaxConfiguration.Stripe) = apply {
            body.taxConfiguration(stripe)
        }

        /**
         * Alias for calling [taxConfiguration] with the following:
         * ```java
         * TaxConfiguration.Stripe.builder()
         *     .taxExempt(taxExempt)
         *     .build()
         * ```
         */
        fun stripeTaxConfiguration(taxExempt: Boolean) = apply {
            body.stripeTaxConfiguration(taxExempt)
        }

        /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofTaxwire(taxwire)`. */
        fun taxConfiguration(taxwire: TaxConfiguration.Taxwire) = apply {
            body.taxConfiguration(taxwire)
        }

        /**
         * Alias for calling [taxConfiguration] with the following:
         * ```java
         * TaxConfiguration.Taxwire.builder()
         *     .taxExempt(taxExempt)
         *     .build()
         * ```
         */
        fun taxwireTaxConfiguration(taxExempt: Boolean) = apply {
            body.taxwireTaxConfiguration(taxExempt)
        }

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
         */
        fun taxId(taxId: CustomerTaxId?) = apply { body.taxId(taxId) }

        /** Alias for calling [Builder.taxId] with `taxId.orElse(null)`. */
        fun taxId(taxId: Optional<CustomerTaxId>) = taxId(taxId.getOrNull())

        /**
         * Sets [Builder.taxId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.taxId] with a well-typed [CustomerTaxId] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun taxId(taxId: JsonField<CustomerTaxId>) = apply { body.taxId(taxId) }

        /**
         * Every tax ID for a customer that holds more than one, for example a federal and a
         * provincial registration. Replaces all of the customer's tax IDs when sent; can't be sent
         * with `tax_id`.
         */
        fun taxIds(taxIds: List<CustomerTaxId>?) = apply { body.taxIds(taxIds) }

        /** Alias for calling [Builder.taxIds] with `taxIds.orElse(null)`. */
        fun taxIds(taxIds: Optional<List<CustomerTaxId>>) = taxIds(taxIds.getOrNull())

        /**
         * Sets [Builder.taxIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.taxIds] with a well-typed `List<CustomerTaxId>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun taxIds(taxIds: JsonField<List<CustomerTaxId>>) = apply { body.taxIds(taxIds) }

        /**
         * Adds a single [CustomerTaxId] to [taxIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTaxId(taxId: CustomerTaxId) = apply { body.addTaxId(taxId) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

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
         * Returns an immutable instance of [CustomerUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): CustomerUpdateParams =
            CustomerUpdateParams(
                customerId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> customerId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val accountingSyncConfiguration: JsonField<NewAccountingSyncConfiguration>,
        private val additionalEmails: JsonField<List<String>>,
        private val autoCollection: JsonField<Boolean>,
        private val autoIssuance: JsonField<Boolean>,
        private val billingAddress: JsonField<AddressInput>,
        private val billingEntityId: JsonField<String>,
        private val currency: JsonField<String>,
        private val defaultPaymentMethodId: JsonField<String>,
        private val email: JsonField<String>,
        private val emailDelivery: JsonField<Boolean>,
        private val externalCustomerId: JsonField<String>,
        private val hierarchy: JsonField<CustomerHierarchyConfig>,
        private val invoicingProviderConfiguration: JsonField<InvoicingProviderConfiguration>,
        private val metadata: JsonField<Metadata>,
        private val name: JsonField<String>,
        private val paymentConfiguration: JsonField<PaymentConfiguration>,
        private val paymentProvider: JsonField<PaymentProvider>,
        private val paymentProviderId: JsonField<String>,
        private val reportingConfiguration: JsonField<NewReportingConfiguration>,
        private val shippingAddress: JsonField<AddressInput>,
        private val taxConfiguration: JsonField<TaxConfiguration>,
        private val taxId: JsonField<CustomerTaxId>,
        private val taxIds: JsonField<List<CustomerTaxId>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("accounting_sync_configuration")
            @ExcludeMissing
            accountingSyncConfiguration: JsonField<NewAccountingSyncConfiguration> =
                JsonMissing.of(),
            @JsonProperty("additional_emails")
            @ExcludeMissing
            additionalEmails: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("auto_collection")
            @ExcludeMissing
            autoCollection: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("auto_issuance")
            @ExcludeMissing
            autoIssuance: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("billing_address")
            @ExcludeMissing
            billingAddress: JsonField<AddressInput> = JsonMissing.of(),
            @JsonProperty("billing_entity_id")
            @ExcludeMissing
            billingEntityId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("currency")
            @ExcludeMissing
            currency: JsonField<String> = JsonMissing.of(),
            @JsonProperty("default_payment_method_id")
            @ExcludeMissing
            defaultPaymentMethodId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("email") @ExcludeMissing email: JsonField<String> = JsonMissing.of(),
            @JsonProperty("email_delivery")
            @ExcludeMissing
            emailDelivery: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("external_customer_id")
            @ExcludeMissing
            externalCustomerId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("hierarchy")
            @ExcludeMissing
            hierarchy: JsonField<CustomerHierarchyConfig> = JsonMissing.of(),
            @JsonProperty("invoicing_provider_configuration")
            @ExcludeMissing
            invoicingProviderConfiguration: JsonField<InvoicingProviderConfiguration> =
                JsonMissing.of(),
            @JsonProperty("metadata")
            @ExcludeMissing
            metadata: JsonField<Metadata> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("payment_configuration")
            @ExcludeMissing
            paymentConfiguration: JsonField<PaymentConfiguration> = JsonMissing.of(),
            @JsonProperty("payment_provider")
            @ExcludeMissing
            paymentProvider: JsonField<PaymentProvider> = JsonMissing.of(),
            @JsonProperty("payment_provider_id")
            @ExcludeMissing
            paymentProviderId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("reporting_configuration")
            @ExcludeMissing
            reportingConfiguration: JsonField<NewReportingConfiguration> = JsonMissing.of(),
            @JsonProperty("shipping_address")
            @ExcludeMissing
            shippingAddress: JsonField<AddressInput> = JsonMissing.of(),
            @JsonProperty("tax_configuration")
            @ExcludeMissing
            taxConfiguration: JsonField<TaxConfiguration> = JsonMissing.of(),
            @JsonProperty("tax_id")
            @ExcludeMissing
            taxId: JsonField<CustomerTaxId> = JsonMissing.of(),
            @JsonProperty("tax_ids")
            @ExcludeMissing
            taxIds: JsonField<List<CustomerTaxId>> = JsonMissing.of(),
        ) : this(
            accountingSyncConfiguration,
            additionalEmails,
            autoCollection,
            autoIssuance,
            billingAddress,
            billingEntityId,
            currency,
            defaultPaymentMethodId,
            email,
            emailDelivery,
            externalCustomerId,
            hierarchy,
            invoicingProviderConfiguration,
            metadata,
            name,
            paymentConfiguration,
            paymentProvider,
            paymentProviderId,
            reportingConfiguration,
            shippingAddress,
            taxConfiguration,
            taxId,
            taxIds,
            mutableMapOf(),
        )

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun accountingSyncConfiguration(): Optional<NewAccountingSyncConfiguration> =
            accountingSyncConfiguration.getOptional("accounting_sync_configuration")

        /**
         * Additional email addresses for this customer. If populated, these email addresses will be
         * CC'd for customer communications. The total number of email addresses (including the
         * primary email) cannot exceed 50.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun additionalEmails(): Optional<List<String>> =
            additionalEmails.getOptional("additional_emails")

        /**
         * Used to determine if invoices for this customer will automatically attempt to charge a
         * saved payment method, if available. This parameter defaults to `True` when a payment
         * provider is provided on customer creation.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun autoCollection(): Optional<Boolean> = autoCollection.getOptional("auto_collection")

        /**
         * Used to determine if invoices for this customer will be automatically issued. If true,
         * invoices will be automatically issued. If false, invoices will require manual approval.If
         * `null` is specified, the customer's auto issuance setting will be inherited from the
         * account-level setting.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun autoIssuance(): Optional<Boolean> = autoIssuance.getOptional("auto_issuance")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun billingAddress(): Optional<AddressInput> = billingAddress.getOptional("billing_address")

        /**
         * The Orb ID of the active billing entity to set as this customer's default entity. Pass
         * `null` to clear it.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun billingEntityId(): Optional<String> = billingEntityId.getOptional("billing_entity_id")

        /**
         * An ISO 4217 currency string used for the customer's invoices and balance. This can only
         * be set if the customer does not already have a currency configured. If not set at
         * creation or update time, it will be set at subscription creation time.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun currency(): Optional<String> = currency.getOptional("currency")

        /**
         * The Orb ID of the payment method to set as this customer's default. Pass `null` to clear
         * the customer's default payment method.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun defaultPaymentMethodId(): Optional<String> =
            defaultPaymentMethodId.getOptional("default_payment_method_id")

        /**
         * A valid customer email, to be used for invoicing and notifications.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun email(): Optional<String> = email.getOptional("email")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun emailDelivery(): Optional<Boolean> = emailDelivery.getOptional("email_delivery")

        /**
         * The external customer ID. This can only be set if the customer has no existing external
         * customer ID. Since this action may change usage quantities for all existing
         * subscriptions, it is disallowed if the customer has issued invoices with usage line items
         * and subject to the same restrictions as backdated subscription creation.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun externalCustomerId(): Optional<String> =
            externalCustomerId.getOptional("external_customer_id")

        /**
         * The hierarchical relationships for this customer.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun hierarchy(): Optional<CustomerHierarchyConfig> = hierarchy.getOptional("hierarchy")

        /**
         * Settings Orb passes to a third-party invoicing provider (currently Stripe Invoicing) when
         * it creates this customer's invoices there. Only used when the customer's
         * `payment_provider` is `stripe_invoice`; it has no effect on invoices issued through Orb
         * Invoicing. Applies to invoices synced after it's set. To limit the payment methods Orb
         * uses when it collects payment itself, use `payment_configuration`. Replaces the
         * customer's current invoicing provider configuration; pass `null` to clear it.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun invoicingProviderConfiguration(): Optional<InvoicingProviderConfiguration> =
            invoicingProviderConfiguration.getOptional("invoicing_provider_configuration")

        /**
         * User-specified key/value pairs for the resource. Individual keys can be removed by
         * setting the value to `null`, and the entire metadata mapping can be cleared by setting
         * `metadata` to `null`.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

        /**
         * The full name of the customer
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * Payment configuration for the customer, applicable when using Orb Invoicing with a
         * supported payment provider such as Stripe.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun paymentConfiguration(): Optional<PaymentConfiguration> =
            paymentConfiguration.getOptional("payment_configuration")

        /**
         * This is used for creating charges or invoices in an external system via Orb. When not in
         * test mode:
         * - the connection must first be configured in the Orb webapp.
         * - if the provider is an invoicing provider (`stripe_invoice`, `quickbooks`, `bill.com`,
         *   `netsuite`), any product mappings must first be configured with the Orb team.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun paymentProvider(): Optional<PaymentProvider> =
            paymentProvider.getOptional("payment_provider")

        /**
         * The ID of this customer in an external payments solution, such as Stripe. This is used
         * for creating charges or invoices in the external system via Orb.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun paymentProviderId(): Optional<String> =
            paymentProviderId.getOptional("payment_provider_id")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun reportingConfiguration(): Optional<NewReportingConfiguration> =
            reportingConfiguration.getOptional("reporting_configuration")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun shippingAddress(): Optional<AddressInput> =
            shippingAddress.getOptional("shipping_address")

        /**
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun taxConfiguration(): Optional<TaxConfiguration> =
            taxConfiguration.getOptional("tax_configuration")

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
        fun taxId(): Optional<CustomerTaxId> = taxId.getOptional("tax_id")

        /**
         * Every tax ID for a customer that holds more than one, for example a federal and a
         * provincial registration. Replaces all of the customer's tax IDs when sent; can't be sent
         * with `tax_id`.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun taxIds(): Optional<List<CustomerTaxId>> = taxIds.getOptional("tax_ids")

        /**
         * Returns the raw JSON value of [accountingSyncConfiguration].
         *
         * Unlike [accountingSyncConfiguration], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("accounting_sync_configuration")
        @ExcludeMissing
        fun _accountingSyncConfiguration(): JsonField<NewAccountingSyncConfiguration> =
            accountingSyncConfiguration

        /**
         * Returns the raw JSON value of [additionalEmails].
         *
         * Unlike [additionalEmails], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("additional_emails")
        @ExcludeMissing
        fun _additionalEmails(): JsonField<List<String>> = additionalEmails

        /**
         * Returns the raw JSON value of [autoCollection].
         *
         * Unlike [autoCollection], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("auto_collection")
        @ExcludeMissing
        fun _autoCollection(): JsonField<Boolean> = autoCollection

        /**
         * Returns the raw JSON value of [autoIssuance].
         *
         * Unlike [autoIssuance], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("auto_issuance")
        @ExcludeMissing
        fun _autoIssuance(): JsonField<Boolean> = autoIssuance

        /**
         * Returns the raw JSON value of [billingAddress].
         *
         * Unlike [billingAddress], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("billing_address")
        @ExcludeMissing
        fun _billingAddress(): JsonField<AddressInput> = billingAddress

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
         * Returns the raw JSON value of [currency].
         *
         * Unlike [currency], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

        /**
         * Returns the raw JSON value of [defaultPaymentMethodId].
         *
         * Unlike [defaultPaymentMethodId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("default_payment_method_id")
        @ExcludeMissing
        fun _defaultPaymentMethodId(): JsonField<String> = defaultPaymentMethodId

        /**
         * Returns the raw JSON value of [email].
         *
         * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("email") @ExcludeMissing fun _email(): JsonField<String> = email

        /**
         * Returns the raw JSON value of [emailDelivery].
         *
         * Unlike [emailDelivery], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("email_delivery")
        @ExcludeMissing
        fun _emailDelivery(): JsonField<Boolean> = emailDelivery

        /**
         * Returns the raw JSON value of [externalCustomerId].
         *
         * Unlike [externalCustomerId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("external_customer_id")
        @ExcludeMissing
        fun _externalCustomerId(): JsonField<String> = externalCustomerId

        /**
         * Returns the raw JSON value of [hierarchy].
         *
         * Unlike [hierarchy], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("hierarchy")
        @ExcludeMissing
        fun _hierarchy(): JsonField<CustomerHierarchyConfig> = hierarchy

        /**
         * Returns the raw JSON value of [invoicingProviderConfiguration].
         *
         * Unlike [invoicingProviderConfiguration], this method doesn't throw if the JSON field has
         * an unexpected type.
         */
        @JsonProperty("invoicing_provider_configuration")
        @ExcludeMissing
        fun _invoicingProviderConfiguration(): JsonField<InvoicingProviderConfiguration> =
            invoicingProviderConfiguration

        /**
         * Returns the raw JSON value of [metadata].
         *
         * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [paymentConfiguration].
         *
         * Unlike [paymentConfiguration], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("payment_configuration")
        @ExcludeMissing
        fun _paymentConfiguration(): JsonField<PaymentConfiguration> = paymentConfiguration

        /**
         * Returns the raw JSON value of [paymentProvider].
         *
         * Unlike [paymentProvider], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("payment_provider")
        @ExcludeMissing
        fun _paymentProvider(): JsonField<PaymentProvider> = paymentProvider

        /**
         * Returns the raw JSON value of [paymentProviderId].
         *
         * Unlike [paymentProviderId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("payment_provider_id")
        @ExcludeMissing
        fun _paymentProviderId(): JsonField<String> = paymentProviderId

        /**
         * Returns the raw JSON value of [reportingConfiguration].
         *
         * Unlike [reportingConfiguration], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("reporting_configuration")
        @ExcludeMissing
        fun _reportingConfiguration(): JsonField<NewReportingConfiguration> = reportingConfiguration

        /**
         * Returns the raw JSON value of [shippingAddress].
         *
         * Unlike [shippingAddress], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("shipping_address")
        @ExcludeMissing
        fun _shippingAddress(): JsonField<AddressInput> = shippingAddress

        /**
         * Returns the raw JSON value of [taxConfiguration].
         *
         * Unlike [taxConfiguration], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("tax_configuration")
        @ExcludeMissing
        fun _taxConfiguration(): JsonField<TaxConfiguration> = taxConfiguration

        /**
         * Returns the raw JSON value of [taxId].
         *
         * Unlike [taxId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tax_id") @ExcludeMissing fun _taxId(): JsonField<CustomerTaxId> = taxId

        /**
         * Returns the raw JSON value of [taxIds].
         *
         * Unlike [taxIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tax_ids")
        @ExcludeMissing
        fun _taxIds(): JsonField<List<CustomerTaxId>> = taxIds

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var accountingSyncConfiguration: JsonField<NewAccountingSyncConfiguration> =
                JsonMissing.of()
            private var additionalEmails: JsonField<MutableList<String>>? = null
            private var autoCollection: JsonField<Boolean> = JsonMissing.of()
            private var autoIssuance: JsonField<Boolean> = JsonMissing.of()
            private var billingAddress: JsonField<AddressInput> = JsonMissing.of()
            private var billingEntityId: JsonField<String> = JsonMissing.of()
            private var currency: JsonField<String> = JsonMissing.of()
            private var defaultPaymentMethodId: JsonField<String> = JsonMissing.of()
            private var email: JsonField<String> = JsonMissing.of()
            private var emailDelivery: JsonField<Boolean> = JsonMissing.of()
            private var externalCustomerId: JsonField<String> = JsonMissing.of()
            private var hierarchy: JsonField<CustomerHierarchyConfig> = JsonMissing.of()
            private var invoicingProviderConfiguration: JsonField<InvoicingProviderConfiguration> =
                JsonMissing.of()
            private var metadata: JsonField<Metadata> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var paymentConfiguration: JsonField<PaymentConfiguration> = JsonMissing.of()
            private var paymentProvider: JsonField<PaymentProvider> = JsonMissing.of()
            private var paymentProviderId: JsonField<String> = JsonMissing.of()
            private var reportingConfiguration: JsonField<NewReportingConfiguration> =
                JsonMissing.of()
            private var shippingAddress: JsonField<AddressInput> = JsonMissing.of()
            private var taxConfiguration: JsonField<TaxConfiguration> = JsonMissing.of()
            private var taxId: JsonField<CustomerTaxId> = JsonMissing.of()
            private var taxIds: JsonField<MutableList<CustomerTaxId>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                accountingSyncConfiguration = body.accountingSyncConfiguration
                additionalEmails = body.additionalEmails.map { it.toMutableList() }
                autoCollection = body.autoCollection
                autoIssuance = body.autoIssuance
                billingAddress = body.billingAddress
                billingEntityId = body.billingEntityId
                currency = body.currency
                defaultPaymentMethodId = body.defaultPaymentMethodId
                email = body.email
                emailDelivery = body.emailDelivery
                externalCustomerId = body.externalCustomerId
                hierarchy = body.hierarchy
                invoicingProviderConfiguration = body.invoicingProviderConfiguration
                metadata = body.metadata
                name = body.name
                paymentConfiguration = body.paymentConfiguration
                paymentProvider = body.paymentProvider
                paymentProviderId = body.paymentProviderId
                reportingConfiguration = body.reportingConfiguration
                shippingAddress = body.shippingAddress
                taxConfiguration = body.taxConfiguration
                taxId = body.taxId
                taxIds = body.taxIds.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun accountingSyncConfiguration(
                accountingSyncConfiguration: NewAccountingSyncConfiguration?
            ) = accountingSyncConfiguration(JsonField.ofNullable(accountingSyncConfiguration))

            /**
             * Alias for calling [Builder.accountingSyncConfiguration] with
             * `accountingSyncConfiguration.orElse(null)`.
             */
            fun accountingSyncConfiguration(
                accountingSyncConfiguration: Optional<NewAccountingSyncConfiguration>
            ) = accountingSyncConfiguration(accountingSyncConfiguration.getOrNull())

            /**
             * Sets [Builder.accountingSyncConfiguration] to an arbitrary JSON value.
             *
             * You should usually call [Builder.accountingSyncConfiguration] with a well-typed
             * [NewAccountingSyncConfiguration] value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun accountingSyncConfiguration(
                accountingSyncConfiguration: JsonField<NewAccountingSyncConfiguration>
            ) = apply { this.accountingSyncConfiguration = accountingSyncConfiguration }

            /**
             * Additional email addresses for this customer. If populated, these email addresses
             * will be CC'd for customer communications. The total number of email addresses
             * (including the primary email) cannot exceed 50.
             */
            fun additionalEmails(additionalEmails: List<String>?) =
                additionalEmails(JsonField.ofNullable(additionalEmails))

            /**
             * Alias for calling [Builder.additionalEmails] with `additionalEmails.orElse(null)`.
             */
            fun additionalEmails(additionalEmails: Optional<List<String>>) =
                additionalEmails(additionalEmails.getOrNull())

            /**
             * Sets [Builder.additionalEmails] to an arbitrary JSON value.
             *
             * You should usually call [Builder.additionalEmails] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun additionalEmails(additionalEmails: JsonField<List<String>>) = apply {
                this.additionalEmails = additionalEmails.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [additionalEmails].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAdditionalEmail(additionalEmail: String) = apply {
                additionalEmails =
                    (additionalEmails ?: JsonField.of(mutableListOf())).also {
                        checkKnown("additionalEmails", it).add(additionalEmail)
                    }
            }

            /**
             * Used to determine if invoices for this customer will automatically attempt to charge
             * a saved payment method, if available. This parameter defaults to `True` when a
             * payment provider is provided on customer creation.
             */
            fun autoCollection(autoCollection: Boolean?) =
                autoCollection(JsonField.ofNullable(autoCollection))

            /**
             * Alias for [Builder.autoCollection].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun autoCollection(autoCollection: Boolean) = autoCollection(autoCollection as Boolean?)

            /** Alias for calling [Builder.autoCollection] with `autoCollection.orElse(null)`. */
            fun autoCollection(autoCollection: Optional<Boolean>) =
                autoCollection(autoCollection.getOrNull())

            /**
             * Sets [Builder.autoCollection] to an arbitrary JSON value.
             *
             * You should usually call [Builder.autoCollection] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun autoCollection(autoCollection: JsonField<Boolean>) = apply {
                this.autoCollection = autoCollection
            }

            /**
             * Used to determine if invoices for this customer will be automatically issued. If
             * true, invoices will be automatically issued. If false, invoices will require manual
             * approval.If `null` is specified, the customer's auto issuance setting will be
             * inherited from the account-level setting.
             */
            fun autoIssuance(autoIssuance: Boolean?) =
                autoIssuance(JsonField.ofNullable(autoIssuance))

            /**
             * Alias for [Builder.autoIssuance].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun autoIssuance(autoIssuance: Boolean) = autoIssuance(autoIssuance as Boolean?)

            /** Alias for calling [Builder.autoIssuance] with `autoIssuance.orElse(null)`. */
            fun autoIssuance(autoIssuance: Optional<Boolean>) =
                autoIssuance(autoIssuance.getOrNull())

            /**
             * Sets [Builder.autoIssuance] to an arbitrary JSON value.
             *
             * You should usually call [Builder.autoIssuance] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun autoIssuance(autoIssuance: JsonField<Boolean>) = apply {
                this.autoIssuance = autoIssuance
            }

            fun billingAddress(billingAddress: AddressInput?) =
                billingAddress(JsonField.ofNullable(billingAddress))

            /** Alias for calling [Builder.billingAddress] with `billingAddress.orElse(null)`. */
            fun billingAddress(billingAddress: Optional<AddressInput>) =
                billingAddress(billingAddress.getOrNull())

            /**
             * Sets [Builder.billingAddress] to an arbitrary JSON value.
             *
             * You should usually call [Builder.billingAddress] with a well-typed [AddressInput]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun billingAddress(billingAddress: JsonField<AddressInput>) = apply {
                this.billingAddress = billingAddress
            }

            /**
             * The Orb ID of the active billing entity to set as this customer's default entity.
             * Pass `null` to clear it.
             */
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

            /**
             * An ISO 4217 currency string used for the customer's invoices and balance. This can
             * only be set if the customer does not already have a currency configured. If not set
             * at creation or update time, it will be set at subscription creation time.
             */
            fun currency(currency: String?) = currency(JsonField.ofNullable(currency))

            /** Alias for calling [Builder.currency] with `currency.orElse(null)`. */
            fun currency(currency: Optional<String>) = currency(currency.getOrNull())

            /**
             * Sets [Builder.currency] to an arbitrary JSON value.
             *
             * You should usually call [Builder.currency] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun currency(currency: JsonField<String>) = apply { this.currency = currency }

            /**
             * The Orb ID of the payment method to set as this customer's default. Pass `null` to
             * clear the customer's default payment method.
             */
            fun defaultPaymentMethodId(defaultPaymentMethodId: String?) =
                defaultPaymentMethodId(JsonField.ofNullable(defaultPaymentMethodId))

            /**
             * Alias for calling [Builder.defaultPaymentMethodId] with
             * `defaultPaymentMethodId.orElse(null)`.
             */
            fun defaultPaymentMethodId(defaultPaymentMethodId: Optional<String>) =
                defaultPaymentMethodId(defaultPaymentMethodId.getOrNull())

            /**
             * Sets [Builder.defaultPaymentMethodId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.defaultPaymentMethodId] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun defaultPaymentMethodId(defaultPaymentMethodId: JsonField<String>) = apply {
                this.defaultPaymentMethodId = defaultPaymentMethodId
            }

            /** A valid customer email, to be used for invoicing and notifications. */
            fun email(email: String?) = email(JsonField.ofNullable(email))

            /** Alias for calling [Builder.email] with `email.orElse(null)`. */
            fun email(email: Optional<String>) = email(email.getOrNull())

            /**
             * Sets [Builder.email] to an arbitrary JSON value.
             *
             * You should usually call [Builder.email] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun email(email: JsonField<String>) = apply { this.email = email }

            fun emailDelivery(emailDelivery: Boolean?) =
                emailDelivery(JsonField.ofNullable(emailDelivery))

            /**
             * Alias for [Builder.emailDelivery].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun emailDelivery(emailDelivery: Boolean) = emailDelivery(emailDelivery as Boolean?)

            /** Alias for calling [Builder.emailDelivery] with `emailDelivery.orElse(null)`. */
            fun emailDelivery(emailDelivery: Optional<Boolean>) =
                emailDelivery(emailDelivery.getOrNull())

            /**
             * Sets [Builder.emailDelivery] to an arbitrary JSON value.
             *
             * You should usually call [Builder.emailDelivery] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun emailDelivery(emailDelivery: JsonField<Boolean>) = apply {
                this.emailDelivery = emailDelivery
            }

            /**
             * The external customer ID. This can only be set if the customer has no existing
             * external customer ID. Since this action may change usage quantities for all existing
             * subscriptions, it is disallowed if the customer has issued invoices with usage line
             * items and subject to the same restrictions as backdated subscription creation.
             */
            fun externalCustomerId(externalCustomerId: String?) =
                externalCustomerId(JsonField.ofNullable(externalCustomerId))

            /**
             * Alias for calling [Builder.externalCustomerId] with
             * `externalCustomerId.orElse(null)`.
             */
            fun externalCustomerId(externalCustomerId: Optional<String>) =
                externalCustomerId(externalCustomerId.getOrNull())

            /**
             * Sets [Builder.externalCustomerId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.externalCustomerId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun externalCustomerId(externalCustomerId: JsonField<String>) = apply {
                this.externalCustomerId = externalCustomerId
            }

            /** The hierarchical relationships for this customer. */
            fun hierarchy(hierarchy: CustomerHierarchyConfig?) =
                hierarchy(JsonField.ofNullable(hierarchy))

            /** Alias for calling [Builder.hierarchy] with `hierarchy.orElse(null)`. */
            fun hierarchy(hierarchy: Optional<CustomerHierarchyConfig>) =
                hierarchy(hierarchy.getOrNull())

            /**
             * Sets [Builder.hierarchy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.hierarchy] with a well-typed
             * [CustomerHierarchyConfig] value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun hierarchy(hierarchy: JsonField<CustomerHierarchyConfig>) = apply {
                this.hierarchy = hierarchy
            }

            /**
             * Settings Orb passes to a third-party invoicing provider (currently Stripe Invoicing)
             * when it creates this customer's invoices there. Only used when the customer's
             * `payment_provider` is `stripe_invoice`; it has no effect on invoices issued through
             * Orb Invoicing. Applies to invoices synced after it's set. To limit the payment
             * methods Orb uses when it collects payment itself, use `payment_configuration`.
             * Replaces the customer's current invoicing provider configuration; pass `null` to
             * clear it.
             */
            fun invoicingProviderConfiguration(
                invoicingProviderConfiguration: InvoicingProviderConfiguration?
            ) = invoicingProviderConfiguration(JsonField.ofNullable(invoicingProviderConfiguration))

            /**
             * Alias for calling [Builder.invoicingProviderConfiguration] with
             * `invoicingProviderConfiguration.orElse(null)`.
             */
            fun invoicingProviderConfiguration(
                invoicingProviderConfiguration: Optional<InvoicingProviderConfiguration>
            ) = invoicingProviderConfiguration(invoicingProviderConfiguration.getOrNull())

            /**
             * Sets [Builder.invoicingProviderConfiguration] to an arbitrary JSON value.
             *
             * You should usually call [Builder.invoicingProviderConfiguration] with a well-typed
             * [InvoicingProviderConfiguration] value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun invoicingProviderConfiguration(
                invoicingProviderConfiguration: JsonField<InvoicingProviderConfiguration>
            ) = apply { this.invoicingProviderConfiguration = invoicingProviderConfiguration }

            /**
             * User-specified key/value pairs for the resource. Individual keys can be removed by
             * setting the value to `null`, and the entire metadata mapping can be cleared by
             * setting `metadata` to `null`.
             */
            fun metadata(metadata: Metadata?) = metadata(JsonField.ofNullable(metadata))

            /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
            fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

            /**
             * Sets [Builder.metadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.metadata] with a well-typed [Metadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

            /** The full name of the customer */
            fun name(name: String?) = name(JsonField.ofNullable(name))

            /** Alias for calling [Builder.name] with `name.orElse(null)`. */
            fun name(name: Optional<String>) = name(name.getOrNull())

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /**
             * Payment configuration for the customer, applicable when using Orb Invoicing with a
             * supported payment provider such as Stripe.
             */
            fun paymentConfiguration(paymentConfiguration: PaymentConfiguration?) =
                paymentConfiguration(JsonField.ofNullable(paymentConfiguration))

            /**
             * Alias for calling [Builder.paymentConfiguration] with
             * `paymentConfiguration.orElse(null)`.
             */
            fun paymentConfiguration(paymentConfiguration: Optional<PaymentConfiguration>) =
                paymentConfiguration(paymentConfiguration.getOrNull())

            /**
             * Sets [Builder.paymentConfiguration] to an arbitrary JSON value.
             *
             * You should usually call [Builder.paymentConfiguration] with a well-typed
             * [PaymentConfiguration] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun paymentConfiguration(paymentConfiguration: JsonField<PaymentConfiguration>) =
                apply {
                    this.paymentConfiguration = paymentConfiguration
                }

            /**
             * This is used for creating charges or invoices in an external system via Orb. When not
             * in test mode:
             * - the connection must first be configured in the Orb webapp.
             * - if the provider is an invoicing provider (`stripe_invoice`, `quickbooks`,
             *   `bill.com`, `netsuite`), any product mappings must first be configured with the Orb
             *   team.
             */
            fun paymentProvider(paymentProvider: PaymentProvider?) =
                paymentProvider(JsonField.ofNullable(paymentProvider))

            /** Alias for calling [Builder.paymentProvider] with `paymentProvider.orElse(null)`. */
            fun paymentProvider(paymentProvider: Optional<PaymentProvider>) =
                paymentProvider(paymentProvider.getOrNull())

            /**
             * Sets [Builder.paymentProvider] to an arbitrary JSON value.
             *
             * You should usually call [Builder.paymentProvider] with a well-typed [PaymentProvider]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun paymentProvider(paymentProvider: JsonField<PaymentProvider>) = apply {
                this.paymentProvider = paymentProvider
            }

            /**
             * The ID of this customer in an external payments solution, such as Stripe. This is
             * used for creating charges or invoices in the external system via Orb.
             */
            fun paymentProviderId(paymentProviderId: String?) =
                paymentProviderId(JsonField.ofNullable(paymentProviderId))

            /**
             * Alias for calling [Builder.paymentProviderId] with `paymentProviderId.orElse(null)`.
             */
            fun paymentProviderId(paymentProviderId: Optional<String>) =
                paymentProviderId(paymentProviderId.getOrNull())

            /**
             * Sets [Builder.paymentProviderId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.paymentProviderId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun paymentProviderId(paymentProviderId: JsonField<String>) = apply {
                this.paymentProviderId = paymentProviderId
            }

            fun reportingConfiguration(reportingConfiguration: NewReportingConfiguration?) =
                reportingConfiguration(JsonField.ofNullable(reportingConfiguration))

            /**
             * Alias for calling [Builder.reportingConfiguration] with
             * `reportingConfiguration.orElse(null)`.
             */
            fun reportingConfiguration(
                reportingConfiguration: Optional<NewReportingConfiguration>
            ) = reportingConfiguration(reportingConfiguration.getOrNull())

            /**
             * Sets [Builder.reportingConfiguration] to an arbitrary JSON value.
             *
             * You should usually call [Builder.reportingConfiguration] with a well-typed
             * [NewReportingConfiguration] value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun reportingConfiguration(
                reportingConfiguration: JsonField<NewReportingConfiguration>
            ) = apply { this.reportingConfiguration = reportingConfiguration }

            fun shippingAddress(shippingAddress: AddressInput?) =
                shippingAddress(JsonField.ofNullable(shippingAddress))

            /** Alias for calling [Builder.shippingAddress] with `shippingAddress.orElse(null)`. */
            fun shippingAddress(shippingAddress: Optional<AddressInput>) =
                shippingAddress(shippingAddress.getOrNull())

            /**
             * Sets [Builder.shippingAddress] to an arbitrary JSON value.
             *
             * You should usually call [Builder.shippingAddress] with a well-typed [AddressInput]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun shippingAddress(shippingAddress: JsonField<AddressInput>) = apply {
                this.shippingAddress = shippingAddress
            }

            fun taxConfiguration(taxConfiguration: TaxConfiguration?) =
                taxConfiguration(JsonField.ofNullable(taxConfiguration))

            /**
             * Alias for calling [Builder.taxConfiguration] with `taxConfiguration.orElse(null)`.
             */
            fun taxConfiguration(taxConfiguration: Optional<TaxConfiguration>) =
                taxConfiguration(taxConfiguration.getOrNull())

            /**
             * Sets [Builder.taxConfiguration] to an arbitrary JSON value.
             *
             * You should usually call [Builder.taxConfiguration] with a well-typed
             * [TaxConfiguration] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun taxConfiguration(taxConfiguration: JsonField<TaxConfiguration>) = apply {
                this.taxConfiguration = taxConfiguration
            }

            /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofAvalara(avalara)`. */
            fun taxConfiguration(avalara: NewAvalaraTaxConfiguration) =
                taxConfiguration(TaxConfiguration.ofAvalara(avalara))

            /**
             * Alias for calling [taxConfiguration] with the following:
             * ```java
             * NewAvalaraTaxConfiguration.builder()
             *     .taxProvider(NewAvalaraTaxConfiguration.TaxProvider.AVALARA)
             *     .taxExempt(taxExempt)
             *     .build()
             * ```
             */
            fun avalaraTaxConfiguration(taxExempt: Boolean) =
                taxConfiguration(
                    NewAvalaraTaxConfiguration.builder()
                        .taxProvider(NewAvalaraTaxConfiguration.TaxProvider.AVALARA)
                        .taxExempt(taxExempt)
                        .build()
                )

            /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofTaxjar(taxjar)`. */
            fun taxConfiguration(taxjar: NewTaxJarConfiguration) =
                taxConfiguration(TaxConfiguration.ofTaxjar(taxjar))

            /**
             * Alias for calling [taxConfiguration] with the following:
             * ```java
             * NewTaxJarConfiguration.builder()
             *     .taxProvider(NewTaxJarConfiguration.TaxProvider.TAXJAR)
             *     .taxExempt(taxExempt)
             *     .build()
             * ```
             */
            fun taxjarTaxConfiguration(taxExempt: Boolean) =
                taxConfiguration(
                    NewTaxJarConfiguration.builder()
                        .taxProvider(NewTaxJarConfiguration.TaxProvider.TAXJAR)
                        .taxExempt(taxExempt)
                        .build()
                )

            /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofSphere(sphere)`. */
            fun taxConfiguration(sphere: NewSphereConfiguration) =
                taxConfiguration(TaxConfiguration.ofSphere(sphere))

            /**
             * Alias for calling [taxConfiguration] with the following:
             * ```java
             * NewSphereConfiguration.builder()
             *     .taxProvider(NewSphereConfiguration.TaxProvider.SPHERE)
             *     .taxExempt(taxExempt)
             *     .build()
             * ```
             */
            fun sphereTaxConfiguration(taxExempt: Boolean) =
                taxConfiguration(
                    NewSphereConfiguration.builder()
                        .taxProvider(NewSphereConfiguration.TaxProvider.SPHERE)
                        .taxExempt(taxExempt)
                        .build()
                )

            /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofNumeral(numeral)`. */
            fun taxConfiguration(numeral: TaxConfiguration.Numeral) =
                taxConfiguration(TaxConfiguration.ofNumeral(numeral))

            /**
             * Alias for calling [taxConfiguration] with the following:
             * ```java
             * TaxConfiguration.Numeral.builder()
             *     .taxExempt(taxExempt)
             *     .build()
             * ```
             */
            fun numeralTaxConfiguration(taxExempt: Boolean) =
                taxConfiguration(TaxConfiguration.Numeral.builder().taxExempt(taxExempt).build())

            /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofAnrok(anrok)`. */
            fun taxConfiguration(anrok: TaxConfiguration.Anrok) =
                taxConfiguration(TaxConfiguration.ofAnrok(anrok))

            /**
             * Alias for calling [taxConfiguration] with the following:
             * ```java
             * TaxConfiguration.Anrok.builder()
             *     .taxExempt(taxExempt)
             *     .build()
             * ```
             */
            fun anrokTaxConfiguration(taxExempt: Boolean) =
                taxConfiguration(TaxConfiguration.Anrok.builder().taxExempt(taxExempt).build())

            /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofStripe(stripe)`. */
            fun taxConfiguration(stripe: TaxConfiguration.Stripe) =
                taxConfiguration(TaxConfiguration.ofStripe(stripe))

            /**
             * Alias for calling [taxConfiguration] with the following:
             * ```java
             * TaxConfiguration.Stripe.builder()
             *     .taxExempt(taxExempt)
             *     .build()
             * ```
             */
            fun stripeTaxConfiguration(taxExempt: Boolean) =
                taxConfiguration(TaxConfiguration.Stripe.builder().taxExempt(taxExempt).build())

            /** Alias for calling [taxConfiguration] with `TaxConfiguration.ofTaxwire(taxwire)`. */
            fun taxConfiguration(taxwire: TaxConfiguration.Taxwire) =
                taxConfiguration(TaxConfiguration.ofTaxwire(taxwire))

            /**
             * Alias for calling [taxConfiguration] with the following:
             * ```java
             * TaxConfiguration.Taxwire.builder()
             *     .taxExempt(taxExempt)
             *     .build()
             * ```
             */
            fun taxwireTaxConfiguration(taxExempt: Boolean) =
                taxConfiguration(TaxConfiguration.Taxwire.builder().taxExempt(taxExempt).build())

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
            fun taxId(taxId: CustomerTaxId?) = taxId(JsonField.ofNullable(taxId))

            /** Alias for calling [Builder.taxId] with `taxId.orElse(null)`. */
            fun taxId(taxId: Optional<CustomerTaxId>) = taxId(taxId.getOrNull())

            /**
             * Sets [Builder.taxId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.taxId] with a well-typed [CustomerTaxId] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun taxId(taxId: JsonField<CustomerTaxId>) = apply { this.taxId = taxId }

            /**
             * Every tax ID for a customer that holds more than one, for example a federal and a
             * provincial registration. Replaces all of the customer's tax IDs when sent; can't be
             * sent with `tax_id`.
             */
            fun taxIds(taxIds: List<CustomerTaxId>?) = taxIds(JsonField.ofNullable(taxIds))

            /** Alias for calling [Builder.taxIds] with `taxIds.orElse(null)`. */
            fun taxIds(taxIds: Optional<List<CustomerTaxId>>) = taxIds(taxIds.getOrNull())

            /**
             * Sets [Builder.taxIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.taxIds] with a well-typed `List<CustomerTaxId>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun taxIds(taxIds: JsonField<List<CustomerTaxId>>) = apply {
                this.taxIds = taxIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [CustomerTaxId] to [taxIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTaxId(taxId: CustomerTaxId) = apply {
                taxIds =
                    (taxIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("taxIds", it).add(taxId)
                    }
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    accountingSyncConfiguration,
                    (additionalEmails ?: JsonMissing.of()).map { it.toImmutable() },
                    autoCollection,
                    autoIssuance,
                    billingAddress,
                    billingEntityId,
                    currency,
                    defaultPaymentMethodId,
                    email,
                    emailDelivery,
                    externalCustomerId,
                    hierarchy,
                    invoicingProviderConfiguration,
                    metadata,
                    name,
                    paymentConfiguration,
                    paymentProvider,
                    paymentProviderId,
                    reportingConfiguration,
                    shippingAddress,
                    taxConfiguration,
                    taxId,
                    (taxIds ?: JsonMissing.of()).map { it.toImmutable() },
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            accountingSyncConfiguration().ifPresent { it.validate() }
            additionalEmails()
            autoCollection()
            autoIssuance()
            billingAddress().ifPresent { it.validate() }
            billingEntityId()
            currency()
            defaultPaymentMethodId()
            email()
            emailDelivery()
            externalCustomerId()
            hierarchy().ifPresent { it.validate() }
            invoicingProviderConfiguration().ifPresent { it.validate() }
            metadata().ifPresent { it.validate() }
            name()
            paymentConfiguration().ifPresent { it.validate() }
            paymentProvider().ifPresent { it.validate() }
            paymentProviderId()
            reportingConfiguration().ifPresent { it.validate() }
            shippingAddress().ifPresent { it.validate() }
            taxConfiguration().ifPresent { it.validate() }
            taxId().ifPresent { it.validate() }
            taxIds().ifPresent { it.forEach { it.validate() } }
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
            (accountingSyncConfiguration.asKnown().getOrNull()?.validity() ?: 0) +
                (additionalEmails.asKnown().getOrNull()?.size ?: 0) +
                (if (autoCollection.asKnown().isPresent) 1 else 0) +
                (if (autoIssuance.asKnown().isPresent) 1 else 0) +
                (billingAddress.asKnown().getOrNull()?.validity() ?: 0) +
                (if (billingEntityId.asKnown().isPresent) 1 else 0) +
                (if (currency.asKnown().isPresent) 1 else 0) +
                (if (defaultPaymentMethodId.asKnown().isPresent) 1 else 0) +
                (if (email.asKnown().isPresent) 1 else 0) +
                (if (emailDelivery.asKnown().isPresent) 1 else 0) +
                (if (externalCustomerId.asKnown().isPresent) 1 else 0) +
                (hierarchy.asKnown().getOrNull()?.validity() ?: 0) +
                (invoicingProviderConfiguration.asKnown().getOrNull()?.validity() ?: 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (paymentConfiguration.asKnown().getOrNull()?.validity() ?: 0) +
                (paymentProvider.asKnown().getOrNull()?.validity() ?: 0) +
                (if (paymentProviderId.asKnown().isPresent) 1 else 0) +
                (reportingConfiguration.asKnown().getOrNull()?.validity() ?: 0) +
                (shippingAddress.asKnown().getOrNull()?.validity() ?: 0) +
                (taxConfiguration.asKnown().getOrNull()?.validity() ?: 0) +
                (taxId.asKnown().getOrNull()?.validity() ?: 0) +
                (taxIds.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                accountingSyncConfiguration == other.accountingSyncConfiguration &&
                additionalEmails == other.additionalEmails &&
                autoCollection == other.autoCollection &&
                autoIssuance == other.autoIssuance &&
                billingAddress == other.billingAddress &&
                billingEntityId == other.billingEntityId &&
                currency == other.currency &&
                defaultPaymentMethodId == other.defaultPaymentMethodId &&
                email == other.email &&
                emailDelivery == other.emailDelivery &&
                externalCustomerId == other.externalCustomerId &&
                hierarchy == other.hierarchy &&
                invoicingProviderConfiguration == other.invoicingProviderConfiguration &&
                metadata == other.metadata &&
                name == other.name &&
                paymentConfiguration == other.paymentConfiguration &&
                paymentProvider == other.paymentProvider &&
                paymentProviderId == other.paymentProviderId &&
                reportingConfiguration == other.reportingConfiguration &&
                shippingAddress == other.shippingAddress &&
                taxConfiguration == other.taxConfiguration &&
                taxId == other.taxId &&
                taxIds == other.taxIds &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                accountingSyncConfiguration,
                additionalEmails,
                autoCollection,
                autoIssuance,
                billingAddress,
                billingEntityId,
                currency,
                defaultPaymentMethodId,
                email,
                emailDelivery,
                externalCustomerId,
                hierarchy,
                invoicingProviderConfiguration,
                metadata,
                name,
                paymentConfiguration,
                paymentProvider,
                paymentProviderId,
                reportingConfiguration,
                shippingAddress,
                taxConfiguration,
                taxId,
                taxIds,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{accountingSyncConfiguration=$accountingSyncConfiguration, additionalEmails=$additionalEmails, autoCollection=$autoCollection, autoIssuance=$autoIssuance, billingAddress=$billingAddress, billingEntityId=$billingEntityId, currency=$currency, defaultPaymentMethodId=$defaultPaymentMethodId, email=$email, emailDelivery=$emailDelivery, externalCustomerId=$externalCustomerId, hierarchy=$hierarchy, invoicingProviderConfiguration=$invoicingProviderConfiguration, metadata=$metadata, name=$name, paymentConfiguration=$paymentConfiguration, paymentProvider=$paymentProvider, paymentProviderId=$paymentProviderId, reportingConfiguration=$reportingConfiguration, shippingAddress=$shippingAddress, taxConfiguration=$taxConfiguration, taxId=$taxId, taxIds=$taxIds, additionalProperties=$additionalProperties}"
    }

    /**
     * Settings Orb passes to a third-party invoicing provider (currently Stripe Invoicing) when it
     * creates this customer's invoices there. Only used when the customer's `payment_provider` is
     * `stripe_invoice`; it has no effect on invoices issued through Orb Invoicing. Applies to
     * invoices synced after it's set. To limit the payment methods Orb uses when it collects
     * payment itself, use `payment_configuration`. Replaces the customer's current invoicing
     * provider configuration; pass `null` to clear it.
     */
    class InvoicingProviderConfiguration
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val invoicingProviders: JsonField<List<InvoicingProvider>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("invoicing_providers")
            @ExcludeMissing
            invoicingProviders: JsonField<List<InvoicingProvider>> = JsonMissing.of()
        ) : this(invoicingProviders, mutableMapOf())

        /**
         * Settings for each third-party invoicing provider. Each provider can appear at most once.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun invoicingProviders(): Optional<List<InvoicingProvider>> =
            invoicingProviders.getOptional("invoicing_providers")

        /**
         * Returns the raw JSON value of [invoicingProviders].
         *
         * Unlike [invoicingProviders], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("invoicing_providers")
        @ExcludeMissing
        fun _invoicingProviders(): JsonField<List<InvoicingProvider>> = invoicingProviders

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
             * [InvoicingProviderConfiguration].
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [InvoicingProviderConfiguration]. */
        class Builder internal constructor() {

            private var invoicingProviders: JsonField<MutableList<InvoicingProvider>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(invoicingProviderConfiguration: InvoicingProviderConfiguration) =
                apply {
                    invoicingProviders =
                        invoicingProviderConfiguration.invoicingProviders.map { it.toMutableList() }
                    additionalProperties =
                        invoicingProviderConfiguration.additionalProperties.toMutableMap()
                }

            /**
             * Settings for each third-party invoicing provider. Each provider can appear at most
             * once.
             */
            fun invoicingProviders(invoicingProviders: List<InvoicingProvider>) =
                invoicingProviders(JsonField.of(invoicingProviders))

            /**
             * Sets [Builder.invoicingProviders] to an arbitrary JSON value.
             *
             * You should usually call [Builder.invoicingProviders] with a well-typed
             * `List<InvoicingProvider>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun invoicingProviders(invoicingProviders: JsonField<List<InvoicingProvider>>) = apply {
                this.invoicingProviders = invoicingProviders.map { it.toMutableList() }
            }

            /**
             * Adds a single [InvoicingProvider] to [invoicingProviders].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addInvoicingProvider(invoicingProvider: InvoicingProvider) = apply {
                invoicingProviders =
                    (invoicingProviders ?: JsonField.of(mutableListOf())).also {
                        checkKnown("invoicingProviders", it).add(invoicingProvider)
                    }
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
             * Returns an immutable instance of [InvoicingProviderConfiguration].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): InvoicingProviderConfiguration =
                InvoicingProviderConfiguration(
                    (invoicingProviders ?: JsonMissing.of()).map { it.toImmutable() },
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
        fun validate(): InvoicingProviderConfiguration = apply {
            if (validated) {
                return@apply
            }

            invoicingProviders().ifPresent { it.forEach { it.validate() } }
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
            (invoicingProviders.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        /**
         * Settings for one third-party invoicing provider. A setting left null isn't sent, so the
         * provider's own default applies.
         */
        class InvoicingProvider
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val providerType: JsonField<ProviderType>,
            private val customFields: JsonField<List<CustomField>>,
            private val footer: JsonField<String>,
            private val paymentMethodTypes: JsonField<List<String>>,
            private val renderingTemplate: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("provider_type")
                @ExcludeMissing
                providerType: JsonField<ProviderType> = JsonMissing.of(),
                @JsonProperty("custom_fields")
                @ExcludeMissing
                customFields: JsonField<List<CustomField>> = JsonMissing.of(),
                @JsonProperty("footer")
                @ExcludeMissing
                footer: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payment_method_types")
                @ExcludeMissing
                paymentMethodTypes: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("rendering_template")
                @ExcludeMissing
                renderingTemplate: JsonField<String> = JsonMissing.of(),
            ) : this(
                providerType,
                customFields,
                footer,
                paymentMethodTypes,
                renderingTemplate,
                mutableMapOf(),
            )

            /**
             * The third-party invoicing provider these settings are for. `stripe` is Stripe
             * Invoicing.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun providerType(): ProviderType = providerType.getRequired("provider_type")

            /**
             * Up to 4 name-value pairs shown on the Stripe invoice. When unset, Stripe adds the
             * Stripe customer's default custom fields; an empty list sends none.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun customFields(): Optional<List<CustomField>> =
                customFields.getOptional("custom_fields")

            /**
             * Footer text shown on the Stripe invoice.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun footer(): Optional<String> = footer.getOptional("footer")

            /**
             * Stripe payment method types offered on the invoice, sent as
             * `payment_settings.payment_method_types`. Not sent when Stripe charges the invoice
             * automatically.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun paymentMethodTypes(): Optional<List<String>> =
                paymentMethodTypes.getOptional("payment_method_types")

            /**
             * ID of the Stripe invoice rendering template to use, sent as `rendering.template`.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun renderingTemplate(): Optional<String> =
                renderingTemplate.getOptional("rendering_template")

            /**
             * Returns the raw JSON value of [providerType].
             *
             * Unlike [providerType], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("provider_type")
            @ExcludeMissing
            fun _providerType(): JsonField<ProviderType> = providerType

            /**
             * Returns the raw JSON value of [customFields].
             *
             * Unlike [customFields], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("custom_fields")
            @ExcludeMissing
            fun _customFields(): JsonField<List<CustomField>> = customFields

            /**
             * Returns the raw JSON value of [footer].
             *
             * Unlike [footer], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("footer") @ExcludeMissing fun _footer(): JsonField<String> = footer

            /**
             * Returns the raw JSON value of [paymentMethodTypes].
             *
             * Unlike [paymentMethodTypes], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payment_method_types")
            @ExcludeMissing
            fun _paymentMethodTypes(): JsonField<List<String>> = paymentMethodTypes

            /**
             * Returns the raw JSON value of [renderingTemplate].
             *
             * Unlike [renderingTemplate], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("rendering_template")
            @ExcludeMissing
            fun _renderingTemplate(): JsonField<String> = renderingTemplate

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
                 * Returns a mutable builder for constructing an instance of [InvoicingProvider].
                 *
                 * The following fields are required:
                 * ```java
                 * .providerType()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [InvoicingProvider]. */
            class Builder internal constructor() {

                private var providerType: JsonField<ProviderType>? = null
                private var customFields: JsonField<MutableList<CustomField>>? = null
                private var footer: JsonField<String> = JsonMissing.of()
                private var paymentMethodTypes: JsonField<MutableList<String>>? = null
                private var renderingTemplate: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(invoicingProvider: InvoicingProvider) = apply {
                    providerType = invoicingProvider.providerType
                    customFields = invoicingProvider.customFields.map { it.toMutableList() }
                    footer = invoicingProvider.footer
                    paymentMethodTypes =
                        invoicingProvider.paymentMethodTypes.map { it.toMutableList() }
                    renderingTemplate = invoicingProvider.renderingTemplate
                    additionalProperties = invoicingProvider.additionalProperties.toMutableMap()
                }

                /**
                 * The third-party invoicing provider these settings are for. `stripe` is Stripe
                 * Invoicing.
                 */
                fun providerType(providerType: ProviderType) =
                    providerType(JsonField.of(providerType))

                /**
                 * Sets [Builder.providerType] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.providerType] with a well-typed [ProviderType]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun providerType(providerType: JsonField<ProviderType>) = apply {
                    this.providerType = providerType
                }

                /**
                 * Up to 4 name-value pairs shown on the Stripe invoice. When unset, Stripe adds the
                 * Stripe customer's default custom fields; an empty list sends none.
                 */
                fun customFields(customFields: List<CustomField>?) =
                    customFields(JsonField.ofNullable(customFields))

                /** Alias for calling [Builder.customFields] with `customFields.orElse(null)`. */
                fun customFields(customFields: Optional<List<CustomField>>) =
                    customFields(customFields.getOrNull())

                /**
                 * Sets [Builder.customFields] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customFields] with a well-typed
                 * `List<CustomField>` value instead. This method is primarily for setting the field
                 * to an undocumented or not yet supported value.
                 */
                fun customFields(customFields: JsonField<List<CustomField>>) = apply {
                    this.customFields = customFields.map { it.toMutableList() }
                }

                /**
                 * Adds a single [CustomField] to [customFields].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addCustomField(customField: CustomField) = apply {
                    customFields =
                        (customFields ?: JsonField.of(mutableListOf())).also {
                            checkKnown("customFields", it).add(customField)
                        }
                }

                /** Footer text shown on the Stripe invoice. */
                fun footer(footer: String?) = footer(JsonField.ofNullable(footer))

                /** Alias for calling [Builder.footer] with `footer.orElse(null)`. */
                fun footer(footer: Optional<String>) = footer(footer.getOrNull())

                /**
                 * Sets [Builder.footer] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.footer] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun footer(footer: JsonField<String>) = apply { this.footer = footer }

                /**
                 * Stripe payment method types offered on the invoice, sent as
                 * `payment_settings.payment_method_types`. Not sent when Stripe charges the invoice
                 * automatically.
                 */
                fun paymentMethodTypes(paymentMethodTypes: List<String>?) =
                    paymentMethodTypes(JsonField.ofNullable(paymentMethodTypes))

                /**
                 * Alias for calling [Builder.paymentMethodTypes] with
                 * `paymentMethodTypes.orElse(null)`.
                 */
                fun paymentMethodTypes(paymentMethodTypes: Optional<List<String>>) =
                    paymentMethodTypes(paymentMethodTypes.getOrNull())

                /**
                 * Sets [Builder.paymentMethodTypes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentMethodTypes] with a well-typed
                 * `List<String>` value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun paymentMethodTypes(paymentMethodTypes: JsonField<List<String>>) = apply {
                    this.paymentMethodTypes = paymentMethodTypes.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [paymentMethodTypes].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addPaymentMethodType(paymentMethodType: String) = apply {
                    paymentMethodTypes =
                        (paymentMethodTypes ?: JsonField.of(mutableListOf())).also {
                            checkKnown("paymentMethodTypes", it).add(paymentMethodType)
                        }
                }

                /**
                 * ID of the Stripe invoice rendering template to use, sent as `rendering.template`.
                 */
                fun renderingTemplate(renderingTemplate: String?) =
                    renderingTemplate(JsonField.ofNullable(renderingTemplate))

                /**
                 * Alias for calling [Builder.renderingTemplate] with
                 * `renderingTemplate.orElse(null)`.
                 */
                fun renderingTemplate(renderingTemplate: Optional<String>) =
                    renderingTemplate(renderingTemplate.getOrNull())

                /**
                 * Sets [Builder.renderingTemplate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.renderingTemplate] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun renderingTemplate(renderingTemplate: JsonField<String>) = apply {
                    this.renderingTemplate = renderingTemplate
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
                 * Returns an immutable instance of [InvoicingProvider].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .providerType()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): InvoicingProvider =
                    InvoicingProvider(
                        checkRequired("providerType", providerType),
                        (customFields ?: JsonMissing.of()).map { it.toImmutable() },
                        footer,
                        (paymentMethodTypes ?: JsonMissing.of()).map { it.toImmutable() },
                        renderingTemplate,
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
            fun validate(): InvoicingProvider = apply {
                if (validated) {
                    return@apply
                }

                providerType().validate()
                customFields().ifPresent { it.forEach { it.validate() } }
                footer()
                paymentMethodTypes()
                renderingTemplate()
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
                (providerType.asKnown().getOrNull()?.validity() ?: 0) +
                    (customFields.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (footer.asKnown().isPresent) 1 else 0) +
                    (paymentMethodTypes.asKnown().getOrNull()?.size ?: 0) +
                    (if (renderingTemplate.asKnown().isPresent) 1 else 0)

            /**
             * The third-party invoicing provider these settings are for. `stripe` is Stripe
             * Invoicing.
             */
            class ProviderType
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

                    @JvmStatic fun of(value: String) = ProviderType(JsonField.of(value))
                }

                /** An enum containing [ProviderType]'s known values. */
                enum class Known {
                    STRIPE
                }

                /**
                 * An enum containing [ProviderType]'s known values, as well as an [_UNKNOWN]
                 * member.
                 *
                 * An instance of [ProviderType] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    STRIPE,
                    /**
                     * An enum member indicating that [ProviderType] was instantiated with an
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
                        else -> throw OrbInvalidDataException("Unknown ProviderType: $value")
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
                fun validate(): ProviderType = apply {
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

                    return other is ProviderType && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            class CustomField
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val name: JsonField<String>,
                private val value: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("name")
                    @ExcludeMissing
                    name: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("value")
                    @ExcludeMissing
                    value: JsonField<String> = JsonMissing.of(),
                ) : this(name, value, mutableMapOf())

                /**
                 * The custom field's label, up to 40 characters.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun name(): String = name.getRequired("name")

                /**
                 * The custom field's value, up to 140 characters.
                 *
                 * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun value(): String = value.getRequired("value")

                /**
                 * Returns the raw JSON value of [name].
                 *
                 * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

                /**
                 * Returns the raw JSON value of [value].
                 *
                 * Unlike [value], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<String> = value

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
                     * Returns a mutable builder for constructing an instance of [CustomField].
                     *
                     * The following fields are required:
                     * ```java
                     * .name()
                     * .value()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [CustomField]. */
                class Builder internal constructor() {

                    private var name: JsonField<String>? = null
                    private var value: JsonField<String>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(customField: CustomField) = apply {
                        name = customField.name
                        value = customField.value
                        additionalProperties = customField.additionalProperties.toMutableMap()
                    }

                    /** The custom field's label, up to 40 characters. */
                    fun name(name: String) = name(JsonField.of(name))

                    /**
                     * Sets [Builder.name] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.name] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun name(name: JsonField<String>) = apply { this.name = name }

                    /** The custom field's value, up to 140 characters. */
                    fun value(value: String) = value(JsonField.of(value))

                    /**
                     * Sets [Builder.value] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.value] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun value(value: JsonField<String>) = apply { this.value = value }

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
                     * Returns an immutable instance of [CustomField].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .name()
                     * .value()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): CustomField =
                        CustomField(
                            checkRequired("name", name),
                            checkRequired("value", value),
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
                fun validate(): CustomField = apply {
                    if (validated) {
                        return@apply
                    }

                    name()
                    value()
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
                    (if (name.asKnown().isPresent) 1 else 0) +
                        (if (value.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is CustomField &&
                        name == other.name &&
                        value == other.value &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(name, value, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "CustomField{name=$name, value=$value, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is InvoicingProvider &&
                    providerType == other.providerType &&
                    customFields == other.customFields &&
                    footer == other.footer &&
                    paymentMethodTypes == other.paymentMethodTypes &&
                    renderingTemplate == other.renderingTemplate &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    providerType,
                    customFields,
                    footer,
                    paymentMethodTypes,
                    renderingTemplate,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "InvoicingProvider{providerType=$providerType, customFields=$customFields, footer=$footer, paymentMethodTypes=$paymentMethodTypes, renderingTemplate=$renderingTemplate, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is InvoicingProviderConfiguration &&
                invoicingProviders == other.invoicingProviders &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(invoicingProviders, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "InvoicingProviderConfiguration{invoicingProviders=$invoicingProviders, additionalProperties=$additionalProperties}"
    }

    /**
     * User-specified key/value pairs for the resource. Individual keys can be removed by setting
     * the value to `null`, and the entire metadata mapping can be cleared by setting `metadata` to
     * `null`.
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

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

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
         * This method is _not_ forwards compatible with new types from the API for existing fields.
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

    /**
     * Payment configuration for the customer, applicable when using Orb Invoicing with a supported
     * payment provider such as Stripe.
     */
    class PaymentConfiguration
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val paymentProviders: JsonField<List<PaymentProvider>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("payment_providers")
            @ExcludeMissing
            paymentProviders: JsonField<List<PaymentProvider>> = JsonMissing.of()
        ) : this(paymentProviders, mutableMapOf())

        /**
         * Provider-specific payment configuration.
         *
         * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun paymentProviders(): Optional<List<PaymentProvider>> =
            paymentProviders.getOptional("payment_providers")

        /**
         * Returns the raw JSON value of [paymentProviders].
         *
         * Unlike [paymentProviders], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("payment_providers")
        @ExcludeMissing
        fun _paymentProviders(): JsonField<List<PaymentProvider>> = paymentProviders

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

            /** Returns a mutable builder for constructing an instance of [PaymentConfiguration]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [PaymentConfiguration]. */
        class Builder internal constructor() {

            private var paymentProviders: JsonField<MutableList<PaymentProvider>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(paymentConfiguration: PaymentConfiguration) = apply {
                paymentProviders = paymentConfiguration.paymentProviders.map { it.toMutableList() }
                additionalProperties = paymentConfiguration.additionalProperties.toMutableMap()
            }

            /** Provider-specific payment configuration. */
            fun paymentProviders(paymentProviders: List<PaymentProvider>) =
                paymentProviders(JsonField.of(paymentProviders))

            /**
             * Sets [Builder.paymentProviders] to an arbitrary JSON value.
             *
             * You should usually call [Builder.paymentProviders] with a well-typed
             * `List<PaymentProvider>` value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun paymentProviders(paymentProviders: JsonField<List<PaymentProvider>>) = apply {
                this.paymentProviders = paymentProviders.map { it.toMutableList() }
            }

            /**
             * Adds a single [PaymentProvider] to [paymentProviders].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addPaymentProvider(paymentProvider: PaymentProvider) = apply {
                paymentProviders =
                    (paymentProviders ?: JsonField.of(mutableListOf())).also {
                        checkKnown("paymentProviders", it).add(paymentProvider)
                    }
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
             * Returns an immutable instance of [PaymentConfiguration].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): PaymentConfiguration =
                PaymentConfiguration(
                    (paymentProviders ?: JsonMissing.of()).map { it.toImmutable() },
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
        fun validate(): PaymentConfiguration = apply {
            if (validated) {
                return@apply
            }

            paymentProviders().ifPresent { it.forEach { it.validate() } }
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
            (paymentProviders.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        class PaymentProvider
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val providerType: JsonField<ProviderType>,
            private val defaultSharedPaymentToken: JsonField<String>,
            private val excludedPaymentMethodTypes: JsonField<List<String>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("provider_type")
                @ExcludeMissing
                providerType: JsonField<ProviderType> = JsonMissing.of(),
                @JsonProperty("default_shared_payment_token")
                @ExcludeMissing
                defaultSharedPaymentToken: JsonField<String> = JsonMissing.of(),
                @JsonProperty("excluded_payment_method_types")
                @ExcludeMissing
                excludedPaymentMethodTypes: JsonField<List<String>> = JsonMissing.of(),
            ) : this(
                providerType,
                defaultSharedPaymentToken,
                excludedPaymentMethodTypes,
                mutableMapOf(),
            )

            /**
             * The payment provider to configure.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun providerType(): ProviderType = providerType.getRequired("provider_type")

            /**
             * The ID of a shared payment token granted by an agent to use as the default payment
             * instrument for this customer. When set, auto-collection will use this token instead
             * of the customer's default payment method.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun defaultSharedPaymentToken(): Optional<String> =
                defaultSharedPaymentToken.getOptional("default_shared_payment_token")

            /**
             * List of Stripe payment method types to exclude for this customer. Excluded payment
             * methods will not be available for the customer to select during payment, and will not
             * be used for auto-collection. If a customer's default payment method becomes excluded,
             * Orb will attempt to use the next available compatible payment method for
             * auto-collection.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun excludedPaymentMethodTypes(): Optional<List<String>> =
                excludedPaymentMethodTypes.getOptional("excluded_payment_method_types")

            /**
             * Returns the raw JSON value of [providerType].
             *
             * Unlike [providerType], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("provider_type")
            @ExcludeMissing
            fun _providerType(): JsonField<ProviderType> = providerType

            /**
             * Returns the raw JSON value of [defaultSharedPaymentToken].
             *
             * Unlike [defaultSharedPaymentToken], this method doesn't throw if the JSON field has
             * an unexpected type.
             */
            @JsonProperty("default_shared_payment_token")
            @ExcludeMissing
            fun _defaultSharedPaymentToken(): JsonField<String> = defaultSharedPaymentToken

            /**
             * Returns the raw JSON value of [excludedPaymentMethodTypes].
             *
             * Unlike [excludedPaymentMethodTypes], this method doesn't throw if the JSON field has
             * an unexpected type.
             */
            @JsonProperty("excluded_payment_method_types")
            @ExcludeMissing
            fun _excludedPaymentMethodTypes(): JsonField<List<String>> = excludedPaymentMethodTypes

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
                 * Returns a mutable builder for constructing an instance of [PaymentProvider].
                 *
                 * The following fields are required:
                 * ```java
                 * .providerType()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [PaymentProvider]. */
            class Builder internal constructor() {

                private var providerType: JsonField<ProviderType>? = null
                private var defaultSharedPaymentToken: JsonField<String> = JsonMissing.of()
                private var excludedPaymentMethodTypes: JsonField<MutableList<String>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(paymentProvider: PaymentProvider) = apply {
                    providerType = paymentProvider.providerType
                    defaultSharedPaymentToken = paymentProvider.defaultSharedPaymentToken
                    excludedPaymentMethodTypes =
                        paymentProvider.excludedPaymentMethodTypes.map { it.toMutableList() }
                    additionalProperties = paymentProvider.additionalProperties.toMutableMap()
                }

                /** The payment provider to configure. */
                fun providerType(providerType: ProviderType) =
                    providerType(JsonField.of(providerType))

                /**
                 * Sets [Builder.providerType] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.providerType] with a well-typed [ProviderType]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun providerType(providerType: JsonField<ProviderType>) = apply {
                    this.providerType = providerType
                }

                /**
                 * The ID of a shared payment token granted by an agent to use as the default
                 * payment instrument for this customer. When set, auto-collection will use this
                 * token instead of the customer's default payment method.
                 */
                fun defaultSharedPaymentToken(defaultSharedPaymentToken: String?) =
                    defaultSharedPaymentToken(JsonField.ofNullable(defaultSharedPaymentToken))

                /**
                 * Alias for calling [Builder.defaultSharedPaymentToken] with
                 * `defaultSharedPaymentToken.orElse(null)`.
                 */
                fun defaultSharedPaymentToken(defaultSharedPaymentToken: Optional<String>) =
                    defaultSharedPaymentToken(defaultSharedPaymentToken.getOrNull())

                /**
                 * Sets [Builder.defaultSharedPaymentToken] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.defaultSharedPaymentToken] with a well-typed
                 * [String] value instead. This method is primarily for setting the field to an
                 * undocumented or not yet supported value.
                 */
                fun defaultSharedPaymentToken(defaultSharedPaymentToken: JsonField<String>) =
                    apply {
                        this.defaultSharedPaymentToken = defaultSharedPaymentToken
                    }

                /**
                 * List of Stripe payment method types to exclude for this customer. Excluded
                 * payment methods will not be available for the customer to select during payment,
                 * and will not be used for auto-collection. If a customer's default payment method
                 * becomes excluded, Orb will attempt to use the next available compatible payment
                 * method for auto-collection.
                 */
                fun excludedPaymentMethodTypes(excludedPaymentMethodTypes: List<String>) =
                    excludedPaymentMethodTypes(JsonField.of(excludedPaymentMethodTypes))

                /**
                 * Sets [Builder.excludedPaymentMethodTypes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.excludedPaymentMethodTypes] with a well-typed
                 * `List<String>` value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun excludedPaymentMethodTypes(
                    excludedPaymentMethodTypes: JsonField<List<String>>
                ) = apply {
                    this.excludedPaymentMethodTypes =
                        excludedPaymentMethodTypes.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [excludedPaymentMethodTypes].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addExcludedPaymentMethodType(excludedPaymentMethodType: String) = apply {
                    excludedPaymentMethodTypes =
                        (excludedPaymentMethodTypes ?: JsonField.of(mutableListOf())).also {
                            checkKnown("excludedPaymentMethodTypes", it)
                                .add(excludedPaymentMethodType)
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
                 * Returns an immutable instance of [PaymentProvider].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .providerType()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): PaymentProvider =
                    PaymentProvider(
                        checkRequired("providerType", providerType),
                        defaultSharedPaymentToken,
                        (excludedPaymentMethodTypes ?: JsonMissing.of()).map { it.toImmutable() },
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
            fun validate(): PaymentProvider = apply {
                if (validated) {
                    return@apply
                }

                providerType().validate()
                defaultSharedPaymentToken()
                excludedPaymentMethodTypes()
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
                (providerType.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (defaultSharedPaymentToken.asKnown().isPresent) 1 else 0) +
                    (excludedPaymentMethodTypes.asKnown().getOrNull()?.size ?: 0)

            /** The payment provider to configure. */
            class ProviderType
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

                    @JvmStatic fun of(value: String) = ProviderType(JsonField.of(value))
                }

                /** An enum containing [ProviderType]'s known values. */
                enum class Known {
                    STRIPE
                }

                /**
                 * An enum containing [ProviderType]'s known values, as well as an [_UNKNOWN]
                 * member.
                 *
                 * An instance of [ProviderType] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    STRIPE,
                    /**
                     * An enum member indicating that [ProviderType] was instantiated with an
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
                        else -> throw OrbInvalidDataException("Unknown ProviderType: $value")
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
                fun validate(): ProviderType = apply {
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

                    return other is ProviderType && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is PaymentProvider &&
                    providerType == other.providerType &&
                    defaultSharedPaymentToken == other.defaultSharedPaymentToken &&
                    excludedPaymentMethodTypes == other.excludedPaymentMethodTypes &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    providerType,
                    defaultSharedPaymentToken,
                    excludedPaymentMethodTypes,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "PaymentProvider{providerType=$providerType, defaultSharedPaymentToken=$defaultSharedPaymentToken, excludedPaymentMethodTypes=$excludedPaymentMethodTypes, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is PaymentConfiguration &&
                paymentProviders == other.paymentProviders &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(paymentProviders, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "PaymentConfiguration{paymentProviders=$paymentProviders, additionalProperties=$additionalProperties}"
    }

    /**
     * This is used for creating charges or invoices in an external system via Orb. When not in test
     * mode:
     * - the connection must first be configured in the Orb webapp.
     * - if the provider is an invoicing provider (`stripe_invoice`, `quickbooks`, `bill.com`,
     *   `netsuite`), any product mappings must first be configured with the Orb team.
     */
    class PaymentProvider @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val QUICKBOOKS = of("quickbooks")

            @JvmField val BILL_COM = of("bill.com")

            @JvmField val STRIPE_CHARGE = of("stripe_charge")

            @JvmField val STRIPE_INVOICE = of("stripe_invoice")

            @JvmField val NETSUITE = of("netsuite")

            @JvmField val ADYEN = of("adyen")

            @JvmStatic fun of(value: String) = PaymentProvider(JsonField.of(value))
        }

        /** An enum containing [PaymentProvider]'s known values. */
        enum class Known {
            QUICKBOOKS,
            BILL_COM,
            STRIPE_CHARGE,
            STRIPE_INVOICE,
            NETSUITE,
            ADYEN,
        }

        /**
         * An enum containing [PaymentProvider]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [PaymentProvider] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            QUICKBOOKS,
            BILL_COM,
            STRIPE_CHARGE,
            STRIPE_INVOICE,
            NETSUITE,
            ADYEN,
            /**
             * An enum member indicating that [PaymentProvider] was instantiated with an unknown
             * value.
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
                QUICKBOOKS -> Value.QUICKBOOKS
                BILL_COM -> Value.BILL_COM
                STRIPE_CHARGE -> Value.STRIPE_CHARGE
                STRIPE_INVOICE -> Value.STRIPE_INVOICE
                NETSUITE -> Value.NETSUITE
                ADYEN -> Value.ADYEN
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
                QUICKBOOKS -> Known.QUICKBOOKS
                BILL_COM -> Known.BILL_COM
                STRIPE_CHARGE -> Known.STRIPE_CHARGE
                STRIPE_INVOICE -> Known.STRIPE_INVOICE
                NETSUITE -> Known.NETSUITE
                ADYEN -> Known.ADYEN
                else -> throw OrbInvalidDataException("Unknown PaymentProvider: $value")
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

    @JsonDeserialize(using = TaxConfiguration.Deserializer::class)
    @JsonSerialize(using = TaxConfiguration.Serializer::class)
    class TaxConfiguration
    private constructor(
        private val avalara: NewAvalaraTaxConfiguration? = null,
        private val taxjar: NewTaxJarConfiguration? = null,
        private val sphere: NewSphereConfiguration? = null,
        private val numeral: Numeral? = null,
        private val anrok: Anrok? = null,
        private val stripe: Stripe? = null,
        private val taxwire: Taxwire? = null,
        private val _json: JsonValue? = null,
    ) {

        fun avalara(): Optional<NewAvalaraTaxConfiguration> = Optional.ofNullable(avalara)

        fun taxjar(): Optional<NewTaxJarConfiguration> = Optional.ofNullable(taxjar)

        fun sphere(): Optional<NewSphereConfiguration> = Optional.ofNullable(sphere)

        fun numeral(): Optional<Numeral> = Optional.ofNullable(numeral)

        fun anrok(): Optional<Anrok> = Optional.ofNullable(anrok)

        fun stripe(): Optional<Stripe> = Optional.ofNullable(stripe)

        fun taxwire(): Optional<Taxwire> = Optional.ofNullable(taxwire)

        fun isAvalara(): Boolean = avalara != null

        fun isTaxjar(): Boolean = taxjar != null

        fun isSphere(): Boolean = sphere != null

        fun isNumeral(): Boolean = numeral != null

        fun isAnrok(): Boolean = anrok != null

        fun isStripe(): Boolean = stripe != null

        fun isTaxwire(): Boolean = taxwire != null

        fun asAvalara(): NewAvalaraTaxConfiguration = avalara.getOrThrow("avalara")

        fun asTaxjar(): NewTaxJarConfiguration = taxjar.getOrThrow("taxjar")

        fun asSphere(): NewSphereConfiguration = sphere.getOrThrow("sphere")

        fun asNumeral(): Numeral = numeral.getOrThrow("numeral")

        fun asAnrok(): Anrok = anrok.getOrThrow("anrok")

        fun asStripe(): Stripe = stripe.getOrThrow("stripe")

        fun asTaxwire(): Taxwire = taxwire.getOrThrow("taxwire")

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
         * Optional<String> result = taxConfiguration.accept(new TaxConfiguration.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitAvalara(NewAvalaraTaxConfiguration avalara) {
         *         return Optional.of(avalara.toString());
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
                avalara != null -> visitor.visitAvalara(avalara)
                taxjar != null -> visitor.visitTaxjar(taxjar)
                sphere != null -> visitor.visitSphere(sphere)
                numeral != null -> visitor.visitNumeral(numeral)
                anrok != null -> visitor.visitAnrok(anrok)
                stripe != null -> visitor.visitStripe(stripe)
                taxwire != null -> visitor.visitTaxwire(taxwire)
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
        fun validate(): TaxConfiguration = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitAvalara(avalara: NewAvalaraTaxConfiguration) {
                        avalara.validate()
                    }

                    override fun visitTaxjar(taxjar: NewTaxJarConfiguration) {
                        taxjar.validate()
                    }

                    override fun visitSphere(sphere: NewSphereConfiguration) {
                        sphere.validate()
                    }

                    override fun visitNumeral(numeral: Numeral) {
                        numeral.validate()
                    }

                    override fun visitAnrok(anrok: Anrok) {
                        anrok.validate()
                    }

                    override fun visitStripe(stripe: Stripe) {
                        stripe.validate()
                    }

                    override fun visitTaxwire(taxwire: Taxwire) {
                        taxwire.validate()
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
                    override fun visitAvalara(avalara: NewAvalaraTaxConfiguration) =
                        avalara.validity()

                    override fun visitTaxjar(taxjar: NewTaxJarConfiguration) = taxjar.validity()

                    override fun visitSphere(sphere: NewSphereConfiguration) = sphere.validity()

                    override fun visitNumeral(numeral: Numeral) = numeral.validity()

                    override fun visitAnrok(anrok: Anrok) = anrok.validity()

                    override fun visitStripe(stripe: Stripe) = stripe.validity()

                    override fun visitTaxwire(taxwire: Taxwire) = taxwire.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is TaxConfiguration &&
                avalara == other.avalara &&
                taxjar == other.taxjar &&
                sphere == other.sphere &&
                numeral == other.numeral &&
                anrok == other.anrok &&
                stripe == other.stripe &&
                taxwire == other.taxwire
        }

        override fun hashCode(): Int =
            Objects.hash(avalara, taxjar, sphere, numeral, anrok, stripe, taxwire)

        override fun toString(): String =
            when {
                avalara != null -> "TaxConfiguration{avalara=$avalara}"
                taxjar != null -> "TaxConfiguration{taxjar=$taxjar}"
                sphere != null -> "TaxConfiguration{sphere=$sphere}"
                numeral != null -> "TaxConfiguration{numeral=$numeral}"
                anrok != null -> "TaxConfiguration{anrok=$anrok}"
                stripe != null -> "TaxConfiguration{stripe=$stripe}"
                taxwire != null -> "TaxConfiguration{taxwire=$taxwire}"
                _json != null -> "TaxConfiguration{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid TaxConfiguration")
            }

        companion object {

            @JvmStatic
            fun ofAvalara(avalara: NewAvalaraTaxConfiguration) = TaxConfiguration(avalara = avalara)

            @JvmStatic
            fun ofTaxjar(taxjar: NewTaxJarConfiguration) = TaxConfiguration(taxjar = taxjar)

            @JvmStatic
            fun ofSphere(sphere: NewSphereConfiguration) = TaxConfiguration(sphere = sphere)

            @JvmStatic fun ofNumeral(numeral: Numeral) = TaxConfiguration(numeral = numeral)

            @JvmStatic fun ofAnrok(anrok: Anrok) = TaxConfiguration(anrok = anrok)

            @JvmStatic fun ofStripe(stripe: Stripe) = TaxConfiguration(stripe = stripe)

            @JvmStatic fun ofTaxwire(taxwire: Taxwire) = TaxConfiguration(taxwire = taxwire)
        }

        /**
         * An interface that defines how to map each variant of [TaxConfiguration] to a value of
         * type [T].
         */
        interface Visitor<out T> {

            fun visitAvalara(avalara: NewAvalaraTaxConfiguration): T

            fun visitTaxjar(taxjar: NewTaxJarConfiguration): T

            fun visitSphere(sphere: NewSphereConfiguration): T

            fun visitNumeral(numeral: Numeral): T

            fun visitAnrok(anrok: Anrok): T

            fun visitStripe(stripe: Stripe): T

            fun visitTaxwire(taxwire: Taxwire): T

            /**
             * Maps an unknown variant of [TaxConfiguration] to a value of type [T].
             *
             * An instance of [TaxConfiguration] can contain an unknown variant if it was
             * deserialized from data that doesn't match any known variant. For example, if the SDK
             * is on an older version than the API, then the API may respond with new variants that
             * the SDK is unaware of.
             *
             * @throws OrbInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OrbInvalidDataException("Unknown TaxConfiguration: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<TaxConfiguration>(TaxConfiguration::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): TaxConfiguration {
                val json = JsonValue.fromJsonNode(node)
                val taxProvider =
                    json.asObject().getOrNull()?.get("tax_provider")?.asString()?.getOrNull()

                when (taxProvider) {
                    "avalara" -> {
                        return tryDeserialize(node, jacksonTypeRef<NewAvalaraTaxConfiguration>())
                            ?.let { TaxConfiguration(avalara = it, _json = json) }
                            ?: TaxConfiguration(_json = json)
                    }
                    "taxjar" -> {
                        return tryDeserialize(node, jacksonTypeRef<NewTaxJarConfiguration>())?.let {
                            TaxConfiguration(taxjar = it, _json = json)
                        } ?: TaxConfiguration(_json = json)
                    }
                    "sphere" -> {
                        return tryDeserialize(node, jacksonTypeRef<NewSphereConfiguration>())?.let {
                            TaxConfiguration(sphere = it, _json = json)
                        } ?: TaxConfiguration(_json = json)
                    }
                    "numeral" -> {
                        return tryDeserialize(node, jacksonTypeRef<Numeral>())?.let {
                            TaxConfiguration(numeral = it, _json = json)
                        } ?: TaxConfiguration(_json = json)
                    }
                    "anrok" -> {
                        return tryDeserialize(node, jacksonTypeRef<Anrok>())?.let {
                            TaxConfiguration(anrok = it, _json = json)
                        } ?: TaxConfiguration(_json = json)
                    }
                    "stripe" -> {
                        return tryDeserialize(node, jacksonTypeRef<Stripe>())?.let {
                            TaxConfiguration(stripe = it, _json = json)
                        } ?: TaxConfiguration(_json = json)
                    }
                    "taxwire" -> {
                        return tryDeserialize(node, jacksonTypeRef<Taxwire>())?.let {
                            TaxConfiguration(taxwire = it, _json = json)
                        } ?: TaxConfiguration(_json = json)
                    }
                }

                return TaxConfiguration(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<TaxConfiguration>(TaxConfiguration::class) {

            override fun serialize(
                value: TaxConfiguration,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.avalara != null -> generator.writeObject(value.avalara)
                    value.taxjar != null -> generator.writeObject(value.taxjar)
                    value.sphere != null -> generator.writeObject(value.sphere)
                    value.numeral != null -> generator.writeObject(value.numeral)
                    value.anrok != null -> generator.writeObject(value.anrok)
                    value.stripe != null -> generator.writeObject(value.stripe)
                    value.taxwire != null -> generator.writeObject(value.taxwire)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid TaxConfiguration")
                }
            }
        }

        class Numeral
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val taxExempt: JsonField<Boolean>,
            private val taxProvider: JsonValue,
            private val automaticTaxEnabled: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("tax_exempt")
                @ExcludeMissing
                taxExempt: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("tax_provider")
                @ExcludeMissing
                taxProvider: JsonValue = JsonMissing.of(),
                @JsonProperty("automatic_tax_enabled")
                @ExcludeMissing
                automaticTaxEnabled: JsonField<Boolean> = JsonMissing.of(),
            ) : this(taxExempt, taxProvider, automaticTaxEnabled, mutableMapOf())

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun taxExempt(): Boolean = taxExempt.getRequired("tax_exempt")

            /**
             * Expected to always return the following:
             * ```java
             * JsonValue.from("numeral")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("tax_provider")
            @ExcludeMissing
            fun _taxProvider(): JsonValue = taxProvider

            /**
             * Whether to automatically calculate tax for this customer. When null, inherits from
             * account-level setting. When true or false, overrides the account setting.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun automaticTaxEnabled(): Optional<Boolean> =
                automaticTaxEnabled.getOptional("automatic_tax_enabled")

            /**
             * Returns the raw JSON value of [taxExempt].
             *
             * Unlike [taxExempt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("tax_exempt")
            @ExcludeMissing
            fun _taxExempt(): JsonField<Boolean> = taxExempt

            /**
             * Returns the raw JSON value of [automaticTaxEnabled].
             *
             * Unlike [automaticTaxEnabled], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("automatic_tax_enabled")
            @ExcludeMissing
            fun _automaticTaxEnabled(): JsonField<Boolean> = automaticTaxEnabled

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
                 * Returns a mutable builder for constructing an instance of [Numeral].
                 *
                 * The following fields are required:
                 * ```java
                 * .taxExempt()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Numeral]. */
            class Builder internal constructor() {

                private var taxExempt: JsonField<Boolean>? = null
                private var taxProvider: JsonValue = JsonValue.from("numeral")
                private var automaticTaxEnabled: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(numeral: Numeral) = apply {
                    taxExempt = numeral.taxExempt
                    taxProvider = numeral.taxProvider
                    automaticTaxEnabled = numeral.automaticTaxEnabled
                    additionalProperties = numeral.additionalProperties.toMutableMap()
                }

                fun taxExempt(taxExempt: Boolean) = taxExempt(JsonField.of(taxExempt))

                /**
                 * Sets [Builder.taxExempt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.taxExempt] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun taxExempt(taxExempt: JsonField<Boolean>) = apply { this.taxExempt = taxExempt }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("numeral")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun taxProvider(taxProvider: JsonValue) = apply { this.taxProvider = taxProvider }

                /**
                 * Whether to automatically calculate tax for this customer. When null, inherits
                 * from account-level setting. When true or false, overrides the account setting.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: Boolean?) =
                    automaticTaxEnabled(JsonField.ofNullable(automaticTaxEnabled))

                /**
                 * Alias for [Builder.automaticTaxEnabled].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: Boolean) =
                    automaticTaxEnabled(automaticTaxEnabled as Boolean?)

                /**
                 * Alias for calling [Builder.automaticTaxEnabled] with
                 * `automaticTaxEnabled.orElse(null)`.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: Optional<Boolean>) =
                    automaticTaxEnabled(automaticTaxEnabled.getOrNull())

                /**
                 * Sets [Builder.automaticTaxEnabled] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.automaticTaxEnabled] with a well-typed [Boolean]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: JsonField<Boolean>) = apply {
                    this.automaticTaxEnabled = automaticTaxEnabled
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
                 * Returns an immutable instance of [Numeral].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .taxExempt()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Numeral =
                    Numeral(
                        checkRequired("taxExempt", taxExempt),
                        taxProvider,
                        automaticTaxEnabled,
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
            fun validate(): Numeral = apply {
                if (validated) {
                    return@apply
                }

                taxExempt()
                _taxProvider().let {
                    if (it != JsonValue.from("numeral")) {
                        throw OrbInvalidDataException("'taxProvider' is invalid, received $it")
                    }
                }
                automaticTaxEnabled()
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
                (if (taxExempt.asKnown().isPresent) 1 else 0) +
                    taxProvider.let { if (it == JsonValue.from("numeral")) 1 else 0 } +
                    (if (automaticTaxEnabled.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Numeral &&
                    taxExempt == other.taxExempt &&
                    taxProvider == other.taxProvider &&
                    automaticTaxEnabled == other.automaticTaxEnabled &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(taxExempt, taxProvider, automaticTaxEnabled, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Numeral{taxExempt=$taxExempt, taxProvider=$taxProvider, automaticTaxEnabled=$automaticTaxEnabled, additionalProperties=$additionalProperties}"
        }

        class Anrok
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val taxExempt: JsonField<Boolean>,
            private val taxProvider: JsonValue,
            private val automaticTaxEnabled: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("tax_exempt")
                @ExcludeMissing
                taxExempt: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("tax_provider")
                @ExcludeMissing
                taxProvider: JsonValue = JsonMissing.of(),
                @JsonProperty("automatic_tax_enabled")
                @ExcludeMissing
                automaticTaxEnabled: JsonField<Boolean> = JsonMissing.of(),
            ) : this(taxExempt, taxProvider, automaticTaxEnabled, mutableMapOf())

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun taxExempt(): Boolean = taxExempt.getRequired("tax_exempt")

            /**
             * Expected to always return the following:
             * ```java
             * JsonValue.from("anrok")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("tax_provider")
            @ExcludeMissing
            fun _taxProvider(): JsonValue = taxProvider

            /**
             * Whether to automatically calculate tax for this customer. When null, inherits from
             * account-level setting. When true or false, overrides the account setting.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun automaticTaxEnabled(): Optional<Boolean> =
                automaticTaxEnabled.getOptional("automatic_tax_enabled")

            /**
             * Returns the raw JSON value of [taxExempt].
             *
             * Unlike [taxExempt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("tax_exempt")
            @ExcludeMissing
            fun _taxExempt(): JsonField<Boolean> = taxExempt

            /**
             * Returns the raw JSON value of [automaticTaxEnabled].
             *
             * Unlike [automaticTaxEnabled], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("automatic_tax_enabled")
            @ExcludeMissing
            fun _automaticTaxEnabled(): JsonField<Boolean> = automaticTaxEnabled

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
                 * Returns a mutable builder for constructing an instance of [Anrok].
                 *
                 * The following fields are required:
                 * ```java
                 * .taxExempt()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Anrok]. */
            class Builder internal constructor() {

                private var taxExempt: JsonField<Boolean>? = null
                private var taxProvider: JsonValue = JsonValue.from("anrok")
                private var automaticTaxEnabled: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(anrok: Anrok) = apply {
                    taxExempt = anrok.taxExempt
                    taxProvider = anrok.taxProvider
                    automaticTaxEnabled = anrok.automaticTaxEnabled
                    additionalProperties = anrok.additionalProperties.toMutableMap()
                }

                fun taxExempt(taxExempt: Boolean) = taxExempt(JsonField.of(taxExempt))

                /**
                 * Sets [Builder.taxExempt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.taxExempt] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun taxExempt(taxExempt: JsonField<Boolean>) = apply { this.taxExempt = taxExempt }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("anrok")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun taxProvider(taxProvider: JsonValue) = apply { this.taxProvider = taxProvider }

                /**
                 * Whether to automatically calculate tax for this customer. When null, inherits
                 * from account-level setting. When true or false, overrides the account setting.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: Boolean?) =
                    automaticTaxEnabled(JsonField.ofNullable(automaticTaxEnabled))

                /**
                 * Alias for [Builder.automaticTaxEnabled].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: Boolean) =
                    automaticTaxEnabled(automaticTaxEnabled as Boolean?)

                /**
                 * Alias for calling [Builder.automaticTaxEnabled] with
                 * `automaticTaxEnabled.orElse(null)`.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: Optional<Boolean>) =
                    automaticTaxEnabled(automaticTaxEnabled.getOrNull())

                /**
                 * Sets [Builder.automaticTaxEnabled] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.automaticTaxEnabled] with a well-typed [Boolean]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: JsonField<Boolean>) = apply {
                    this.automaticTaxEnabled = automaticTaxEnabled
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
                 * Returns an immutable instance of [Anrok].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .taxExempt()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Anrok =
                    Anrok(
                        checkRequired("taxExempt", taxExempt),
                        taxProvider,
                        automaticTaxEnabled,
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
            fun validate(): Anrok = apply {
                if (validated) {
                    return@apply
                }

                taxExempt()
                _taxProvider().let {
                    if (it != JsonValue.from("anrok")) {
                        throw OrbInvalidDataException("'taxProvider' is invalid, received $it")
                    }
                }
                automaticTaxEnabled()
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
                (if (taxExempt.asKnown().isPresent) 1 else 0) +
                    taxProvider.let { if (it == JsonValue.from("anrok")) 1 else 0 } +
                    (if (automaticTaxEnabled.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Anrok &&
                    taxExempt == other.taxExempt &&
                    taxProvider == other.taxProvider &&
                    automaticTaxEnabled == other.automaticTaxEnabled &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(taxExempt, taxProvider, automaticTaxEnabled, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Anrok{taxExempt=$taxExempt, taxProvider=$taxProvider, automaticTaxEnabled=$automaticTaxEnabled, additionalProperties=$additionalProperties}"
        }

        class Stripe
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val taxExempt: JsonField<Boolean>,
            private val taxProvider: JsonValue,
            private val automaticTaxEnabled: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("tax_exempt")
                @ExcludeMissing
                taxExempt: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("tax_provider")
                @ExcludeMissing
                taxProvider: JsonValue = JsonMissing.of(),
                @JsonProperty("automatic_tax_enabled")
                @ExcludeMissing
                automaticTaxEnabled: JsonField<Boolean> = JsonMissing.of(),
            ) : this(taxExempt, taxProvider, automaticTaxEnabled, mutableMapOf())

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun taxExempt(): Boolean = taxExempt.getRequired("tax_exempt")

            /**
             * Expected to always return the following:
             * ```java
             * JsonValue.from("stripe")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("tax_provider")
            @ExcludeMissing
            fun _taxProvider(): JsonValue = taxProvider

            /**
             * Whether to automatically calculate tax for this customer. When null, inherits from
             * account-level setting. When true or false, overrides the account setting.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun automaticTaxEnabled(): Optional<Boolean> =
                automaticTaxEnabled.getOptional("automatic_tax_enabled")

            /**
             * Returns the raw JSON value of [taxExempt].
             *
             * Unlike [taxExempt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("tax_exempt")
            @ExcludeMissing
            fun _taxExempt(): JsonField<Boolean> = taxExempt

            /**
             * Returns the raw JSON value of [automaticTaxEnabled].
             *
             * Unlike [automaticTaxEnabled], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("automatic_tax_enabled")
            @ExcludeMissing
            fun _automaticTaxEnabled(): JsonField<Boolean> = automaticTaxEnabled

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
                 * Returns a mutable builder for constructing an instance of [Stripe].
                 *
                 * The following fields are required:
                 * ```java
                 * .taxExempt()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Stripe]. */
            class Builder internal constructor() {

                private var taxExempt: JsonField<Boolean>? = null
                private var taxProvider: JsonValue = JsonValue.from("stripe")
                private var automaticTaxEnabled: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(stripe: Stripe) = apply {
                    taxExempt = stripe.taxExempt
                    taxProvider = stripe.taxProvider
                    automaticTaxEnabled = stripe.automaticTaxEnabled
                    additionalProperties = stripe.additionalProperties.toMutableMap()
                }

                fun taxExempt(taxExempt: Boolean) = taxExempt(JsonField.of(taxExempt))

                /**
                 * Sets [Builder.taxExempt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.taxExempt] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun taxExempt(taxExempt: JsonField<Boolean>) = apply { this.taxExempt = taxExempt }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("stripe")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun taxProvider(taxProvider: JsonValue) = apply { this.taxProvider = taxProvider }

                /**
                 * Whether to automatically calculate tax for this customer. When null, inherits
                 * from account-level setting. When true or false, overrides the account setting.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: Boolean?) =
                    automaticTaxEnabled(JsonField.ofNullable(automaticTaxEnabled))

                /**
                 * Alias for [Builder.automaticTaxEnabled].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: Boolean) =
                    automaticTaxEnabled(automaticTaxEnabled as Boolean?)

                /**
                 * Alias for calling [Builder.automaticTaxEnabled] with
                 * `automaticTaxEnabled.orElse(null)`.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: Optional<Boolean>) =
                    automaticTaxEnabled(automaticTaxEnabled.getOrNull())

                /**
                 * Sets [Builder.automaticTaxEnabled] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.automaticTaxEnabled] with a well-typed [Boolean]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: JsonField<Boolean>) = apply {
                    this.automaticTaxEnabled = automaticTaxEnabled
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
                 * Returns an immutable instance of [Stripe].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .taxExempt()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Stripe =
                    Stripe(
                        checkRequired("taxExempt", taxExempt),
                        taxProvider,
                        automaticTaxEnabled,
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
            fun validate(): Stripe = apply {
                if (validated) {
                    return@apply
                }

                taxExempt()
                _taxProvider().let {
                    if (it != JsonValue.from("stripe")) {
                        throw OrbInvalidDataException("'taxProvider' is invalid, received $it")
                    }
                }
                automaticTaxEnabled()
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
                (if (taxExempt.asKnown().isPresent) 1 else 0) +
                    taxProvider.let { if (it == JsonValue.from("stripe")) 1 else 0 } +
                    (if (automaticTaxEnabled.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Stripe &&
                    taxExempt == other.taxExempt &&
                    taxProvider == other.taxProvider &&
                    automaticTaxEnabled == other.automaticTaxEnabled &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(taxExempt, taxProvider, automaticTaxEnabled, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Stripe{taxExempt=$taxExempt, taxProvider=$taxProvider, automaticTaxEnabled=$automaticTaxEnabled, additionalProperties=$additionalProperties}"
        }

        class Taxwire
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val taxExempt: JsonField<Boolean>,
            private val taxProvider: JsonValue,
            private val automaticTaxEnabled: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("tax_exempt")
                @ExcludeMissing
                taxExempt: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("tax_provider")
                @ExcludeMissing
                taxProvider: JsonValue = JsonMissing.of(),
                @JsonProperty("automatic_tax_enabled")
                @ExcludeMissing
                automaticTaxEnabled: JsonField<Boolean> = JsonMissing.of(),
            ) : this(taxExempt, taxProvider, automaticTaxEnabled, mutableMapOf())

            /**
             * @throws OrbInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun taxExempt(): Boolean = taxExempt.getRequired("tax_exempt")

            /**
             * Expected to always return the following:
             * ```java
             * JsonValue.from("taxwire")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("tax_provider")
            @ExcludeMissing
            fun _taxProvider(): JsonValue = taxProvider

            /**
             * Whether to automatically calculate tax for this customer. When null, inherits from
             * account-level setting. When true or false, overrides the account setting.
             *
             * @throws OrbInvalidDataException if the JSON field has an unexpected type (e.g. if the
             *   server responded with an unexpected value).
             */
            fun automaticTaxEnabled(): Optional<Boolean> =
                automaticTaxEnabled.getOptional("automatic_tax_enabled")

            /**
             * Returns the raw JSON value of [taxExempt].
             *
             * Unlike [taxExempt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("tax_exempt")
            @ExcludeMissing
            fun _taxExempt(): JsonField<Boolean> = taxExempt

            /**
             * Returns the raw JSON value of [automaticTaxEnabled].
             *
             * Unlike [automaticTaxEnabled], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("automatic_tax_enabled")
            @ExcludeMissing
            fun _automaticTaxEnabled(): JsonField<Boolean> = automaticTaxEnabled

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
                 * Returns a mutable builder for constructing an instance of [Taxwire].
                 *
                 * The following fields are required:
                 * ```java
                 * .taxExempt()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Taxwire]. */
            class Builder internal constructor() {

                private var taxExempt: JsonField<Boolean>? = null
                private var taxProvider: JsonValue = JsonValue.from("taxwire")
                private var automaticTaxEnabled: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(taxwire: Taxwire) = apply {
                    taxExempt = taxwire.taxExempt
                    taxProvider = taxwire.taxProvider
                    automaticTaxEnabled = taxwire.automaticTaxEnabled
                    additionalProperties = taxwire.additionalProperties.toMutableMap()
                }

                fun taxExempt(taxExempt: Boolean) = taxExempt(JsonField.of(taxExempt))

                /**
                 * Sets [Builder.taxExempt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.taxExempt] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun taxExempt(taxExempt: JsonField<Boolean>) = apply { this.taxExempt = taxExempt }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("taxwire")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun taxProvider(taxProvider: JsonValue) = apply { this.taxProvider = taxProvider }

                /**
                 * Whether to automatically calculate tax for this customer. When null, inherits
                 * from account-level setting. When true or false, overrides the account setting.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: Boolean?) =
                    automaticTaxEnabled(JsonField.ofNullable(automaticTaxEnabled))

                /**
                 * Alias for [Builder.automaticTaxEnabled].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: Boolean) =
                    automaticTaxEnabled(automaticTaxEnabled as Boolean?)

                /**
                 * Alias for calling [Builder.automaticTaxEnabled] with
                 * `automaticTaxEnabled.orElse(null)`.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: Optional<Boolean>) =
                    automaticTaxEnabled(automaticTaxEnabled.getOrNull())

                /**
                 * Sets [Builder.automaticTaxEnabled] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.automaticTaxEnabled] with a well-typed [Boolean]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun automaticTaxEnabled(automaticTaxEnabled: JsonField<Boolean>) = apply {
                    this.automaticTaxEnabled = automaticTaxEnabled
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
                 * Returns an immutable instance of [Taxwire].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .taxExempt()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Taxwire =
                    Taxwire(
                        checkRequired("taxExempt", taxExempt),
                        taxProvider,
                        automaticTaxEnabled,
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
            fun validate(): Taxwire = apply {
                if (validated) {
                    return@apply
                }

                taxExempt()
                _taxProvider().let {
                    if (it != JsonValue.from("taxwire")) {
                        throw OrbInvalidDataException("'taxProvider' is invalid, received $it")
                    }
                }
                automaticTaxEnabled()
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
                (if (taxExempt.asKnown().isPresent) 1 else 0) +
                    taxProvider.let { if (it == JsonValue.from("taxwire")) 1 else 0 } +
                    (if (automaticTaxEnabled.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Taxwire &&
                    taxExempt == other.taxExempt &&
                    taxProvider == other.taxProvider &&
                    automaticTaxEnabled == other.automaticTaxEnabled &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(taxExempt, taxProvider, automaticTaxEnabled, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Taxwire{taxExempt=$taxExempt, taxProvider=$taxProvider, automaticTaxEnabled=$automaticTaxEnabled, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CustomerUpdateParams &&
            customerId == other.customerId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(customerId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "CustomerUpdateParams{customerId=$customerId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
