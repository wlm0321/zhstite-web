/*
 * Japanese translation
 * By tyama
 * 04-08-2007, 05:49 AM
 */

Ext.UpdateManager.defaults.indicatorText = '<div class="loading-indicator">瑾伩杈笺伩涓?..</div>';

if(Ext.View){
  Ext.View.prototype.emptyText = "";
}

if(Ext.grid.Grid){
  Ext.grid.Grid.prototype.ddText = "{0} 琛岄伕鎶?;
}

if(Ext.TabPanelItem){
  Ext.TabPanelItem.prototype.closeText = "銇撱伄銈裤儢銈掗枆銇樸倠";
}

if(Ext.form.Field){
  Ext.form.Field.prototype.invalidText = "銉曘偅銉笺儷銉夈伄鍊ゃ亴涓嶆銇с仚銆?;
}

Date.monthNames = ['1鏈?, '2鏈?, '3鏈?, '4鏈?, '5鏈?, '6鏈?, '7鏈?, '8鏈?, '9鏈?, '10鏈?,'11鏈?,'12鏈?];

Date.dayNames = [
 "鏃?,
 "鏈?,
 "鐏?,
 "姘?,
 "鏈?,
 "閲?,
 "鍦?];

if(Ext.MessageBox){
  Ext.MessageBox.buttonText = {
    ok : "OK",
    cancel : "銈儯銉炽偦銉?,
    yes : "銇亜",
    no : "銇勩亜銇?
  };
}

if(Ext.util.Format){
  Ext.util.Format.date = function(v, format){
     if(!v) return "";
     if(!(v instanceof Date)) v = new Date(Date.parse(v));
     return v.dateFormat(format || "Y/m/d");
  };
}

if(Ext.DatePicker){
  Ext.apply(Ext.DatePicker.prototype, {
     todayText         : "浠婃棩",
     minText           : "閬告姙銇椼仧鏃ヤ粯銇渶灏忓€や互涓嬨仹銇欍€?,
     maxText           : "閬告姙銇椼仧鏃ヤ粯銇渶澶у€や互涓娿仹銇欍€?,
     disabledDaysText  : "",
     disabledDatesText : "",
     monthNames	       : Date.monthNames,
     dayNames	       : Date.dayNames,
     nextText          : '娆℃湀銇?(銈炽兂銉堛儹銉笺儷+鍙?',
     prevText          : '鍓嶆湀銇?(銈炽兂銉堛儹銉笺儷+宸?',
     monthYearText     : '鏈堥伕鎶?(銈炽兂銉堛儹銉笺儷+涓?涓嬨仹骞寸Щ鍕?',
     todayTip          : "{0} (銈广儦銉笺偣銈兗)",
     format            : "Y/m/d"
  });
}

if(Ext.PagingToolbar){
  Ext.apply(Ext.PagingToolbar.prototype, {
     beforePageText : "銉氥兗銈?,
     afterPageText  : "/ {0}",
     firstText      : "鏈€鍒濄伄銉氥兗銈?,
     prevText       : "鍓嶃伄銉氥兗銈?,
     nextText       : "娆°伄銉氥兗銈?,
     lastText       : "鏈€寰屻伄銉氥兗銈?,
     refreshText    : "鏇存柊",
     displayMsg     : "{2} 浠朵腑 {0} - {1} 銈掕〃绀?,
     emptyMsg       : '琛ㄧず銇欍倠銉囥兗銈裤亴銇傘倞銇俱仜銈撱€?
  });
}

if(Ext.form.TextField){
  Ext.apply(Ext.form.TextField.prototype, {
     minLengthText : "銇撱伄銉曘偅銉笺儷銉夈伄鏈€灏忓€ゃ伅 {0} 銇с仚銆?,
     maxLengthText : "銇撱伄銉曘偅銉笺儷銉夈伄鏈€澶у€ゃ伅 {0} 銇с仚銆?,
     blankText     : "蹇呴爤闋呯洰銇с仚銆?,
     regexText     : "",
     emptyText     : null
  });
}

if(Ext.form.NumberField){
  Ext.apply(Ext.form.NumberField.prototype, {
     minText : "銇撱伄銉曘偅銉笺儷銉夈伄鏈€灏忓€ゃ伅 {0} 銇с仚銆?,
     maxText : "銇撱伄銉曘偅銉笺儷銉夈伄鏈€澶у€ゃ伅 {0} 銇с仚銆?,
     nanText : "{0} 銇暟鍊ゃ仹銇亗銈娿伨銇涖倱銆?
  });
}

if(Ext.form.DateField){
  Ext.apply(Ext.form.DateField.prototype, {
     disabledDaysText  : "鐒″姽",
     disabledDatesText : "鐒″姽",
     minText           : "銇撱伄銉曘偅銉笺儷銉夈伄鏃ヤ粯銇€?{0} 浠ラ檷銇棩浠樸伀瑷畾銇椼仸銇忋仩銇曘亜銆?,
     maxText           : "銇撱伄銉曘偅銉笺儷銉夈伄鏃ヤ粯銇€?{0} 浠ュ墠銇棩浠樸伀瑷畾銇椼仸銇忋仩銇曘亜銆?,
     invalidText       : "{0} 銇枔閬曘仯銇熸棩浠樺叆鍔涖仹銇欍€?- 鍏ュ姏褰㈠紡銇€寋1}銆嶃仹銇欍€?,
     format            : "Y/m/d"
  });
}

if(Ext.form.ComboBox){
  Ext.apply(Ext.form.ComboBox.prototype, {
     loadingText       : "瑾伩杈笺伩涓?..",
     valueNotFoundText : undefined
  });
}

if(Ext.form.VTypes){
  Ext.apply(Ext.form.VTypes, {
     emailText    : '銉°兗銉偄銉夈儸銈广倰"user@domain.com"銇舰寮忋仹鍏ュ姏銇椼仸銇忋仩銇曘亜銆?,
     urlText      : 'URL銈?http:/'+'/www.domain.com"銇舰寮忋仹鍏ュ姏銇椼仸銇忋仩銇曘亜銆?,
     alphaText    : '鍗婅鑻卞瓧銇?_"銇伩銇с仚銆?,
     alphanumText : '鍗婅鑻辨暟銇?_"銇伩銇с仚銆?
  });
}

if(Ext.grid.GridView){
  Ext.apply(Ext.grid.GridView.prototype, {
     sortAscText  : "鏄囬爢",
     sortDescText : "闄嶉爢",
     lockText     : "銈儵銉犮儹銉冦偗",
     unlockText   : "銈儵銉犮儹銉冦偗瑙ｉ櫎",
     columnsText  : "Columns"
  });
}

if(Ext.grid.PropertyColumnModel){
  Ext.apply(Ext.grid.PropertyColumnModel.prototype, {
     nameText   : "鍚嶇О",
     valueText  : "鍊?,
     dateFormat : "Y/m/d"
  });
}

if(Ext.SplitLayoutRegion){
  Ext.apply(Ext.SplitLayoutRegion.prototype, {
     splitTip            : "銉夈儵銉冦偘銇欍倠銇ㄣ儶銈点偆銈恒仹銇嶃伨銇欍€?,
     collapsibleSplitTip : "銉夈儵銉冦偘銇с儶銈点偆銈恒€?銉€銉栥儷銈儶銉冦偗銇ч殸銇欍€?
  });
}


