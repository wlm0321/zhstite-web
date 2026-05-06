/**
 * List compiled by mystix on the extjs.com forums.
 * Thank you Mystix!
 */

/*
 * Hungarian translation
 * By amon (utf-8 encoded)
 * 14 April 2007
 */

Ext.UpdateManager.defaults.indicatorText = '<div class="loading-indicator">Bet枚lt茅s...</div>';

if(Ext.View){
   Ext.View.prototype.emptyText = "";
}

if(Ext.grid.Grid){
   Ext.grid.Grid.prototype.ddText = "{0} kiv谩lasztott sor";
}

if(Ext.TabPanelItem){
   Ext.TabPanelItem.prototype.closeText = "F眉l bez谩r谩sa";
}

if(Ext.form.Field){
   Ext.form.Field.prototype.invalidText = "A mez艖 tartalma 茅rv茅nytelen";
}

Date.monthNames = [
   "Janu谩r",
   "Febru谩r",
   "M谩rcius",
   "脕prilis",
   "M谩jus",
   "J煤nius",
   "J煤lius",
   "Augusztus",
   "Szeptember",
   "Okt贸ber",
   "November",
   "December"
];

Date.dayNames = [
   "Vas谩rnap",
   "H茅tf艖",
   "Kedd",
   "Szerda",
   "Cs眉t枚rt枚k",
   "P茅ntek",
   "Szombat"
];
   
if(Ext.MessageBox){
   Ext.MessageBox.buttonText = {
      ok     : "OK",
      cancel : "M茅gsem",
      yes    : "Igen",
      no     : "Nem"
   };
}

if(Ext.util.Format){
   Ext.util.Format.date = function(v, format){
      if(!v) return "";
      if(!(v instanceof Date)) v = new Date(Date.parse(v));
      return v.dateFormat(format || "y.m.d");
   };
}

if(Ext.DatePicker){
   Ext.apply(Ext.DatePicker.prototype, {
      todayText         : "Ma",
      minText           : "Ez a d谩tum kor谩bbi a megengedettn茅l",
      maxText           : "Ez a d谩tum k茅s艖bbi a megengedettn茅l",
      disabledDaysText  : "",
      disabledDatesText : "",
      monthNames        : Date.monthNames,
      dayNames          : Date.dayNames,
      nextText          : 'K枚vetkez艖 h贸nap (Control+Jobbra)',
      prevText          : 'El艖z艖 h贸nap (Control+Balra)',
      monthYearText     : 'H贸na艖v谩laszt谩s (Control+Fel/Le: 茅v v谩laszt谩s)',
      todayTip          : "{0} (Sz贸k枚z)",
      format            : "y.m.d",
      startDay          : 1
   });
}

if(Ext.PagingToolbar){
   Ext.apply(Ext.PagingToolbar.prototype, {
      beforePageText : "Oldal",
      afterPageText  : "a {0}-b贸l/b艖l",
      firstText      : "Els艖 oldal",
      prevText       : "El艖z艖 oldal",
      nextText       : "K枚vetkez艖",
      lastText       : "Utols贸 oldal",
      refreshText    : "Friss铆t",
      displayMsg     : "{0} - {1} a {2}-b贸l/b艖l",
      emptyMsg       : 'Nincs megjelen铆thet艖 adat'
   });
}

if(Ext.form.TextField){
   Ext.apply(Ext.form.TextField.prototype, {
      minLengthText : "A mez艖 hossza minimum {0}",
      maxLengthText : "A mez艖 hossza maximum {0}",
      blankText     : "K枚telez艖 mez艖",
      regexText     : "",
      emptyText     : null
   });
}

if(Ext.form.NumberField){
   Ext.apply(Ext.form.NumberField.prototype, {
      minText : "A mez艖 minimum 茅rt茅ke {0} lehet",
      maxText : "A mez艖 maximum 茅rt茅ke {0} lehet",
      nanText : "{0} nem 茅rtelmezhet艖 sz谩mk茅nt"
   });
}

if(Ext.form.DateField){
   Ext.apply(Ext.form.DateField.prototype, {
      disabledDaysText  : "Letiltva",
      disabledDatesText : "Letiltva",
      minText           : "A d谩tum k茅s艖bbi kell legyen {0}-n谩l/n茅l",
      maxText           : "A d谩tum kor谩bbi kell legyen {0}-n谩l/n茅l",
      invalidText       : "{0} nem val贸di d谩tum - a mez艖 form谩tuma: {1}",
      format            : "y.m.d"
   });
}

if(Ext.form.ComboBox){
   Ext.apply(Ext.form.ComboBox.prototype, {
      loadingText       : "Bet枚lt茅s...",
      valueNotFoundText : undefined
   });
}

if(Ext.form.VTypes){
   Ext.apply(Ext.form.VTypes, {
      emailText    : 'A mez艖 tartalma e-mail c铆m lehet, form谩tum: "user@domain.com"',
      urlText      : 'A mez艖 tartalma webc铆m lehet, form谩tum: "http:/'+'/www.domain.com"',
      alphaText    : 'A mez艖 csak bet疟ket (a-z) 茅s al谩h煤z谩s (_) karaktert tartalmazhat.',
      alphanumText : 'A mez艖 csak bet疟ket (a-z), sz谩mokat (0-9) 茅s al谩h煤z谩s (_) karaktert tartalmazhat'
   });
}

if(Ext.grid.GridView){
   Ext.apply(Ext.grid.GridView.prototype, {
      sortAscText  : "N枚vekv艖 rendez茅s",
      sortDescText : "Cs枚kken艖 rendez茅s",
      lockText     : "Oszlop lez谩r谩s",
      unlockText   : "Oszlop felenged茅s",
      columnsText  : "Oszlopok"
   });
}

if(Ext.grid.PropertyColumnModel){
   Ext.apply(Ext.grid.PropertyColumnModel.prototype, {
      nameText   : "N茅v",
      valueText  : "脡rt茅k",
      dateFormat : "Y m j"
   });
}

if(Ext.SplitLayoutRegion){
   Ext.apply(Ext.SplitLayoutRegion.prototype, {
      splitTip            : "H煤z谩s: 谩tm茅retez茅s",
      collapsibleSplitTip : "H煤z谩s: 谩tm茅retez茅s, duplaklikk: elt眉ntet茅s."
   });
}


