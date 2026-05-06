var arrayStore = new Array(); 
var fileNameSim = "低保标准信息导出";
var sheetNameSim ="低保标准信息导出";
var querySQLSim = "";

function getCivilStandard(){
	getStandard(getCivilStandardSucc,null)
}
function getCivilStandardSucc(response){
	var hkc182=response.data.hkc182;
	document.all.hkc182_new.value=hkc182;
	query();
}

function query(){
	queryList();
}

function queryList(){
	
	var sql="select t.eaa021, (select trim(to_char(a.eaa023,'9999999999.99')) from aa02 a where a.eaa021 = t.eaa021 and a.eaa022 = '802') eaa023_cz "+
       		" from aa02 t where t.eaa022 = '802' group by t.eaa021 order by t.eaa021 desc";
//	sql=sql+filter;
//	odin.alert(sql);
	querySQLSim="select t.eaa021 启用年月, (select trim(to_char(a.eaa023,'9999999999.99')) from aa02 a where a.eaa021 = t.eaa021 and a.eaa022 = '802') 城镇居民人均支出 from aa02 t"+
			" where t.eaa022 = '802' group by t.eaa021 order by t.eaa021 desc";
	//alert(sql);
	odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});

}

function expPersonInfo(){
	var grid=Ext.getCmp("grid").store;
	if(grid==null||grid.length<=0){
		alert("没有可导出的数据！");
		return false;
	}		
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}

function save(){
	odin.getGridJsonData("grid");
	odin.submit(CapitaspendingForm,saveSucc,saveFail);
}

function saveSucc(response){
	alert("保存成功！");
	odin.reset();
}

function saveFail(response){
	odin.showErrorMessage(response); 
}

