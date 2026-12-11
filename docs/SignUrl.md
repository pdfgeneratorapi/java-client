

# SignUrl


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**fileUrl** | **String** | Public HTTPS URL to a PDF document, up to 20 MB |  |
|**name** | **String** | Name for the PDF file |  [optional] |
|**output** | [**OutputEnum**](#OutputEnum) | Returned document output format |  [optional] |
|**signer** | [**SignerParam**](SignerParam.md) |  |  [optional] |
|**signature** | [**SignatureParam**](SignatureParam.md) |  |  [optional] |



## Enum: OutputEnum

| Name | Value |
|---- | -----|
| BASE64 | &quot;base64&quot; |
| FILE | &quot;file&quot; |



