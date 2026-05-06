///////////////////定点医疗机构查询///////////
var akb094=0;
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}
////////////////时间格式调整///////////////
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
	if(obj.value<document.all.ake010bg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
////////////////自动计算人次///////////////
function doQuery(){
	var qDTO={};
	qDTO.ake010bg = document.all.ake010bg.value;
	qDTO.ake010ed = document.all.ake010ed.value;
	qDTO.aaz107 = document.all.aaz107.value;
	getEspecialDisease(qDTO,getEspecialDiseaseSuccess,null);
}
function getEspecialDiseaseSuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check = false;
		grid1Data[i].data.aaz107 = (response.data[i])[0];
		grid1Data[i].data.ake010 = document.all.ake010bg.value +" ~ "+document.all.ake010ed.value;
        grid1Data[i].data.aae044 = (response.data[i])[1];
		grid1Data[i].data.eaz006 = (response.data[i])[2];
		grid1Data[i].data.eke043 = (response.data[i])[3];
		grid1Data[i].data.eaz014 = (response.data[i])[4];	
		grid1Data[i].data.ekb022 = 0;
		grid1Data[i].data.ake030 = 0;
		grid1Data[i].data.akb094 = 0;
	}
	grid1Store.removeAll();
  	grid1Store.add(grid1Data);
}

function queryExpItem1(e){
	var listStore=Ext.getCmp("grid1").store.data;
    var grid = e.grid;
    var record = e.record;
    var field = e.field;
    var originalValue = e.originalValue;
    var value = e.value;
    var row = e.row;
    var column = e.column;
    var cancel = e.cancel;
    var rowData = grid.store.getAt(row);
    var eke043_grid = rowData.get('eke043');//定点医疗机构定额
    var eaz014_grid = rowData.get('eaz014');//单病种人次
    var ekb022_grid = rowData.get('ekb022');//单病种定额
    var ake030_grid = rowData.get('ake030');//单病种材料费用
    var akb094_grid = rowData.get('akb094'); //应支付金额
    if(field=='ekb022'){
    	var sum=ekb022_grid*eaz014_grid-eke043_grid*eaz014_grid;
    	listStore.itemAt(row).set('akb094',odin.round(parseFloat(sum) + parseFloat(ake030_grid),4));       	
    }  
    if(field=='ake030'){
    	listStore.itemAt(row).set('akb094',odin.round(parseFloat(ake030_grid),4)); 
    }
}

function save(){
	var store = odin.ext.getCmp('grid1').store;
	for(i=0;i<store.getCount();i++){
    	var rs = store.getAt(i);
    	akb094 = akb094 + rs.get('akb094');
  	}
  	document.all.akb094.value = akb094; 
  	if(document.all.akb094.value == 0 || document.all.akb094.value == ""){
  		alert("无提交数值");
  	}else{
  		odin.getGridJsonData("grid1"); 	
  		odin.submit(EspecialDiseaseCalcForm,saveSuccess,null);
  	}
}

function saveSuccess(){
	alert("保存成功！");
	var aae030 = document.all.ake010bg.value.replace(/-/g,"");
	var aae031 = document.all.ake010ed.value.replace(/-/g,"");
	var aaz107 = document.all.aaz107.value;
	odin.billPrint("YW03010025","","AAE030 "+aae030+" AAE031 "+aae031+" AAZ107 "+aaz107,true);
	document.all.ake010bg.value = "";
	document.all.ake010ed.value = "";
	odin.setSelectValue("aae044","");
	document.all.akb094.value = 0;
	akb094 = 0;
	Ext.getCmp("grid1").store.removeAll();
}



