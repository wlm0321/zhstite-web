/**
 * Translation by Lucian Lature 04-24-2007
 * Romanian Translations
 */

Ext.UpdateManager.defaults.indicatorText = '<div class="loading-indicator">脦nc膬rcare...</div>';

if(Ext.View){
   Ext.View.prototype.emptyText = "";
}

if(Ext.grid.Grid){
   Ext.grid.Grid.prototype.ddText = "{0} r芒nd(uri) selectate";
}

if(Ext.TabPanelItem){
   Ext.TabPanelItem.prototype.closeText = "脦nchide acest tab";
}

if(Ext.form.Field){
   Ext.form.Field.prototype.invalidText = "Valoarea acestui c芒mp este invalid膬";
}

if(Ext.LoadMask){
    Ext.LoadMask.prototype.msg = "脦nc膬rcare...";
}

Date.monthNames = [
   "Ianuarie",
   "Februarie",
   "Martie",
   "Aprilie",
   "Mai",
   "Iunie",
   "Iulie",
   "August",
   "Septembrie",
   "Octombrie",
   "Noiembrie",
   "Decembrie"
];

Date.dayNames = [
   "Duminic膬",
   "Luni",
   "Mar牛i",
   "Miercuri",
   "Joi",
   "Vineri",
   "S芒mb膬t膬"
];

if(Ext.MessageBox){
   Ext.MessageBox.buttonText = {
      ok     : "OK",
      cancel : "Renun牛膬",
      yes    : "Da",
      no     : "Nu"
   };
}

if(Ext.util.Format){
   Ext.util.Format.date = function(v, format){
      if(!v) return "";
      if(!(v instanceof Date)) v = new Date(Date.parse(v));
      return v.dateFormat(format || "d-m-Y");
   };
}

if(Ext.DatePicker){
   Ext.apply(Ext.DatePicker.prototype, {
      todayText         : "Ast膬zi",
      minText           : "Aceast膬 zi este 卯naintea datei de 卯nceput",
      maxText           : "Aceast膬 zi este dup膬 ultimul termen",
      disabledDaysText  : "",
      disabledDatesText : "",
      monthNames	: Date.monthNames,
      dayNames		: Date.dayNames,
      nextText          : 'Urm膬toarea lun膬 (Control+Right)',
      prevText          : 'Luna anterioar膬 (Control+Left)',
      monthYearText     : 'Alege o lun膬 (Control+Up/Down pentru a parcurge anii)',
      todayTip          : "{0} (Spacebar)",
      format            : "d-m-y"
   });
}

if(Ext.PagingToolbar){
   Ext.apply(Ext.PagingToolbar.prototype, {
      beforePageText : "Pagina",
      afterPageText  : "din {0}",
      firstText      : "Prima pagin膬",
      prevText       : "Pagina precedent膬",
      nextText       : "Urm膬toarea pagin膬",
      lastText       : "Ultima pagin膬",
      refreshText    : "Re卯mprosp膬tare",
      displayMsg     : "Afi艧eaz膬 {0} - {1} din {2}",
      emptyMsg       : 'Nu sunt date de afi艧at'
   });
}

if(Ext.form.TextField){
   Ext.apply(Ext.form.TextField.prototype, {
      minLengthText : "Lungimea minim膬 pentru acest c芒mp este de {0}",
      maxLengthText : "Lungimea maxim膬 pentru acest c芒mp este {0}",
      blankText     : "Acest c芒mp este obligatoriu",
      regexText     : "",
      emptyText     : null
   });
}

if(Ext.form.NumberField){
   Ext.apply(Ext.form.NumberField.prototype, {
      minText : "Valoarea minim膬 permis膬 a acestui c芒mp este {0}",
      maxText : "Valaorea maxim膬 permis膬 a acestui c芒mp este {0}",
      nanText : "{0} nu este un num膬r valid"
   });
}

if(Ext.form.DateField){
   Ext.apply(Ext.form.DateField.prototype, {
      disabledDaysText  : "Inactiv",
      disabledDatesText : "Inactiv",
      minText           : "Data acestui c芒mp trebuie s膬 fie dup膬 {0}",
      maxText           : "Data acestui c芒mp trebuie sa fie 卯nainte de {0}",
      invalidText       : "{0} nu este o dat膬 valid膬 - trebuie s膬 fie 卯n formatul {1}",
      format            : "d-m-y"
   });
}

if(Ext.form.ComboBox){
   Ext.apply(Ext.form.ComboBox.prototype, {
      loadingText       : "脦nc膬rcare...",
      valueNotFoundText : undefined
   });
}

if(Ext.form.VTypes){
   Ext.apply(Ext.form.VTypes, {
      emailText    : 'Acest c芒mp trebuie s膬 con牛in膬 o adres膬 de e-mail 卯n formatul "user@domain.com"',
      urlText      : 'Acest c芒mp trebuie s膬 con牛in膬 o adres膬 URL 卯n formatul "http:/'+'/www.domain.com"',
      alphaText    : 'Acest c芒mp trebuie s膬 con牛in膬 doar litere 艧i _',
      alphanumText : 'Acest c芒mp trebuie s膬 con牛in膬 doar litere, cifre 艧i _'
   });
}

if(Ext.grid.GridView){
   Ext.apply(Ext.grid.GridView.prototype, {
      sortAscText  : "Sortare ascendent膬",
      sortDescText : "Sortare descendent膬",
      lockText     : "Blocheaz膬 coloana",
      unlockText   : "Deblocheaz膬 coloana",
      columnsText  : "Coloane"
   });
}

if(Ext.grid.PropertyColumnModel){
   Ext.apply(Ext.grid.PropertyColumnModel.prototype, {
      nameText   : "Nume",
      valueText  : "Valoare",
      dateFormat : "m/j/Y"
   });
}

if(Ext.SplitLayoutRegion){
   Ext.apply(Ext.SplitLayoutRegion.prototype, {
      splitTip            : "Trage pentru redimensionare.",
      collapsibleSplitTip : "Trage pentru redimensionare. Dublu-click pentru ascundere."
   });
}

