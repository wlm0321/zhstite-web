/*
 * Russian translation
 * By Arikon (utf-8 encoding)
 * 08 April 2007
 */

Ext.UpdateManager.defaults.indicatorText = '<div class="loading-indicator">袠写械褌 蟹邪谐褉褍蟹泻邪...</div>';

if(Ext.View){
   Ext.View.prototype.emptyText = "";
}

if(Ext.grid.Grid){
   Ext.grid.Grid.prototype.ddText = "{0} 胁褘斜褉邪薪薪褘褏 褋褌褉芯泻";
}

if(Ext.TabPanelItem){
   Ext.TabPanelItem.prototype.closeText = "袟邪泻褉褘褌褜 褝褌褍 胁泻谢邪写泻褍";
}

if(Ext.form.Field){
   Ext.form.Field.prototype.invalidText = "袟薪邪褔械薪懈械 胁 褝褌芯屑 锌芯谢械 薪械胁械褉薪芯械";
}

Date.monthNames = [
   "携薪胁邪褉褜",
   "肖械胁褉邪谢褜",
   "袦邪褉褌",
   "袗锌褉械谢褜",
   "袦邪泄",
   "袠褞薪褜",
   "袠褞谢褜",
   "袗胁谐褍褋褌",
   "小械薪褌褟斜褉褜",
   "袨泻褌褟斜褉褜",
   "袧芯褟斜褉褜",
   "袛械泻邪斜褉褜"
];

Date.dayNames = [
   "袙芯褋泻褉械褋械薪褜械",
   "袩芯薪械写械谢褜薪懈泻",
   "袙褌芯褉薪懈泻",
   "小褉械写邪",
   "效械褌胁械褉谐",
   "袩褟褌薪懈褑邪",
   "小褍斜斜芯褌邪"
];

if(Ext.MessageBox){
   Ext.MessageBox.buttonText = {
      ok     : "OK",
      cancel : "袨褌屑械薪邪",
      yes    : "袛邪",
      no     : "袧械褌"
   };
}

if(Ext.util.Format){
   Ext.util.Format.date = function(v, format){
      if(!v) return "";
      if(!(v instanceof Date)) v = new Date(Date.parse(v));
      return v.dateFormat(format || "d.m.Y");
   };
}

if(Ext.DatePicker){
   Ext.apply(Ext.DatePicker.prototype, {
      todayText         : "小械谐芯写薪褟",
      minText           : "协褌邪 写邪褌邪 褉邪薪褜褕械 屑懈薪懈屑邪谢褜薪芯泄 写邪褌褘",
      maxText           : "协褌邪 写邪褌邪 锌芯蟹卸械 屑邪泻褋懈屑邪谢褜薪芯泄 写邪褌褘",
      disabledDaysText  : "",
      disabledDatesText : "",
      monthNames        : Date.monthNames,
      dayNames	        : Date.dayNames,
      nextText          : '小谢械写褍褞褖懈泄 屑械褋褟褑 (Control+袙锌褉邪胁芯)',
      prevText          : '袩褉械写褘写褍褖懈泄 屑械褋褟褑 (Control+袙谢械胁芯)',
      monthYearText     : '袙褘斜芯褉 屑械褋褟褑邪 (Control+袙胁械褉褏/袙薪懈蟹 写谢褟 胁褘斜芯褉邪 谐芯写邪)',
      todayTip          : "{0} (袩褉芯斜械谢)",
      format            : "d.m.y",
      startDay          : 1
   });
}

if(Ext.PagingToolbar){
   Ext.apply(Ext.PagingToolbar.prototype, {
      beforePageText : "小褌褉邪薪懈褑邪",
      afterPageText  : "懈蟹 {0}",
      firstText      : "袩械褉胁邪褟 褋褌褉邪薪懈褑邪",
      prevText       : "袩褉械写褘写褍褖邪褟 褋褌褉邪薪懈褑邪",
      nextText       : "小谢械写褍褞褖邪褟 褋褌褉邪薪懈褑邪",
      lastText       : "袩芯褋谢械写薪褟褟 褋褌褉邪薪懈褑邪",
      refreshText    : "袨斜薪芯胁懈褌褜",
      displayMsg     : "袨褌芯斜褉邪卸邪褞褌褋褟 蟹邪锌懈褋懈 褋 {0} 锌芯 {1}, 胁褋械谐芯 {2}",
      emptyMsg       : '袧械褌 写邪薪薪褘褏 写谢褟 芯褌芯斜褉邪卸械薪懈褟'
   });
}

if(Ext.form.TextField){
   Ext.apply(Ext.form.TextField.prototype, {
      minLengthText : "袦懈薪懈屑邪谢褜薪邪褟 写谢懈薪邪 褝褌芯谐芯 锌芯谢褟 {0}",
      maxLengthText : "袦邪泻褋懈屑邪谢褜薪邪褟 写谢懈薪邪 褝褌芯谐芯 锌芯谢褟 {0}",
      blankText     : "协褌芯 锌芯谢械 芯斜褟蟹邪褌械谢褜薪芯 写谢褟 蟹邪锌芯谢薪械薪懈褟",
      regexText     : "",
      emptyText     : null
   });
}

if(Ext.form.NumberField){
   Ext.apply(Ext.form.NumberField.prototype, {
      minText : "袟薪邪褔械薪懈械 褝褌芯谐芯 锌芯谢褟 薪械 屑芯卸械褌 斜褘褌褜 屑械薪褜褕械 {0}",
      maxText : "袟薪邪褔械薪懈械 褝褌芯谐芯 锌芯谢褟 薪械 屑芯卸械褌 斜褘褌褜 斜芯谢褜褕械 {0}",
      nanText : "{0} 薪械 褟胁谢褟械褌褋褟 褔懈褋谢芯屑"
   });
}

if(Ext.form.DateField){
   Ext.apply(Ext.form.DateField.prototype, {
      disabledDaysText  : "袧械 写芯褋褌褍锌薪芯",
      disabledDatesText : "袧械 写芯褋褌褍锌薪芯",
      minText           : "袛邪褌邪 胁 褝褌芯屑 锌芯谢械 写芯谢卸薪邪 斜褘褌褜 锌芯蟹写械 {0}",
      maxText           : "袛邪褌邪 胁 褝褌芯屑 锌芯谢械 写芯谢卸薪邪 斜褘褌褜 褉邪薪褜褕械 {0}",
      invalidText       : "{0} 薪械 褟胁谢褟械褌褋褟 锌褉邪胁懈谢褜薪芯泄 写邪褌芯泄 - 写邪褌邪 写芯谢卸薪邪 斜褘褌褜 褍泻邪蟹邪薪邪 胁 褎芯褉屑邪褌械 {1}",
      format            : "d.m.y"
   });
}

if(Ext.form.ComboBox){
   Ext.apply(Ext.form.ComboBox.prototype, {
      loadingText       : "袟邪谐褉褍蟹泻邪...",
      valueNotFoundText : undefined
   });
}

if(Ext.form.VTypes){
   Ext.apply(Ext.form.VTypes, {
      emailText    : '协褌芯 锌芯谢械 写芯谢卸薪芯 褋芯写械褉卸邪褌褜 邪写褉械褋 褝谢械泻褌褉芯薪薪芯泄 锌芯褔褌褘 胁 褎芯褉屑邪褌械 "user@domain.com"',
      urlText      : '协褌芯 锌芯谢械 写芯谢卸薪芯 褋芯写械褉卸邪褌褜 URL 胁 褎芯褉屑邪褌械 "http:/'+'/www.domain.com"',
      alphaText    : '协褌芯 锌芯谢械 写芯谢卸薪芯 褋芯写械褉卸邪褌褜 褌芯谢褜泻芯 谢邪褌懈薪褋泻懈械 斜褍泻胁褘 懈 褋懈屑胁芯谢 锌芯写褔械褉泻懈胁邪薪懈褟 "_"',
      alphanumText : '协褌芯 锌芯谢械 写芯谢卸薪芯 褋芯写械褉卸邪褌褜 褌芯谢褜泻芯 谢邪褌懈薪褋泻懈械 斜褍泻胁褘, 褑懈褎褉褘 懈 褋懈屑胁芯谢 锌芯写褔械褉泻懈胁邪薪懈褟 "_"'
   });
}

if(Ext.grid.GridView){
   Ext.apply(Ext.grid.GridView.prototype, {
      sortAscText  : "小芯褉褌懈褉芯胁邪褌褜 锌芯 胁芯蟹褉邪褋褌邪薪懈褞",
      sortDescText : "小芯褉褌懈褉芯胁邪褌褜 锌芯 褍斜褘胁邪薪懈褞",
      lockText     : "袟邪泻褉械锌懈褌褜 褋褌芯谢斜械褑",
      unlockText   : "小薪褟褌褜 蟹邪泻褉械锌谢械薪懈械 褋褌芯谢斜褑邪",
      columnsText  : "小褌芯谢斜褑褘"
   });
}

if(Ext.grid.PropertyColumnModel){
   Ext.apply(Ext.grid.PropertyColumnModel.prototype, {
      nameText   : "袧邪蟹胁邪薪懈械",
      valueText  : "袟薪邪褔械薪懈械",
      dateFormat : "j.m.Y"
   });
}

if(Ext.SplitLayoutRegion){
   Ext.apply(Ext.SplitLayoutRegion.prototype, {
      splitTip            : "孝褟薪懈褌械 写谢褟 懈蟹屑械薪械薪懈褟 褉邪蟹屑械褉邪.",
      collapsibleSplitTip : "孝褟薪懈褌械 写谢褟 懈蟹屑械薪械薪懈褟 褉邪蟹屑械褉邪. 袛胁芯泄薪芯泄 褖械谢褔芯泻 褋锌褉褟褔械褌 锌邪薪械谢褜."
   });
}


