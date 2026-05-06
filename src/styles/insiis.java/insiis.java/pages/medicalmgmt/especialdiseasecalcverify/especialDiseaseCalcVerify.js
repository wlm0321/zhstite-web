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

function doQuery(){
	var qDTO={};
	qDTO.ake010bg = document.all.ake010bg.value;
	qDTO.ake010ed = document.all.ake010ed.value;
	qDTO.aaz107 = document.all.aaz107.value;
	
	getEspecialDiseaseCalc(qDTO,getEspecialDiseaseCalcSuccess,null);
}

function getEspecialDiseaseCalcSuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check = false;
		grid1Data[i].data.aaz107 = (response.data[i])[0].aaz107;
        grid1Data[i].data.aae044 = (response.data[i])[1].aae044;
		grid1Data[i].data.eaz024 = (response.data[i])[0].eaz024;
		grid1Data[i].data.aae030 = (response.data[i])[0].aae030;
		grid1Data[i].data.aae031 = (response.data[i])[0].aae031;
		grid1Data[i].data.akb094 = (response.data[i])[0].akb094;
		grid1Data[i].data.aae013 = (response.data[i])[0].aae013;
	}
	grid1Store.removeAll();
  	grid1Store.add(grid1Data);
}

function doClick(grid,rowIndex,event){
	var ds=grid.store.data;	
	document.all.eaz024.value = ds.itemAt(rowIndex).get("eaz024");
	var obj ={};
	obj.eaz024 = document.all.eaz024.value;
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/especialdiseasecalcverify/EspecialDiseaseCalcVerifyInfo.jsp",obj,"help:no;status:yes;dialogWidth:42;dialogHeight:15");
}

function doSave(){
	document.all.flag.value = "1";
	odin.submit(EspecialDiseaseCalcVerifyForm,saveSuccess,null);
}

function doUnSave(){
	document.all.flag.value = "2";
	odin.submit(EspecialDiseaseCalcVerifyForm,unSaveSuccess,null);
}

function saveSuccess(response){
	alert("审核通过！");
}

function unSaveSuccess(response){
	alert("审核不通过！");
}

function opsenToDetail(eaz024,params,record){
	var eaz024=record.data.eaz024;
	return "<a href='javascript:showDetail("+eaz024+")'>就诊明细</a>";
	
	}
	
	function showDetail(eaz024){
		var src=contextPath+"/pages/medicalmgmt/especialdiseasecalcverify/ReimburseDetail.jsp?eaz024="+eaz024;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="就诊明细";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}

