

# MeasureTextRequestTextsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**text** | **String** | The text, as it will be printed. |  |
|**width** | **BigDecimal** | The width of the text box, without padding or border, in &#x60;unit&#x60;. |  |
|**fontSize** | **Integer** | The font size in pixels, as a text component&#39;s &#x60;fontSize&#x60;. |  |
|**fontFamily** | **String** | A font &#x60;id&#x60; from &#x60;GET /fonts&#x60;. |  [optional] |
|**fontType** | [**List&lt;FontTypeEnum&gt;**](#List&lt;FontTypeEnum&gt;) | The font styles that change the text&#39;s width. |  [optional] |
|**lineHeight** | **BigDecimal** | The line height relative to the font size, as a text component&#39;s &#x60;lineHeight&#x60;. |  [optional] |
|**letterSpacing** | **BigDecimal** | The space added between characters, in pixels, as a text component&#39;s &#x60;letterSpacing&#x60;; a negative value tightens them. The width, lines and height include it. |  [optional] |



## Enum: List&lt;FontTypeEnum&gt;

| Name | Value |
|---- | -----|
| BOLD | &quot;bold&quot; |
| ITALIC | &quot;italic&quot; |



