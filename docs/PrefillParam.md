

# PrefillParam

Viewer prefill data, encrypted into the viewer URL. Only applied when `output` is `viewer`.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**idCode** | **String** |  |  [optional] |
|**firstName** | **String** |  |  [optional] |
|**lastName** | **String** |  |  [optional] |
|**email** | **String** |  |  [optional] |
|**signatureId** | **String** |  |  [optional] |
|**editable** | **Boolean** |  |  [optional] |
|**signatureType** | [**SignatureTypeEnum**](#SignatureTypeEnum) | How the document is signed: &#x60;draw&#x60;, the signer draws their signature; &#x60;simple-electronic-signature&#x60;, the signed document is sealed with a Simple Electronic Signature; &#x60;draw-simple-electronic-signature&#x60;, both. Null for the organization&#39;s signing settings. The two with a Simple Electronic Signature need it on the pricing plan; without it, the request is refused with a 422. |  [optional] |



## Enum: SignatureTypeEnum

| Name | Value |
|---- | -----|
| DRAW | &quot;draw&quot; |
| SIMPLE_ELECTRONIC_SIGNATURE | &quot;simple-electronic-signature&quot; |
| DRAW_SIMPLE_ELECTRONIC_SIGNATURE | &quot;draw-simple-electronic-signature&quot; |



