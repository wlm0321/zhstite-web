
var isAddOrEdit = 0; //0为新增，1为修改
var fileNameSim = "导出全部记录";
var sheetNameSim = "导出全部记录";
var querySQLSim = "";

var DCML="";// 导出报销记录
var DCMX="";// 导出明细

function checkRetrieAdminAudit(response){
	odin.ext.getCmp('kc25').store.removeAll();
	document.all.aac001.value = response.aac001; 
	document.all.eac001.value = response.eac001; 
    document.all.aac003.value = response.aac003; 
}

function onQuery(){
	getPageInfo();
}

function chooseDiseases(grid,rowIndex,event){
	var ds=grid.store.data;
	var row= rowIndex;
//	var obj={};
	var obj =new Array();
//	obj.aaz308=ds.itemAt(rowIndex).get("aaz308"); 
//	obj.aaz217=ds.itemAt(rowIndex).get("aaz217"); 
//	obj.aaz216=ds.itemAt(rowIndex).get("aaz216"); 
//	obj.aae283=ds.itemAt(rowIndex).get("aae283");
	var aaz308=ds.itemAt(rowIndex).get("aaz308"); 
	var aaz217=ds.itemAt(rowIndex).get("aaz217"); 
	var aaz216=ds.itemAt(rowIndex).get("aaz216"); 
	var aae283=ds.itemAt(rowIndex).get("aae283");
//	obj.push(aaz308,aaz217,aaz216,aae283);
	
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/paybydisease/ChooseDiseases.jsp?aaz308="+aaz308+"&aaz217="+aaz217+"&aaz216="+aaz216+"&aae283="+aae283,null,"help:no;status:no;dialogWidth:40;dialogHeight:20");
}
	
function costList(costlist,params,record,rowIndex){
	var row= rowIndex;
   	var aae283=record.data.aae283;
	var aaz216=record.data.aaz216;
	var eae020=record.data.eae020;
	var aka130=record.data.aka130;
	var fla='结算单';
	if(aaz216==null){
		fla="";
	}
    return	"<a href='javascript:showDetail1("+aaz216+"," +aka130+","+eae020+","+aae283+")'>"+fla+"</a>";		
	
}
function showDetail1(aaz216 ,aka130,eae020,aae283){
	if(aaz216==null){
		alert("该列为统计列");
		return;
	}
 	if(aka130=='12'||aka130=='13'||aka130=='14'||aka130=='17'||aka130=='11'){
		if(eae020=='27'){
			odin.billPrint("JX03010003","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
		else if(eae020=='25'){
			odin.billPrint("JX03010052","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
		else{
			odin.billPrint("JX03010002","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
	}
	else if(aka130=='21'||aka130=='15'||aka130=='23'||aka130=='26'||aka130=='27'||aka130=='28'){
		if(eae020=='27'){
			odin.billPrint("JX03010003","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
		else if(eae020=='25'){
			odin.billPrint("JX03010051","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
		else {
			odin.billPrint("JX03010001","","JSID "+aaz216+" JSCXH " +aae283,true);
		} 
	}
	else{
//		odin.billPrint("JX03010001","","JSID "+response.data.aaz216,true);
	}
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
	var aae031end = document.all.aae031end.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
	var aae031beg = document.all.aae031beg.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
    var aac001 = document.all.aac001.value;
    var aaz107 = document.all.aaz107.value;
   	if(aac001==null||aac001==""){
		alert("请先选择人员");
		return;
	}
  	var sql = "Select distinct t.aae044,t.akb020,t.Aac003,t.Aac004,t.Aae135,t.aaz308,t.aaz217,t.aaz216,t.aae283,t.Ake010,t.Akc264,t.Elc007,t.akc260,t.akc261," +
  			" t.akc262,t.akc264-t.akc262 akc263,t.aaz321,t.Eke008,t.eke008-(t.akc264-t.akc262) akc267,t.Akc196 aka120,t.Ekc005 aka121,t.Ake001,t.Ake002 from ( " +
  			" Select g.aae044,g.akb020,e.Aac003,e.aac004,e.Aae135,a.aaz308,a.aaz217,a.aaz216,a.aae283,a.Ake010,a.Akc264,a.Elc007," +
  			" (Select Nvl(Sum(f.Eke022), 0) From Kc22 f Where b.Aaz216 = f.Aaz216 And b.Aae283 = f.Aae283 And f.Aka063 = '001' And f.Eke022 <> 0) akc260,"+
            " (Select Nvl(Sum(f.Aae019), 0) From Kc22 f Where b.Aaz216 = f.Aaz216 And b.Aae283 = f.Aae283 And substr(f.Ake001,1,11) = d.Ake101) " +
            " + (Select Nvl(Sum(f.Aae019), 0) From Kc22 f Where b.Aaz216 = f.Aaz216 And b.Aae283 = f.Aae283 And f.ake001='9000000000000001')  akc261," +
            " (Select Nvl(Sum(f.Eke022), 0) From Kc22 f Where b.Aaz216 = f.Aaz216 And b.Aae283 = f.Aae283 And f.Aka063 = '001' And f.Eke022 <> 0) "+
            " + (Select Nvl(Sum(f.Aae019), 0) From Kc22 f Where b.Aaz216 = f.Aaz216 And b.Aae283 = f.Aae283 And substr(f.Ake001,1,11) = d.Ake101) " +
            " + (Select Nvl(Sum(f.Aae019), 0) From Kc22 f Where b.Aaz216 = f.Aaz216 And b.Aae283 = f.Aae283 And f.ake001='9000000000000001') akc262, " +
            " a.Akc264 - (Select Nvl(Sum(f.Eke022), 0) From Kc22 f Where b.Aaz216 = f.Aaz216 And b.Aae283 = f.Aae283 And f.Aka063 = '001' And f.Eke022 <> 0) " +
            " - (Select Nvl(Sum(f.Aae019), 0) From Kc22 f Where b.Aaz216 = f.Aaz216 And b.Aae283 = f.Aae283 And substr(f.Ake001,1,11) = d.Ake101) " +
            " - (Select Nvl(Sum(f.Aae019), 0) From Kc22 f Where b.Aaz216 = f.Aaz216 And b.Aae283 = f.Aae283 And f.ake001='9000000000000001') akc263, " +
			" d.aaz321,d.eke008,c.ekc005,c.akc196,f.ake001,f.ake002 " +
			" From Kc25 a, Kc22 b, Kc29 c, Ka27 d, Ac01 e, Ka03 f,Kb01 g " +
			" Where a.Aaz216 = b.Aaz216 And a.Aae283 = b.Aae283 And a.Aaz217 = c.Aaz217 And a.aaz107 = g.aaz107 And a.Aac001 = e.Aac001 " +
			" and c.aka078 = '2' And c.Akc196 = d.Aka120 And b.Ake001 = f.Ake001 And a.Aka077 = '0' And Instr(d.Ake001, b.Ake001) > 0 " +
			" and not exists(select 1 from Kc65 where aaz308=a.aaz308)";
	if(aac001!=null&&aac001!=""&&aac001!='null'){
		sql =sql+ " and a.aac001 ="+aac001;
 	} 
   	if(aaz107!=null&&aaz107!=""){
		sql =sql+ " and a.aaz107 ="+aaz107;
 	} 
 	if(ake010beg.length>1){
 		sql =sql+ " and a.ake010>="+ake010beg;
 	} 
	if(ake010end.length>1){
		sql =sql+ " and a.ake010 <= "+ake010end;
	}
	if(aae031beg.length>1){
		sql =sql+ " and a.aae031 >= "+aae031beg;
	}
	if(aae031end.length>1){
		sql =sql+ " and a.aae031 <= "+aae031end;
	}
	sql += " ) t where t.akc263 > 0.8 * t.eke008 order by t.aaz216"
			
//			odin.alert(sql);
 	var params = {};
 		params.querySQL = sql;
 		params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('grid1', params);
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
function expMyExcelMX(){
	fileNameSim = "导出全部明细信息";
	sheetNameSim = "导出全部明细";
	querySQLSim=  DCMX;
	fileNameSim = document.all.eac001.value+document.all.aac003.value+"导出全部明细信息";
	sheetNameSim =document.all.eac001.value+document.all.aac003.value+ "导出全部明细";
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}
function expMyExcelML(){
	fileNameSim = "结算记录导出";
	sheetNameSim = "结算记录导出";
	fileNameSim = document.all.eac001.value+document.all.aac003.value+"导出全部报销记录";
	sheetNameSim =document.all.eac001.value+document.all.aac003.value+ "导出全部记录";
	querySQLSim=  DCML;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}

	function copyAaz216(value, cellmeta, record, rowIndex, columnIndex, store){
		var row= rowIndex;
		var aaz216=record.data.aaz216;
//		var aae283=record.data.aae283;
//		var eae020=record.data.eae020;
		var jslsh =aaz216;
		if(aaz216==null){
			jslsh="";
		}
        return	"<a href='javascript:showAaz216("+aaz216+")'>"+jslsh+"</a>";
		
	}
	function showAaz216(aaz216){
		odin.alert(aaz216);
//		window.clipboardData.setData("Text",aaz216); 
//		alert("已复制<"+aaz216+">到粘贴板!");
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
	
function save(){
	var gridItemStore=Ext.getCmp("grid1").store;
		var check="";
		var saveData=new Array();
		var j=0;
		var rizhi="";
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
					
				}
				j++;
			}}
			var store = Ext.util.JSON.encode(saveData);//把数组打包成json
		    document.all.grid1Data.value=store;
		    
//	alert("1");
//	var store = odin.ext.getCmp('grid1').store;
//	alert("2");
//	  	var isCheck = false;
//	  	for(i=0;i<store.getCount();i++){
//	  	    var rs = store.getAt(i);
//	  	    if(rs.get('check')==true){
//	  	       isCheck = true;
//	  	    }
//	  	}
//	  	alert("4");
//	  	if(isCheck==false){
//	  	   alert("请选择数据");
//	  	   return false;
//	  	}else{
//			odin.getGridJsonData("grid1");
//			alert("3");
			odin.submit(document.all.DiseasesForm,auditsuccess,null);
//	  	}
}
function auditsuccess(){
	alert("保存成功!");
}

	

