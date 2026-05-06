

var fileNameSim = "导出全部体检记录";
var sheetNameSim = "导出全部体检记录";
var querySQLSim = "";

var DCML="";// 导出体检记录

function checkRetrieAdminAudit(response){
	odin.ext.getCmp('kc77').store.removeAll();
	document.all.aac001.value = response.aac001; 
	document.all.eac001.value = response.eac001; 
    document.all.aac003.value = response.aac003; 
}

function onQuery(){
	getPageInfo();
}

function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
}

function doAae031(obj){
	doTime(obj);  
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.ake010beg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doAae031(obj){
	doTime(obj);  
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.aae031beg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function getPageInfo(){
	var ake010end = document.all.ake010end.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
	var ake010beg = document.all.ake010beg.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
	var ake007 = document.all.ake007.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
    var aac001 = document.all.aac001.value;
    var aaz107 = document.all.aaz107.value;
    var aae001 = document.all.aae001.value;
	var aae140 = document.all.aae140.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
	var aka077 = document.all.aka077.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
 	var sql="";
 	var sql1="";
 	var sql3;
  	var sql2 = " select a.aka077,b.eac001,b.aac003,b.aae135,a.aae140,c.aae044,c.akb020,a.akc194, " +
  			" a.ake007,a.aae052,a.aae019,a.akc190,a.aae001,a.aae013,a.aae011,a.aaz216,a.aaz285 " +
			" from kc77 a,ac01 b,kb01 c where a.aac001=b.aac001 and a.aaz107=c.aaz107 ";
	if(aac001!=null&&aac001!=""&&aac001!='null'){
		sql =sql+ " and b.aac001 ="+aac001;
 	} 
 	if(ake010beg.length>1){
 		sql =sql+ " and a.ake010>="+ake010beg;
 	} 
	if(ake010end.length>1){
		sql =sql+ " and a.ake010 <= "+ake010end;
	}
   	if(aaz107!=null&&aaz107!=""){
		sql =sql+ " and a.aaz107 ="+aaz107;
 	}
 	if(aae140!=null&&aae140!=""){
 		sql= sql +" and a.aae140 ='"+aae140+"'";
 	}
 	if(aae001!=null&&aae001!=""){
		sql =sql+ " and a.aae001 ="+aae001;
 	} 
	if(ake007.length>1){
		sql =sql+ " and a.ake007 >= "+ake007;
	}
 	if(aka077!=null&&aka077!=""){
 		sql= sql +" and a.aka077 ='"+aka077+"'";
 	}
	sql1="select '合计：' aka077,null eac001,null aac003,null aae135,null aae140,null aae044,null akb020,null akc194,null ake007, " +
		" null aae052,sum(aae019) aae019,null akc190,null aae001,null aae013,null aae011,null aaz216,null aaz285 " +
		" from ("+sql2+sql+") " +
		" union all " + sql2+sql+
		" order by akc194 desc,ake007 desc ";
	DCML=
		"select sbp_public.f_Get_Codeview('AKA077',a.aka077)		退费标志," +
		" b.eac001		社保编号 ," + 
		" b.aac003		姓名," + 
		" b.aae135   	身份证号," + 
		" c.aae044		体检医院," + 
		" c.akb020       医院编码," + 
		" a.akc194       结算时间," + 
		" a.ake007       体检日期," + 
		" sbp_public.f_Get_Codeview('AAE052',a.aae052)		体检标准," + 
		" a.aae019		体检费用," + 
		" a.akc190       体检号," + 
		" a.aae001		体检年度," + 
		" a.aae013       备注,"+
		" a.aae011		经办人," + 
		" a.aaz216		结算流水号," + 
		" a.aaz285		原结算流水号 " + 
		" from kc77 a,ac01 b,kb01 c where a.aac001=b.aac001 and a.aaz107=c.aaz107 " +sql +" order by a.akc194 desc,ake007 desc ";
 	var params = {};
	params.querySQL = sql1;
	params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('kc77', params);
}

function getInfo(record,index){
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
}

function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:55;dialogHeight:30");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
	}	
}

function expMyExcelML(){
	fileNameSim = "结算记录导出";
	sheetNameSim = "结算记录导出";
	fileNameSim = document.all.eac001.value+document.all.aac003.value+"导出全部体检记录";
	sheetNameSim =document.all.eac001.value+document.all.aac003.value+ "导出全部体检记录";
	querySQLSim=  DCML;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}

function copyAaz216(value, cellmeta, record, rowIndex, columnIndex, store){
	var row= rowIndex;
	var aaz216=record.data.aaz216;
	var jslsh =aaz216;
	if(aaz216==null){
		jslsh="";
	}
    return	"<a href='javascript:showAaz216("+aaz216+")'>"+jslsh+"</a>";
}

function showAaz216(aaz216){
	odin.alert(aaz216);
}

function copyAaz285(value, cellmeta, record, rowIndex, columnIndex, store){
	var row= rowIndex;
	var aaz285=record.data.aaz285;
	var yjslsh =aaz285;
	if(aaz285==null){
		yjslsh="";
	}
    return	"<a href='javascript:showAaz285("+aaz285+")'>"+yjslsh+"</a>";
}

function showAaz285(aaz285){
	odin.alert(aaz285);
}



