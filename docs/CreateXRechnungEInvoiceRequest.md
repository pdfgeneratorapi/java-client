

# CreateXRechnungEInvoiceRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**data** | **Object** | JSON payload that represents the Peppol BIS Billing 3.0 UBL Invoice (https://docs.peppol.eu/poacc/billing/3.0/) Use the Get schema endpoint to see the detailed payload structure. The object has a single key, &#x60;ubl:Invoice&#x60;; any other key is rejected with 422. |  |
|**type** | [**TypeEnum**](#TypeEnum) | Syntax of the XRechnung invoice. &#x60;UBL&#x60;, the default, produces XRechnung UBL; &#x60;CII&#x60; produces XRechnung CII. |  [optional] |
|**output** | [**OutputEnum**](#OutputEnum) | Response format. When the \&quot;file\&quot; option is used the API returns the file inline. |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| UBL | &quot;UBL&quot; |
| CII | &quot;CII&quot; |



## Enum: OutputEnum

| Name | Value |
|---- | -----|
| BASE64 | &quot;base64&quot; |
| FILE | &quot;file&quot; |



