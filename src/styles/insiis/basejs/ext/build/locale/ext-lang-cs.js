/**
 * Czech Translations / 膶esk媒 p艡eklad
 * Translated by Tom谩拧 Kor膷谩k (72)
 * 2007/05/01 21:29, Ext-1.0.1a
 */

Ext.UpdateManager.defaults.indicatorText = '<div class="loading-indicator">Pros铆m 膷ekejte...</div>';

if(Ext.View){
   Ext.View.prototype.emptyText = "";
}

if(Ext.grid.Grid){
   Ext.grid.Grid.prototype.ddText = "{0} vybran媒ch 艡谩dk暖";
}

if(Ext.TabPanelItem){
   Ext.TabPanelItem.prototype.closeText = "Zav艡铆t z谩lo啪ku";
}

if(Ext.form.Field){
   Ext.form.Field.prototype.invalidText = "Hodnota v tomto poli je neplatn谩";
}

if(Ext.LoadMask){
    Ext.LoadMask.prototype.msg = "Pros铆m 膷ekejte...";
}

Date.monthNames = [
   "Leden",
   "脷nor",
   "B艡ezen",
   "Duben",
   "Kv臎ten",
   "膶erven",
   "膶ervenec",
   "Srpen",
   "Z谩艡铆",
   "艠铆jen",
   "Listopad",
   "Prosinec"
];

Date.dayNames = [
   "Ned臎le",
   "Pond臎l铆",
   "脷ter媒",
   "St艡eda",
   "膶tvrtek",
   "P谩tek",
   "Sobota"
];

if(Ext.MessageBox){
   Ext.MessageBox.buttonText = {
      ok     : "OK",
      cancel : "Storno",
      yes    : "Ano",
      no     : "Ne"
   };
}

if(Ext.util.Format){
   Ext.util.Format.date = function(v, format){
      if(!v) return "";
      if(!(v instanceof Date)) v = new Date(Date.parse(v));
      return v.dateFormat(format || "m.d.Y");
   };
}

if(Ext.DatePicker){
   Ext.apply(Ext.DatePicker.prototype, {
      todayText         : "Dnes",
      minText           : "Datum nesm铆 b媒t star拧铆 ne啪 je minim谩ln铆",
      maxText           : "Datum nesm铆 b媒t d艡铆v臎j拧铆 ne啪 je maxim谩ln铆",
      disabledDaysText  : "",
      disabledDatesText : "",
      monthNames	: Date.monthNames,
      dayNames		: Date.dayNames,
      nextText          : 'N谩sleduj铆c铆 m臎s铆c (Control+Right)',
      prevText          : 'P艡edch谩zej铆c铆 m臎s铆c (Control+Left)',
      monthYearText     : 'Zvolte m臎s铆c (ke zm臎n臎 let pou啪ijte Control+Up/Down)',
      todayTip          : "{0} (Spacebar)",
      format            : "m.d.y"
   });
}

if(Ext.PagingToolbar){
   Ext.apply(Ext.PagingToolbar.prototype, {
      beforePageText : "Strana",
      afterPageText  : "z {0}",
      firstText      : "Prvn铆 strana",
      prevText       : "P艡ech谩zej铆c铆 strana",
      nextText       : "N谩sleduj铆c铆 strana",
      lastText       : "Posledn铆 strana",
      refreshText    : "Aktualizovat",
      displayMsg     : "Zobrazeno {0} - {1} z celkov媒ch {2}",
      emptyMsg       : '沤谩dn茅 z谩znamy nebyly nalezeny'
   });
}

if(Ext.form.TextField){
   Ext.apply(Ext.form.TextField.prototype, {
      minLengthText : "Pole nesm铆 m铆t m茅n臎 {0} znak暖",
      maxLengthText : "Pole nesm铆 b媒t del拧铆 ne啪 {0} znak暖",
      blankText     : "This field is required",
      regexText     : "",
      emptyText     : null
   });
}

if(Ext.form.NumberField){
   Ext.apply(Ext.form.NumberField.prototype, {
      minText : "Hodnota v tomto poli nesm铆 b媒t men拧铆 ne啪 {0}",
      maxText : "Hodnota v tomto poli nesm铆 b媒t v臎t拧铆 ne啪 {0}",
      nanText : "{0} nen铆 platn茅 膷铆slo"
   });
}

if(Ext.form.DateField){
   Ext.apply(Ext.form.DateField.prototype, {
      disabledDaysText  : "Neaktivn铆",
      disabledDatesText : "Neaktivn铆",
      minText           : "Datum v tomto poli nesm铆 b媒t star拧铆 ne啪 {0}",
      maxText           : "Datum v tomto poli nesm铆 b媒t nov臎j拧铆 ne啪 {0}",
      invalidText       : "{0} nen铆 platn媒m datem - zkontrolujte zda-li je ve form谩tu {1}",
      format            : "m.d.y"
   });
}

if(Ext.form.ComboBox){
   Ext.apply(Ext.form.ComboBox.prototype, {
      loadingText       : "Pros铆m 膷ekejte...",
      valueNotFoundText : undefined
   });
}

if(Ext.form.VTypes){
   Ext.apply(Ext.form.VTypes, {
      emailText    : 'V tomto poli m暖啪e b媒t vypln臎na pouze emailov谩 adresa ve form谩tu "u啪ivatel@dom茅na.cz"',
      urlText      : 'V tomto poli m暖啪e b媒t vypln臎na pouze URL (adresa internetov茅 str谩nky) ve form谩tu "http:/'+'/www.dom茅na.cz"',
      alphaText    : 'Toto pole m暖啪e obsahovat pouze p铆smena abecedy a znak _',
      alphanumText : 'Toto pole m暖啪e obsahovat pouze p铆smena abecedy, 膷铆sla a znak _'
   });
}

if(Ext.grid.GridView){
   Ext.apply(Ext.grid.GridView.prototype, {
      sortAscText  : "艠adit vzestupn臎",
      sortDescText : "艠adit sestupn臎",
      lockText     : "Ukotvit sloupec",
      unlockText   : "Uvolnit sloupec",
      columnsText  : "Sloupce"
   });
}

if(Ext.grid.PropertyColumnModel){
   Ext.apply(Ext.grid.PropertyColumnModel.prototype, {
      nameText   : "N谩zev",
      valueText  : "Hodnota",
      dateFormat : "m.j.Y"
   });
}

if(Ext.SplitLayoutRegion){
   Ext.apply(Ext.SplitLayoutRegion.prototype, {
      splitTip            : "Tahem zm臎nit velikost.",
      collapsibleSplitTip : "Tahem zm臎nit velikost. Dvojklikem skr媒t."
   });
}

