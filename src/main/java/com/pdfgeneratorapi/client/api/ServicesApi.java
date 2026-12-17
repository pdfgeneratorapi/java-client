/*
 * PDF Generator API
 * # Introduction [PDF Generator API](https://pdfgeneratorapi.com) allows you easily generate transactional PDF documents and reduce the development and support costs by enabling your users to create and manage their document templates using a browser-based drag-and-drop document editor.  The PDF Generator API features a web API architecture, allowing you to code in the language of your choice. This API supports the JSON media type, and uses UTF-8 character encoding.  ## Base URL The base URL for all the API endpoints is `https://us1.pdfgeneratorapi.com/api/v4`  For example * `https://us1.pdfgeneratorapi.com/api/v4/templates` * `https://us1.pdfgeneratorapi.com/api/v4/workspaces` * `https://us1.pdfgeneratorapi.com/api/v4/templates/123123`  ## Editor PDF Generator API comes with a powerful drag & drop editor that allows to create any kind of document templates, from barcode labels to invoices, quotes and reports. You can find tutorials and videos from our [Support Portal](https://support.pdfgeneratorapi.com). * [Component specification](https://support.pdfgeneratorapi.com/en/category/components-1ffseaj/) * [Expression Language documentation](https://support.pdfgeneratorapi.com/en/category/expression-language-q203pa/) * [Frequently asked questions and answers](https://support.pdfgeneratorapi.com/en/category/qanda-1ov519d/)  ## Definitions  ### Organization Organization is a group of workspaces owned by your account.  ### Workspace Workspace contains templates. Each workspace has access to their own templates and organization default templates.  ### Master Workspace Master Workspace is the main/default workspace of your Organization. The Master Workspace identifier is the email you signed up with.  ### Default Template Default template is a template that is available for all workspaces by default. You can set the template access type under Page Setup. If template has \"Organization\" access then your users can use them from the \"New\" menu in the Editor.  ### Data Field Data Field is a placeholder for the specific data in your JSON data set. In this example JSON you can access the buyer name using Data Field `{paymentDetails::buyerName}`. The separator between depth levels is :: (two colons). When designing the template you don’t have to know every Data Field, our editor automatically extracts all the available fields from your data set and provides an easy way to insert them into the template. ``` {     \"documentNumber\": 1,     \"paymentDetails\": {         \"method\": \"Credit Card\",         \"buyerName\": \"John Smith\"     },     \"items\": [         {             \"id\": 1,             \"name\": \"Item one\"         }     ] } ```  ## Rate limiting Our API endpoints use IP-based rate limiting and allow you to make up to 2 requests per second and 60 requests per minute. If you make more requests, you will receive a response with HTTP code 429.  Response headers contain additional values:  | Header   | Description                    | |--------|--------------------------------| | X-RateLimit-Limit    | Maximum requests per minute                   | | X-RateLimit-Remaining    | The requests remaining in the current minute               | | Retry-After     | How many seconds you need to wait until you are allowed to make requests |  *  *  *  *  *  # Libraries and SDKs ## Postman Collection We have created a [Postman Collection](https://www.postman.com/pdfgeneratorapi/workspace/pdf-generator-api-public-workspace/overview) so you can easily test all the API endpoints without developing and code.   ## Client Libraries All our Client Libraries are auto-generated using [OpenAPI Generator](https://openapi-generator.tech/) which uses the OpenAPI v3 specification to automatically generate a client library in specific programming language.  * [PHP Client](https://github.com/pdfgeneratorapi/php-client) * [Java Client](https://github.com/pdfgeneratorapi/java-client) * [Ruby Client](https://github.com/pdfgeneratorapi/ruby-client) * [Python Client](https://github.com/pdfgeneratorapi/python-client) * [Javascript Client](https://github.com/pdfgeneratorapi/javascript-client)  We have validated the generated libraries, but let us know if you find any anomalies in the client code.  ## Model Context Protocol (MCP) Server Integrate document generation directly into your AI agents and LLM applications using our official Model Context Protocol (MCP) Server.  The MCP server provides a standardized interface that allows AI assistants (like Claude Desktop and other MCP-compatible clients) to securely interact with the PDF Generator API. With it, your AI applications can automatically fetch workspaces, retrieve templates, merge data, and generate PDF documents on the fly.  [Get PDF Generator API MCP Server](https://github.com/pdfgeneratorapi/mcp-server) *  *  *  *  *   # Authentication The PDF Generator API uses __JSON Web Tokens (JWT)__ to authenticate all API requests. These tokens offer a method to establish secure server-to-server authentication by transferring a compact JSON object with a signed payload of your account’s API Key and Secret. When authenticating to the PDF Generator API, a JWT should be generated uniquely by a __server-side application__ and included as a __Bearer Token__ in the header of each request.   <SecurityDefinitions />  ## Accessing your API Key and Secret You can find your __API Key__ and __API Secret__ from the __Account Settings__ page after you login to PDF Generator API [here](https://pdfgeneratorapi.com/login).  ## Creating a JWT JSON Web Tokens are composed of three sections: a header, a payload (containing a claim set), and a signature. The header and payload are JSON objects, which are serialized to UTF-8 bytes, then encoded using base64url encoding.  The JWT's header, payload, and signature are concatenated with periods (.). As a result, a JWT typically takes the following form: ``` {Base64url encoded header}.{Base64url encoded payload}.{Base64url encoded signature} ```  We recommend and support libraries provided on [jwt.io](https://jwt.io/). While other libraries can create JWT, these recommended libraries are the most robust.  ### Header Property `alg` defines which signing algorithm is being used. PDF Generator API users HS256. Property `typ` defines the type of token and it is always JWT. ``` {   \"alg\": \"HS256\",   \"typ\": \"JWT\" } ```  ### Payload The second part of the token is the payload, which contains the claims  or the pieces of information being passed about the user and any metadata required. It is mandatory to specify the following claims: * issuer (`iss`): Your API key * subject (`sub`): Workspace identifier * expiration time (`exp`): Timestamp (unix epoch time) until the token is valid. It is highly recommended to set the exp timestamp for a short period, i.e. a matter of seconds. This way, if a token is intercepted or shared, the token will only be valid for a short period of time.  ``` {   \"iss\": \"ad54aaff89ffdfeff178bb8a8f359b29fcb20edb56250b9f584aa2cb0162ed4a\",   \"sub\": \"demo.example@actualreports.com\",   \"exp\": 1586112639 } ```  ### Payload for Partners Our partners can send their unique identifier (provided by us) in JWT's partner_id claim. If the `partner_id` value is specified in the JWT, the organization making the request is automatically connected to the partner account. * Partner ID (`partner_id`): Unique identifier provide by PDF Generator API team  ``` {   \"iss\": \"ad54aaff89ffdfeff178bb8a8f359b29fcb20edb56250b9f584aa2cb0162ed4a\",   \"sub\": \"demo.example@actualreports.com\",   \"partner_id\": \"my-partner-identifier\",   \"exp\": 1586112639 } ```  ### Signature To create the signature part you have to take the encoded header, the encoded payload, a secret, the algorithm specified in the header, and sign that. The signature is used to verify the message wasn't changed along the way, and, in the case of tokens signed with a private key, it can also verify that the sender of the JWT is who it says it is. ``` HMACSHA256(     base64UrlEncode(header) + \".\" +     base64UrlEncode(payload),     API_SECRET) ```  ### Putting all together The output is three Base64-URL strings separated by dots. The following shows a JWT that has the previous header and payload encoded, and it is signed with a secret. ``` eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJhZDU0YWFmZjg5ZmZkZmVmZjE3OGJiOGE4ZjM1OWIyOWZjYjIwZWRiNTYyNTBiOWY1ODRhYTJjYjAxNjJlZDRhIiwic3ViIjoiZGVtby5leGFtcGxlQGFjdHVhbHJlcG9ydHMuY29tIn0.SxO-H7UYYYsclS8RGWO1qf0z1cB1m73wF9FLl9RCc1Q  // Base64 encoded header: eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9 // Base64 encoded payload: eyJpc3MiOiJhZDU0YWFmZjg5ZmZkZmVmZjE3OGJiOGE4ZjM1OWIyOWZjYjIwZWRiNTYyNTBiOWY1ODRhYTJjYjAxNjJlZDRhIiwic3ViIjoiZGVtby5leGFtcGxlQGFjdHVhbHJlcG9ydHMuY29tIn0 // Signature: SxO-H7UYYYsclS8RGWO1qf0z1cB1m73wF9FLl9RCc1Q ```  ## Temporary JWTs You can create a temporary token in [Account Settings](https://pdfgeneratorapi.com/account/organization) page after you login to PDF Generator API. The generated token uses your email address as the subject (`sub`) value and is valid for __15 minutes__. You can also use [jwt.io](https://jwt.io/) to generate test tokens for your API calls. These test tokens should never be used in production applications. *  *  *  *  *  # Error codes  Every error response is a JSON object with a `message` string. Request validation failures (422) also include an `errors` object keyed by the field that failed.  ```json {   \"message\": \"The identifier field is required.\",   \"errors\": {     \"identifier\": [\"The identifier field is required.\"]   } } ```  | Code   | Description                    | |--------|--------------------------------| | 400    | Bad Request                    | | 401    | Unauthorized                   | | 402    | Payment Required               | | 403    | Forbidden                      | | 404    | Not Found                      | | 405    | Method Not Allowed             | | 409    | Conflict                       | | 410    | Gone                           | | 422    | Unprocessable Entity           | | 429    | Too Many Requests              | | 500    | Internal Server Error          | | 503    | Service Unavailable            |  ## 401 Unauthorized | Description                                                                       | |-----------------------------------------------------------------------------------| | Authentication failed: JWT Token missing.                                         | | Authentication failed: Malformed JWT Token.                                       | | Authentication failed: Expired JWT Token.                                         | | Authentication failed: Invalid workspace.                                         | | Authentication failed: Invalid organization.                                      | | Authentication failed: This application no longer has access to the workspace.   | | Authentication failed: The sub field is required. (also `iss` and `exp`)          |  ## 402 Payment Required | Description                                                                       | |-----------------------------------------------------------------------------------| | Your account is suspended, please upgrade your account or contact support@pdfgeneratorapi.com. |  ## 403 Forbidden | Description                                                                       | |-----------------------------------------------------------------------------------| | You don't have permission to access this content. Please get in touch with your organization administrator to update your access permissions. | | This application was not granted permission for this request.                    | | Deleting own user is not allowed.                                                 | | Deleting organization owner is not allowed.                                       |  ## 404 Not Found | Description                                                                       | |-----------------------------------------------------------------------------------| | Entity not found.                                                                 | | Route not found.                                                                  | | Workspace doesn’t have access to read the template.                               |  ## 422 Unprocessable Entity | Description                                                                       | |-----------------------------------------------------------------------------------| | Unable to parse JSON, please check formatting.                                    | | Template id should be a numeric value.                                            | | The per page must be at least 1. (with `errors.per_page`)                         |  ## 429 Too Many Requests | Description                                                                       | |-----------------------------------------------------------------------------------| | Per-second rate limit exceeded. Please slow down your requests.                   | | Per-minute rate limit exceeded. Please try again in a minute.                     | | Global per-second rate limit exceeded. Please slow down your requests.            | | Global per-minute rate limit exceeded. Please try again in a minute.              |  *  *  *  *  * 
 *
 * The version of the OpenAPI document: 4.0.40
 * Contact: support@pdfgeneratorapi.com
 *
 * NOTE: This class is auto generated by OpenAPI Generator (https://openapi-generator.tech).
 * https://openapi-generator.tech
 * Do not edit the class manually.
 */


package com.pdfgeneratorapi.client.api;

import com.pdfgeneratorapi.client.ApiCallback;
import com.pdfgeneratorapi.client.ApiClient;
import com.pdfgeneratorapi.client.ApiException;
import com.pdfgeneratorapi.client.ApiResponse;
import com.pdfgeneratorapi.client.Configuration;
import com.pdfgeneratorapi.client.Pair;
import com.pdfgeneratorapi.client.ProgressRequestBody;
import com.pdfgeneratorapi.client.ProgressResponseBody;

import com.google.gson.reflect.TypeToken;

import java.io.IOException;


import com.pdfgeneratorapi.client.model.AddWatermarkRequest;
import com.pdfgeneratorapi.client.model.EncryptDocumentRequest;
import com.pdfgeneratorapi.client.model.Error;
import com.pdfgeneratorapi.client.model.ExtractFormFieldsRequest;
import com.pdfgeneratorapi.client.model.FillFormFieldsRequest;
import com.pdfgeneratorapi.client.model.InlineObject11;
import com.pdfgeneratorapi.client.model.InlineObject13;
import com.pdfgeneratorapi.client.model.InlineObject16;
import com.pdfgeneratorapi.client.model.InlineObject8;
import com.pdfgeneratorapi.client.model.MakeAccessibleRequest;
import com.pdfgeneratorapi.client.model.OptimizeDocumentRequest;
import com.pdfgeneratorapi.client.model.SignDocumentRequest;
import com.pdfgeneratorapi.client.model.ValidatePdfSignaturesRequest;
import com.pdfgeneratorapi.client.model.ValidationError;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ServicesApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public ServicesApi() {
        this(Configuration.getDefaultApiClient());
    }

    public ServicesApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return localVarApiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    public int getHostIndex() {
        return localHostIndex;
    }

    public void setHostIndex(int hostIndex) {
        this.localHostIndex = hostIndex;
    }

    public String getCustomBaseUrl() {
        return localCustomBaseUrl;
    }

    public void setCustomBaseUrl(String customBaseUrl) {
        this.localCustomBaseUrl = customBaseUrl;
    }

    /**
     * Build call for addWatermark
     * @param addWatermarkRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call addWatermarkCall(@javax.annotation.Nonnull AddWatermarkRequest addWatermarkRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = addWatermarkRequest;

        // create path and map variables
        String localVarPath = "/pdfservices/watermark";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "JSONWebTokenAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call addWatermarkValidateBeforeCall(@javax.annotation.Nonnull AddWatermarkRequest addWatermarkRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'addWatermarkRequest' is set
        if (addWatermarkRequest == null) {
            throw new ApiException("Missing the required parameter 'addWatermarkRequest' when calling addWatermark(Async)");
        }

        return addWatermarkCall(addWatermarkRequest, _callback);

    }

    /**
     * Add watermark
     * Adds a text or an image watermark to PDF document from base64 string or a remote URL.
     * @param addWatermarkRequest  (required)
     * @return InlineObject8
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public InlineObject8 addWatermark(@javax.annotation.Nonnull AddWatermarkRequest addWatermarkRequest) throws ApiException {
        ApiResponse<InlineObject8> localVarResp = addWatermarkWithHttpInfo(addWatermarkRequest);
        return localVarResp.getData();
    }

    /**
     * Add watermark
     * Adds a text or an image watermark to PDF document from base64 string or a remote URL.
     * @param addWatermarkRequest  (required)
     * @return ApiResponse&lt;InlineObject8&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<InlineObject8> addWatermarkWithHttpInfo(@javax.annotation.Nonnull AddWatermarkRequest addWatermarkRequest) throws ApiException {
        okhttp3.Call localVarCall = addWatermarkValidateBeforeCall(addWatermarkRequest, null);
        Type localVarReturnType = new TypeToken<InlineObject8>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Add watermark (asynchronously)
     * Adds a text or an image watermark to PDF document from base64 string or a remote URL.
     * @param addWatermarkRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call addWatermarkAsync(@javax.annotation.Nonnull AddWatermarkRequest addWatermarkRequest, final ApiCallback<InlineObject8> _callback) throws ApiException {

        okhttp3.Call localVarCall = addWatermarkValidateBeforeCall(addWatermarkRequest, _callback);
        Type localVarReturnType = new TypeToken<InlineObject8>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for decryptDocument
     * @param encryptDocumentRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call decryptDocumentCall(@javax.annotation.Nonnull EncryptDocumentRequest encryptDocumentRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = encryptDocumentRequest;

        // create path and map variables
        String localVarPath = "/pdfservices/decrypt";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "JSONWebTokenAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call decryptDocumentValidateBeforeCall(@javax.annotation.Nonnull EncryptDocumentRequest encryptDocumentRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'encryptDocumentRequest' is set
        if (encryptDocumentRequest == null) {
            throw new ApiException("Missing the required parameter 'encryptDocumentRequest' when calling decryptDocument(Async)");
        }

        return decryptDocumentCall(encryptDocumentRequest, _callback);

    }

    /**
     * Decrypt document
     * Decrypts an encrypted PDF document from base64 string or a remote URL.
     * @param encryptDocumentRequest  (required)
     * @return InlineObject8
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public InlineObject8 decryptDocument(@javax.annotation.Nonnull EncryptDocumentRequest encryptDocumentRequest) throws ApiException {
        ApiResponse<InlineObject8> localVarResp = decryptDocumentWithHttpInfo(encryptDocumentRequest);
        return localVarResp.getData();
    }

    /**
     * Decrypt document
     * Decrypts an encrypted PDF document from base64 string or a remote URL.
     * @param encryptDocumentRequest  (required)
     * @return ApiResponse&lt;InlineObject8&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<InlineObject8> decryptDocumentWithHttpInfo(@javax.annotation.Nonnull EncryptDocumentRequest encryptDocumentRequest) throws ApiException {
        okhttp3.Call localVarCall = decryptDocumentValidateBeforeCall(encryptDocumentRequest, null);
        Type localVarReturnType = new TypeToken<InlineObject8>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Decrypt document (asynchronously)
     * Decrypts an encrypted PDF document from base64 string or a remote URL.
     * @param encryptDocumentRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call decryptDocumentAsync(@javax.annotation.Nonnull EncryptDocumentRequest encryptDocumentRequest, final ApiCallback<InlineObject8> _callback) throws ApiException {

        okhttp3.Call localVarCall = decryptDocumentValidateBeforeCall(encryptDocumentRequest, _callback);
        Type localVarReturnType = new TypeToken<InlineObject8>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for encryptDocument
     * @param encryptDocumentRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call encryptDocumentCall(@javax.annotation.Nonnull EncryptDocumentRequest encryptDocumentRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = encryptDocumentRequest;

        // create path and map variables
        String localVarPath = "/pdfservices/encrypt";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "JSONWebTokenAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call encryptDocumentValidateBeforeCall(@javax.annotation.Nonnull EncryptDocumentRequest encryptDocumentRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'encryptDocumentRequest' is set
        if (encryptDocumentRequest == null) {
            throw new ApiException("Missing the required parameter 'encryptDocumentRequest' when calling encryptDocument(Async)");
        }

        return encryptDocumentCall(encryptDocumentRequest, _callback);

    }

    /**
     * Encrypt document
     * Encrypts a PDF document from base64 string or a remote URL.
     * @param encryptDocumentRequest  (required)
     * @return InlineObject8
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public InlineObject8 encryptDocument(@javax.annotation.Nonnull EncryptDocumentRequest encryptDocumentRequest) throws ApiException {
        ApiResponse<InlineObject8> localVarResp = encryptDocumentWithHttpInfo(encryptDocumentRequest);
        return localVarResp.getData();
    }

    /**
     * Encrypt document
     * Encrypts a PDF document from base64 string or a remote URL.
     * @param encryptDocumentRequest  (required)
     * @return ApiResponse&lt;InlineObject8&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<InlineObject8> encryptDocumentWithHttpInfo(@javax.annotation.Nonnull EncryptDocumentRequest encryptDocumentRequest) throws ApiException {
        okhttp3.Call localVarCall = encryptDocumentValidateBeforeCall(encryptDocumentRequest, null);
        Type localVarReturnType = new TypeToken<InlineObject8>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Encrypt document (asynchronously)
     * Encrypts a PDF document from base64 string or a remote URL.
     * @param encryptDocumentRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call encryptDocumentAsync(@javax.annotation.Nonnull EncryptDocumentRequest encryptDocumentRequest, final ApiCallback<InlineObject8> _callback) throws ApiException {

        okhttp3.Call localVarCall = encryptDocumentValidateBeforeCall(encryptDocumentRequest, _callback);
        Type localVarReturnType = new TypeToken<InlineObject8>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for extractFormFields
     * @param extractFormFieldsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Form fields data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call extractFormFieldsCall(@javax.annotation.Nonnull ExtractFormFieldsRequest extractFormFieldsRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = extractFormFieldsRequest;

        // create path and map variables
        String localVarPath = "/pdfservices/form/fields";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "JSONWebTokenAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call extractFormFieldsValidateBeforeCall(@javax.annotation.Nonnull ExtractFormFieldsRequest extractFormFieldsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'extractFormFieldsRequest' is set
        if (extractFormFieldsRequest == null) {
            throw new ApiException("Missing the required parameter 'extractFormFieldsRequest' when calling extractFormFields(Async)");
        }

        return extractFormFieldsCall(extractFormFieldsRequest, _callback);

    }

    /**
     * Extract form fields
     * Extracts form fields and their metadata from a PDF document using base64 string or a remote URL.
     * @param extractFormFieldsRequest  (required)
     * @return InlineObject13
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Form fields data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public InlineObject13 extractFormFields(@javax.annotation.Nonnull ExtractFormFieldsRequest extractFormFieldsRequest) throws ApiException {
        ApiResponse<InlineObject13> localVarResp = extractFormFieldsWithHttpInfo(extractFormFieldsRequest);
        return localVarResp.getData();
    }

    /**
     * Extract form fields
     * Extracts form fields and their metadata from a PDF document using base64 string or a remote URL.
     * @param extractFormFieldsRequest  (required)
     * @return ApiResponse&lt;InlineObject13&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Form fields data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<InlineObject13> extractFormFieldsWithHttpInfo(@javax.annotation.Nonnull ExtractFormFieldsRequest extractFormFieldsRequest) throws ApiException {
        okhttp3.Call localVarCall = extractFormFieldsValidateBeforeCall(extractFormFieldsRequest, null);
        Type localVarReturnType = new TypeToken<InlineObject13>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Extract form fields (asynchronously)
     * Extracts form fields and their metadata from a PDF document using base64 string or a remote URL.
     * @param extractFormFieldsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Form fields data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call extractFormFieldsAsync(@javax.annotation.Nonnull ExtractFormFieldsRequest extractFormFieldsRequest, final ApiCallback<InlineObject13> _callback) throws ApiException {

        okhttp3.Call localVarCall = extractFormFieldsValidateBeforeCall(extractFormFieldsRequest, _callback);
        Type localVarReturnType = new TypeToken<InlineObject13>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for fillFormFields
     * @param fillFormFieldsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call fillFormFieldsCall(@javax.annotation.Nonnull FillFormFieldsRequest fillFormFieldsRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = fillFormFieldsRequest;

        // create path and map variables
        String localVarPath = "/pdfservices/form/fill";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "JSONWebTokenAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call fillFormFieldsValidateBeforeCall(@javax.annotation.Nonnull FillFormFieldsRequest fillFormFieldsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'fillFormFieldsRequest' is set
        if (fillFormFieldsRequest == null) {
            throw new ApiException("Missing the required parameter 'fillFormFieldsRequest' when calling fillFormFields(Async)");
        }

        return fillFormFieldsCall(fillFormFieldsRequest, _callback);

    }

    /**
     * Fill form fields
     * Fills form fields in a PDF document with provided data from base64 string or a remote URL.
     * @param fillFormFieldsRequest  (required)
     * @return InlineObject8
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public InlineObject8 fillFormFields(@javax.annotation.Nonnull FillFormFieldsRequest fillFormFieldsRequest) throws ApiException {
        ApiResponse<InlineObject8> localVarResp = fillFormFieldsWithHttpInfo(fillFormFieldsRequest);
        return localVarResp.getData();
    }

    /**
     * Fill form fields
     * Fills form fields in a PDF document with provided data from base64 string or a remote URL.
     * @param fillFormFieldsRequest  (required)
     * @return ApiResponse&lt;InlineObject8&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<InlineObject8> fillFormFieldsWithHttpInfo(@javax.annotation.Nonnull FillFormFieldsRequest fillFormFieldsRequest) throws ApiException {
        okhttp3.Call localVarCall = fillFormFieldsValidateBeforeCall(fillFormFieldsRequest, null);
        Type localVarReturnType = new TypeToken<InlineObject8>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Fill form fields (asynchronously)
     * Fills form fields in a PDF document with provided data from base64 string or a remote URL.
     * @param fillFormFieldsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call fillFormFieldsAsync(@javax.annotation.Nonnull FillFormFieldsRequest fillFormFieldsRequest, final ApiCallback<InlineObject8> _callback) throws ApiException {

        okhttp3.Call localVarCall = fillFormFieldsValidateBeforeCall(fillFormFieldsRequest, _callback);
        Type localVarReturnType = new TypeToken<InlineObject8>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for makeAccessible
     * @param makeAccessibleRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call makeAccessibleCall(@javax.annotation.Nonnull MakeAccessibleRequest makeAccessibleRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = makeAccessibleRequest;

        // create path and map variables
        String localVarPath = "/pdfservices/make-accessible";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "JSONWebTokenAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call makeAccessibleValidateBeforeCall(@javax.annotation.Nonnull MakeAccessibleRequest makeAccessibleRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'makeAccessibleRequest' is set
        if (makeAccessibleRequest == null) {
            throw new ApiException("Missing the required parameter 'makeAccessibleRequest' when calling makeAccessible(Async)");
        }

        return makeAccessibleCall(makeAccessibleRequest, _callback);

    }

    /**
     * Make accessible
     * Tags a PDF document for accessibility from base64 string or a remote URL.
     * @param makeAccessibleRequest  (required)
     * @return InlineObject8
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public InlineObject8 makeAccessible(@javax.annotation.Nonnull MakeAccessibleRequest makeAccessibleRequest) throws ApiException {
        ApiResponse<InlineObject8> localVarResp = makeAccessibleWithHttpInfo(makeAccessibleRequest);
        return localVarResp.getData();
    }

    /**
     * Make accessible
     * Tags a PDF document for accessibility from base64 string or a remote URL.
     * @param makeAccessibleRequest  (required)
     * @return ApiResponse&lt;InlineObject8&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<InlineObject8> makeAccessibleWithHttpInfo(@javax.annotation.Nonnull MakeAccessibleRequest makeAccessibleRequest) throws ApiException {
        okhttp3.Call localVarCall = makeAccessibleValidateBeforeCall(makeAccessibleRequest, null);
        Type localVarReturnType = new TypeToken<InlineObject8>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Make accessible (asynchronously)
     * Tags a PDF document for accessibility from base64 string or a remote URL.
     * @param makeAccessibleRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call makeAccessibleAsync(@javax.annotation.Nonnull MakeAccessibleRequest makeAccessibleRequest, final ApiCallback<InlineObject8> _callback) throws ApiException {

        okhttp3.Call localVarCall = makeAccessibleValidateBeforeCall(makeAccessibleRequest, _callback);
        Type localVarReturnType = new TypeToken<InlineObject8>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for optimizeDocument
     * @param optimizeDocumentRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call optimizeDocumentCall(@javax.annotation.Nonnull OptimizeDocumentRequest optimizeDocumentRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = optimizeDocumentRequest;

        // create path and map variables
        String localVarPath = "/pdfservices/optimize";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "JSONWebTokenAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call optimizeDocumentValidateBeforeCall(@javax.annotation.Nonnull OptimizeDocumentRequest optimizeDocumentRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'optimizeDocumentRequest' is set
        if (optimizeDocumentRequest == null) {
            throw new ApiException("Missing the required parameter 'optimizeDocumentRequest' when calling optimizeDocument(Async)");
        }

        return optimizeDocumentCall(optimizeDocumentRequest, _callback);

    }

    /**
     * Optimize document
     * Optimizes the size of a PDF document from base64 string or a remote URL.
     * @param optimizeDocumentRequest  (required)
     * @return InlineObject11
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public InlineObject11 optimizeDocument(@javax.annotation.Nonnull OptimizeDocumentRequest optimizeDocumentRequest) throws ApiException {
        ApiResponse<InlineObject11> localVarResp = optimizeDocumentWithHttpInfo(optimizeDocumentRequest);
        return localVarResp.getData();
    }

    /**
     * Optimize document
     * Optimizes the size of a PDF document from base64 string or a remote URL.
     * @param optimizeDocumentRequest  (required)
     * @return ApiResponse&lt;InlineObject11&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<InlineObject11> optimizeDocumentWithHttpInfo(@javax.annotation.Nonnull OptimizeDocumentRequest optimizeDocumentRequest) throws ApiException {
        okhttp3.Call localVarCall = optimizeDocumentValidateBeforeCall(optimizeDocumentRequest, null);
        Type localVarReturnType = new TypeToken<InlineObject11>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Optimize document (asynchronously)
     * Optimizes the size of a PDF document from base64 string or a remote URL.
     * @param optimizeDocumentRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call optimizeDocumentAsync(@javax.annotation.Nonnull OptimizeDocumentRequest optimizeDocumentRequest, final ApiCallback<InlineObject11> _callback) throws ApiException {

        okhttp3.Call localVarCall = optimizeDocumentValidateBeforeCall(optimizeDocumentRequest, _callback);
        Type localVarReturnType = new TypeToken<InlineObject11>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for signDocument
     * @param signDocumentRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call signDocumentCall(@javax.annotation.Nonnull SignDocumentRequest signDocumentRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = signDocumentRequest;

        // create path and map variables
        String localVarPath = "/pdfservices/sign";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "JSONWebTokenAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call signDocumentValidateBeforeCall(@javax.annotation.Nonnull SignDocumentRequest signDocumentRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'signDocumentRequest' is set
        if (signDocumentRequest == null) {
            throw new ApiException("Missing the required parameter 'signDocumentRequest' when calling signDocument(Async)");
        }

        return signDocumentCall(signDocumentRequest, _callback);

    }

    /**
     * Sign document
     * Seals a PDF document from base64 string or a remote URL with a digital signature (PAdES B-T) that carries a trusted RFC 3161 timestamp. This is the same seal the Document Viewer adds when a document is signed with Simple Electronic Signature. The signer&#39;s details are recorded in the signature itself.  The seal is invisible unless you send &#x60;signature&#x60;: a PNG image and a location on the page. The image then becomes the visible appearance of the signature, scaled to fit the box without distortion.  Requires the Simple Electronic Signature feature in your pricing plan, turned on in Document settings. 
     * @param signDocumentRequest  (required)
     * @return InlineObject8
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public InlineObject8 signDocument(@javax.annotation.Nonnull SignDocumentRequest signDocumentRequest) throws ApiException {
        ApiResponse<InlineObject8> localVarResp = signDocumentWithHttpInfo(signDocumentRequest);
        return localVarResp.getData();
    }

    /**
     * Sign document
     * Seals a PDF document from base64 string or a remote URL with a digital signature (PAdES B-T) that carries a trusted RFC 3161 timestamp. This is the same seal the Document Viewer adds when a document is signed with Simple Electronic Signature. The signer&#39;s details are recorded in the signature itself.  The seal is invisible unless you send &#x60;signature&#x60;: a PNG image and a location on the page. The image then becomes the visible appearance of the signature, scaled to fit the box without distortion.  Requires the Simple Electronic Signature feature in your pricing plan, turned on in Document settings. 
     * @param signDocumentRequest  (required)
     * @return ApiResponse&lt;InlineObject8&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<InlineObject8> signDocumentWithHttpInfo(@javax.annotation.Nonnull SignDocumentRequest signDocumentRequest) throws ApiException {
        okhttp3.Call localVarCall = signDocumentValidateBeforeCall(signDocumentRequest, null);
        Type localVarReturnType = new TypeToken<InlineObject8>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Sign document (asynchronously)
     * Seals a PDF document from base64 string or a remote URL with a digital signature (PAdES B-T) that carries a trusted RFC 3161 timestamp. This is the same seal the Document Viewer adds when a document is signed with Simple Electronic Signature. The signer&#39;s details are recorded in the signature itself.  The seal is invisible unless you send &#x60;signature&#x60;: a PNG image and a location on the page. The image then becomes the visible appearance of the signature, scaled to fit the box without distortion.  Requires the Simple Electronic Signature feature in your pricing plan, turned on in Document settings. 
     * @param signDocumentRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 201 </td><td> Document data </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 404 </td><td> Not Found. The resource does not exist or the workspace cannot access it. </td><td>  -  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call signDocumentAsync(@javax.annotation.Nonnull SignDocumentRequest signDocumentRequest, final ApiCallback<InlineObject8> _callback) throws ApiException {

        okhttp3.Call localVarCall = signDocumentValidateBeforeCall(signDocumentRequest, _callback);
        Type localVarReturnType = new TypeToken<InlineObject8>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for validatePdfSignatures
     * @param validatePdfSignaturesRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> What the document&#39;s signatures say </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call validatePdfSignaturesCall(@javax.annotation.Nonnull ValidatePdfSignaturesRequest validatePdfSignaturesRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = validatePdfSignaturesRequest;

        // create path and map variables
        String localVarPath = "/pdfservices/signatures";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "JSONWebTokenAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call validatePdfSignaturesValidateBeforeCall(@javax.annotation.Nonnull ValidatePdfSignaturesRequest validatePdfSignaturesRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'validatePdfSignaturesRequest' is set
        if (validatePdfSignaturesRequest == null) {
            throw new ApiException("Missing the required parameter 'validatePdfSignaturesRequest' when calling validatePdfSignatures(Async)");
        }

        return validatePdfSignaturesCall(validatePdfSignaturesRequest, _callback);

    }

    /**
     * Validate PDF signatures
     * Reports on every digital signature a PDF document from a base64 string or a remote URL carries: who signed, when a timestamp authority attested it, whether the signed bytes are unchanged and whether the certificate chains to a trusted root. The report is the same one [Validate document signatures](#tag/Documents/operation/getDocumentSignatures) returns for a stored document.  Facts are reported separately from the verdict, because a reader and a validation library can disagree in both directions. &#x60;status&#x60; reduces them to one answer, worst case first.  Each request consumes one credit. A request that reports &#x60;unavailable&#x60; — signature validation not being enabled on the deployment — validates nothing and is not charged. 
     * @param validatePdfSignaturesRequest  (required)
     * @return InlineObject16
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> What the document&#39;s signatures say </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public InlineObject16 validatePdfSignatures(@javax.annotation.Nonnull ValidatePdfSignaturesRequest validatePdfSignaturesRequest) throws ApiException {
        ApiResponse<InlineObject16> localVarResp = validatePdfSignaturesWithHttpInfo(validatePdfSignaturesRequest);
        return localVarResp.getData();
    }

    /**
     * Validate PDF signatures
     * Reports on every digital signature a PDF document from a base64 string or a remote URL carries: who signed, when a timestamp authority attested it, whether the signed bytes are unchanged and whether the certificate chains to a trusted root. The report is the same one [Validate document signatures](#tag/Documents/operation/getDocumentSignatures) returns for a stored document.  Facts are reported separately from the verdict, because a reader and a validation library can disagree in both directions. &#x60;status&#x60; reduces them to one answer, worst case first.  Each request consumes one credit. A request that reports &#x60;unavailable&#x60; — signature validation not being enabled on the deployment — validates nothing and is not charged. 
     * @param validatePdfSignaturesRequest  (required)
     * @return ApiResponse&lt;InlineObject16&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> What the document&#39;s signatures say </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<InlineObject16> validatePdfSignaturesWithHttpInfo(@javax.annotation.Nonnull ValidatePdfSignaturesRequest validatePdfSignaturesRequest) throws ApiException {
        okhttp3.Call localVarCall = validatePdfSignaturesValidateBeforeCall(validatePdfSignaturesRequest, null);
        Type localVarReturnType = new TypeToken<InlineObject16>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Validate PDF signatures (asynchronously)
     * Reports on every digital signature a PDF document from a base64 string or a remote URL carries: who signed, when a timestamp authority attested it, whether the signed bytes are unchanged and whether the certificate chains to a trusted root. The report is the same one [Validate document signatures](#tag/Documents/operation/getDocumentSignatures) returns for a stored document.  Facts are reported separately from the verdict, because a reader and a validation library can disagree in both directions. &#x60;status&#x60; reduces them to one answer, worst case first.  Each request consumes one credit. A request that reports &#x60;unavailable&#x60; — signature validation not being enabled on the deployment — validates nothing and is not charged. 
     * @param validatePdfSignaturesRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> What the document&#39;s signatures say </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized. The message starts with &#x60;Authentication failed:&#x60; followed by the reason: * &#x60;JWT Token missing.&#x60; * &#x60;Malformed JWT Token.&#x60; * &#x60;Expired JWT Token.&#x60; * &#x60;Invalid workspace.&#x60; * &#x60;Invalid organization.&#x60; * &#x60;This application no longer has access to the workspace.&#x60; * a missing &#x60;iss&#x60;, &#x60;sub&#x60; or &#x60;exp&#x60; claim, e.g. &#x60;The sub field is required.&#x60;  </td><td>  -  </td></tr>
        <tr><td> 402 </td><td> Payment Required. The account is suspended. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden. The workspace is not allowed to perform the request, for example a regular workspace calling an endpoint reserved for the master workspace. Requests made with an OAuth application credential that lacks the scope for the endpoint also get a &#x60;WWW-Authenticate&#x60; header.  </td><td>  * WWW-Authenticate - Sent only when an OAuth application credential lacks the required scope. <br>  </td></tr>
        <tr><td> 422 </td><td> Unprocessable Entity. Request validation failures, including an invalid &#x60;page&#x60; or &#x60;per_page&#x60;, return an &#x60;errors&#x60; object keyed by field. Other 422 errors, such as a malformed JSON body or a failed conversion, return only &#x60;message&#x60;.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too Many Requests. Wait for the number of seconds in the &#x60;Retry-After&#x60; header before retrying. </td><td>  * Retry-After - Seconds to wait before the next request is allowed. <br>  </td></tr>
        <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
        <tr><td> 503 </td><td> Service Unavailable. PDF Services is not available on this deployment. </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call validatePdfSignaturesAsync(@javax.annotation.Nonnull ValidatePdfSignaturesRequest validatePdfSignaturesRequest, final ApiCallback<InlineObject16> _callback) throws ApiException {

        okhttp3.Call localVarCall = validatePdfSignaturesValidateBeforeCall(validatePdfSignaturesRequest, _callback);
        Type localVarReturnType = new TypeToken<InlineObject16>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}
