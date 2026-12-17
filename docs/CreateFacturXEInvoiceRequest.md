

# CreateFacturXEInvoiceRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**template** | [**CreateFacturXEInvoiceRequestTemplate**](CreateFacturXEInvoiceRequestTemplate.md) |  |  |
|**profile** | [**ProfileEnum**](#ProfileEnum) | Factur-X conformance level. |  [optional] |
|**output** | **OutputParam** |  |  [optional] |
|**name** | **String** | Generated document name (optional) |  [optional] |
|**metadata** | [**MetadataParam**](MetadataParam.md) |  |  [optional] |
|**eseal** | **Boolean** | Seals the generated PDF with a digital signature (PAdES B-T) that carries a trusted RFC 3161 timestamp and your organization&#39;s name, so anyone can verify that the document has not changed since it was generated. The seal is applied last, after Make Accessible. Available for PDF documents only, and skipped in preview mode (&#x60;testing&#x60;). When enabled, a separate Sign document action is executed, which consumes additional credits. Requires the Simple Electronic Signature feature in your pricing plan, turned on in Document settings. |  [optional] |



## Enum: ProfileEnum

| Name | Value |
|---- | -----|
| BASIC | &quot;basic&quot; |
| BASICWL | &quot;basicwl&quot; |
| EN16931 | &quot;en16931&quot; |
| MINIMUM | &quot;minimum&quot; |
| EXTENDED | &quot;extended&quot; |
| XRECHNUNG | &quot;xrechnung&quot; |



