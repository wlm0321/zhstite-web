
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
	if(obj.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
		return false;
	}
	if(obj.value<document.all.aae0301.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function checkRetrieAdminAudit(response){
	odin.ext.getCmp('grid').store.removeAll();
	document.all.aac001.value = response.aac001; 
	document.all.eac001.value = response.eac001; 
    document.all.aac003.value = response.aac003;
    query();
}

function query(){
	var aac001 = document.all.aac001.value;
	var sql="select aaz325,aae030,aae031,aaz324,aae013,a.ake007,b.OPERATORNAME aae011,aae036 " +
			" from kc73 a,sysuser b where a.aae011=b.username and a.aae100='1' and aac001=" + aac001;
	var params = {};
 		params.querySQL = sql;
 		params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('grid', params);
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	if(ds.itemAt(rowIndex).get("aae030")===null){
	  document.all.aae0301.value="";  	
	}else{	
	   document.all.aae0301.value=ds.itemAt(rowIndex).get("aae030").toString().substring(0,4)+"-"+ds.itemAt(rowIndex).get("aae030").toString().substring(4,6)+"-"+ds.itemAt(rowIndex).get("aae030").toString().substring(8,6);	
	}
	if(ds.itemAt(rowIndex).get("aae031")===null){
		 document.all.aae0311.value="";	 
	}else{
	   document.all.aae0311.value=ds.itemAt(rowIndex).get("aae031").toString().substring(0,4)+"-"+ds.itemAt(rowIndex).get("aae031").toString().substring(4,6)+"-"+ds.itemAt(rowIndex).get("aae031").toString().substring(8,6);	
	}
	document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
	document.all.aaz324.value=ds.itemAt(rowIndex).get("aaz324");
//	odin.setSelectValue('aaz324',ds.itemAt(rowIndex).get("aaz324"));
	document.all.aaz325.value=ds.itemAt(rowIndex).get("aaz325");
	if(ds.itemAt(rowIndex).get("aae013")===null){
		document.all.aae013.value="";
	}else{
		document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
	}
}

function addInfo(){
	document.all.flag.value="1";
	save();
}

function deleteInfo(){
	var aaz325=document.all.aaz325.value;
	if(aaz325<=0||aaz325==''||aaz325==null){
		alert("请选择要删除的打印记录");
		return false;
	}
	document.all.flag.value="2";
	save();
}

function saveInfo(){
	var aaz325=document.all.aaz325.value;
	if(aaz325<=0||aaz325==''||aaz325==null){
		alert("请选择要更新的打印记录");
		return false;
	}
	if(aaz325>0){
		if(confirm(' 是否确认对打印记录<'+aaz325+'>进行更新?')){
			document.all.flag.value="3";
			save();
		}
	}
}

function save(){
	var aae0301 = document.all.aae0301.value;
	var aae0311 = document.all.aae0311.value;
	var aaz324 = document.all.aaz324.value;
	if(aae0301.replace(/(^\s*)|(\s*$)/g, "").length<1){
		alert("结算开始日期");
		return;
	}
	if(aae0311.replace(/(^\s*)|(\s*$)/g, "").length<1){
		alert("结算结束日期");
		return;
	}
	if(aaz324==null||aaz324==""){
		alert("是否包含救助费用");
		return;
	}
	document.all.aae030.value=document.all.aae0301.value.replace(/-/g,"");
	document.all.aae031.value=document.all.aae0311.value.replace(/-/g,"");
	odin.submit(document.SpendSummaryPrintForm,doSuccess,null);
	
}

function doSuccess(response){
	document.all.aaz325.value = -1;
	query();
}

function printInfo(){
	var aaz325 = document.all.aaz325.value;
	if(aaz325<=0||aaz325==''||aaz325==null){
		alert("请选择要打印的打印记录");
		return false;
	}
	var aaz324 = document.all.aaz324.value;
	if(aaz324=="0"){
		odin.billPrint("JX03010074","","aaz325 "+aaz325,true);
	} else {
		odin.billPrint("JX03010075","","aaz325 "+aaz325,true);
	}
    query();
}



