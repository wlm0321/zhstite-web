var isAddOrEdit = 0; //0为新增，1为修改
var fileNameSim = "诊疗信息";
var sheetNameSim = "诊疗信息";
var querySQLSim = "";

function query(){
	var querySQL="select k.aaz273,k.aaz107,k.akb020,k.aaa027,k.akb070," +
			"k.aka016,k.akb071,k.aae036,k.aae011,k.aae100,k.aae002," +
			"k.aae030,k.aae031,k.ekb020,k.ekb027,k.aae013 " +
			"from kf10 k where k.aae140='20' and k.eae020='20'"
	var q="";
	var aae002_bg=document.all.aae002_bg.value;
	aae002_bg = aae002_bg.replace(/\s|\-/g, "");//去掉所有空格及"-"
   	if(aae002_bg.length>0){
		q += " and k.aae002 >="+aae002_bg;
	}
	var aae002_ed=document.all.aae002_ed.value;
	aae002_ed = aae002_ed.replace(/\s|\-/g, "");//去掉所有空格及"-"
	if(aae002_ed.length>0){
		q += " and k.aae002 <="+aae002_ed;
	}
	
	var aae030_bg=document.all.aae030_bg.value;
	aae030_bg = aae030_bg.replace(/\s|\-/g, "");//去掉所有空格及"-"
   	if(aae030_bg.length>0){
		q += " and k.aae030 >="+aae030_bg;
	}
	var aae030_ed=document.all.aae030_ed.value;
	aae030_ed = aae030_ed.replace(/\s|\-/g, "");//去掉所有空格及"-"
	if(aae030_ed.length>0){
		q += " and k.aae030 <="+aae030_ed;
	}
	
	var aae031_bg=document.all.aae031_bg.value;
	aae031_bg = aae031_bg.replace(/\s|\-/g, "");//去掉所有空格及"-"
   	if(aae031_bg.length>0){
		q += " and k.aae031 >="+aae031_bg;
	}
	var aae031_ed=document.all.aae031_ed.value;
	aae031_ed = aae031_ed.replace(/\s|\-/g, "");//去掉所有空格及"-"
	if(aae031_ed.length>0){
		q += " and  k.aae031 <="+aae031_ed;
	}
	
	var aae036_bg=document.all.aae036_bg.value;
	aae036_bg = aae036_bg.replace(/\s|\-/g, "");//去掉所有空格及"-"
   	if(aae036_bg.length>0){
		q += " and to_char(k.aae036,'yyyymmdd')>="+aae036_bg;
	}
	var aae036_ed=document.all.aae036_ed.value;
	aae036_ed = aae036_ed.replace(/\s|\-/g, "");//去掉所有空格及"-"
	if(aae036_ed.length>0){
		q += " and to_char(k.aae036,'yyyymmdd')<="+aae036_ed;
	}
	
	var aaa027 = document.all.aaa027.value;
	if(aaa027.length>0){
		q += " and a.aaa027 = '"+aaa027+"'";
	}
	var aae100 = document.all.aae100.value;
	if(aae100=='0'){
		q += " and a.aae100='0'";
	}
	if(aae100=='1'){
		q += " and a.aae100='1'";
	}
	var aka016 = document.all.aka016.value;
	if(aka016=='0'){
		q += " and a.aka016='0'";
	}
	if(aka016=='1'){
		q += " and a.aka016='1'";
	}
	var aae011 = document.all.aae011.value;
	if(aae011.length>0){
		q += " and a.aae011 = '"+aae011+"'";
	}
	
	
	
	 
	querySQL=querySQL+q;
	odin.loadPageGridWithQueryParams("queryList",{querySQL:querySQL,sqlType:"SQL"});
}
function expMyExcel(){
	document.all.sake002.value=querySQLSim ;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}

function doRDbClick(grid,rowIndex,e){
	var ds=grid.store.data;    	
	var aaz273=ds.itemAt(rowIndex).get("aaz273");
	var aaa027=ds.itemAt(rowIndex).get("aaa027");
	var akb070=ds.itemAt(rowIndex).get("akb070");
	var akb071=ds.itemAt(rowIndex).get("akb071");
	var ekb020=ds.itemAt(rowIndex).get("ekb020");
	var ekb027=ds.itemAt(rowIndex).get("ekb027");
	
	var obj ={};
	
	obj.aaz273=aaz273;
	obj.aaa027=aaa027;
	obj.akb070=akb070;
	obj.akb071=akb071;
	obj.ekb020=ekb020;
	obj.ekb027=ekb027;
	
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/chargequery/chargequerysub.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:38");	
}
	 
function doUpdate(cxobj){
	
}
function openToStop(stop,params,record,rowIndex){
	var row= rowIndex;
  	return	"<a href='javascript:showDetail("+row+")'>停用诊疗</a>";		
}
function showDetail(row){
	var grid1Store=Ext.getCmp("queryList").store;
	var ake001= grid1Store.data.itemAt(row).get("ake001");
	var obj ={};	
		obj.biaoji="-1";//停止
		obj.MDParam = MDParam;
	 	obj.ake001= ake001;
	
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/treatmentcatalogmgmt/TreatmentCatalogMgmt_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:38");	
  	if(rs){
 // 	query();
  	}
}
function doTab(obj){
	if(window.event.keyCode == "0x09"){
	doTime(obj);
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

