
    var fileNameSim = "定点医疗机构预留比例列表";
	var sheetNameSim ="定点医疗机构预留比例列表";
    var querySQLSim = "";

function doSave(cxobj){
	if(MDParam.param1=='1'){
		cxobj.disable();
		return;
	}
	if(document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "")==0){
		alert("请先选择医院");	
	 	return;
	}
	var akb082=document.all.akb082.value;
	if(akb082==''||akb082==null){
		alert("请先输入预留比例");	
		return;
	}
	if(odin.round((document.all.akb082.value),4)<0||odin.round((document.all.akb082.value),4)>1){
		alert("自负比例不能大于一，也不能小于零");
		return;
	}
	odin.submit(document.all.InstituQuotaForm,success,null);
}
function success(){
	alert("操作成功");
	odin.formClear(document.all.InstituQuotaForm);
	query1();
}
function query1(){
var	dto ={};
	 if((document.all.aae041_1.value.replace(/(^\s*)|(\s*$)/g, "").length==0)&&document.all.aaz107_1.value){
	 	alert("请先选择年月");
	 	return;
	 }
		dto.aae041=document.all.aae041_1.value;
if(document.all.aaz107.value){
		dto.aaz107=document.all.aaz107.value;
		}else{
			dto.aaz107=document.all.aaz107_1.value;
		} 
		dto.aae042=document.all.aae041_2.value;
		dto.aka101 = document.all.aka101.value;//医院等级
		dto.akb023 = document.all.akb023.value;//医院类型
		dto.aae100 = document.all.aae100.value;//有效状态
		dto.ekf004 = document.all.ekf004.value;//管理员

	query(dto,suss,null);
	
}
function suss(response){
	 
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
//select b.aaz274,  b.aaz107, b.akb020, b.aae140,b.aaa027, b.aae001,b.aae041,b.aae042,b.akb082,b.aae011,b.aae036,b.aae013 , a.aae044   			
    	grid1Data[i].data.aaz274=(response.data[i])[0];
    	grid1Data[i].data.aaz107=(response.data[i])[1];
    	grid1Data[i].data.akb020=(response.data[i])[2];
    	grid1Data[i].data.aae140=(response.data[i])[3];
    	grid1Data[i].data.aaa027=(response.data[i])[4];
    	
    	//(response.data[i])[5];
    	grid1Data[i].data.aae001=(response.data[i])[5];
    	grid1Data[i].data.aae041=(response.data[i])[6];
    	grid1Data[i].data.aae042=(response.data[i])[7];
    	grid1Data[i].data.akb082=(response.data[i])[8];
    	grid1Data[i].data.aae011=(response.data[i])[9];
    	 
    	grid1Data[i].data.aae013=(response.data[i])[10];
    	grid1Data[i].data.aae044=(response.data[i])[11];
    	grid1Data[i].data.akb083 = (response.data[i])[12];
    	//	rs[i] = new Ext.data.Record(response.data[i]);
    	}
		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
 
}

function expPersonInfo(){ 
	var aae041=document.all.aae041_1.value;
	var aaz107=document.all.aaz107_1.value;
	var sql="";
	sql=" and  b.aae041<="+aae041+" and  b.aae042>="+aae041;
	if(aaz107!=""){
		sql=sql+" and  a.aaz107="+aaz107;
	}
	querySQLSim = "select b.aaz274 序号,b.akb020 医院编号,a.aae044 医院名称,b.aae041 生效时间,b.aae042 失效时间,b.aae001 年度,b.akb082 预留比例,b.akb083 最高留存额度  "
	+" from kb01 a,kf11 b where a.aaz107=b.aaz107 and a.aae100='1' " + sql+" order by b.aae036"

	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}

function doRDbClick(grid,rowIndex,e){	
	var ds=grid.store.data;    	
	document.all.aaz107.value=ds.itemAt(rowIndex).get("aaz107");
    document.all.aaz274.value=ds.itemAt(rowIndex).get("aaz274");
 
	odin.setSelectValue('aae044',ds.itemAt(rowIndex).get("aae044"));
	document.all.aae041.value=ds.itemAt(rowIndex).get("aae041");
	document.all.aae042.value=ds.itemAt(rowIndex).get("aae042");
    document.all.akb082.value=ds.itemAt(rowIndex).get("akb082");
    var akb083=ds.itemAt(rowIndex).get("akb083");
    if(akb083>=0){
		document.all.akb083.value = akb083;
    }
}

function openQuery_1(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",MDParam,"help:no;status:yes;dialogWidth:55;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044_1',rs.aae044);
	
	}	
}
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",MDParam,"help:no;status:yes;dialogWidth:55;dialogHeight:35");	
	if(rs){
		
		document.all.aaz274.value="";
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
	
	}	
}
function getInfo_1(record,index){  
	document.all.aaz107_1.value=record.get('key'); 
//	odin.setSelectValue("aae044",record.get('value'))
	}

function getInfo(record,index){  
	document.all.aaz274.value="";
	document.all.aaz107.value=record.get('key'); 
//	odin.setSelectValue("aae044",record.get('value'))
	}

