/**
 * List compiled by mystix on the extjs.com forums.
 * Thank you Mystix!
 */

/**
 * Turkish translation by H眉seyin T眉fek莽ilerli
 * 04-11-2007, 09:52 AM 
 */

Ext.UpdateManager.defaults.indicatorText = '<div class="loading-indicator">Y眉kleniyor...</div>';

if(Ext.View){
   Ext.View.prototype.emptyText = "";
}

if(Ext.grid.Grid){
   Ext.grid.Grid.prototype.ddText = "{0} se莽ili sat谋r";
}

if(Ext.TabPanelItem){
   Ext.TabPanelItem.prototype.closeText = "Bu sekmeyi kapat";
}

if(Ext.form.Field){
   Ext.form.Field.prototype.invalidText = "Bu alandaki de臒er ge莽ersiz";
}

Date.monthNames = [
   "Ocak",
   "艦ubat",
   "Mart",
   "Nisan",
   "May谋s",
   "Haziran",
   "Temmuz",
   "A臒ustos",
   "Eyl眉l",
   "Ekim",
   "Kas谋m",
   "Aral谋k"
];

Date.dayNames = [
   "Pazar",
   "Pazartesi",
   "Sal谋",
   "脟ar艧amba",
   "Per艧embe",
   "Cuma",
   "Cumartesi"
];

if(Ext.MessageBox){
   Ext.MessageBox.buttonText = {
      ok     : "Tamam",
      cancel : "陌ptal",
      yes    : "Evet",
      no     : "Hay谋r"
   };
}

if(Ext.util.Format){
   Ext.util.Format.date = function(v, format){
      if(!v) return "";
      if(!(v instanceof Date)) v = new Date(Date.parse(v));
      return v.dateFormat(format || "d/m/Y");
   };
}

if(Ext.DatePicker){
   Ext.apply(Ext.DatePicker.prototype, {
      todayText         : "Bug眉n",
      minText           : "Bu tarih minimum tarihten 枚nce",
      maxText           : "Bu tarih maximum tarihten sonra",
      disabledDaysText  : "",
      disabledDatesText : "",
      monthNames	: Date.monthNames,
      dayNames		: Date.dayNames,
      nextText          : 'Sonraki Ay (Ctrl+Sa臒)',
      prevText          : '脰nceki Ay (Ctrl+Sol)',
      monthYearText     : 'Bir ay se莽in (Y谋llar谋 de臒i艧tirmek i莽in Ctrl+Yukar谋/A艧a臒谋)',
      todayTip          : "{0} (Bo艧luk)",
      format            : "d/m/y",
      startDay          : 1
   });
}

if(Ext.PagingToolbar){
   Ext.apply(Ext.PagingToolbar.prototype, {
      beforePageText : "Sayfa",
      afterPageText  : " / {0}",
      firstText      : "陌lk Sayfa",
      prevText       : "脰nceki Sayfa",
      nextText       : "Sonraki Sayfa",
      lastText       : "Son Sayfa",
      refreshText    : "Yenile",
      displayMsg     : "{2} sat谋rdan {0} - {1} aras谋 g枚steriliyor",
      emptyMsg       : 'G枚sterilecek veri yok'
   });
}

if(Ext.form.TextField){
   Ext.apply(Ext.form.TextField.prototype, {
      minLengthText : "Bu alan i莽in minimum uzunluk {0}",
      maxLengthText : "Bu alan i莽in maximum uzunluk {0}",
      blankText     : "Bu alan gerekli",
      regexText     : "",
      emptyText     : null
   });
}

if(Ext.form.NumberField){
   Ext.apply(Ext.form.NumberField.prototype, {
      minText : "Bu alan i莽in minimum de臒er {0}",
      maxText : "Bu alan i莽in maximum de臒er {0}",
      nanText : "{0} ge莽erli bir say谋 de臒il"
   });
}

if(Ext.form.DateField){
   Ext.apply(Ext.form.DateField.prototype, {
      disabledDaysText  : "Pasif",
      disabledDatesText : "Pasif",
      minText           : "Bu alana {0} tarihinden sonraki bir tarih girilmeli",
      maxText           : "Bu alana {0} tarihinden 枚nceki bir tarih girilmeli",
      invalidText       : "{0} ge莽erli bir tarih de臒il - 艧u formatta olmal谋 {1}",
      format            : "d/m/y"
   });
}

if(Ext.form.ComboBox){
   Ext.apply(Ext.form.ComboBox.prototype, {
      loadingText       : "Y眉kleniyor...",
      valueNotFoundText : undefined
   });
}

if(Ext.form.VTypes){
   Ext.apply(Ext.form.VTypes, {
      emailText    : 'Bu alan bir e-mail adresi format谋nda olmal谋 "kullanici@alanadi.com"',
      urlText      : 'Bu alan bir URL format谋nda olmal谋 "http:/'+'/www.alanadi.com"',
      alphaText    : 'Bu alan sadece harf ve _ i莽ermeli',
      alphanumText : 'Bu alan sadece harf, say谋 ve _ i莽ermeli'
   });
}

if(Ext.grid.GridView){
   Ext.apply(Ext.grid.GridView.prototype, {
      sortAscText  : "Artarak S谋rala",
      sortDescText : "Azalarak S谋rala",
      lockText     : "S眉t眉nu Kilitle",
      unlockText   : "S眉tunun Kilidini Kald谋r",
      columnsText  : "S眉tunlar"
   });
}

if(Ext.grid.PropertyColumnModel){
   Ext.apply(Ext.grid.PropertyColumnModel.prototype, {
      nameText   : "陌sim",
      valueText  : "De臒er",
      dateFormat : "j/m/Y"
   });
}

if(Ext.SplitLayoutRegion){
   Ext.apply(Ext.SplitLayoutRegion.prototype, {
      splitTip            : "Boyutland谋rmak i莽in s眉r眉kleyin.",
      collapsibleSplitTip : "Boyutland谋rmak i莽in s眉r眉kleyin. Gizlemek i莽in 莽ift t谋klay谋n."
   });
}

