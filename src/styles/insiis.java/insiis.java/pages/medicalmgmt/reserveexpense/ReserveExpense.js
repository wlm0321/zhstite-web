function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}
function getApplyInfo1(){
	odin.ext.getCmp('grid5').store.removeAll();
	if(document.all.aae001.value==""){
		alert("请输入医保年度!");
		return false;
	}
	var aae001=document.all.aae001.value;
	reserveQuery(aae001,reserveQuerySuccess,null);      
	}
function reserveQuerySuccess(response){
	var gridStore=Ext.getCmp("grid5").store;
	var gridData=new Array(response.data.queryList.length);
    for(var i=0;i<response.data.queryList.length;i++){
		gridData[i] = new Ext.data.Record({});
		gridData[i].data.check = false;
		gridData[i].data.aae044 = (response.data.queryList[i])[1].aae044;
		gridData[i].data.aaz107 = (response.data.queryList[i])[1].aaz107;
		gridData[i].data.aaz274 = (response.data.queryList[i])[0].aaz274;
		gridData[i].data.aae140 = (response.data.queryList[i])[0].aae140;
		gridData[i].data.aaa027 = (response.data.queryList[i])[0].aaa027;
		gridData[i].data.aae001 = (response.data.queryList[i])[0].aae001;
		gridData[i].data.aae030 = (response.data.queryList[i])[0].aae030;
		gridData[i].data.aae031 = (response.data.queryList[i])[0].aae031;
		gridData[i].data.aka101 = (response.data.queryList[i])[0].aka101;
		gridData[i].data.akb082 = (response.data.queryList[i])[0].akb082;
		gridData[i].data.eke074 = (response.data.queryList[i])[0].eke074;
		gridData[i].data.eke081 = (response.data.queryList[i])[0].eke081;
		gridData[i].data.aae013 = (response.data.queryList[i])[0].aae013;
		}
	gridStore.removeAll();
	gridStore.add(gridData);
	
}
function checkItem(grid,rowIndex,event){
	var ds=grid.store.data;
	odin.setSelectValue("aae044",ds.itemAt(rowIndex).get("aae044"))
	document.all.aaz107.value=ds.itemAt(rowIndex).get("aaz107");
	document.all.aae140.value=ds.itemAt(rowIndex).get("aae140");
	document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
	document.all.akb082.value=ds.itemAt(rowIndex).get("akb082");
	document.all.eke074.value=ds.itemAt(rowIndex).get("eke074");
	document.all.eke081.value=ds.itemAt(rowIndex).get("eke081");
	document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
	document.all.aaz274.value=ds.itemAt(rowIndex).get("aaz274");
	document.all.aae0010.value=ds.itemAt(rowIndex).get("aae001");
}
function openQuery(){
    var aac001='1';
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?value="+aac001+"",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}
function save(){
    document.all.flag.value="2";
	odin.getGridJsonData("grid5");	 
    odin.submit(document.all.reserveForm,doSuccess,null);
	}
function addyear(){
	if(document.all.aae0011.value==""){
		alert("请输入年度");
		return false;
	}
    document.all.flag.value="1";
	odin.getGridJsonData("grid5");	 
    odin.submit(document.all.reserveForm,doSuccess,null);  
	}
function doSuccess(){
	alert("保存成功!");
	odin.setSelectValue("aae044","");
	document.all.aae140.value="";
	document.all.aae030.value="";
	document.all.aae031.value="";
	document.all.akb082.value="";
	document.all.eke074.value="";
	document.all.eke081.value="";
	document.all.aae013.value="";
	document.all.aaz274.value="";
	document.all.aae0010.value="";
	getApplyInfo1();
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
	if(obj.value<document.all.aae030.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}


