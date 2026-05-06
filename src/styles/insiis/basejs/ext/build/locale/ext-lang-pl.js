/**
 * Polish Translations
 * By vbert 17-April-2007
 * Encoding: utf-8
 */

Ext.UpdateManager.defaults.indicatorText = '<div class="loading-indicator">Wczytywanie danych...</div>';

if(Ext.View){
   Ext.View.prototype.emptyText = "";
}

if(Ext.grid.Grid){
   Ext.grid.Grid.prototype.ddText = "{0} wybrano wiersze(y)";
}

if(Ext.TabPanelItem){
   Ext.TabPanelItem.prototype.closeText = "Zamknij zak艂adk臋";
}

if(Ext.form.Field){
   Ext.form.Field.prototype.invalidText = "Warto艣膰 tego pola jest niew艂a艣ciwa";
}

if(Ext.LoadMask){
    Ext.LoadMask.prototype.msg = "Wczytywanie danych...";
}

Date.monthNames = [
    "Stycze艅",
    "Luty",
    "Marzec",
    "Kwiecie艅",
    "Maj",
    "Czerwiec",
    "Lipiec",
    "Sierpie艅",
    "Wrzesie艅",
    "Pa藕dziernik",
    "Listopad",
    "Grudzie艅"
];

Date.dayNames = [
    "Niedziela",
    "Poniedzia艂ek",
    "Wtorek",
    "艢roda",
    "Czwartek",
    "Pi膮tek",
    "Sobota"
];

if(Ext.MessageBox){
   Ext.MessageBox.buttonText = {
      ok     : "OK",
      cancel : "Anuluj",
      yes    : "Tak",
      no     : "Nie"
   };
}

if(Ext.util.Format){
   Ext.util.Format.date = function(v, format){
      if(!v) return "";
      if(!(v instanceof Date)) v = new Date(Date.parse(v));
      return v.dateFormat(format || "Y-m-d");
   };
}

if(Ext.DatePicker){
	Ext.apply(Ext.DatePicker.prototype, {
		startDay			: 1,
		todayText			: "Dzisiaj",
		minText				: "Data jest wcze艣niejsza od daty minimalnej",
		maxText				: "Data jest p贸藕niejsza od daty maksymalnej",
		disabledDaysText	: "",
		disabledDatesText	: "",
		monthNames			: Date.monthNames,
		dayNames			: Date.dayNames,
		nextText			: "Nast臋pny miesi膮c (Control+Strza艂kaWPrawo)",
		prevText			: "Poprzedni miesi膮c (Control+Strza艂kaWLewo)",
		monthYearText		: "Wybierz miesi膮c (Control+Up/Down aby zmieni膰 rok)",
		todayTip			: "{0} (Spacja)",
		format				: "Y-m-d"
	});
}

if(Ext.PagingToolbar){
	Ext.apply(Ext.PagingToolbar.prototype, {
		beforePageText	: "Strona",
		afterPageText	: "z {0}",
		firstText		: "Pierwsza strona",
	    prevText		: "Poprzednia strona",
		nextText		: "Nast臋pna strona",
	    lastText		: "Ostatnia strona",
		refreshText		: "Od艣wie偶",
	    displayMsg		: "Wy艣wietlono {0} - {1} z {2}",
		emptyMsg		: "Brak danych do wy艣wietlenia"
	});
}

if(Ext.form.TextField){
	Ext.apply(Ext.form.TextField.prototype, {
	    minLengthText	: "Minimalna ilo艣膰 znak贸w dla tego pola to {0}",
		maxLengthText	: "Maksymalna ilo艣膰 znak贸w dla tego pola to {0}",
	    blankText		: "To pole jest wymagane",
		regexText		: "",
	    emptyText		: null
	});
}

if(Ext.form.NumberField){
	Ext.apply(Ext.form.NumberField.prototype, {
	    minText	: "Minimalna warto艣膰 dla tego pola to {0}",
	    maxText	: "Maksymalna warto艣膰 dla tego pola to {0}",
		nanText	: "{0} to nie jest w艂a艣ciwa warto艣膰"
	});
}

if(Ext.form.DateField){
	Ext.apply(Ext.form.DateField.prototype, {
	    disabledDaysText	: "Wy艂膮czony",
	    disabledDatesText	: "Wy艂膮czony",
		minText				: "Data w tym polu musi by膰 p贸藕niejsza od {0}",
	    maxText				: "Data w tym polu musi by膰 wcze艣niejsza od {0}",
		invalidText			: "{0} to nie jest prawid艂owa data - prawid艂owy format daty {1}",
	    format				: "Y-m-d"
	});
}

if(Ext.form.ComboBox){
	Ext.apply(Ext.form.ComboBox.prototype, {
		loadingText       : "Wczytuj臋...",
		valueNotFoundText : undefined
	});
}

if(Ext.form.VTypes){
	Ext.apply(Ext.form.VTypes, {
	    emailText		: 'To pole wymaga podania adresu e-mail w formacie: "nazwa@domena.pl"',
	    urlText			: 'To pole wymaga podania adresu strony www w formacie: "http:/'+'/www.domena.pl"',
		alphaText		: 'To pole wymaga podania tylko liter i _',
		alphanumText	: 'To pole wymaga podania tylko liter, cyfr i _'
	});
}

if(Ext.grid.GridView){
	Ext.apply(Ext.grid.GridView.prototype, {
	    sortAscText		: "Sortuj rosn膮co",
	    sortDescText	: "Sortuj malej膮co",
		lockText		: "Zablokuj kolumn臋",
	    unlockText		: "Odblokuj kolumn臋",
		columnsText		: "Kolumny"
	});
}

if(Ext.grid.PropertyColumnModel){
	Ext.apply(Ext.grid.PropertyColumnModel.prototype, {
	    nameText	: "Nazwa",
	    valueText	: "Warto艣膰",
		dateFormat	: "Y-m-d"
	});
}

if(Ext.SplitLayoutRegion){
	Ext.apply(Ext.SplitLayoutRegion.prototype, {
	    splitTip			: "Przeci膮gnij aby zmieni膰 rozmiar.",
		collapsibleSplitTip	: "Przeci膮gnij aby zmieni膰 rozmiar. Kliknij dwukrotnie aby ukry膰."
	});
}


