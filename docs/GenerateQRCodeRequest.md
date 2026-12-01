

# GenerateQRCodeRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**content** | **String** | The content which is used to generate QR code |  |
|**color** | **String** | QR code color as a hex color code |  [optional] |
|**logoBase64** | **String** | A logo as a base64 image string (PNG, JPEG, WebP or AVIF) to add on the QR code. Cannot be combined with &#x60;logo_url&#x60;. |  [optional] |
|**logoUrl** | **String** | Public HTTPS URL of a logo image (PNG, JPEG, WebP or AVIF) to add on the QR code. Cannot be combined with &#x60;logo_base64&#x60;. |  [optional] |
|**output** | [**OutputEnum**](#OutputEnum) | Response format |  [optional] |



## Enum: OutputEnum

| Name | Value |
|---- | -----|
| FILE | &quot;file&quot; |
| BASE64 | &quot;base64&quot; |



