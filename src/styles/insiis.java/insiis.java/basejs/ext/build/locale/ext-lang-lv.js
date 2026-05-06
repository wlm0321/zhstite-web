/**
 * Latvian Translations
 * By salix 17 April 2007
 */

Ext.UpdateManager.defaults.indicatorText = '<div class="loading-indicator">Notiek iel膩de...</div>';

if(Ext.View){
   Ext.View.prototype.emptyText = "";
}

if(Ext.grid.Grid){
   Ext.grid.Grid.prototype.ddText = "{0} iez墨m膿tu rindu";
}

if(Ext.TabPanelItem){
   Ext.TabPanelItem.prototype.closeText = "Aizver 拧o z墨mni";
}

if(Ext.form.Field){
   Ext.form.Field.prototype.invalidText = "V膿rt墨ba 拧aj膩 lauk膩 nav pareiza";
}

if(Ext.LoadMask){
    Ext.LoadMask.prototype.msg = "Iel膩d膿...";
}

Date.monthNames = [
   "Janv膩ris",
   "Febru膩ris",
   "Marts",
   "Apr墨lis",
   "Maijs",
   "J奴nijs",
   "J奴lijs",
   "Augusts",
   "Septembris",
   "Oktobris",
   "Novembris",
   "Decembris"
];

Date.dayNames = [
   "Sv膿tdiena",
   "Pirmdiena",
   "Otrdiena",
   "Tre拧diena",
   "Ceturtdiena",
   "Piektdiena",
   "Sestdiena"
];

if(Ext.MessageBox){
   Ext.MessageBox.buttonText = {
      ok     : "Labi",
      cancel : "Atcelt",
      yes    : "J膩",
      no     : "N膿"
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
      todayText         : "艩odiena",
      minText           : "Nor膩d墨tais datums ir maz膩ks par minim膩lo datumu",
      maxText           : "Nor膩d墨tais datums ir liel膩ks par maksim膩lo datumu",
      disabledDaysText  : "",
      disabledDatesText : "",
      monthNames	: Date.monthNames,
      dayNames		: Date.dayNames,
      nextText          : 'N膩kamais m膿nesis (Control+pa labi)',
      prevText          : 'Iepriek拧膿jais m膿nesis (Control+pa kreisi)',
      monthYearText     : 'M膿ne拧a izv膿le (Control+uz aug拧u/uz leju lai p膩rsl膿gtu gadus)',
      todayTip          : "{0} (Tuk拧umz墨me)",
      format            : "d.m.Y",
      startDay          : 1
   });
}

if(Ext.PagingToolbar){
   Ext.apply(Ext.PagingToolbar.prototype, {
      beforePageText : "Lapa",
      afterPageText  : "no {0}",
      firstText      : "Pirm膩 lapa",
      prevText       : "iepriek拧膿j膩 lapa",
      nextText       : "N膩kam膩 lapa",
      lastText       : "P膿d膿j膩 lapa",
      refreshText    : "Atsvaidzin膩t",
      displayMsg     : "R膩da no {0} l墨dz {1} ierakstiem, kop膩 {2}",
      emptyMsg       : 'Nav datu, ko par膩d墨t'
   });
}

if(Ext.form.TextField){
   Ext.apply(Ext.form.TextField.prototype, {
      minLengthText : "Minim膩lais garums 拧im laukam ir {0}",
      maxLengthText : "Maksim膩lais garums 拧im laukam ir {0}",
      blankText     : "艩is ir oblig膩ts lauks",
      regexText     : "",
      emptyText     : null
   });
}

if(Ext.form.NumberField){
   Ext.apply(Ext.form.NumberField.prototype, {
      minText : "Minim膩lais garums 拧im laukam ir  {0}",
      maxText : "Maksim膩lais garums 拧im laukam ir  {0}",
      nanText : "{0} nav pareizs skaitlis"
   });
}

if(Ext.form.DateField){
   Ext.apply(Ext.form.DateField.prototype, {
      disabledDaysText  : "Atsp膿jots",
      disabledDatesText : "Atsp膿jots",
      minText           : "Datumam 拧aj膩 lauk膩 j膩b奴t liel膩kam k膩 {0}",
      maxText           : "Datumam 拧aj膩 lauk膩 j膩b奴t maz膩kam k膩 {0}",
      invalidText       : "{0} nav pareizs datums - tam j膩b奴t 拧膩d膩 form膩t膩: {1}",
      format            : "d.m.Y"
   });
}

if(Ext.form.ComboBox){
   Ext.apply(Ext.form.ComboBox.prototype, {
      loadingText       : "Iel膩d膿...",
      valueNotFoundText : undefined
   });
}

if(Ext.form.VTypes){
   Ext.apply(Ext.form.VTypes, {
      emailText    : '艩aj膩 lauk膩 j膩ieraksta e-pasta adrese form膩t膩 "lietot膩s@dom膿ns.lv"',
      urlText      : '艩aj膩 lauk膩 j膩ieraksta URL form膩t膩 "http:/'+'/www.dom膿ns.lv"',
      alphaText    : '艩is lauks dr墨kst satur膿t tikai burtus un _ z墨mi',
      alphanumText : '艩is lauks dr墨kst satur膿t tikai burtus, ciparus un _ z墨mi'
   });
}

if(Ext.grid.GridView){
   Ext.apply(Ext.grid.GridView.prototype, {
      sortAscText  : "K膩rtot pieaugo拧膩 sec墨b膩",
      sortDescText : "K膩rtot dilsto拧膩 sec墨b膩",
      lockText     : "Nosl膿gt kolonnu",
      unlockText   : "Atsl膿gt kolonnu",
      columnsText  : "Kolonnas"
   });
}

if(Ext.grid.PropertyColumnModel){
   Ext.apply(Ext.grid.PropertyColumnModel.prototype, {
      nameText   : "Nosaukums",
      valueText  : "V膿rt墨ba",
      dateFormat : "j.m.Y"
   });
}

if(Ext.SplitLayoutRegion){
   Ext.apply(Ext.SplitLayoutRegion.prototype, {
      splitTip            : "Velc, lai main墨tu izm膿ru.",
      collapsibleSplitTip : "Velc, lai main墨tu izm膿ru. Dubultklik拧姆is nosl膿pj apgabalu."
   });
}

