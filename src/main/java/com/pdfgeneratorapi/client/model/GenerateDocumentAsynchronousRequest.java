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


package com.pdfgeneratorapi.client.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.pdfgeneratorapi.client.model.AsyncOutputParam;
import com.pdfgeneratorapi.client.model.AttachmentsParamInner;
import com.pdfgeneratorapi.client.model.CallbackParam;
import com.pdfgeneratorapi.client.model.DisplayModeParam;
import com.pdfgeneratorapi.client.model.FormatParam;
import com.pdfgeneratorapi.client.model.MetadataParam;
import com.pdfgeneratorapi.client.model.TemplateParam;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.jackson.nullable.JsonNullable;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.pdfgeneratorapi.client.JSON;

/**
 * GenerateDocumentAsynchronousRequest
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-12-17T17:38:54.583710856Z[Etc/UTC]", comments = "Generator version: 7.14.0")
public class GenerateDocumentAsynchronousRequest {
  public static final String SERIALIZED_NAME_TEMPLATE = "template";
  @SerializedName(SERIALIZED_NAME_TEMPLATE)
  @javax.annotation.Nullable
  private TemplateParam template;

  public static final String SERIALIZED_NAME_CALLBACK = "callback";
  @SerializedName(SERIALIZED_NAME_CALLBACK)
  @javax.annotation.Nonnull
  private CallbackParam callback;

  public static final String SERIALIZED_NAME_FORMAT = "format";
  @SerializedName(SERIALIZED_NAME_FORMAT)
  @javax.annotation.Nullable
  private FormatParam format = FormatParam.PDF;

  public static final String SERIALIZED_NAME_OUTPUT = "output";
  @SerializedName(SERIALIZED_NAME_OUTPUT)
  @javax.annotation.Nullable
  private AsyncOutputParam output = AsyncOutputParam.BASE64;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nullable
  private String name = "";

  public static final String SERIALIZED_NAME_TESTING = "testing";
  @SerializedName(SERIALIZED_NAME_TESTING)
  @javax.annotation.Nullable
  private Boolean testing = false;

  public static final String SERIALIZED_NAME_MAKE_ACCESSIBLE = "make_accessible";
  @SerializedName(SERIALIZED_NAME_MAKE_ACCESSIBLE)
  @javax.annotation.Nullable
  private Boolean makeAccessible = false;

  public static final String SERIALIZED_NAME_ESEAL = "eseal";
  @SerializedName(SERIALIZED_NAME_ESEAL)
  @javax.annotation.Nullable
  private Boolean eseal = false;

  public static final String SERIALIZED_NAME_PRINT = "print";
  @SerializedName(SERIALIZED_NAME_PRINT)
  @javax.annotation.Nullable
  private Boolean print = false;

  public static final String SERIALIZED_NAME_EMPTY_LABELS = "empty_labels";
  @SerializedName(SERIALIZED_NAME_EMPTY_LABELS)
  @javax.annotation.Nullable
  private Integer emptyLabels = 0;

  public static final String SERIALIZED_NAME_ATTACHMENTS = "attachments";
  @SerializedName(SERIALIZED_NAME_ATTACHMENTS)
  @javax.annotation.Nullable
  private List<AttachmentsParamInner> attachments = new ArrayList<>();

  public static final String SERIALIZED_NAME_METADATA = "metadata";
  @SerializedName(SERIALIZED_NAME_METADATA)
  @javax.annotation.Nullable
  private MetadataParam metadata;

  public static final String SERIALIZED_NAME_DISPLAY_MODE = "display_mode";
  @SerializedName(SERIALIZED_NAME_DISPLAY_MODE)
  @javax.annotation.Nullable
  private DisplayModeParam displayMode;

  public GenerateDocumentAsynchronousRequest() {
  }

  public GenerateDocumentAsynchronousRequest template(@javax.annotation.Nullable TemplateParam template) {
    this.template = template;
    return this;
  }

  /**
   * Get template
   * @return template
   */
  @javax.annotation.Nullable
  public TemplateParam getTemplate() {
    return template;
  }

  public void setTemplate(@javax.annotation.Nullable TemplateParam template) {
    this.template = template;
  }


  public GenerateDocumentAsynchronousRequest callback(@javax.annotation.Nonnull CallbackParam callback) {
    this.callback = callback;
    return this;
  }

  /**
   * Get callback
   * @return callback
   */
  @javax.annotation.Nonnull
  public CallbackParam getCallback() {
    return callback;
  }

  public void setCallback(@javax.annotation.Nonnull CallbackParam callback) {
    this.callback = callback;
  }


  public GenerateDocumentAsynchronousRequest format(@javax.annotation.Nullable FormatParam format) {
    this.format = format;
    return this;
  }

  /**
   * Get format
   * @return format
   */
  @javax.annotation.Nullable
  public FormatParam getFormat() {
    return format;
  }

  public void setFormat(@javax.annotation.Nullable FormatParam format) {
    this.format = format;
  }


  public GenerateDocumentAsynchronousRequest output(@javax.annotation.Nullable AsyncOutputParam output) {
    this.output = output;
    return this;
  }

  /**
   * Get output
   * @return output
   */
  @javax.annotation.Nullable
  public AsyncOutputParam getOutput() {
    return output;
  }

  public void setOutput(@javax.annotation.Nullable AsyncOutputParam output) {
    this.output = output;
  }


  public GenerateDocumentAsynchronousRequest name(@javax.annotation.Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * Generated document name (optional)
   * @return name
   */
  @javax.annotation.Nullable
  public String getName() {
    return name;
  }

  public void setName(@javax.annotation.Nullable String name) {
    this.name = name;
  }


  public GenerateDocumentAsynchronousRequest testing(@javax.annotation.Nullable Boolean testing) {
    this.testing = testing;
    return this;
  }

  /**
   * When set to true the generation is not counted as merge (monthly usage), but a large PREVIEW stamp is added.
   * @return testing
   */
  @javax.annotation.Nullable
  public Boolean getTesting() {
    return testing;
  }

  public void setTesting(@javax.annotation.Nullable Boolean testing) {
    this.testing = testing;
  }


  public GenerateDocumentAsynchronousRequest makeAccessible(@javax.annotation.Nullable Boolean makeAccessible) {
    this.makeAccessible = makeAccessible;
    return this;
  }

  /**
   * Enables semantic document tagging. When enabled, a separate Make Accessible action is executed, which consumes additional credits. PDF output only; not applied when &#x60;testing&#x60; is true.
   * @return makeAccessible
   */
  @javax.annotation.Nullable
  public Boolean getMakeAccessible() {
    return makeAccessible;
  }

  public void setMakeAccessible(@javax.annotation.Nullable Boolean makeAccessible) {
    this.makeAccessible = makeAccessible;
  }


  public GenerateDocumentAsynchronousRequest eseal(@javax.annotation.Nullable Boolean eseal) {
    this.eseal = eseal;
    return this;
  }

  /**
   * Seals the generated PDF with a digital signature (PAdES B-T) that carries a trusted RFC 3161 timestamp and your organization&#39;s name, so anyone can verify that the document has not changed since it was generated. The seal is applied last, after Make Accessible. Available for PDF documents only, and skipped in preview mode (&#x60;testing&#x60;). When enabled, a separate Sign document action is executed, which consumes additional credits. Requires the Simple Electronic Signature feature in your pricing plan, turned on in Document settings.
   * @return eseal
   */
  @javax.annotation.Nullable
  public Boolean getEseal() {
    return eseal;
  }

  public void setEseal(@javax.annotation.Nullable Boolean eseal) {
    this.eseal = eseal;
  }


  public GenerateDocumentAsynchronousRequest print(@javax.annotation.Nullable Boolean print) {
    this.print = print;
    return this;
  }

  /**
   * When set to true, the PDF opens the print dialog when it is opened in a viewer.
   * @return print
   */
  @javax.annotation.Nullable
  public Boolean getPrint() {
    return print;
  }

  public void setPrint(@javax.annotation.Nullable Boolean print) {
    this.print = print;
  }


  public GenerateDocumentAsynchronousRequest emptyLabels(@javax.annotation.Nullable Integer emptyLabels) {
    this.emptyLabels = emptyLabels;
    return this;
  }

  /**
   * Number of label positions to leave empty at the start of the first sheet. Only applies to label templates.
   * minimum: 0
   * @return emptyLabels
   */
  @javax.annotation.Nullable
  public Integer getEmptyLabels() {
    return emptyLabels;
  }

  public void setEmptyLabels(@javax.annotation.Nullable Integer emptyLabels) {
    this.emptyLabels = emptyLabels;
  }


  public GenerateDocumentAsynchronousRequest attachments(@javax.annotation.Nullable List<AttachmentsParamInner> attachments) {
    this.attachments = attachments;
    return this;
  }

  public GenerateDocumentAsynchronousRequest addAttachmentsItem(AttachmentsParamInner attachmentsItem) {
    if (this.attachments == null) {
      this.attachments = new ArrayList<>();
    }
    this.attachments.add(attachmentsItem);
    return this;
  }

  /**
   * Files embedded into the generated PDF as attachments. Only PDF and XML files are accepted.
   * @return attachments
   */
  @javax.annotation.Nullable
  public List<AttachmentsParamInner> getAttachments() {
    return attachments;
  }

  public void setAttachments(@javax.annotation.Nullable List<AttachmentsParamInner> attachments) {
    this.attachments = attachments;
  }


  public GenerateDocumentAsynchronousRequest metadata(@javax.annotation.Nullable MetadataParam metadata) {
    this.metadata = metadata;
    return this;
  }

  /**
   * Get metadata
   * @return metadata
   */
  @javax.annotation.Nullable
  public MetadataParam getMetadata() {
    return metadata;
  }

  public void setMetadata(@javax.annotation.Nullable MetadataParam metadata) {
    this.metadata = metadata;
  }


  public GenerateDocumentAsynchronousRequest displayMode(@javax.annotation.Nullable DisplayModeParam displayMode) {
    this.displayMode = displayMode;
    return this;
  }

  /**
   * Get displayMode
   * @return displayMode
   */
  @javax.annotation.Nullable
  public DisplayModeParam getDisplayMode() {
    return displayMode;
  }

  public void setDisplayMode(@javax.annotation.Nullable DisplayModeParam displayMode) {
    this.displayMode = displayMode;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GenerateDocumentAsynchronousRequest generateDocumentAsynchronousRequest = (GenerateDocumentAsynchronousRequest) o;
    return Objects.equals(this.template, generateDocumentAsynchronousRequest.template) &&
        Objects.equals(this.callback, generateDocumentAsynchronousRequest.callback) &&
        Objects.equals(this.format, generateDocumentAsynchronousRequest.format) &&
        Objects.equals(this.output, generateDocumentAsynchronousRequest.output) &&
        Objects.equals(this.name, generateDocumentAsynchronousRequest.name) &&
        Objects.equals(this.testing, generateDocumentAsynchronousRequest.testing) &&
        Objects.equals(this.makeAccessible, generateDocumentAsynchronousRequest.makeAccessible) &&
        Objects.equals(this.eseal, generateDocumentAsynchronousRequest.eseal) &&
        Objects.equals(this.print, generateDocumentAsynchronousRequest.print) &&
        Objects.equals(this.emptyLabels, generateDocumentAsynchronousRequest.emptyLabels) &&
        Objects.equals(this.attachments, generateDocumentAsynchronousRequest.attachments) &&
        Objects.equals(this.metadata, generateDocumentAsynchronousRequest.metadata) &&
        Objects.equals(this.displayMode, generateDocumentAsynchronousRequest.displayMode);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(template, callback, format, output, name, testing, makeAccessible, eseal, print, emptyLabels, attachments, metadata, displayMode);
  }

  private static <T> int hashCodeNullable(JsonNullable<T> a) {
    if (a == null) {
      return 1;
    }
    return a.isPresent() ? Arrays.deepHashCode(new Object[]{a.get()}) : 31;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GenerateDocumentAsynchronousRequest {\n");
    sb.append("    template: ").append(toIndentedString(template)).append("\n");
    sb.append("    callback: ").append(toIndentedString(callback)).append("\n");
    sb.append("    format: ").append(toIndentedString(format)).append("\n");
    sb.append("    output: ").append(toIndentedString(output)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    testing: ").append(toIndentedString(testing)).append("\n");
    sb.append("    makeAccessible: ").append(toIndentedString(makeAccessible)).append("\n");
    sb.append("    eseal: ").append(toIndentedString(eseal)).append("\n");
    sb.append("    print: ").append(toIndentedString(print)).append("\n");
    sb.append("    emptyLabels: ").append(toIndentedString(emptyLabels)).append("\n");
    sb.append("    attachments: ").append(toIndentedString(attachments)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
    sb.append("    displayMode: ").append(toIndentedString(displayMode)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }


  public static HashSet<String> openapiFields;
  public static HashSet<String> openapiRequiredFields;

  static {
    // a set of all properties/fields (JSON key names)
    openapiFields = new HashSet<String>(Arrays.asList("template", "callback", "format", "output", "name", "testing", "make_accessible", "eseal", "print", "empty_labels", "attachments", "metadata", "display_mode"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("callback"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to GenerateDocumentAsynchronousRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!GenerateDocumentAsynchronousRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in GenerateDocumentAsynchronousRequest is not found in the empty JSON string", GenerateDocumentAsynchronousRequest.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!GenerateDocumentAsynchronousRequest.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GenerateDocumentAsynchronousRequest` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : GenerateDocumentAsynchronousRequest.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `template`
      if (jsonObj.get("template") != null && !jsonObj.get("template").isJsonNull()) {
        TemplateParam.validateJsonElement(jsonObj.get("template"));
      }
      // validate the required field `callback`
      CallbackParam.validateJsonElement(jsonObj.get("callback"));
      // validate the optional field `format`
      if (jsonObj.get("format") != null && !jsonObj.get("format").isJsonNull()) {
        FormatParam.validateJsonElement(jsonObj.get("format"));
      }
      // validate the optional field `output`
      if (jsonObj.get("output") != null && !jsonObj.get("output").isJsonNull()) {
        AsyncOutputParam.validateJsonElement(jsonObj.get("output"));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if (jsonObj.get("attachments") != null && !jsonObj.get("attachments").isJsonNull()) {
        JsonArray jsonArrayattachments = jsonObj.getAsJsonArray("attachments");
        if (jsonArrayattachments != null) {
          // ensure the json data is an array
          if (!jsonObj.get("attachments").isJsonArray()) {
            throw new IllegalArgumentException(String.format("Expected the field `attachments` to be an array in the JSON string but got `%s`", jsonObj.get("attachments").toString()));
          }

          // validate the optional field `attachments` (array)
          for (int i = 0; i < jsonArrayattachments.size(); i++) {
            AttachmentsParamInner.validateJsonElement(jsonArrayattachments.get(i));
          };
        }
      }
      // validate the optional field `metadata`
      if (jsonObj.get("metadata") != null && !jsonObj.get("metadata").isJsonNull()) {
        MetadataParam.validateJsonElement(jsonObj.get("metadata"));
      }
      // validate the optional field `display_mode`
      if (jsonObj.get("display_mode") != null && !jsonObj.get("display_mode").isJsonNull()) {
        DisplayModeParam.validateJsonElement(jsonObj.get("display_mode"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!GenerateDocumentAsynchronousRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'GenerateDocumentAsynchronousRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<GenerateDocumentAsynchronousRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(GenerateDocumentAsynchronousRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<GenerateDocumentAsynchronousRequest>() {
           @Override
           public void write(JsonWriter out, GenerateDocumentAsynchronousRequest value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public GenerateDocumentAsynchronousRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of GenerateDocumentAsynchronousRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of GenerateDocumentAsynchronousRequest
   * @throws IOException if the JSON string is invalid with respect to GenerateDocumentAsynchronousRequest
   */
  public static GenerateDocumentAsynchronousRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, GenerateDocumentAsynchronousRequest.class);
  }

  /**
   * Convert an instance of GenerateDocumentAsynchronousRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

