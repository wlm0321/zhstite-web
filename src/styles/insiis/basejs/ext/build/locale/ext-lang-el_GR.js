/**
 * Greek translation
 * By thesilentman (utf8 encoding)
 * 06 May 2007
 */

Ext.UpdateManager.defaults.indicatorText = '<div class="loading-indicator">螠蔚蟿伪蠁蠈蟻蟿蠅蟽畏 未蔚未慰渭苇谓蠅谓...</div>';

if(Ext.View){
   Ext.View.prototype.emptyText = "";
}

if(Ext.grid.Grid){
   Ext.grid.Grid.prototype.ddText = "{0} 螘蟺喂位蔚纬渭苇谓蔚蟼 蟽蔚喂蟻苇蟼";
}

if(Ext.TabPanelItem){
   Ext.TabPanelItem.prototype.closeText = "螝位蔚委蟽蟿蔚 蟿慰 tab";
}

if(Ext.form.Field){
   Ext.form.Field.prototype.invalidText = "韦慰 蟺蔚蟻喂蔚蠂蠈渭蔚谓慰 蟿慰蠀 蟺蔚未委慰蠀 未蔚谓 蔚委谓伪喂 伪蟺慰未蔚魏蟿蠈";
}

if(Ext.LoadMask){
    Ext.LoadMask.prototype.msg = "螠蔚蟿伪蠁蠈蟻蟿蠅蟽畏 未蔚未慰渭苇谓蠅谓...";
}

Date.monthNames = [
   "螜伪谓慰蠀维蟻喂慰蟼",
   "桅蔚尾蟻慰蠀维蟻喂慰蟼",
   "螠维蟻蟿喂慰蟼",
   "螒蟺蟻委位喂慰蟼",
   "螠维喂慰蟼",
   "螜慰蠉谓喂慰蟼",
   "螜慰蠉位喂慰蟼",
   "螒蠉纬慰蠀蟽蟿慰蟼",
   "危蔚蟺蟿苇渭尾蟻喂慰蟼",
   "螣魏蟿蠋尾蟻喂慰蟼",
   "螡慰苇渭尾蟻喂慰蟼",
   "螖蔚魏苇渭尾蟻喂慰蟼"
];

Date.dayNames = [
   "螝蠀蟻喂伪魏萎",
   "螖蔚蠀蟿苇蟻伪",
   "韦蟻委蟿畏",
   "韦蔚蟿维蟻蟿畏",
   "螤苇渭蟺蟿畏",
   "螤伪蟻伪蟽魏蔚蠀萎",
   "危维尾尾伪蟿慰"
];

if(Ext.MessageBox){
   Ext.MessageBox.buttonText = {
      ok     : "OK",
      cancel : "螁魏蠀蟻慰",
      yes    : "螡伪喂",
      no     : "螌蠂喂"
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
      todayText         : "危萎渭蔚蟻伪",
      minText           : "螚 螚渭蔚蟻慰渭畏谓委伪 蔚委谓伪喂 蟺蟻慰畏纬慰蠉渭蔚谓畏 伪蟺蠈 蟿畏谓 蟺伪位伪喂蠈蟿蔚蟻畏 伪蟺慰未蔚魏蟿萎",
      maxText           : "螚 螚渭蔚蟻慰渭畏谓委伪 蔚委谓伪喂 渭蔚蟿伪纬蔚谓苇蟽蟿蔚蟻畏 伪蟺蠈 蟿畏谓 谓蔚蠈蟿蔚蟻畏 伪蟺慰未蔚魏蟿萎",
      disabledDaysText  : "",
      disabledDatesText : "",
      monthNames	: Date.monthNames,
      dayNames		: Date.dayNames,
      nextText          : '螘蟺蠈渭蔚谓慰蟼 螠萎谓伪蟼 (Control+螖蔚尉委 螔苇位慰蟼)',
      prevText          : '螤蟻慰畏纬慰蠉渭蔚谓慰蟼 螠萎谓伪蟼 (Control + 螒蟻喂蟽蟿蔚蟻蠈 螔苇位慰蟼)',
      monthYearText     : '螘蟺喂位慰纬萎 螠畏谓蠈蟼 (Control + 螘蟺维谓蠅/螝维蟿蠅 螔苇位慰蟼 纬喂伪 渭蔚蟿伪尾慰位萎 蔚蟿蠋谓)',
      todayTip          : "{0} (螤螞萎魏蟿蟻慰 螖喂伪蟽蟿萎渭伪蟿慰蟼)",
      format            : "d/m/y"
   });
}

if(Ext.PagingToolbar){
   Ext.apply(Ext.PagingToolbar.prototype, {
      beforePageText : "危蔚位委未伪",
      afterPageText  : "伪蟺蠈 {0}",
      firstText      : "螤蟻蠋蟿畏 危蔚位委未伪",
      prevText       : "螤蟻慰畏纬慰蠉渭蔚谓畏 危蔚位委未伪",
      nextText       : "螘蟺蠈渭蔚谓畏 危蔚位委未伪",
      lastText       : "韦蔚位蔚蠀蟿伪委伪 危蔚位委未伪",
      refreshText    : "螒谓伪谓苇蠅蟽畏",
      displayMsg     : "螘渭蠁维谓喂蟽畏 {0} - {1} 伪蟺蠈 {2}",
      emptyMsg       : '螖蔚谓 蠀蟺维蟻蠂慰蠀谓 未蔚未慰渭苇谓伪'
   });
}

if(Ext.form.TextField){
   Ext.apply(Ext.form.TextField.prototype, {
      minLengthText : "韦慰 渭喂魏蟻蠈蟿蔚蟻慰 伪蟺慰未蔚魏蟿蠈 渭萎魏慰蟼 纬喂伪 蟿慰 蟺蔚未委慰 蔚委谓伪喂 {0}",
      maxLengthText : "韦慰 渭蔚纬伪位蠉蟿蔚蟻慰 伪蟺慰未蔚魏蟿蠈 渭萎魏慰蟼 纬喂伪 蟿慰 蟺蔚未委慰 蔚委谓伪喂 {0}",
      blankText     : "韦慰 蟺蔚未委慰 苇喂谓伪喂 蠀蟺慰蠂蟻蔚蠅蟿喂魏蠈",
      regexText     : "",
      emptyText     : null
   });
}

if(Ext.form.NumberField){
   Ext.apply(Ext.form.NumberField.prototype, {
      minText : "螚 渭喂魏蟻蠈蟿蔚蟻畏 蟿喂渭萎 蟿慰蠀 蟺蔚未委慰蠀 蔚委谓伪喂 {0}",
      maxText : "螚 渭蔚纬伪位蠉蟿蔚蟻畏 蟿喂渭萎 蟿慰蠀 蟺蔚未委慰蠀 蔚委谓伪喂 {0}",
      nanText : "{0} 未蔚谓 蔚委谓伪喂 伪蟺慰未蔚魏蟿蠈蟼 伪蟻喂胃渭蠈蟼"
   });
}

if(Ext.form.DateField){
   Ext.apply(Ext.form.DateField.prototype, {
      disabledDaysText  : "螒谓蔚谓蔚蟻纬蠈",
      disabledDatesText : "螒谓蔚谓蔚蟻纬蠈",
      minText           : "螚 畏渭蔚蟻慰渭畏谓委伪 伪蠀蟿慰蠉 蟿慰蠀 蟺蔚未委慰蠀 蟺蟻苇蟺蔚喂 谓伪 蔚委谓伪喂 渭蔚蟿维 蟿畏 {0}",
      maxText           : "螚 畏渭蔚蟻慰渭畏谓委伪 伪蠀蟿慰蠉 蟿慰蠀 蟺蔚未委慰蠀 蟺蟻苇蟺蔚喂 谓伪 蔚委谓伪喂 蟺蟻喂谓 蟿畏蟼 {0}",
      invalidText       : "{0} 未蔚谓 蔚委谓伪喂 苇纬魏蠀蟻畏 畏渭蔚蟻慰渭畏谓委伪 - 蟺蟻苇蟺蔚喂 谓伪 蔚委谓伪喂 蟽蟿畏 渭慰蟻蠁萎 {1}",
      format            : "d/m/y"
   });
}

if(Ext.form.ComboBox){
   Ext.apply(Ext.form.ComboBox.prototype, {
      loadingText       : "螠蔚蟿伪蠁蠈蟻蟿蠅蟽畏 未蔚未慰渭苇谓蠅谓...",
      valueNotFoundText : undefined
   });
}

if(Ext.form.VTypes){
   Ext.apply(Ext.form.VTypes, {
      emailText    : '韦慰 蟺蔚未委慰 未苇蠂蔚蟿伪喂 渭蠈谓慰 未喂蔚蠀胃蠉谓蟽蔚喂蟼 Email 蟽蔚 渭慰蟻蠁萎 "user@domain.com"',
      urlText      : '韦慰 蟺蔚未委慰 未苇蠂蔚蟿伪喂 渭蠈谓慰 URL 蟽蔚 渭慰蟻蠁萎 "http:/'+'/www.domain.com"',
      alphaText    : '韦慰 蟺蔚未委慰 未苇蠂蔚蟿伪喂 渭蠈谓慰 蠂伪蟻伪魏蟿萎蟻蔚蟼 魏伪喂 _',
      alphanumText : '韦慰 蟺蔚未委慰 未苇蠂蔚蟿伪喂 渭蠈谓慰 蠂伪蟻伪魏蟿萎蟻蔚蟼, 伪蟻喂胃渭慰蠉蟼 魏伪喂 _'
   });
}

if(Ext.grid.GridView){
   Ext.apply(Ext.grid.GridView.prototype, {
      sortAscText  : "螒蠉尉慰蠀蟽伪 蟿伪尉喂谓蠈渭畏蟽畏",
      sortDescText : "桅胃委谓慰蠀蟽伪 蟿伪尉喂谓蠈渭畏蟽畏",
      lockText     : "螝位蔚委未蠅渭伪 蟽蟿萎位畏蟼",
      unlockText   : "螢蔚魏位蔚委未蠅渭伪 蟽蟿萎位畏蟼",
      columnsText  : "危蟿萎位蔚蟼"
   });
}

if(Ext.grid.PropertyColumnModel){
   Ext.apply(Ext.grid.PropertyColumnModel.prototype, {
      nameText   : "螌谓慰渭伪",
      valueText  : "螤蔚蟻喂蔚蠂蠈渭蔚谓慰",
      dateFormat : "m/d/Y"
   });
}

if(Ext.SplitLayoutRegion){
   Ext.apply(Ext.SplitLayoutRegion.prototype, {
      splitTip            : "韦蟻伪尾萎尉蟿蔚 纬喂伪 伪位位伪纬萎 渭蔚纬苇胃慰蠀蟼.",
      collapsibleSplitTip : "韦蟻伪尾萎尉蟿蔚 纬喂伪 伪位位伪纬萎 渭蔚纬苇胃慰蠀蟼. 螖喂蟺位蠈 魏位喂魏 纬喂伪 伪蟺蠈魏蟻蠀蠄畏."
   });
}


