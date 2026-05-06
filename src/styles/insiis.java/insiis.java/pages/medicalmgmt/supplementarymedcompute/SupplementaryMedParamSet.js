
function query2(){
	var queryDTO = {};
  	query(queryDTO,doQuerySuccess,null); 
}	

function doQuerySuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.aaz156 = (response.data[i]).aaz156;
		grid1Data[i].data.eke027 = (response.data[i]).eke027;
		grid1Data[i].data.aae030 = (response.data[i]).aae030;
		grid1Data[i].data.aae031 = (response.data[i]).aae031;
		grid1Data[i].data.aae011 = (response.data[i]).aae011;
		grid1Data[i].data.aae036 = odin.Ajax.formatDate((response.data[i]).aae036);
		grid1Data[i].data.aae013 = (response.data[i]).aae013;
	}
	grid1Store.removeAll();
  	grid1Store.add(grid1Data);
}
//修改
function doChange(){
	document.all.flag.value='1';
	if(confirm("是否确认修改？")){
		odin.submit(document.supplementaryMedParamForm,doSaveSuccess,null);
	}
}
//新增
function doSave(){
	document.all.flag.value='1';
	document.all.aaz156.value=0;
	odin.submit(document.supplementaryMedParamForm,doSaveSuccess,null);
}
//删除
function doDelete(){
	document.all.flag.value='2';
	odin.submit(document.supplementaryMedParamForm,doSaveSuccess,null);
}
function doSaveSuccess(){
	alert("保存成功！");
	document.all.aaz156.value = "";
	document.all.eke027.value = "";
	document.all.aae030.value = "";
	document.all.aae031.value = "";
	document.all.aae013.value = "";
	query2();
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	document.all.aaz156.value = ds.itemAt(rowIndex).get("aaz156");
	document.all.eke027.value = ds.itemAt(rowIndex).get("eke027");
	var aae030 = ds.itemAt(rowIndex).get("aae030").toString();
	document.all.aae030.value = aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+aae030.substr(6,2);
	var aae031 = ds.itemAt(rowIndex).get("aae031").toString();
	document.all.aae031.value = aae031.substr(0,4)+"-"+aae031.substr(4,2)+"-"+aae031.substr(6,2);
	document.all.aae013.value = ds.itemAt(rowIndex).get("aae013");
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

