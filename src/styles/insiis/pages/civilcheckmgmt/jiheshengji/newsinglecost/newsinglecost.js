var fileNameSim = "单贴费用统计数据导出";
var	sheetNameSim = "单贴费用统计数据导出";
 var querySQLSim = "";
function query(){
	
	var ake010S = document.all.ake010S.value.replace(/-/g,"");
	var ake010E = document.all.ake010E.value.replace(/-/g,"");
	var ekf004  = document.all.ekf004.value;
	
	if(ekf004==""||ekf004==null){
	
 var sql="select b.eac001 eac001, b.aac003 aac003,  b.aae135 aae135, a.aaz216 aaz216, " +
 		"round(sum(a.aae019 - a.eke022) / a.eke056,2) eke054, a.eke056 eke056, c.ake010 ake010, d.aae044 aae044 " +
 		"from kc22 a, ac01 b, kc25 c,kb01 d where a.aka063 = 300 and a.aac001 = b.aac001 " +
 		"and a.aaz216 = c.aaz216 and a.aaz217 = c.aaz217 and c.aaz107 = d.aaz107 " +
 		"and c.ake010 >= "+ake010S+" and c.ake010 <= "+ake010E+" group by b.eac001, b.aac003, " +
 		"b.aae135, a.eke056, a.aaz216,c.ake010,d.aae044 having sum(a.aae019 - a.eke022) / a.eke056 >= 50"
//			odin.alert(sql);
    odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
	}else{
		 var sql="select b.eac001 eac001, b.aac003 aac003,  b.aae135 aae135, a.aaz216 aaz216, " +
 		"round(sum(a.aae019 - a.eke022) / a.eke056,2) eke054, a.eke056 eke056, c.ake010 ake010, d.aae044 aae044 " +
 		"from kc22 a, ac01 b, kc25 c,kb01 d where a.aka063 = 300 and a.aac001 = b.aac001 and d.ekf004="+ekf004 +
 		"and a.aaz216 = c.aaz216 and a.aaz217 = c.aaz217 and c.aaz107 = d.aaz107 " +
 		"and c.ake010 >= "+ake010S+" and c.ake010 <= "+ake010E+" group by b.eac001, b.aac003, " +
 		"b.aae135, a.eke056, a.aaz216,c.ake010,d.aae044 having sum(a.aae019 - a.eke022) / a.eke056 >= 50"
//			odin.alert(sql);
    odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function doTime(obj){
	var ake010S=document.all.ake010S.value.replace(/-/g,"");
	var ake010E=document.all.ake010E.value.replace(/-/g,"");
	var aae030a=document.all.aae030a.value.replace(/-/g,"");
	var aae031a=document.all.aae031a.value.replace(/-/g,"");
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
	var starttime = document.all.aae030a.value.toString();
	var endtime = document.all.aae031a.value.toString();
	//var bxzq = document.all.bxzq.value.toString();
	if(thisTime<aae031a&&bxzq!="无"){
//		if(ake010S==aae030 && ake010E==aae031){
//			
//		}else{
			alert("新查询的开始时间要大于有效期的结束时间");
			document.all.ake010S.value = starttime.substr(0,4)+"-"+starttime.substr(4,2)+"-"+starttime.substr(6,2);
			document.all.ake010E.value = endtime.substr(0,4)+"-"+endtime.substr(4,2)+"-"+endtime.substr(6,2);
//		}
	}	
}

function doAke010(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.ake010S.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function expPersonInfo(){
	var grid=Ext.getCmp("grid").store;
	if(grid==null||grid.length<=0){
		alert("没有可导出的数据！");
		return false;
	}		
	
	
		var ake010S = document.all.ake010S.value.replace(/-/g,"");
	    var ake010E = document.all.ake010E.value.replace(/-/g,"");
	    var ekf004  = document.all.ekf004.value;
	
	if(ekf004==""||ekf004==null){
		querySQLSim ="select b.eac001 社保编码, b.aac003 姓名,  b.aae135 身份证, a.aaz216 结算号, " +
 		"round(sum(a.aae019 - a.eke022) / a.eke056,2) 可报金额, a.eke056 帖数, c.ake010 结算时间, d.aae044 医疗机构 " +
 		"from kc22 a, ac01 b, kc25 c,kb01 d where a.aka063 = 300 and a.aac001 = b.aac001 " +
 		"and a.aaz216 = c.aaz216 and a.aaz217 = c.aaz217 and c.aaz107 = d.aaz107 " +
 		"and c.ake010 >= "+ake010S+" and c.ake010 <= "+ake010E+" group by b.eac001, b.aac003, " +
 		"b.aae135, a.eke056, a.aaz216,c.ake010,d.aae044 having sum(a.aae019 - a.eke022) / a.eke056 >= 50"
	 
	
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
	}else{
		querySQLSim ="select b.eac001 社保编码, b.aac003 姓名,  b.aae135 身份证, a.aaz216 结算号, " +
 		"round(sum(a.aae019 - a.eke022) / a.eke056,2) 可报金额, a.eke056 帖数, c.ake010 结算时间, d.aae044 医疗机构 " +
 		"from kc22 a, ac01 b, kc25 c,kb01 d where a.aka063 = 300 and a.aac001 = b.aac001 and d.ekf004="+ekf004 +
 		"and a.aaz216 = c.aaz216 and a.aaz217 = c.aaz217 and c.aaz107 = d.aaz107 " +
 		"and c.ake010 >= "+ake010S+" and c.ake010 <= "+ake010E+" group by b.eac001, b.aac003, " +
 		"b.aae135, a.eke056, a.aaz216,c.ake010,d.aae044 having sum(a.aae019 - a.eke022) / a.eke056 >= 50"
	 
	
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
	}
	
  
}


