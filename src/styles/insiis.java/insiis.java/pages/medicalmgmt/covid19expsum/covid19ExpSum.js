

var fileNameSim = "";
var sheetNameSim = "";
var querySQLSim = "";

var DCHZ="";// 导出汇总数据
var DCCW="";// 导出财务数据

function query(){
    var aae002 = document.all.aae002.value;
   	if(aae002==null||aae002==""){
		alert("请先输入清算期别");
		return;
	}
	var sql="select aae002,aaz107,aae044,aab304,ake039,ake049,eke045,aae013 from kc86 where aae002='"+aae002+"'";
	
	DCHZ = "select aae002 清算期别,aaz107 医疗机构本地代码,aae044 医疗机构名称,aab304 就医地点,ake039 职工医保统筹支付金额,ake049 居民医保统筹支付金额,eke045 民政救助支付金额,aae013 备注 from kc86 where aae002='"+aae002+"'";
	
	DCCW = "select rownum 序号,aaz107 编码,'1' 类型,ake039+ake049+eke045 金额 from kc86 where aae002='"+aae002+"'";
	
	var params = {};
	params.querySQL = sql;
	params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('grid', params);
}

function expExcelData(){
	fileNameSim = "汇总数据";
	sheetNameSim = "汇总数据";
	querySQLSim=  DCHZ;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}

function expExcelData1(){
	fileNameSim = "财务数据";
	sheetNameSim = "财务数据";
	querySQLSim=  DCCW;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}
	
//保存
function save(){
	if(document.all.aae002.value != null && document.all.aae002.value != ""){
		odin.submit(document.all.Covid19ExpSumForm,savesuccess,null);
	}
	else{
		alert("请输入清算期别");
	}
}

function savesuccess(){
	alert("生成数据成功");
	query();
}



