function checkRetrieAdminAudit(response){
	var aac001 = response.aac001;
	document.all.aac001.value = aac001;
	document.all.aac003.value = response.aac003;
	var qemDTO = {};
	qemDTO.aac001 = aac001;
	 
	getPerCaseChk(qemDTO,getSuccess,null);
}

function getSuccess(response){
	 
	var store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){	
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.aka130=(response.data[i])[0];
		 
		grid1Data[i].data.aae044=(response.data[i])[1];
		grid1Data[i].data.aaz107=(response.data[i])[2];
		
		var aae030=(response.data[i])[3];
		 var aae031=(response.data[i])[4];
		var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
        var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
		
		grid1Data[i].data.aae235= a;
		grid1Data[i].data.aae236=b;
		grid1Data[i].data.akc264=(response.data[i])[5];
		grid1Data[i].data.eaz030=(response.data[i])[6];
	 
		grid1Data[i].data.aae013=(response.data[i])[7];
		grid1Data[i].data.aae011=(response.data[i])[8];
		grid1Data[i].data.aae036=odin.Ajax.formatDateTime((response.data[i])[9]);
		grid1Data[i].data.eaz031=(response.data[i])[10];
		grid1Data[i].data.akc190=(response.data[i])[11];
		 
		grid1Data[i].data.eke009=(response.data[i])[12];
		//发票号
	}  
	store.removeAll();
	store.add(grid1Data);
	
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	odin.setSelectValue("aka130",ds.itemAt(rowIndex).get("aka130"));
	odin.setSelectValue("eaz030",ds.itemAt(rowIndex).get("eaz030"));
	document.all.eaz031.value = ds.itemAt(rowIndex).get("eaz031");
	document.all.aae044.value = odin.setSelectValue("aae044",ds.itemAt(rowIndex).get("aae044"));
	document.all.aaz107.value = ds.itemAt(rowIndex).get("aaz107");
	document.all.akb020.value = ds.itemAt(rowIndex).get("aaz107");
	document.all.akc190.value = ds.itemAt(rowIndex).get("akc190");
	document.all.aae235.value = ds.itemAt(rowIndex).get("aae235");
	document.all.aae236.value = ds.itemAt(rowIndex).get("aae236");
	document.all.akc264.value = ds.itemAt(rowIndex).get("akc264");//费用总额
	document.all.aae013.value = ds.itemAt(rowIndex).get("aae013");
	document.all.eke009.value = ds.itemAt(rowIndex).get("eke009");//发票号
	
//	document.all.aae0111.value = ds.itemAt(rowIndex).get("aae0111");
//	if(ds.itemAt(rowIndex).get("aae0361") == null){
//		document.all.aae0361.value = "null";
//	}else{
//		document.all.aae0361.value = odin.Ajax.formatDateTime(ds.itemAt(rowIndex).get("aae0361"));
//	}
//	if(ds.itemAt(rowIndex).get("eke0851") == 1){
//		document.all.eke0851.value = "稽查通过";
//	}else if(ds.itemAt(rowIndex).get("eke0851") == 2){	
//		  	document.all.eke0851.value = "稽查驳回";
//	      }else{
//		  	document.all.eke0851.value = "null";
//		 }
//	document.all.aae0131.value = ds.itemAt(rowIndex).get("aae0131");
	
//	
	var qemDTO = {};
	qemDTO.eaz031 = document.all.eaz031.value;
	getInfo(qemDTO,getInfoSuccess,null);
}

function getInfoSuccess(response){
	var store=Ext.getCmp("grid2").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){	
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.eaz031=(response.data[i]).eaz031;
		grid1Data[i].data.eke085=(response.data[i]).eke085;
		grid1Data[i].data.eaz030=(response.data[i]).eaz030;
		grid1Data[i].data.aae011=(response.data[i]).aae011;
		grid1Data[i].data.aae036=odin.Ajax.formatDateTime((response.data[i]).aae036);
		grid1Data[i].data.aae013=(response.data[i]).aae013;
	}  
	store.removeAll();
	store.add(grid1Data);
}

function doNew(){
	odin.setSelectValue("aka130","");
	odin.setSelectValue("eaz030","");
	odin.setSelectValue("aae044","");
	document.all.eaz031.value = "";
	document.all.eaz031.disabled = false;
	document.all.aae044.value = "";
	document.all.aaz107.value = "";
	document.all.aaz107.disabled = false;
	document.all.aae235.value = "";
	document.all.aae235.disabled = false;
	document.all.aae236.value = "";
	document.all.aae236.disabled = false;
	 
	document.all.aae013.value = "";
	document.all.aae013.disabled = false;
	document.all.akc190.value = "";
	document.all.akb020.value = "";
	document.all.akc264.value = "";
	document.all.eke009.value = "";
	
}

function doSave(){
	if(document.all.aka130.value == ""){
		alert("医疗类别不能为空");
	}
	odin.submit(document.VerifyEspeciallyForm,doSaveSuccess,null);
}

function doSaveSuccess(){
	alert("成功！");
	var qemDTO = {};
	qemDTO.aac001 = document.all.aac001.value;
	getPerCaseChk(qemDTO,getSuccess,null);
	doNew();
}

function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		 
		odin.setSelectValue("aae044",rs.aae044);
		 
		    document.all.aaz107.value=rs.aaz107; 
			document.all.akb020.value=rs.akb020; 
		 
	}	
}
function getAaz107(record,index){
	document.all.aaz107.value=record.get('key');
	 
	document.all.aae044.value=record.get('value'); 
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
	if(obj.value<document.all.aae235.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

