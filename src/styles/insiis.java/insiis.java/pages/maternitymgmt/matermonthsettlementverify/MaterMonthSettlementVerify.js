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
	qemDTO.aae030 = document.all.aae0301.value;
	qemDTO.aae031 = document.all.aae0311.value;
	if(document.all.aae0301.value > document.all.aae0311.value ){
		alert("结算开始日期不能大于结算结束日期！");
		return ;
	}
	qemDTO.aka018 = document.all.aka0181.value;
	qemDTO.aka028 = document.all.aka0281.value;
	qemDTO.aaz107 = document.all.aaz1071.value;
	odin.formClear(document.MaterMonthSettlementVerifyFrom);
	query(qemDTO,querySuccess,null);
}

function querySuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.aaz272=(response.data[i])[0].aaz272;
		 
		
		grid1Data[i].data.akb082=(response.data[i])[0].akb082;//预留比例
		
	 
		
		if((response.data[i]).aka018 == ""){//结算状态
			grid1Data[i].data.aka018 = "0";
		}else{
			grid1Data[i].data.aka018=(response.data[i])[0].aka018;//
		}	
		grid1Data[i].data.aka028=(response.data[i])[0].aka028;//结算类型
		grid1Data[i].data.aae044=(response.data[i])[1].aae044;
		grid1Data[i].data.aaz107=(response.data[i])[1].aaz107;
		grid1Data[i].data.aae030=(response.data[i])[0].aae030;
		grid1Data[i].data.aae031=(response.data[i])[0].aae031;
		
		grid1Data[i].data.akb065=(response.data[i])[0].akb065;
		grid1Data[i].data.ekb009=(response.data[i])[0].ekb009;//门诊人数
		
		 
		grid1Data[i].data.akb068=(response.data[i])[0].akb068;//统筹支付金额合计
		grid1Data[i].data.ekb012=(response.data[i])[0].ekb012;//门诊总费用
		grid1Data[i].data.ekb013=(response.data[i])[0].ekb013;//住院总费用
		grid1Data[i].data.akb090=(response.data[i])[0].akb090;//预留金额
		 
		grid1Data[i].data.ekb001=(response.data[i])[0].ekb001;//补充医疗支付金额合计
		grid1Data[i].data.ekb002=(response.data[i])[0].ekb002;//公务员补助支出金额合计
		grid1Data[i].data.ekb005=(response.data[i])[0].ekb005;//企事业补助支出合计
		grid1Data[i].data.ekb004=(response.data[i])[0].ekb004;
		grid1Data[i].data.ekb018=(response.data[i])[0].ekb018;
		grid1Data[i].data.ekb019=(response.data[i])[0].ekb019;
		grid1Data[i].data.ekb003=(response.data[i])[0].ekb003;
		grid1Data[i].data.akb079=(response.data[i])[0].akb079;
		grid1Data[i].data.ekb014=(response.data[i])[0].ekb014;
	 
		grid1Data[i].data.ekb015=(response.data[i])[0].ekb015;//住院卡付合计
		grid1Data[i].data.akb094=(response.data[i])[0].akb094;
		grid1Data[i].data.akb069=(response.data[i])[0].akb069;
		grid1Data[i].data.ekb017 = (response.data[i])[0].ekb017;
		grid1Data[i].data.akc264 = (response.data[i])[0].akc264;
		grid1Data[i].data.eae020 = (response.data[i])[0].eae020;
		grid1Data[i].data.ekb011 = (response.data[i])[0].ekb011;//调整金额
		grid1Data[i].data.eaz002 = (response.data[i])[0].eaz002;//审核标志
		grid1Data[i].data.aae016 = (response.data[i])[0].aae016;//复核状态
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;	
	document.all.aaz272.value = ds.itemAt(rowIndex).get("aaz272");
	
 	document.all.aae044.value = ds.itemAt(rowIndex).get("aae044");
 	document.all.aae030.value = ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value = ds.itemAt(rowIndex).get("aae031");
	document.all.akb065.value = ds.itemAt(rowIndex).get("akb065");
	document.all.ekb009.value = ds.itemAt(rowIndex).get("ekb009");
	document.all.akb079.value = ds.itemAt(rowIndex).get("akb079");
	document.all.ekb014.value = ds.itemAt(rowIndex).get("ekb014");
	document.all.ekb015.value = ds.itemAt(rowIndex).get("ekb015");
	document.all.akb068.value = ds.itemAt(rowIndex).get("akb068");
	document.all.ekb001.value = ds.itemAt(rowIndex).get("ekb001");
	document.all.ekb002.value = ds.itemAt(rowIndex).get("ekb002");
	document.all.ekb005.value = ds.itemAt(rowIndex).get("ekb005");
	document.all.ekb003.value = ds.itemAt(rowIndex).get("ekb003");
	document.all.ekb017.value = ds.itemAt(rowIndex).get("ekb017");
	document.all.ekb004.value = ds.itemAt(rowIndex).get("ekb004");
	document.all.ekb018.value = ds.itemAt(rowIndex).get("ekb018");
	document.all.ekb019.value = ds.itemAt(rowIndex).get("ekb019");
	document.all.akb094.value = ds.itemAt(rowIndex).get("akb094");
	document.all.akb082.value = ds.itemAt(rowIndex).get("akb082");
	document.all.akb090.value = ds.itemAt(rowIndex).get("akb090");
	document.all.akb069.value = ds.itemAt(rowIndex).get("akb069");
	document.all.akc264.value = ds.itemAt(rowIndex).get("akc264");
	document.all.akc2641.value=ds.itemAt(rowIndex).get("akc264");
    document.all.ekb011.value = ds.itemAt(rowIndex).get("ekb011");
	 document.all.eaz002.value = ds.itemAt(rowIndex).get("eaz002");// 审核状态 为 1 的 表示审核通过
	if(ds.itemAt(rowIndex).get("eaz002") == "1" && (ds.itemAt(rowIndex).get("aae016") == "0"||ds.itemAt(rowIndex).get("aae016") == "1")){
		document.all.ekb011.disabled = true;	
	}
	if(ds.itemAt(rowIndex).get("eaz002") == "0" || ds.itemAt(rowIndex).get("aae016") == "2"){
		document.all.ekb011.disabled = false;
	}
//	var aaz272 = document.all.aaz272.value;
//	if(ds.itemAt(rowIndex).get("eka024") == "1"){
//		odin.billPrint("YW03010013","","ID "+aaz272,true);
//	}else{
//		odin.billPrint("YW03010021","","ID "+aaz272,true);
//	}
}

function save(){
 	if(document.all.eaz002.value == "1"){
 		alert("数据已审核通过！不能再次操作！");
 		return null;	
 	}
	document.all.flag.value = "1";
	
	odin.submit(document.MaterMonthSettlementVerifyFrom,saveSuccess,null);
}
function saveSuccess(){
	odin.formClear(MaterMonthSettlementVerifyFrom);
	alert("审核通过！");
	onQuery();
//	var aaz272 = document.all.aaz272.value;
//	if(aaz272 == null || aaz272 == ""){
//		alert("请选中审核数据！");
//	}
	
	//else if(document.all.eka024.value == "1"){
	//	odin.billPrint("YW03010013","","ID "+aaz272,true);
	//}else{
    //		odin.billPrint("YW03010021","","ID "+aaz272,true);
    //	}
}
function saveNoPass(){
	if(document.all.eaz002.value == "1"){
		alert("数据已审核通过！不能再次操作！");
		return null;	
	}
	document.all.flag.value = "2";
	
	odin.submit(document.MaterMonthSettlementVerifyFrom,saveNoPassSuccess,null);
}
function saveNoPassSuccess(){
	alert("审核不通过！");
	odin.formClear(MaterMonthSettlementVerifyFrom);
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

function foreSee(){
	
}

function ekb011change(obj){
 	 var ekb011=document.all.ekb011.value;
	 var akc2641=document.all.akc2641.value;
	 

if(odin.round((akc2641-ekb011),4)<0){
	alert("请输入正确扣款金额");
	document.all.ekb011.value='0';
	document.all.akc264.value=document.all.akc2641.value;
	 
	return;
}
 	document.all.akc264.value =odin.round((document.all.akc2641.value-document.all.ekb011.value),4)  ;
}

function openQueryList(){
	var obj ={};
	obj.aae030 = document.all.aae030.value;
	obj.aae031 = document.all.aae031.value;
	obj.aaz107 = document.all.aaz107.value;
	obj.eka024 = document.all.eka024.value;
	
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/expenseverify/ExpenseVerifyForQuery.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
}

