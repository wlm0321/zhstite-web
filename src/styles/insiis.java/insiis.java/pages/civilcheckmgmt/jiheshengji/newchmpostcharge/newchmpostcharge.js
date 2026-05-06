var fileNameSim = "中草药均贴费用统计数据导出";
var	sheetNameSim = "中草药均贴费用统计数据导出";
var querySQLSim = "";

function aae002Change(){
	var aae002 = document.all.aae002.value;
    if(aae002.length != 6){
    	odin.alert("请输入正确格式的时间！例如：201711"); 
    	document.all.aae002.value = "";
    	return;
    }
    document.all.aae030.value = aae002 + "01";
    document.all.aae031.value = aae002 + "31";
}

function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}
}

function getInfo(record,index){
 	document.all.aaz107.value=record.get('key');
}

function query(){
	var aae002 = document.all.aae002.value.replace(/(^\s*)|(\s*$)/g, "");
	if(aae002.length<6){
		alert("请先填写正确费用年月");
		return;
 	}
 	var sql1="";
 	if(document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and c.aaz107="+document.all.aaz107.value;
   	}
   	if(document.all.aae030.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.ake010>="+document.all.aae030.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
   	}
   	if(document.all.aae031.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.ake010<="+document.all.aae031.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
   	}
   	var ekf004  = document.all.ekf004.value;
	if(ekf004==""||ekf004==null){
		
			var sql="Select Aae044," + aae002 + " Aae002, Aae019, Eke056, Round(Aae019 / Eke056, 2) Jtfy, Aka101 " +
  			" From (Select c.Aae044, Sum(b.Aae019 - b.Eke022) Aae019, Sum(Eke056) Eke056, c.Aka101 " +
          	" From Kc25 a, Kc22 b, Kb01 c " +
         	" Where a.Aaz216 = b.Aaz216 And a.Aae283 = b.Aae283 And a.Aaz107 = c.Aaz107 " + sql1 +
           	" And a.Aka077 = '0' And b.Aka063 = '300' Group By c.Aae044, c.Aka101) " +
 			" Where Aae019 / Eke056 > Decode(Aka101, '03', 40, 30) Order By Jtfy Desc";
 	
	querySQLSim="Select Aae044 机构名称," + aae002 + " 费用年月, Aae019 当月中药饮片可报医保费用, Eke056 当月总帖数, " +
			" Round(Aae019 / Eke056, 2) 均贴费用, Sbp_Public.f_Get_Codeview('AKA101', Aka101) 机构等级" +
  			" From (Select c.Aae044, Sum(b.Aae019 - b.Eke022) Aae019, Sum(Eke056) Eke056, c.Aka101 " +
          	" From Kc25 a, Kc22 b, Kb01 c " +
         	" Where a.Aaz216 = b.Aaz216 And a.Aae283 = b.Aae283 And a.Aaz107 = c.Aaz107 " + sql1 +
           	" And a.Aka077 = '0' And b.Aka063 = '300' Group By c.Aae044, c.Aka101) " +
 			" Where Aae019 / Eke056 > Decode(Aka101, '03', 40, 30) Order By Aae019 / Eke056 Desc";

 	odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
	}else{
		
			var sql="Select Aae044," + aae002 + " Aae002, Aae019, Eke056, Round(Aae019 / Eke056, 2) Jtfy, Aka101 " +
  			" From (Select c.Aae044, Sum(b.Aae019 - b.Eke022) Aae019, Sum(Eke056) Eke056, c.Aka101 " +
          	" From Kc25 a, Kc22 b, Kb01 c " +
         	" Where a.Aaz216 = b.Aaz216 And a.Aae283 = b.Aae283 and c.ekf004="+ekf004+" And a.Aaz107 = c.Aaz107 " + sql1 +
           	" And a.Aka077 = '0' And b.Aka063 = '300' Group By c.Aae044, c.Aka101) " +
 			" Where Aae019 / Eke056 > Decode(Aka101, '03', 40, 30) Order By Jtfy Desc";
 	
	querySQLSim="Select Aae044 机构名称," + aae002 + " 费用年月, Aae019 当月中药饮片可报医保费用, Eke056 当月总帖数, " +
			" Round(Aae019 / Eke056, 2) 均贴费用, Sbp_Public.f_Get_Codeview('AKA101', Aka101) 机构等级" +
  			" From (Select c.Aae044, Sum(b.Aae019 - b.Eke022) Aae019, Sum(Eke056) Eke056, c.Aka101 " +
          	" From Kc25 a, Kc22 b, Kb01 c " +
         	" Where a.Aaz216 = b.Aaz216 And a.Aae283 = b.Aae283 and c.ekf004="+ekf004+"And a.Aaz107 = c.Aaz107 " + sql1 +
           	" And a.Aka077 = '0' And b.Aka063 = '300' Group By c.Aae044, c.Aka101) " +
 			" Where Aae019 / Eke056 > Decode(Aka101, '03', 40, 30) Order By Aae019 / Eke056 Desc";

 	odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
		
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




