

# GenerateDocumentAsynchronousRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**template** | [**TemplateParam**](TemplateParam.md) |  |  [optional] |
|**callback** | [**CallbackParam**](CallbackParam.md) |  |  |
|**format** | **FormatParam** |  |  [optional] |
|**output** | **AsyncOutputParam** |  |  [optional] |
|**name** | **String** | Generated document name (optional) |  [optional] |
|**testing** | **Boolean** | When set to true the generation is not counted as merge (monthly usage), but a large PREVIEW stamp is added. |  [optional] |
|**makeAccessible** | **Boolean** | Enables semantic document tagging. When enabled, a separate Make Accessible action is executed, which consumes additional credits. PDF output only; not applied when &#x60;testing&#x60; is true. |  [optional] |
|**eseal** | **Boolean** | Seals the generated PDF with a digital signature (PAdES B-T) that carries a trusted RFC 3161 timestamp and your organization&#39;s name, so anyone can verify that the document has not changed since it was generated. The seal is applied last, after Make Accessible. Available for PDF documents only, and skipped in preview mode (&#x60;testing&#x60;). When enabled, a separate Sign document action is executed, which consumes additional credits. Requires the Simple Electronic Signature feature in your pricing plan, turned on in Document settings. |  [optional] |
|**print** | **Boolean** | When set to true, the PDF opens the print dialog when it is opened in a viewer. |  [optional] |
|**emptyLabels** | **Integer** | Number of label positions to leave empty at the start of the first sheet. Only applies to label templates. |  [optional] |
|**attachments** | [**List&lt;AttachmentsParamInner&gt;**](AttachmentsParamInner.md) | Files embedded into the generated PDF as attachments. Only PDF and XML files are accepted. |  [optional] |
|**metadata** | [**MetadataParam**](MetadataParam.md) |  |  [optional] |
|**displayMode** | [**DisplayModeParam**](DisplayModeParam.md) |  |  [optional] |



