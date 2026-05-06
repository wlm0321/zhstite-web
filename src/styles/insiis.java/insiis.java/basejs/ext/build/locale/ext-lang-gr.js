/**
 * Greek Translations by Vagelis
 * 03-June-2007
 */

Ext.UpdateManager.defaults.indicatorText = '<div class="loading-indicator">贮耵?..</div>';

if(Ext.View){
   Ext.View.prototype.emptyText = "";
}

if(Ext.grid.Grid){
   Ext.grid.Grid.prototype.ddText = "{0} 屦殡邈燧礴(弪) 泷犰燹(蒡)";
}

if(Ext.TabPanelItem){
   Ext.TabPanelItem.prototype.closeText = "孰暹篝?狨艮 翮?赆耵蓦?;
}

if(Ext.form.Field){
   Ext.form.Field.prototype.invalidText = "?糸燹 篝?疱溥?溴?暹磲?葶牾耒";
}

if(Ext.LoadMask){
    Ext.LoadMask.prototype.msg = "贮耵?..";
}

Date.monthNames = [
   "舍盹踯耖矧",
   "皱怦秕荞轱?,
   "誊耵轱?,
   "琉襁腴矧",
   "誊轱?,
   "娠轱?,
   "娠轱?,
   "笼泔躞麸?,
   "渝痿蒽怦轱?,
   "详酤怦轱?,
   "惋蒽怦轱?,
   "腻贻焘耖矧"
];

Date.dayNames = [
   "术耖彡?,
   "腻豸蓠?,
   "择唪?,
   "藻糗耵?,
   "休祓翮",
   "嗅襻箨艴?,
   "榆忖狒?
];

if(Ext.MessageBox){
   Ext.MessageBox.buttonText = {
      ok     : "彭糗铄?,
      cancel : "陵?,
      yes    : "歪?,
      no     : "槛?
   };
}

if(Ext.util.Format){
   Ext.util.Format.date = function(v, format){
      if(!v) return "";
      if(!(v instanceof Date)) v = new Date(Date.parse(v));
      return v.dateFormat(format || "???);
   };
}

if(Ext.DatePicker){
   Ext.apply(Ext.DatePicker.prototype, {
      todayText         : "愚戾襻",
      minText           : "?珈羼镬珥哚 狨艮 暹磲?瘃轫 翮?扉犟羼?珈羼镬珥哚",
      maxText           : "?珈羼镬珥哚 狨艮 暹磲?戾糗 翮?戾汜臊翦耒 珈羼镬珥哚",
      disabledDaysText  : "",
      disabledDatesText : "",
      monthNames	: Date.monthNames,
      dayNames		: Date.dayNames,
      nextText          : '硼屙矧 剔磲?(Control+Right)',
      prevText          : '旭镧泔屙矧 剔磲?(Control+Left)',
      monthYearText     : '硼殡蓊翦 剔磲 (Control+Up/Down 汩?戾翎赀礴箸 篝?蒴?',
      todayTip          : "{0} (Spacebar)",
      format            : "???
   });
}

if(Ext.PagingToolbar){
   Ext.apply(Ext.PagingToolbar.prototype, {
      beforePageText : "渝脒溽",
      afterPageText  : "狃?{0}",
      firstText      : "旭?箦脒溽",
      prevText       : "旭镧泔屙?箦脒溽",
      nextText       : "硼屙?箦脒溽",
      lastText       : "藻脲豸徇?箦脒溽",
      refreshText    : "另犴甍箸",
      displayMsg     : "澎鲕黹箸 {0} - {1} 狃?{2}",
      emptyMsg       : '腻?怦蓁珀犴 邈泷狯蒡 汩?屐鲕黹箸'
   });
}

if(Ext.form.TextField){
   Ext.apply(Ext.form.TextField.prototype, {
      minLengthText : "燥 咫荀轶麸 燧沐栾?汩?狨酎 麸 疱溥?暹磲?{0}",
      maxLengthText : "燥 燧汩篝?燧沐栾?汩?狨酎 麸 疱溥?暹磲?{0}",
      blankText     : "燥 疱溥?狨酎 暹磲?躔秣皴镪?,
      regexText     : "",
      emptyText     : null
   });
}

if(Ext.form.NumberField){
   Ext.apply(Ext.form.NumberField.prototype, {
      minText : "?咫荀轶翮 糸燹 汩?狨酎 麸 疱溥?暹磲?{0}",
      maxText : "?燧汩篝?糸燹 汩?狨酎 麸 疱溥?暹磲?{0}",
      nanText : "{0} 溴?暹磲?葶牾耧?狁殍禳?
   });
}

if(Ext.form.DateField){
   Ext.apply(Ext.form.DateField.prototype, {
      disabledDaysText  : "琉屙羼泔痫殓燧盹",
      disabledDatesText : "琉屙羼泔痫殓燧盹",
      minText           : "?珈羼镬珥哚 ? 狨酎 麸 疱溥?瘃蒺彘 磲 暹磲?戾糗 狃?{0}",
      maxText           : "?珈羼镬珥哚 ? 狨酎 麸 疱溥?瘃蒺彘 磲 暹磲?瘃轫 狃?{0}",
      invalidText       : "{0} 溴?暹磲?葶牾耒 珈羼镬珥哚 - 瘃蒺彘 磲 暹磲?翮?祜聆掾 {1}",
      format            : "???
   });
}

if(Ext.form.ComboBox){
   Ext.apply(Ext.form.ComboBox.prototype, {
      loadingText       : "贮耵?..",
      valueNotFoundText : undefined
   });
}

if(Ext.form.VTypes){
   Ext.apply(Ext.form.VTypes, {
      emailText    : '刘酎 麸 疱溥?瘃蒺彘 磲 暹磲?e-mail address 翮?祜聆掾 "user@domain.com"',
      urlText      : '刘酎 麸 疱溥?瘃蒺彘 磲 暹磲?扉?溟妪桴眢?URL 翮?祜聆掾 "http:/'+'/www.domain.com"',
      alphaText    : '刘酎 麸 疱溥?瘃蒺彘 磲 疱耖蓣彘 泷莒灬翎 赆?_',
      alphanumText : '刘酎 麸 疱溥?瘃蒺彘 磲 疱耖蓣彘 泷莒灬翎, 狁殍祜 赆?_'
   });
}

if(Ext.grid.GridView){
   Ext.apply(Ext.grid.GridView.prototype, {
      sortAscText  : "笼铒躞?葬铋睃扃箸",
      sortDescText : "骤唔秕筢 葬铋睃扃箸",
      lockText     : "孰暹澌灬 篝揠珧",
      unlockText   : "五觌暹澌灬 篝揠珧",
      columnsText  : "郁揠弪"
   });
}

if(Ext.grid.PropertyColumnModel){
   Ext.apply(Ext.grid.PropertyColumnModel.prototype, {
      nameText   : "柬镬?,
      valueText  : "蚤燹",
      dateFormat : "???
   });
}

if(Ext.SplitLayoutRegion){
   Ext.apply(Ext.SplitLayoutRegion.prototype, {
      splitTip            : "育皴翦 汩?犭脶戕 戾爿栾躜.",
      collapsibleSplitTip : "育皴翦 汩?犭脶戕 戾爿栾躜. Double click 汩?狃聃."
   });
}


