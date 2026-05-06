/**
 * List compiled by mystix on the extjs.com forums.
 * Thank you Mystix!
 */
 
 /*  Slovak Translation by Michal Thomka
  *  14 April 2007
  */

Ext.UpdateManager.defaults.indicatorText = '<div class="loading-indicator">Nahr谩vam...</div>';

if(Ext.View){
   Ext.View.prototype.emptyText = "";
}

if(Ext.grid.Grid){
   Ext.grid.Grid.prototype.ddText = "{0} ozna猫en媒ch riadkov";
}

if(Ext.TabPanelItem){
   Ext.TabPanelItem.prototype.closeText = "Zavrie聺 t煤to z谩lo聻ku";
}

if(Ext.form.Field){
   Ext.form.Field.prototype.invalidText = "Hodnota v tomto poli je nespr谩vna";
}

Date.monthNames = [
   "Janu谩r",
   "Febru谩r",
   "Marec",
   "Apr铆l",
   "M谩j",
   "J煤n",
   "J煤l",
   "August",
   "September",
   "Okt贸ber",
   "November",
   "December"
];

Date.dayNames = [
   "Nede鸥a",
   "Pondelok",
   "Utorok",
   "Streda",
   "聤tvrtok",
   "Piatok",
   "Sobota"
];

if(Ext.MessageBox){
   Ext.MessageBox.buttonText = {
      ok     : "OK",
      cancel : "Zru職i聺",
      yes    : "脕no",
      no     : "Nie"
   };
}

if(Ext.util.Format){
   Ext.util.Format.date = function(v, format){
      if(!v) return "";
      if(!(v instanceof Date)) v = new Date(Date.parse(v));
      return v.dateFormat(format || "m/d/R");
   };
}


if(Ext.DatePicker){
   Ext.apply(Ext.DatePicker.prototype, {
      todayText         : "Dnes",
      minText           : "Tento d谩tum je men職铆 ako minim谩lny mo聻n媒 d谩tum",
      maxText           : "Tento d谩tum je v盲猫職铆 ako maxim谩lny mo聻n媒 d谩tum",
      disabledDaysText  : "",
      disabledDatesText : "",
      monthNames        : Date.monthNames,
      dayNames          : Date.dayNames,
      nextText          : '脧al職铆 Mesiac (Control+Doprava)',
      prevText          : 'Predch. Mesiac (Control+Do鸥ava)',
      monthYearText     : 'Vyberte Mesiac (Control+Hore/Dole pre posun rokov)',
      todayTip          : "{0} (Medzern铆k)",
      format            : "m/d/r"
   });
}


if(Ext.PagingToolbar){
   Ext.apply(Ext.PagingToolbar.prototype, {
      beforePageText : "Strana",
      afterPageText  : "z {0}",
      firstText      : "Prv谩 Strana",
      prevText       : "Predch. Strana",
      nextText       : "脧al職ia Strana",
      lastText       : "Posledn谩 strana",
      refreshText    : "Obnovi聺",
      displayMsg     : "Zobrazujem {0} - {1} z {2}",
      emptyMsg       : '聨iadne d谩ta'
   });
}


if(Ext.form.TextField){
   Ext.apply(Ext.form.TextField.prototype, {
      minLengthText : "Minim谩lna d氓聻ka pre toto pole je {0}",
      maxLengthText : "Maxim谩lna d氓聻ka pre toto pole je {0}",
      blankText     : "Toto pole je povinn茅",
      regexText     : "",
      emptyText     : null
   });
}

if(Ext.form.NumberField){
   Ext.apply(Ext.form.NumberField.prototype, {
      minText : "Minim谩lna hodnota pre toto pole je {0}",
      maxText : "Maxim谩lna hodnota pre toto pole je {0}",
      nanText : "{0} je nespr谩vne 猫铆slo"
   });
}

if(Ext.form.DateField){
   Ext.apply(Ext.form.DateField.prototype, {
      disabledDaysText  : "Zablokovan茅",
      disabledDatesText : "Zablokovan茅",
      minText           : "D谩tum v tomto poli mus铆 by聺 a聻 po {0}",
      maxText           : "D谩tum v tomto poli mus铆 by聺 pred {0}",
      invalidText       : "{0} nie je spr谩vny d谩tum - mus铆 by聺 vo form谩te {1}",
      format            : "m/d/r"
   });
}

if(Ext.form.ComboBox){
   Ext.apply(Ext.form.ComboBox.prototype, {
      loadingText       : "Nahr谩vam...",
      valueNotFoundText : undefined
   });
}

if(Ext.form.VTypes){
   Ext.apply(Ext.form.VTypes, {
      emailText    : 'Toto pole mus铆 by聺 e-mailov谩 adresa vo form谩te "user@domain.com"',
      urlText      : 'Toto pole mus铆 by聺 URL vo form谩te "http:/'+'/www.domain.com"',
      alphaText    : 'Toto po鸥e mo聻e obsahova聺 iba p铆smen谩 a znak _',
      alphanumText : 'Toto po鸥e mo聻e obsahova聺 iba p铆smen谩,猫铆sla a znak _'
   });
}

if(Ext.grid.GridView){
   Ext.apply(Ext.grid.GridView.prototype, {
      sortAscText  : "Zoradi聺 vzostupne",
      sortDescText : "Zoradi聺 zostupne",
      lockText     : "Zamkn煤聺 st氓pec",
      unlockText   : "Odomkn煤聺 st鸥pec",
      columnsText  : "St氓pce"
   });
}

if(Ext.grid.PropertyColumnModel){
   Ext.apply(Ext.grid.PropertyColumnModel.prototype, {
      nameText   : "N谩zov",
      valueText  : "Hodnota",
      dateFormat : "m/j/Y"
   });
}

if(Ext.SplitLayoutRegion){
   Ext.apply(Ext.SplitLayoutRegion.prototype, {
      splitTip            : "Potiahnite pre zmenu rozmeru",
      collapsibleSplitTip : "Potiahnite pre zmenu rozmeru. Dvojklikom schov谩te."
   });
}


