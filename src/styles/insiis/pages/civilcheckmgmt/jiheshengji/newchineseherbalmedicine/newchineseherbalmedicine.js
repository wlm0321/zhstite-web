var fileNameSim = "中草药每贴味数统计数据导出";
var	sheetNameSim = "中草药每贴味数统计数据导出";
 var querySQLSim = "";
function query1(){
	
	var ake010S = document.all.ake010S.value.replace(/-/g,"");
	var ake010E = document.all.ake010E.value.replace(/-/g,"");
	var ekf004  = document.all.ekf004.value;
	if(ekf004==""||ekf004==null){
		 var sql="select a.eac001, a.aac003, a.aae135, a.aaz216,sum(a.ake054) ake054,a.ake010,a.aae044,count(1) ws " +
 		"from (select distinct b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001," +
 		"sum(a.aae019 - a.eke022) ake054,c.ake010,d.aae044 from kc22 a, ac01 b, kc25 c,kb01 d  " +
 		"where a.aka063 = '300' and a.aac001 = b.aac001 and a.aaz216 = c.aaz216  " +
 		"and a.aaz217 = c.aaz217 and c.aaz107 = d.aaz107 and c.ake010 >= "+ake010S+" " +
 		"and c.ake010 <= "+ake010E+" and not exists (select * from kc41 e " +
 		"where e.aka083 = '33' and e.aae016 = '1' and e.aac001 = a.aac001) " +
 		"group by  b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001,c.ake010,d.aae044) a " +
 		"group by a.eac001, a.aac003, a.aae135, a.aaz216,a.ake010,a.aae044 having count(1) > 20";
 		
 		 querySQLSim = "select a.eac001 社保编码, a.aac003 姓名, a.aae135 身份证, a.aaz216 结算号,sum(a.ake054) 可报金额,a.ake010 结算时间,a.aae044 医疗机构,count(1) 味数 " +
 		"from (select distinct b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001," +
 		"sum(a.aae019 - a.eke022) ake054,c.ake010,d.aae044 from kc22 a, ac01 b, kc25 c,kb01 d  " +
 		"where a.aka063 = '300' and a.aac001 = b.aac001 and a.aaz216 = c.aaz216  " +
 		"and a.aaz217 = c.aaz217 and c.aaz107 = d.aaz107 and c.ake010 >= "+ake010S+" " +
 		"and c.ake010 <= "+ake010E+" and not exists (select * from kc41 e " +
 		"where e.aka083 = '33' and e.aae016 = '1' and e.aac001 = a.aac001) " +
 		"group by  b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001,c.ake010,d.aae044) a " +
 		"group by a.eac001, a.aac003, a.aae135, a.aaz216,a.ake010,a.aae044 having count(1) > 20";
//			odin.alert(sql); 
    odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
		
	}else{
		 var sql="select a.eac001, a.aac003, a.aae135, a.aaz216,sum(a.ake054) ake054,a.ake010,a.aae044,count(1) ws " +
 		"from (select distinct b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001," +
 		"sum(a.aae019 - a.eke022) ake054,c.ake010,d.aae044 from kc22 a, ac01 b, kc25 c,kb01 d  " +
 		"where a.aka063 = '300' and a.aac001 = b.aac001 and a.aaz216 = c.aaz216  " +
 		"and a.aaz217 = c.aaz217 and c.aaz107 = d.aaz107 and c.ake010 >= "+ake010S+" " +
 		"and c.ake010 <= "+ake010E+" and not exists (select * from kc41 e " +
 		"where e.aka083 = '33' and e.aae016 = '1' and e.aac001 = a.aac001) and d.ekf004="+ekf004 +
 		"group by  b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001,c.ake010,d.aae044) a " +
 		"group by a.eac001, a.aac003, a.aae135, a.aaz216,a.ake010,a.aae044 having count(1) > 20";
 		
 		 querySQLSim = "select a.eac001 社保编码, a.aac003 姓名, a.aae135 身份证, a.aaz216 结算号,sum(a.ake054) 可报金额,a.ake010 结算时间,a.aae044 医疗机构,count(1) 味数 " +
 		"from (select distinct b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001," +
 		"sum(a.aae019 - a.eke022) ake054,c.ake010,d.aae044 from kc22 a, ac01 b, kc25 c,kb01 d  " +
 		"where a.aka063 = '300' and a.aac001 = b.aac001 and a.aaz216 = c.aaz216  " +
 		"and a.aaz217 = c.aaz217 and c.aaz107 = d.aaz107 and c.ake010 >= "+ake010S+" " +
 		"and c.ake010 <= "+ake010E+" and not exists (select * from kc41 e " +
 		"where e.aka083 = '33' and e.aae016 = '1' and e.aac001 = a.aac001) and d.ekf004="+ekf004 +
 		"group by  b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001,c.ake010,d.aae044) a " +
 		"group by a.eac001, a.aac003, a.aae135, a.aaz216,a.ake010,a.aae044 having count(1) > 20";
//			odin.alert(sql); 
    odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
		
	}
	
	
}

function query2(){
	
	var ake010S = document.all.ake010S.value.replace(/-/g,"");
	var ake010E = document.all.ake010E.value.replace(/-/g,"");
	var ekf004  = document.all.ekf004.value;
	if(ekf004==""||ekf004==null){
		
		var sql="select a.eac001, a.aac003, a.aae135, a.aaz216,sum(a.ake054) ake054,a.ake010,a.aae044,count(1) ws " +
 		"from (select distinct b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001," +
 		"sum(a.aae019 - a.eke022) ake054,c.ake010,d.aae044 from kc22 a, ac01 b, kc25 c,kb01 d  " +
 		"where a.aka063 = '300' and a.aac001 = b.aac001 and a.aaz216 = c.aaz216  " +
 		"and a.aaz217 = c.aaz217 and c.aaz107 = d.aaz107 and c.ake010 >= "+ake010S+" " +
 		"and c.ake010 <= "+ake010E+" group by  b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001,c.ake010,d.aae044) a " +
 		"group by a.eac001, a.aac003, a.aae135, a.aaz216,a.ake010,a.aae044 having count(1) > 25";
 
 
 querySQLSim="select a.eac001 社保编码, a.aac003 姓名, a.aae135 身份证, a.aaz216 结算号,sum(a.ake054) 可报金额,a.ake010 结算时间,a.aae044 医疗机构,count(1) 味数 " +
 		"from (select distinct b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001," +
 		"sum(a.aae019 - a.eke022) ake054,c.ake010,d.aae044 from kc22 a, ac01 b, kc25 c,kb01 d  " +
 		"where a.aka063 = '300' and a.aac001 = b.aac001 and a.aaz216 = c.aaz216  " +
 		"and a.aaz217 = c.aaz217 and c.aaz107 = d.aaz107 and c.ake010 >= "+ake010S+" " +
 		"and c.ake010 <= "+ake010E+" group by  b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001,c.ake010,d.aae044) a " +
 		"group by a.eac001, a.aac003, a.aae135, a.aaz216,a.ake010,a.aae044 having count(1) > 25";
//			odin.alert(sql); 
    odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
		
	}else{
		
		 var sql="select a.eac001, a.aac003, a.aae135, a.aaz216,sum(a.ake054) ake054,a.ake010,a.aae044,count(1) ws " +
 		         "from (select distinct b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001," +
 		         "sum(a.aae019 - a.eke022) ake054,c.ake010,d.aae044 from kc22 a, ac01 b, kc25 c,kb01 d  " +
 		         "where a.aka063 = '300' and a.aac001 = b.aac001 and a.aaz216 = c.aaz216 and d.ekf004= "+ekf004 +
 		         "and a.aaz217 = c.aaz217 and c.aaz107 = d.aaz107 and c.ake010 >= "+ake010S+" " +
 		         "and c.ake010 <= "+ake010E+" group by  b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001,c.ake010,d.aae044) a " +
 		         "group by a.eac001, a.aac003, a.aae135, a.aaz216,a.ake010,a.aae044 having count(1) > 25";
 
querySQLSim="select a.eac001 社保编码, a.aac003 姓名, a.aae135 身份证, a.aaz216 结算号,sum(a.ake054) 可报金额,a.ake010 结算时间,a.aae044 医疗机构,count(1) 味数 " +
 		"from (select distinct b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001," +
 		"sum(a.aae019 - a.eke022) ake054,c.ake010,d.aae044 from kc22 a, ac01 b, kc25 c,kb01 d  " +
 		"where a.aka063 = '300' and a.aac001 = b.aac001 and a.aaz216 = c.aaz216 and d.ekf004= "+ekf004 +
 		"and a.aaz217 = c.aaz217 and c.aaz107 = d.aaz107 and c.ake010 >= "+ake010S+" " +
 		"and c.ake010 <= "+ake010E+" group by  b.eac001, b.aac003, b.aae135, a.aaz216, a.ake001,c.ake010,d.aae044) a " +
 		"group by a.eac001, a.aac003, a.aae135, a.aaz216,a.ake010,a.aae044 having count(1) > 25";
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
	
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}


