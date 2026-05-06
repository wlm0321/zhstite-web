function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz1071.value=rs.aaz107;
		odin.setSelectValue('aae0441',rs.aae044);
	}	
}
function getInfo(record,index){
	document.all.aaz1071.value=record.get('key');
	document.all.akb0201.value=record.get('value'); 
}

function onQuery(){
	var queryDTO = {};
	queryDTO.aae030 = document.all.aae0301.value;
	queryDTO.aae031 = document.all.aae0311.value;
	queryDTO.aaz107 = document.all.aaz1071.value;
	if(document.all.aae0301.value=="" || document.all.aae0311.value==""){
		alert("请先输入结算日期段！");
		odin.reset();
	}
	query(queryDTO,querySuccess,null);
}

function querySuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.aae030 = document.all.aae0301.value;
		grid1Data[i].data.aae031 = document.all.aae0311.value;
		if((response.data[i])[0] == ""){
			grid1Data[i].data.aka018 = "-1";
		}else{
			grid1Data[i].data.aka018=(response.data[i])[0];
		}	
		grid1Data[i].data.akb020 = (response.data[i])[1];
		grid1Data[i].data.aae044 = (response.data[i])[2];
		grid1Data[i].data.aaz107 = (response.data[i])[3];
		grid1Data[i].data.eaz016 = (response.data[i])[4];
		grid1Data[i].data.eaz020 = (response.data[i])[5];
		grid1Data[i].data.eaz021 = (response.data[i])[6];
		grid1Data[i].data.eaz022 = (response.data[i])[7];
		grid1Data[i].data.eaz023 = (response.data[i])[8];
		grid1Data[i].data.akb094 = (response.data[i])[9];
		grid1Data[i].data.akb081 = (response.data[i])[10];
		grid1Data[i].data.aae194 = (response.data[i])[11];
		grid1Data[i].data.eaz024 = (response.data[i])[12];
	} 		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

function calcAkb081(e){
//	var gd_data=Ext.getCmp("grid1").store.data;
//	var grid = e.grid;
//	var rowid = e.row;
//	var rowData = grid.store.getAt(rowid);
//	var akb094_value = rowData.get('akb094'); 
//	var aae194_value = rowData.get('aae194');
//	gd_data.itemAt(rowid).set('akb081',odin.round(aae194_value + akb094_value,4));
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;	
	document.all.akb020.value = ds.itemAt(rowIndex).get("akb020");
	document.all.aae044.value = ds.itemAt(rowIndex).get("aae044");
	document.all.aaz107.value = ds.itemAt(rowIndex).get("aaz107");
	document.all.aae030.value = ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value = ds.itemAt(rowIndex).get("aae031");
	document.all.eaz016.value = ds.itemAt(rowIndex).get("eaz016");
	document.all.eaz020.value = ds.itemAt(rowIndex).get("eaz020");
	document.all.eaz021.value = ds.itemAt(rowIndex).get("eaz021");
	document.all.eaz022.value = ds.itemAt(rowIndex).get("eaz022");
	document.all.eaz023.value = ds.itemAt(rowIndex).get("eaz023");
	document.all.akb094.value = ds.itemAt(rowIndex).get("akb094");
	document.all.akb081.value = ds.itemAt(rowIndex).get("akb081");
	document.all.aae194.value = ds.itemAt(rowIndex).get("aae194");
	document.all.eaz024.value = ds.itemAt(rowIndex).get("eaz024");
}

function doSave(){
//	if(document.all.aaz107.value == null || document.all.aaz107.value == ""){
//		alert("请先选中数据！")
//		return null;
//	}
//	document.all.flag.value = "1";
	if(confirm("确认审核通过！")){
		odin.submit(document.ReimburseEspeciallyVerifyForm,doSaveSuccess,null);
	}
}

function doSaveSuccess(response){
	alert("审核通过！");
	//var eaz024 =  document.all.eaz024.value;
	//odin.billPrint("YW03010010","","ID "+eaz024,true);
//	document.all.akb020.value = "";
//	document.all.aae044.value = "";
//	document.all.aaz107.value = "";
//	document.all.aae030.value = "";
//	document.all.aae031.value = "";
//	document.all.eaz016.value = "";
//	document.all.eaz020.value = "";
//	document.all.eaz021.value = "";
//	document.all.eaz022.value = "";
//	document.all.eaz023.value = "";
//	document.all.akb094.value = "";
//	document.all.akb081.value = "";
//	document.all.aae194.value = "";
//	document.all.eaz024.value = "";
}

function unSave(){
	document.all.flag.value = "2";
	odin.submit(document.ReimburseEspeciallyVerifyForm,unSaveSuccess,null);	
}

function unSaveSuccess(){
	alert("审核不通过！");
	onQuery();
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

