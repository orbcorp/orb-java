// File generated from our OpenAPI spec by Stainless.

package com.withorb.api.services.async

import com.withorb.api.core.ClientOptions
import com.withorb.api.core.RequestOptions
import com.withorb.api.core.http.HttpResponse
import com.withorb.api.core.http.HttpResponseFor
import com.withorb.api.models.Invoice
import com.withorb.api.models.InvoiceCreateParams
import com.withorb.api.models.InvoiceDeleteLineItemParams
import com.withorb.api.models.InvoiceFetchParams
import com.withorb.api.models.InvoiceFetchUpcomingParams
import com.withorb.api.models.InvoiceFetchUpcomingResponse
import com.withorb.api.models.InvoiceIssueParams
import com.withorb.api.models.InvoiceIssueSummaryParams
import com.withorb.api.models.InvoiceIssueSummaryResponse
import com.withorb.api.models.InvoiceListPageAsync
import com.withorb.api.models.InvoiceListParams
import com.withorb.api.models.InvoiceListSummaryPageAsync
import com.withorb.api.models.InvoiceListSummaryParams
import com.withorb.api.models.InvoiceMarkPaidParams
import com.withorb.api.models.InvoicePayParams
import com.withorb.api.models.InvoiceRegenerateInvoicePdfParams
import com.withorb.api.models.InvoiceRegenerateReceiptPdfParams
import com.withorb.api.models.InvoiceResetHostedInvoiceUrlParams
import com.withorb.api.models.InvoiceUpdateParams
import com.withorb.api.models.InvoiceVoidInvoiceParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * An [`Invoice`](/core-concepts#invoice) is a fundamental billing entity, representing the request
 * for payment for a single subscription. This includes a set of line items, which correspond to
 * prices in the subscription's plan and can represent fixed recurring fees or usage-based fees.
 * They are generated at the end of a billing period, or as the result of an action, such as a
 * cancellation.
 */
interface InvoiceServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): InvoiceServiceAsync

    /** This endpoint is used to create a one-off invoice for a customer. */
    fun create(params: InvoiceCreateParams): CompletableFuture<Invoice> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: InvoiceCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice>

    /**
     * This endpoint allows you to update the `metadata`, `net_terms`, `due_date`, `invoice_date`,
     * and `auto_collection` properties on an invoice. If you pass null for the metadata value, it
     * will clear any existing metadata for that invoice.
     *
     * `metadata` can be modified regardless of invoice state. `net_terms`, `due_date`,
     * `invoice_date`, and `auto_collection` can only be modified if the invoice is in a `draft`
     * state. `invoice_date` can only be modified for non-subscription invoices.
     */
    fun update(invoiceId: String): CompletableFuture<Invoice> =
        update(invoiceId, InvoiceUpdateParams.none())

    /** @see update */
    fun update(
        invoiceId: String,
        params: InvoiceUpdateParams = InvoiceUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice> =
        update(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

    /** @see update */
    fun update(
        invoiceId: String,
        params: InvoiceUpdateParams = InvoiceUpdateParams.none(),
    ): CompletableFuture<Invoice> = update(invoiceId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: InvoiceUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice>

    /** @see update */
    fun update(params: InvoiceUpdateParams): CompletableFuture<Invoice> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(invoiceId: String, requestOptions: RequestOptions): CompletableFuture<Invoice> =
        update(invoiceId, InvoiceUpdateParams.none(), requestOptions)

    /**
     * This endpoint returns a list of all [`Invoice`](/core-concepts#invoice)s for an account in a
     * list format.
     *
     * The list of invoices is ordered starting from the most recently issued invoice date. The
     * response also includes [`pagination_metadata`](/api-reference/pagination), which lets the
     * caller retrieve the next page of results if they exist.
     *
     * By default, this only returns invoices that are `issued`, `paid`, or `synced`.
     *
     * When fetching any `draft` invoices, this returns the last-computed invoice values for each
     * draft invoice, which may not always be up-to-date since Orb regularly refreshes invoices
     * asynchronously.
     *
     * If you don't need line item details, minimums, maximums, or discounts, prefer the
     * [list invoices summary](/api-reference/invoice/list-invoices-summary) endpoint for better
     * performance.
     */
    fun list(): CompletableFuture<InvoiceListPageAsync> = list(InvoiceListParams.none())

    /** @see list */
    fun list(
        params: InvoiceListParams = InvoiceListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<InvoiceListPageAsync>

    /** @see list */
    fun list(
        params: InvoiceListParams = InvoiceListParams.none()
    ): CompletableFuture<InvoiceListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<InvoiceListPageAsync> =
        list(InvoiceListParams.none(), requestOptions)

    /**
     * This endpoint deletes an invoice line item from a draft invoice.
     *
     * This endpoint only allows deletion of one-off line items (not subscription-based line items).
     * The invoice must be in a draft status for this operation to succeed.
     */
    fun deleteLineItem(
        lineItemId: String,
        params: InvoiceDeleteLineItemParams,
    ): CompletableFuture<Void?> = deleteLineItem(lineItemId, params, RequestOptions.none())

    /** @see deleteLineItem */
    fun deleteLineItem(
        lineItemId: String,
        params: InvoiceDeleteLineItemParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        deleteLineItem(params.toBuilder().lineItemId(lineItemId).build(), requestOptions)

    /** @see deleteLineItem */
    fun deleteLineItem(params: InvoiceDeleteLineItemParams): CompletableFuture<Void?> =
        deleteLineItem(params, RequestOptions.none())

    /** @see deleteLineItem */
    fun deleteLineItem(
        params: InvoiceDeleteLineItemParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /**
     * This endpoint is used to fetch an [`Invoice`](/core-concepts#invoice) given an identifier.
     */
    fun fetch(invoiceId: String): CompletableFuture<Invoice> =
        fetch(invoiceId, InvoiceFetchParams.none())

    /** @see fetch */
    fun fetch(
        invoiceId: String,
        params: InvoiceFetchParams = InvoiceFetchParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice> =
        fetch(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

    /** @see fetch */
    fun fetch(
        invoiceId: String,
        params: InvoiceFetchParams = InvoiceFetchParams.none(),
    ): CompletableFuture<Invoice> = fetch(invoiceId, params, RequestOptions.none())

    /** @see fetch */
    fun fetch(
        params: InvoiceFetchParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice>

    /** @see fetch */
    fun fetch(params: InvoiceFetchParams): CompletableFuture<Invoice> =
        fetch(params, RequestOptions.none())

    /** @see fetch */
    fun fetch(invoiceId: String, requestOptions: RequestOptions): CompletableFuture<Invoice> =
        fetch(invoiceId, InvoiceFetchParams.none(), requestOptions)

    /**
     * This endpoint can be used to fetch the upcoming [invoice](/core-concepts#invoice) for the
     * current billing period given a subscription.
     */
    fun fetchUpcoming(
        params: InvoiceFetchUpcomingParams
    ): CompletableFuture<InvoiceFetchUpcomingResponse> =
        fetchUpcoming(params, RequestOptions.none())

    /** @see fetchUpcoming */
    fun fetchUpcoming(
        params: InvoiceFetchUpcomingParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<InvoiceFetchUpcomingResponse>

    /**
     * This endpoint allows an eligible invoice to be issued manually. This is only possible with
     * invoices where status is `draft`, `will_auto_issue` is false, and an `eligible_to_issue_at`
     * is a time in the past. Issuing an invoice could possibly trigger side effects, some of which
     * could be customer-visible (e.g. sending emails, auto-collecting payment, syncing the invoice
     * to external providers, etc).
     */
    fun issue(invoiceId: String): CompletableFuture<Invoice> =
        issue(invoiceId, InvoiceIssueParams.none())

    /** @see issue */
    fun issue(
        invoiceId: String,
        params: InvoiceIssueParams = InvoiceIssueParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice> =
        issue(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

    /** @see issue */
    fun issue(
        invoiceId: String,
        params: InvoiceIssueParams = InvoiceIssueParams.none(),
    ): CompletableFuture<Invoice> = issue(invoiceId, params, RequestOptions.none())

    /** @see issue */
    fun issue(
        params: InvoiceIssueParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice>

    /** @see issue */
    fun issue(params: InvoiceIssueParams): CompletableFuture<Invoice> =
        issue(params, RequestOptions.none())

    /** @see issue */
    fun issue(invoiceId: String, requestOptions: RequestOptions): CompletableFuture<Invoice> =
        issue(invoiceId, InvoiceIssueParams.none(), requestOptions)

    /**
     * This endpoint allows an eligible invoice to be issued manually. This is only possible with
     * invoices where status is `draft`, `will_auto_issue` is false, and an `eligible_to_issue_at`
     * is a time in the past. Issuing an invoice could possibly trigger side effects, some of which
     * could be customer-visible (e.g. sending emails, auto-collecting payment, syncing the invoice
     * to external providers, etc).
     *
     * This is a lighter-weight alternative to the issue invoice endpoint, returning an invoice
     * summary without any line item details.
     */
    fun issueSummary(invoiceId: String): CompletableFuture<InvoiceIssueSummaryResponse> =
        issueSummary(invoiceId, InvoiceIssueSummaryParams.none())

    /** @see issueSummary */
    fun issueSummary(
        invoiceId: String,
        params: InvoiceIssueSummaryParams = InvoiceIssueSummaryParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<InvoiceIssueSummaryResponse> =
        issueSummary(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

    /** @see issueSummary */
    fun issueSummary(
        invoiceId: String,
        params: InvoiceIssueSummaryParams = InvoiceIssueSummaryParams.none(),
    ): CompletableFuture<InvoiceIssueSummaryResponse> =
        issueSummary(invoiceId, params, RequestOptions.none())

    /** @see issueSummary */
    fun issueSummary(
        params: InvoiceIssueSummaryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<InvoiceIssueSummaryResponse>

    /** @see issueSummary */
    fun issueSummary(
        params: InvoiceIssueSummaryParams
    ): CompletableFuture<InvoiceIssueSummaryResponse> = issueSummary(params, RequestOptions.none())

    /** @see issueSummary */
    fun issueSummary(
        invoiceId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<InvoiceIssueSummaryResponse> =
        issueSummary(invoiceId, InvoiceIssueSummaryParams.none(), requestOptions)

    /**
     * This is a lighter-weight endpoint that returns a list of all
     * [`Invoice`](/core-concepts#invoice) summaries for an account in a list format.
     *
     * These invoice summaries do not include line item details, minimums, maximums, and discounts,
     * making this endpoint more efficient.
     *
     * The list of invoices is ordered starting from the most recently issued invoice date. The
     * response also includes [`pagination_metadata`](/api-reference/pagination), which lets the
     * caller retrieve the next page of results if they exist.
     *
     * By default, this only returns invoices that are `issued`, `paid`, or `synced`.
     *
     * When fetching any `draft` invoices, this returns the last-computed invoice values for each
     * draft invoice, which may not always be up-to-date since Orb regularly refreshes invoices
     * asynchronously.
     */
    fun listSummary(): CompletableFuture<InvoiceListSummaryPageAsync> =
        listSummary(InvoiceListSummaryParams.none())

    /** @see listSummary */
    fun listSummary(
        params: InvoiceListSummaryParams = InvoiceListSummaryParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<InvoiceListSummaryPageAsync>

    /** @see listSummary */
    fun listSummary(
        params: InvoiceListSummaryParams = InvoiceListSummaryParams.none()
    ): CompletableFuture<InvoiceListSummaryPageAsync> = listSummary(params, RequestOptions.none())

    /** @see listSummary */
    fun listSummary(
        requestOptions: RequestOptions
    ): CompletableFuture<InvoiceListSummaryPageAsync> =
        listSummary(InvoiceListSummaryParams.none(), requestOptions)

    /**
     * This endpoint allows an invoice's status to be set to the `paid` status. This can only be
     * done to invoices that are in the `issued` or `synced` status.
     */
    fun markPaid(invoiceId: String, params: InvoiceMarkPaidParams): CompletableFuture<Invoice> =
        markPaid(invoiceId, params, RequestOptions.none())

    /** @see markPaid */
    fun markPaid(
        invoiceId: String,
        params: InvoiceMarkPaidParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice> =
        markPaid(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

    /** @see markPaid */
    fun markPaid(params: InvoiceMarkPaidParams): CompletableFuture<Invoice> =
        markPaid(params, RequestOptions.none())

    /** @see markPaid */
    fun markPaid(
        params: InvoiceMarkPaidParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice>

    /**
     * This endpoint collects payment for an invoice. By default, it uses the customer's default
     * payment method. Optionally, a shared payment token (SPT) can be provided to pay using
     * agent-granted credentials instead. This action can only be taken on invoices with status
     * "issued".
     *
     * A `200` response means Orb attempted the charge, not that the payment succeeded. A declined
     * card still returns `200`. To check the outcome, read the returned invoice:
     * - `status` is `paid` if the payment succeeded. It stays `issued` if the payment failed or is
     *   still processing.
     * - The newest entry in `payment_attempts` has `succeeded: true` only if the charge went
     *   through.
     *
     * Some payment methods (such as ACH debits) settle asynchronously, so the outcome may not be
     * known when this endpoint returns. Listen for the `invoice.payment_succeeded` and
     * `invoice.payment_failed` webhooks to get the final result.
     */
    fun pay(invoiceId: String): CompletableFuture<Invoice> = pay(invoiceId, InvoicePayParams.none())

    /** @see pay */
    fun pay(
        invoiceId: String,
        params: InvoicePayParams = InvoicePayParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice> =
        pay(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

    /** @see pay */
    fun pay(
        invoiceId: String,
        params: InvoicePayParams = InvoicePayParams.none(),
    ): CompletableFuture<Invoice> = pay(invoiceId, params, RequestOptions.none())

    /** @see pay */
    fun pay(
        params: InvoicePayParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice>

    /** @see pay */
    fun pay(params: InvoicePayParams): CompletableFuture<Invoice> =
        pay(params, RequestOptions.none())

    /** @see pay */
    fun pay(invoiceId: String, requestOptions: RequestOptions): CompletableFuture<Invoice> =
        pay(invoiceId, InvoicePayParams.none(), requestOptions)

    /**
     * This endpoint triggers a regeneration of the PDF for a finalized invoice.
     *
     * The invoice must be finalized (`issued`, `paid`, `synced`, or `void`) and must already have
     * an existing PDF. The original PDF is archived (not permanently deleted) to maintain an audit
     * trail.
     *
     * **Important Legal Considerations:**
     *
     * Regenerating invoice PDFs may not be permitted in all jurisdictions. Many tax authorities
     * require that issued invoices remain unmodified. Before using this endpoint, ensure that:
     * - Your local tax regulations permit modification of issued billing documents
     * - You have a legitimate business reason (e.g., fixing template errors, updating branding)
     * - You maintain proper records of the original PDF (archived automatically by Orb)
     *
     * Recommended use cases:
     * - Correcting template rendering issues
     * - Applying updated company branding
     * - Updating customer data that was incorrect at issuance
     */
    fun regenerateInvoicePdf(invoiceId: String): CompletableFuture<Invoice> =
        regenerateInvoicePdf(invoiceId, InvoiceRegenerateInvoicePdfParams.none())

    /** @see regenerateInvoicePdf */
    fun regenerateInvoicePdf(
        invoiceId: String,
        params: InvoiceRegenerateInvoicePdfParams = InvoiceRegenerateInvoicePdfParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice> =
        regenerateInvoicePdf(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

    /** @see regenerateInvoicePdf */
    fun regenerateInvoicePdf(
        invoiceId: String,
        params: InvoiceRegenerateInvoicePdfParams = InvoiceRegenerateInvoicePdfParams.none(),
    ): CompletableFuture<Invoice> = regenerateInvoicePdf(invoiceId, params, RequestOptions.none())

    /** @see regenerateInvoicePdf */
    fun regenerateInvoicePdf(
        params: InvoiceRegenerateInvoicePdfParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice>

    /** @see regenerateInvoicePdf */
    fun regenerateInvoicePdf(
        params: InvoiceRegenerateInvoicePdfParams
    ): CompletableFuture<Invoice> = regenerateInvoicePdf(params, RequestOptions.none())

    /** @see regenerateInvoicePdf */
    fun regenerateInvoicePdf(
        invoiceId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<Invoice> =
        regenerateInvoicePdf(invoiceId, InvoiceRegenerateInvoicePdfParams.none(), requestOptions)

    /**
     * This endpoint triggers a regeneration of the receipt PDF for a paid invoice.
     *
     * The invoice must be in `paid` status and must already have an existing receipt PDF. The
     * original PDF is archived (not permanently deleted) to maintain an audit trail.
     *
     * **Important Legal Considerations:**
     *
     * Regenerating receipt PDFs may not be permitted in all jurisdictions. Many tax authorities
     * require that issued receipts remain unmodified. Before using this endpoint, ensure that:
     * - Your local tax regulations permit modification of issued billing documents
     * - You have a legitimate business reason (e.g., fixing template errors, updating branding)
     * - You maintain proper records of the original PDF (archived automatically by Orb)
     *
     * Recommended use cases:
     * - Correcting template rendering issues
     * - Applying updated company branding
     * - Updating customer data that was incorrect at issuance
     */
    fun regenerateReceiptPdf(invoiceId: String): CompletableFuture<Invoice> =
        regenerateReceiptPdf(invoiceId, InvoiceRegenerateReceiptPdfParams.none())

    /** @see regenerateReceiptPdf */
    fun regenerateReceiptPdf(
        invoiceId: String,
        params: InvoiceRegenerateReceiptPdfParams = InvoiceRegenerateReceiptPdfParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice> =
        regenerateReceiptPdf(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

    /** @see regenerateReceiptPdf */
    fun regenerateReceiptPdf(
        invoiceId: String,
        params: InvoiceRegenerateReceiptPdfParams = InvoiceRegenerateReceiptPdfParams.none(),
    ): CompletableFuture<Invoice> = regenerateReceiptPdf(invoiceId, params, RequestOptions.none())

    /** @see regenerateReceiptPdf */
    fun regenerateReceiptPdf(
        params: InvoiceRegenerateReceiptPdfParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice>

    /** @see regenerateReceiptPdf */
    fun regenerateReceiptPdf(
        params: InvoiceRegenerateReceiptPdfParams
    ): CompletableFuture<Invoice> = regenerateReceiptPdf(params, RequestOptions.none())

    /** @see regenerateReceiptPdf */
    fun regenerateReceiptPdf(
        invoiceId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<Invoice> =
        regenerateReceiptPdf(invoiceId, InvoiceRegenerateReceiptPdfParams.none(), requestOptions)

    /**
     * Resets the invoice's `hosted_invoice_url`. The existing URL stops working immediately and the
     * returned invoice has a new `hosted_invoice_url`.
     */
    fun resetHostedInvoiceUrl(invoiceId: String): CompletableFuture<Invoice> =
        resetHostedInvoiceUrl(invoiceId, InvoiceResetHostedInvoiceUrlParams.none())

    /** @see resetHostedInvoiceUrl */
    fun resetHostedInvoiceUrl(
        invoiceId: String,
        params: InvoiceResetHostedInvoiceUrlParams = InvoiceResetHostedInvoiceUrlParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice> =
        resetHostedInvoiceUrl(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

    /** @see resetHostedInvoiceUrl */
    fun resetHostedInvoiceUrl(
        invoiceId: String,
        params: InvoiceResetHostedInvoiceUrlParams = InvoiceResetHostedInvoiceUrlParams.none(),
    ): CompletableFuture<Invoice> = resetHostedInvoiceUrl(invoiceId, params, RequestOptions.none())

    /** @see resetHostedInvoiceUrl */
    fun resetHostedInvoiceUrl(
        params: InvoiceResetHostedInvoiceUrlParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice>

    /** @see resetHostedInvoiceUrl */
    fun resetHostedInvoiceUrl(
        params: InvoiceResetHostedInvoiceUrlParams
    ): CompletableFuture<Invoice> = resetHostedInvoiceUrl(params, RequestOptions.none())

    /** @see resetHostedInvoiceUrl */
    fun resetHostedInvoiceUrl(
        invoiceId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<Invoice> =
        resetHostedInvoiceUrl(invoiceId, InvoiceResetHostedInvoiceUrlParams.none(), requestOptions)

    /**
     * This endpoint allows an invoice's status to be set to the `void` status. This can only be
     * done to invoices that are in the `issued` status.
     *
     * If the associated invoice has used the customer balance to change the amount due, the
     * customer balance operation will be reverted. For example, if the invoice used \$10 of
     * customer balance, that amount will be added back to the customer balance upon voiding.
     *
     * If the invoice was used to purchase a credit block, but the invoice is not yet paid, the
     * credit block will be voided. If the invoice was created due to a top-up, the top-up will be
     * disabled.
     */
    fun voidInvoice(invoiceId: String): CompletableFuture<Invoice> =
        voidInvoice(invoiceId, InvoiceVoidInvoiceParams.none())

    /** @see voidInvoice */
    fun voidInvoice(
        invoiceId: String,
        params: InvoiceVoidInvoiceParams = InvoiceVoidInvoiceParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice> =
        voidInvoice(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

    /** @see voidInvoice */
    fun voidInvoice(
        invoiceId: String,
        params: InvoiceVoidInvoiceParams = InvoiceVoidInvoiceParams.none(),
    ): CompletableFuture<Invoice> = voidInvoice(invoiceId, params, RequestOptions.none())

    /** @see voidInvoice */
    fun voidInvoice(
        params: InvoiceVoidInvoiceParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice>

    /** @see voidInvoice */
    fun voidInvoice(params: InvoiceVoidInvoiceParams): CompletableFuture<Invoice> =
        voidInvoice(params, RequestOptions.none())

    /** @see voidInvoice */
    fun voidInvoice(invoiceId: String, requestOptions: RequestOptions): CompletableFuture<Invoice> =
        voidInvoice(invoiceId, InvoiceVoidInvoiceParams.none(), requestOptions)

    /**
     * A view of [InvoiceServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): InvoiceServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /invoices`, but is otherwise the same as
         * [InvoiceServiceAsync.create].
         */
        fun create(params: InvoiceCreateParams): CompletableFuture<HttpResponseFor<Invoice>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: InvoiceCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>>

        /**
         * Returns a raw HTTP response for `put /invoices/{invoice_id}`, but is otherwise the same
         * as [InvoiceServiceAsync.update].
         */
        fun update(invoiceId: String): CompletableFuture<HttpResponseFor<Invoice>> =
            update(invoiceId, InvoiceUpdateParams.none())

        /** @see update */
        fun update(
            invoiceId: String,
            params: InvoiceUpdateParams = InvoiceUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            update(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

        /** @see update */
        fun update(
            invoiceId: String,
            params: InvoiceUpdateParams = InvoiceUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            update(invoiceId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: InvoiceUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>>

        /** @see update */
        fun update(params: InvoiceUpdateParams): CompletableFuture<HttpResponseFor<Invoice>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            invoiceId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            update(invoiceId, InvoiceUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /invoices`, but is otherwise the same as
         * [InvoiceServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<InvoiceListPageAsync>> =
            list(InvoiceListParams.none())

        /** @see list */
        fun list(
            params: InvoiceListParams = InvoiceListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<InvoiceListPageAsync>>

        /** @see list */
        fun list(
            params: InvoiceListParams = InvoiceListParams.none()
        ): CompletableFuture<HttpResponseFor<InvoiceListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<InvoiceListPageAsync>> =
            list(InvoiceListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /invoices/{invoice_id}/invoice_line_items/{line_item_id}`, but is otherwise the same as
         * [InvoiceServiceAsync.deleteLineItem].
         */
        fun deleteLineItem(
            lineItemId: String,
            params: InvoiceDeleteLineItemParams,
        ): CompletableFuture<HttpResponse> =
            deleteLineItem(lineItemId, params, RequestOptions.none())

        /** @see deleteLineItem */
        fun deleteLineItem(
            lineItemId: String,
            params: InvoiceDeleteLineItemParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            deleteLineItem(params.toBuilder().lineItemId(lineItemId).build(), requestOptions)

        /** @see deleteLineItem */
        fun deleteLineItem(params: InvoiceDeleteLineItemParams): CompletableFuture<HttpResponse> =
            deleteLineItem(params, RequestOptions.none())

        /** @see deleteLineItem */
        fun deleteLineItem(
            params: InvoiceDeleteLineItemParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `get /invoices/{invoice_id}`, but is otherwise the same
         * as [InvoiceServiceAsync.fetch].
         */
        fun fetch(invoiceId: String): CompletableFuture<HttpResponseFor<Invoice>> =
            fetch(invoiceId, InvoiceFetchParams.none())

        /** @see fetch */
        fun fetch(
            invoiceId: String,
            params: InvoiceFetchParams = InvoiceFetchParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            fetch(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

        /** @see fetch */
        fun fetch(
            invoiceId: String,
            params: InvoiceFetchParams = InvoiceFetchParams.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            fetch(invoiceId, params, RequestOptions.none())

        /** @see fetch */
        fun fetch(
            params: InvoiceFetchParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>>

        /** @see fetch */
        fun fetch(params: InvoiceFetchParams): CompletableFuture<HttpResponseFor<Invoice>> =
            fetch(params, RequestOptions.none())

        /** @see fetch */
        fun fetch(
            invoiceId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            fetch(invoiceId, InvoiceFetchParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /invoices/upcoming`, but is otherwise the same as
         * [InvoiceServiceAsync.fetchUpcoming].
         */
        fun fetchUpcoming(
            params: InvoiceFetchUpcomingParams
        ): CompletableFuture<HttpResponseFor<InvoiceFetchUpcomingResponse>> =
            fetchUpcoming(params, RequestOptions.none())

        /** @see fetchUpcoming */
        fun fetchUpcoming(
            params: InvoiceFetchUpcomingParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<InvoiceFetchUpcomingResponse>>

        /**
         * Returns a raw HTTP response for `post /invoices/{invoice_id}/issue`, but is otherwise the
         * same as [InvoiceServiceAsync.issue].
         */
        fun issue(invoiceId: String): CompletableFuture<HttpResponseFor<Invoice>> =
            issue(invoiceId, InvoiceIssueParams.none())

        /** @see issue */
        fun issue(
            invoiceId: String,
            params: InvoiceIssueParams = InvoiceIssueParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            issue(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

        /** @see issue */
        fun issue(
            invoiceId: String,
            params: InvoiceIssueParams = InvoiceIssueParams.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            issue(invoiceId, params, RequestOptions.none())

        /** @see issue */
        fun issue(
            params: InvoiceIssueParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>>

        /** @see issue */
        fun issue(params: InvoiceIssueParams): CompletableFuture<HttpResponseFor<Invoice>> =
            issue(params, RequestOptions.none())

        /** @see issue */
        fun issue(
            invoiceId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            issue(invoiceId, InvoiceIssueParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /invoices/summary/{invoice_id}/issue`, but is
         * otherwise the same as [InvoiceServiceAsync.issueSummary].
         */
        fun issueSummary(
            invoiceId: String
        ): CompletableFuture<HttpResponseFor<InvoiceIssueSummaryResponse>> =
            issueSummary(invoiceId, InvoiceIssueSummaryParams.none())

        /** @see issueSummary */
        fun issueSummary(
            invoiceId: String,
            params: InvoiceIssueSummaryParams = InvoiceIssueSummaryParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<InvoiceIssueSummaryResponse>> =
            issueSummary(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

        /** @see issueSummary */
        fun issueSummary(
            invoiceId: String,
            params: InvoiceIssueSummaryParams = InvoiceIssueSummaryParams.none(),
        ): CompletableFuture<HttpResponseFor<InvoiceIssueSummaryResponse>> =
            issueSummary(invoiceId, params, RequestOptions.none())

        /** @see issueSummary */
        fun issueSummary(
            params: InvoiceIssueSummaryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<InvoiceIssueSummaryResponse>>

        /** @see issueSummary */
        fun issueSummary(
            params: InvoiceIssueSummaryParams
        ): CompletableFuture<HttpResponseFor<InvoiceIssueSummaryResponse>> =
            issueSummary(params, RequestOptions.none())

        /** @see issueSummary */
        fun issueSummary(
            invoiceId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<InvoiceIssueSummaryResponse>> =
            issueSummary(invoiceId, InvoiceIssueSummaryParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /invoices/summary`, but is otherwise the same as
         * [InvoiceServiceAsync.listSummary].
         */
        fun listSummary(): CompletableFuture<HttpResponseFor<InvoiceListSummaryPageAsync>> =
            listSummary(InvoiceListSummaryParams.none())

        /** @see listSummary */
        fun listSummary(
            params: InvoiceListSummaryParams = InvoiceListSummaryParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<InvoiceListSummaryPageAsync>>

        /** @see listSummary */
        fun listSummary(
            params: InvoiceListSummaryParams = InvoiceListSummaryParams.none()
        ): CompletableFuture<HttpResponseFor<InvoiceListSummaryPageAsync>> =
            listSummary(params, RequestOptions.none())

        /** @see listSummary */
        fun listSummary(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<InvoiceListSummaryPageAsync>> =
            listSummary(InvoiceListSummaryParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /invoices/{invoice_id}/mark_paid`, but is otherwise
         * the same as [InvoiceServiceAsync.markPaid].
         */
        fun markPaid(
            invoiceId: String,
            params: InvoiceMarkPaidParams,
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            markPaid(invoiceId, params, RequestOptions.none())

        /** @see markPaid */
        fun markPaid(
            invoiceId: String,
            params: InvoiceMarkPaidParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            markPaid(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

        /** @see markPaid */
        fun markPaid(params: InvoiceMarkPaidParams): CompletableFuture<HttpResponseFor<Invoice>> =
            markPaid(params, RequestOptions.none())

        /** @see markPaid */
        fun markPaid(
            params: InvoiceMarkPaidParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>>

        /**
         * Returns a raw HTTP response for `post /invoices/{invoice_id}/pay`, but is otherwise the
         * same as [InvoiceServiceAsync.pay].
         */
        fun pay(invoiceId: String): CompletableFuture<HttpResponseFor<Invoice>> =
            pay(invoiceId, InvoicePayParams.none())

        /** @see pay */
        fun pay(
            invoiceId: String,
            params: InvoicePayParams = InvoicePayParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            pay(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

        /** @see pay */
        fun pay(
            invoiceId: String,
            params: InvoicePayParams = InvoicePayParams.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            pay(invoiceId, params, RequestOptions.none())

        /** @see pay */
        fun pay(
            params: InvoicePayParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>>

        /** @see pay */
        fun pay(params: InvoicePayParams): CompletableFuture<HttpResponseFor<Invoice>> =
            pay(params, RequestOptions.none())

        /** @see pay */
        fun pay(
            invoiceId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            pay(invoiceId, InvoicePayParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /invoices/{invoice_id}/regenerate_invoice_pdf`, but
         * is otherwise the same as [InvoiceServiceAsync.regenerateInvoicePdf].
         */
        fun regenerateInvoicePdf(invoiceId: String): CompletableFuture<HttpResponseFor<Invoice>> =
            regenerateInvoicePdf(invoiceId, InvoiceRegenerateInvoicePdfParams.none())

        /** @see regenerateInvoicePdf */
        fun regenerateInvoicePdf(
            invoiceId: String,
            params: InvoiceRegenerateInvoicePdfParams = InvoiceRegenerateInvoicePdfParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            regenerateInvoicePdf(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

        /** @see regenerateInvoicePdf */
        fun regenerateInvoicePdf(
            invoiceId: String,
            params: InvoiceRegenerateInvoicePdfParams = InvoiceRegenerateInvoicePdfParams.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            regenerateInvoicePdf(invoiceId, params, RequestOptions.none())

        /** @see regenerateInvoicePdf */
        fun regenerateInvoicePdf(
            params: InvoiceRegenerateInvoicePdfParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>>

        /** @see regenerateInvoicePdf */
        fun regenerateInvoicePdf(
            params: InvoiceRegenerateInvoicePdfParams
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            regenerateInvoicePdf(params, RequestOptions.none())

        /** @see regenerateInvoicePdf */
        fun regenerateInvoicePdf(
            invoiceId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            regenerateInvoicePdf(
                invoiceId,
                InvoiceRegenerateInvoicePdfParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `post /invoices/{invoice_id}/regenerate_receipt_pdf`, but
         * is otherwise the same as [InvoiceServiceAsync.regenerateReceiptPdf].
         */
        fun regenerateReceiptPdf(invoiceId: String): CompletableFuture<HttpResponseFor<Invoice>> =
            regenerateReceiptPdf(invoiceId, InvoiceRegenerateReceiptPdfParams.none())

        /** @see regenerateReceiptPdf */
        fun regenerateReceiptPdf(
            invoiceId: String,
            params: InvoiceRegenerateReceiptPdfParams = InvoiceRegenerateReceiptPdfParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            regenerateReceiptPdf(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

        /** @see regenerateReceiptPdf */
        fun regenerateReceiptPdf(
            invoiceId: String,
            params: InvoiceRegenerateReceiptPdfParams = InvoiceRegenerateReceiptPdfParams.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            regenerateReceiptPdf(invoiceId, params, RequestOptions.none())

        /** @see regenerateReceiptPdf */
        fun regenerateReceiptPdf(
            params: InvoiceRegenerateReceiptPdfParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>>

        /** @see regenerateReceiptPdf */
        fun regenerateReceiptPdf(
            params: InvoiceRegenerateReceiptPdfParams
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            regenerateReceiptPdf(params, RequestOptions.none())

        /** @see regenerateReceiptPdf */
        fun regenerateReceiptPdf(
            invoiceId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            regenerateReceiptPdf(
                invoiceId,
                InvoiceRegenerateReceiptPdfParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `post /invoices/{invoice_id}/reset_hosted_invoice_url`,
         * but is otherwise the same as [InvoiceServiceAsync.resetHostedInvoiceUrl].
         */
        fun resetHostedInvoiceUrl(invoiceId: String): CompletableFuture<HttpResponseFor<Invoice>> =
            resetHostedInvoiceUrl(invoiceId, InvoiceResetHostedInvoiceUrlParams.none())

        /** @see resetHostedInvoiceUrl */
        fun resetHostedInvoiceUrl(
            invoiceId: String,
            params: InvoiceResetHostedInvoiceUrlParams = InvoiceResetHostedInvoiceUrlParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            resetHostedInvoiceUrl(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

        /** @see resetHostedInvoiceUrl */
        fun resetHostedInvoiceUrl(
            invoiceId: String,
            params: InvoiceResetHostedInvoiceUrlParams = InvoiceResetHostedInvoiceUrlParams.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            resetHostedInvoiceUrl(invoiceId, params, RequestOptions.none())

        /** @see resetHostedInvoiceUrl */
        fun resetHostedInvoiceUrl(
            params: InvoiceResetHostedInvoiceUrlParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>>

        /** @see resetHostedInvoiceUrl */
        fun resetHostedInvoiceUrl(
            params: InvoiceResetHostedInvoiceUrlParams
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            resetHostedInvoiceUrl(params, RequestOptions.none())

        /** @see resetHostedInvoiceUrl */
        fun resetHostedInvoiceUrl(
            invoiceId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            resetHostedInvoiceUrl(
                invoiceId,
                InvoiceResetHostedInvoiceUrlParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `post /invoices/{invoice_id}/void`, but is otherwise the
         * same as [InvoiceServiceAsync.voidInvoice].
         */
        fun voidInvoice(invoiceId: String): CompletableFuture<HttpResponseFor<Invoice>> =
            voidInvoice(invoiceId, InvoiceVoidInvoiceParams.none())

        /** @see voidInvoice */
        fun voidInvoice(
            invoiceId: String,
            params: InvoiceVoidInvoiceParams = InvoiceVoidInvoiceParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            voidInvoice(params.toBuilder().invoiceId(invoiceId).build(), requestOptions)

        /** @see voidInvoice */
        fun voidInvoice(
            invoiceId: String,
            params: InvoiceVoidInvoiceParams = InvoiceVoidInvoiceParams.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            voidInvoice(invoiceId, params, RequestOptions.none())

        /** @see voidInvoice */
        fun voidInvoice(
            params: InvoiceVoidInvoiceParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>>

        /** @see voidInvoice */
        fun voidInvoice(
            params: InvoiceVoidInvoiceParams
        ): CompletableFuture<HttpResponseFor<Invoice>> = voidInvoice(params, RequestOptions.none())

        /** @see voidInvoice */
        fun voidInvoice(
            invoiceId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            voidInvoice(invoiceId, InvoiceVoidInvoiceParams.none(), requestOptions)
    }
}
