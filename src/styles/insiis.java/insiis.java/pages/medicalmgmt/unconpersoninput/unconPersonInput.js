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
///////////////////定点医疗机构查询///////////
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
//////////////////////////查询/////////////////////
function onQuery(){
	var querySQL="select 'false' \"check\",a.aaz217,a.aaz216,a.aaz208,a.aac001,a.aac003,a.akb081,a.ake034,a.ake039,a.aae030,a.aae031,b.aae044,a.aaz107,a.ake021,a.ake023,a.ekc004 from Kc24 a, Kb01 b where a.aaz107 = b.aaz107 and a.aka030 = '2' and a.aka078='2'";
	if(document.all.ake010bg.value){
		querySQL=querySQL+" and a.ake010 >= " + document.all.ake010bg.value.toString().replace(/(-)/g,"");	
	}else{
		alert("数据量太大,请输入结算开始日期！");
		return null;
	}
	if(document.all.ake010ed.value){
		querySQL=querySQL+" and a.ake010 <= " + document.all.ake010ed.value.toString().replace(/(-)/g,"");	
	}else{
		alert("数据量太大,请输入结算结束日期！");
		return null;
	}
	if(document.all.aaz107.value =="" || document.all.aaz107.value ==null){
		alert("数据量太大,请输入定点医疗机构！");
		return false;
	}
	querySQL=querySQL+" and a.aaz107="+document.all.aaz107.value;
	if(document.all.aac003.value =="" || document.all.aac003.value ==null){
	}else{
		querySQL=querySQL+" and a.aac003 like '%"+document.all.aac003.value+"%'";
	}
	if(document.all.aaz216.value =="" || document.all.aaz216.value ==null){
	}else{
		querySQL=querySQL+" and a.aaz216 ="+document.all.aaz216.value;
	}
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
}

/////////////////////////保存//////////////////
function doSave(){
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true){
  	       isCheck = true;
  	    }
  	}
  	if(isCheck==false){
  	   alert("请选择数据");
  	}else{  	
	  	odin.getGridJsonData("grid1");
		odin.submit(document.UnconPersonInputForm,doPlanNormSuccess,null); 
	}
}
function doPlanNormSuccess(){
	alert("申请成功！");
}
/////////////////双击弹出框架/////////////////////////
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	var aaz216=ds.itemAt(rowIndex).get("aaz216");
	document.all.aaz216.value = ds.itemAt(rowIndex).get("aaz216");
	//queryItem(aaz216,itemQuerySuccess,null);      
}
function itemQuerySuccess(response){
    //var itemStore = Ext.getCmp("grid2").store;
    //alert(3);
    itemData = new Array(response.data.length);
    for(var i=0;i<response.data.length;i++){
		itemData[i] = new Ext.data.Record({});
		itemData[i].data.ekd007 = i+1;
		itemData[i].data.ake003 = response.data[i].ake003;
		itemData[i].data.ake005 = response.data[i].ake005;
		itemData[i].data.ake006 = response.data[i].ake006;
		itemData[i].data.aka074 = response.data[i].aka074;
		itemData[i].data.aka067 = response.data[i].aka067;
		itemData[i].data.aka068 = response.data[i].aka068;
		itemData[i].data.akc226 = response.data[i].akc226;
		itemData[i].data.aae019 = response.data[i].aae019;
		itemData[i].data.aka069 = response.data[i].aka069;
		itemData[i].data.akc228 = response.data[i].akc228;
		itemData[i].data.ekc058 = response.data[i].aae019-response.data[i].akc228;
		}
	var obj ={};
	obj.itemData=itemData;
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/applyespecially/ApplyEspecially_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
}

