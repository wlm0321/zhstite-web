var  clflag="0";//处理标志
function getInfo(record,index){
	document.all.aaz1071.value=record.get('key'); 
	document.all.aae0441.value=record.get('value');
}

function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz1071.value=rs.aaz107;
		odin.setSelectValue("aae0441",rs.aae044);
	}
}

function onQuery(){
	var qemDTO = {};
	qemDTO.aae030 = document.all.aae0301.value.replace(/(-)/g,"");
	qemDTO.aae031 = document.all.aae0311.value.replace(/(-)/g,"");
	qemDTO.aka018 = document.all.aka0181.value;
	qemDTO.aka028 = document.all.aka0281.value;
 	qemDTO.ekf004 = document.all.ekf004.value;
	qemDTO.aaz107 = document.all.aaz1071.value;
	qemDTO.eke108 = document.all.eae0201.value;
	query(qemDTO,querySuccess,null);
}

function querySuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.aaz272=(response.data[i])[0].aaz272;
		if((response.data[i])[0].aka018 == ""){//结算状态
			grid1Data[i].data.aka018 = "0";
		}else{
			grid1Data[i].data.aka018=(response.data[i])[0].aka018;//
		}	
		grid1Data[i].data.aka028=(response.data[i])[0].aka028;
		grid1Data[i].data.aae016=(response.data[i])[0].aae016;
		grid1Data[i].data.aaz272=(response.data[i])[0].aaz272;
		grid1Data[i].data.eae020=(response.data[i])[0].eke108;
		grid1Data[i].data.aae044=(response.data[i])[1].aae044;
		grid1Data[i].data.aaz107=(response.data[i])[0].aaz107;
		grid1Data[i].data.aae008=(response.data[i])[1].aae008;
		grid1Data[i].data.aae009=(response.data[i])[1].aae009;
		grid1Data[i].data.aae010=(response.data[i])[1].aae010;
		grid1Data[i].data.ake056=(response.data[i])[0].ake056;
		grid1Data[i].data.aae030=(response.data[i])[0].aae030;
		grid1Data[i].data.aae031=(response.data[i])[0].aae031;
		grid1Data[i].data.akb079=(response.data[i])[0].akb079;
		grid1Data[i].data.akb065=(response.data[i])[0].akb065;
		grid1Data[i].data.akb068=(response.data[i])[0].akb068;
    	grid1Data[i].data.ekb102=(response.data[i])[0].ekb102;
    	grid1Data[i].data.ekb103=(response.data[i])[0].ekb103;
    	grid1Data[i].data.ekb104=(response.data[i])[0].ekb104;
    	grid1Data[i].data.ekb105=(response.data[i])[0].ekb105;
    	grid1Data[i].data.ekb108=(response.data[i])[0].ekb108;
		grid1Data[i].data.ekb109=(response.data[i])[0].ekb109;
		grid1Data[i].data.ekb110=(response.data[i])[0].ekb110;
		grid1Data[i].data.ekb111=(response.data[i])[0].ekb111;
		grid1Data[i].data.akc264=(response.data[i])[0].akc264;
		grid1Data[i].data.aae013=(response.data[i])[0].aae013;
	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;	
	
	document.all.aaz272.value = ds.itemAt(rowIndex).get("aaz272");
 	document.all.aae044_1.value = ds.itemAt(rowIndex).get("aae044");
 	document.all.aae030_1.value = ds.itemAt(rowIndex).get("aae030");
	document.all.aae031_1.value = ds.itemAt(rowIndex).get("aae031");
	document.all.akb079.value = ds.itemAt(rowIndex).get("akb079");
	document.all.akb065.value = ds.itemAt(rowIndex).get("akb065");
	document.all.akb068.value = ds.itemAt(rowIndex).get("akb068");
	document.all.ekb102.value = ds.itemAt(rowIndex).get("ekb102");
	document.all.ekb103.value = ds.itemAt(rowIndex).get("ekb103");
	document.all.ekb104.value = ds.itemAt(rowIndex).get("ekb104");
	document.all.ekb105.value = ds.itemAt(rowIndex).get("ekb105");
	document.all.ekb108.value = ds.itemAt(rowIndex).get("ekb108");
	document.all.ekb109.value = ds.itemAt(rowIndex).get("ekb109");
	document.all.ekb110.value = ds.itemAt(rowIndex).get("ekb110");
	document.all.ekb111.value = ds.itemAt(rowIndex).get("ekb111");
	document.all.akc264.value = ds.itemAt(rowIndex).get("akc264");
	document.all.aae013.value = ds.itemAt(rowIndex).get("aae013");
}

function save(){
	if(document.all.aaz272.value == null || document.all.aaz272.value == ""){
 		alert("请双击一条数据之后再操作！");
 		return null;	
	}
 	if(document.all.aae016.value == "1"){
 		alert("数据已审核通过！不能再次操作！");
 		return null;	
 	}
	document.all.flag.value = "1";
	
	odin.submit(document.YearClearVerifyForm,saveSuccess,null);
}

function saveSuccess(){
	odin.formClear(YearClearVerifyForm);
	alert("审核通过！");
	onQuery();
}

function saveNoPass(){
	if(document.all.aaz272.value==""||document.all.aaz272.value==null){
 		alert("请双击一条数据之后再操作！");
 		return null;
	}
	if(document.all.aae016.value == "1"){
		alert("数据已审核通过！不能再次操作！");
		return null;	
	}
	document.all.flag.value = "2";
	odin.submit(document.YearClearVerifyForm,saveNoPassSuccess,null);
}

function saveNoPassSuccess(){
	alert("审核不通过！");
	odin.formClear(YearClearVerifyForm);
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

function foreSee(){
	
}

function openQueryList(){
	var obj ={};
		obj.aae030 = document.all.aae030.value;
		obj.aae031 = document.all.aae031.value;
		obj.aaz107 = document.all.aaz107.value;
		obj.eka024 = document.all.eka024.value;
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/expenseverify/ExpenseVerifyForQuery.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
}

function savetoall(){
	document.all.flag.value = "3";
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true&&(rs.get('aae016')=="0")){
  	       isCheck = true;
  	    }
  	}
	if(clflag=='1'){
  		alert("正在处理中请不要重复操作！");
  	}
  	if(isCheck==false){
  	   alert("请选择未复核通过记录");
  	}else{
 	 	odin.getGridJsonData("grid1");
	  	clflag='1';
	  	odin.submit(document.YearClearVerifyForm,saveallSuccess,null);
  	}
}

function saveallSuccess(){
	alert("操作成功");
	odin.formClear(YearClearVerifyForm);
	clflag='0';
	onQuery();
}

function selectakb022(){
	document.all.akb022.value=document.all.akb0221.value;
}

function selecteae020(){
	document.all.eae020.value=document.all.eae0201.value;
	document.all.eke108.value=document.all.eae0201.value;
}



