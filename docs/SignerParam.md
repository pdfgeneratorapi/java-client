

# SignerParam

The person the signature is recorded for. Leave it out, or send null, to sign as an unknown person.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**idCode** | **String** | Signer&#39;s personal identification code |  [optional] |
|**firstName** | **String** | Signer&#39;s first name |  [optional] |
|**lastName** | **String** | Signer&#39;s last name |  [optional] |
|**email** | **String** | Signer&#39;s email address |  [optional] |
|**signatureId** | **String** | Name of the signature field, without periods. If the document has an empty signature field with this name, the signature fills it, and a &#x60;signature&#x60; image goes in that field&#39;s box. The image&#39;s &#x60;location&#x60; is still required, because its &#x60;page&#x60; must exist in the document and it places the image when the document has no field with this name. A field that is already signed is rejected. Left out, a unique name is generated. |  [optional] |



