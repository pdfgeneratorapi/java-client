

# SignatureLocationParam

Where the signature image goes. Positions are measured from the bottom-left corner of the page, the way PDF measures them. Keep the box inside the page; a part outside it is cut off.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**page** | **Integer** | Page number, starting from 1 |  |
|**left** | **BigDecimal** | Distance from the left edge of the page to the left edge of the image, in &#x60;unit&#x60; |  |
|**bottom** | **BigDecimal** | Distance from the bottom edge of the page to the bottom edge of the image, in &#x60;unit&#x60; |  |
|**width** | **BigDecimal** | Width of the image box, in &#x60;unit&#x60;. Left out, it follows &#x60;height&#x60; and the image&#39;s proportions; with both left out, the image is shown at 96 DPI. |  [optional] |
|**height** | **BigDecimal** | Height of the image box, in &#x60;unit&#x60;. Left out, it follows &#x60;width&#x60; and the image&#39;s proportions. With both set, the image is fitted inside the box without distortion and centered. |  [optional] |
|**unit** | [**UnitEnum**](#UnitEnum) | Unit of &#x60;left&#x60;, &#x60;bottom&#x60;, &#x60;width&#x60; and &#x60;height&#x60; |  [optional] |



## Enum: UnitEnum

| Name | Value |
|---- | -----|
| CM | &quot;cm&quot; |
| IN | &quot;in&quot; |



