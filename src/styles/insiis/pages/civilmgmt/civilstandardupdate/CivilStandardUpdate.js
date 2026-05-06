var arrayStore = new Array(); 
var fileNameSim = "低保标准信息导出";
var sheetNameSim ="低保标准信息导出";
var querySQLSim = "";

function getCivilStandard(){
	getStandard(getCivilStandardSucc,null)
}
function getCivilStandardSucc(response){
	var hkc182=response.data.hkc182;
	var hkc183=response.data.hkc183;
	document.all.hkc182_new.value=hkc182;
	document.all.hkc183_new.value=hkc183;
	query();
}

function query(){
	queryList();
}

function queryList(){
	
	var sql="select t.eaa021, (select trim(to_char(a.eaa023,'9999999999.99')) from aa02 a where a.eaa021 = t.eaa021 and a.eaa022 = '801') eaa023_cz,"+
       		" (select trim(to_char(a.eaa023,'9999999999.99')) from aa02 a where a.eaa021 = t.eaa021 and a.eaa022 = '800') eaa023_nc from aa02 t"+
			" where t.eaa022 in ('800', '801') group by t.eaa021 order by t.eaa021 desc";
//	sql=sql+filter;
//	odin.alert(sql);
	querySQLSim="select t.eaa021 启用年月, (select trim(to_char(a.eaa023,'9999999999.99')) from aa02 a where a.eaa021 = t.eaa021 and a.eaa022 = '801') 城镇标准,"+
       		" (select trim(to_char(a.eaa023,'9999999999.99')) from aa02 a where a.eaa021 = t.eaa021 and a.eaa022 = '800') 农村标准 from aa02 t"+
			" where t.eaa022 in ('800', '801') group by t.eaa021 order by t.eaa021 desc";
	//alert(sql);
	odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});

}

function chk_hkc182_set(){
	var hkc182=document.all.hkc182_new.value;
	var hkc183=document.all.hkc183_new.value;
	var hkc182_set=document.all.hkc182_set.value;
	var hkc183_set=document.all.hkc183_set.value;
	if(hkc182_set!=null&&hkc182_set!=""&&Number(hkc182_set)<Number(hkc182)){
		if(!confirm("新城镇标准["+hkc182_set+"]低于原城镇标准["+hkc182+"]！是否确定?")){
			document.all.hkc182_set.value="";
		}
	}
}

function chk_hkc183_set(){
	var hkc182=document.all.hkc182_new.value;
	var hkc183=document.all.hkc183_new.value;
	var hkc182_set=document.all.hkc182_set.value;
	var hkc183_set=document.all.hkc183_set.value;
	if(hkc183_set!=null&&hkc183_set!=""&&Number(hkc183_set)<Number(hkc183)){
		if(!confirm("新农村标准["+hkc183_set+"]低于原农村标准["+hkc183+"]！是否确定?")){
			document.all.hkc183_set.value="";
		}
	}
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
	odin.submit(CivilStandardUpdateForm,saveSucc,saveFail);
}

function saveSucc(response){
	alert("保存成功！");
	odin.reset();
}

function saveFail(response){
	odin.showErrorMessage(response);
}

