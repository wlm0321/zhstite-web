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
		qemDTO.akb022 = document.all.akb0221.value;
		qemDTO.param1 = MDParam.param1;
		//odin.formClear(document.AllocateMonthlyDrgsReverifyForm);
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
		grid1Data[i].data.aae008=(response.data[i])[1].aae008;
		grid1Data[i].data.aae009=(response.data[i])[1].aae009;
		grid1Data[i].data.aae010=(response.data[i])[1].aae010;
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
		grid1Data[i].data.ekb003=(response.data[i])[0].ekb003;
		grid1Data[i].data.akb079=(response.data[i])[0].akb079;
		grid1Data[i].data.ekb014=(response.data[i])[0].ekb014;
		grid1Data[i].data.ekb015=(response.data[i])[0].ekb015;//住院卡付合计
		grid1Data[i].data.ake046=(response.data[i])[0].ake046;//共济账户支出
		grid1Data[i].data.akb094=(response.data[i])[0].akb094;
		grid1Data[i].data.akb069=(response.data[i])[0].akb069;
		grid1Data[i].data.ekb017 = (response.data[i])[0].ekb017;
		grid1Data[i].data.akc264 = (response.data[i])[0].akc264;
		grid1Data[i].data.eae020 = (response.data[i])[0].eae020;
		grid1Data[i].data.ekb011 = (response.data[i])[0].ekb011;//调整金额
		grid1Data[i].data.eaz002 = (response.data[i])[0].eaz002;//审核标志
		grid1Data[i].data.aae016 = (response.data[i])[0].aae016;//复核状态
		grid1Data[i].data.ekb020 = (response.data[i])[0].ekb020;//
		grid1Data[i].data.ekb028 = (response.data[i])[0].ekb028;// 
		grid1Data[i].data.ekb029 = (response.data[i])[0].ekb029;// 
		grid1Data[i].data.ekb027 = (response.data[i])[0].ekb027;
		grid1Data[i].data.ekb021 = (response.data[i])[0].ekb021;
		grid1Data[i].data.ekb022 = (response.data[i])[0].ekb022;
		grid1Data[i].data.aae013 = (response.data[i])[0].aae013;
		grid1Data[i].data.ake056 = (response.data[i])[0].ake056;
		
		grid1Data[i].data.eae020 = (response.data[i])[0].eke108;
		grid1Data[i].data.ekb036 = (response.data[i])[0].ekb036;
		grid1Data[i].data.ekb034 = (response.data[i])[0].ekb034;
		grid1Data[i].data.ekb016 = (response.data[i])[0].ekb016;
		grid1Data[i].data.akb070 = (response.data[i])[0].akb070;
    	grid1Data[i].data.akb071 = (response.data[i])[0].akb071;
		
		grid1Data[i].data.ekb102 = (response.data[i])[0].ekb102;
    	grid1Data[i].data.ekb103 = (response.data[i])[0].ekb103;
    	grid1Data[i].data.ekb104 = (response.data[i])[0].ekb104;
    	grid1Data[i].data.ekb105 = (response.data[i])[0].ekb105;
    	grid1Data[i].data.ekb106 = (response.data[i])[0].ekb106;
    	grid1Data[i].data.ekb107 = (response.data[i])[0].ekb107;
    	grid1Data[i].data.ekb108 = (response.data[i])[0].ekb108;
    	
		var eke133;
		if(!(response.data[i])[0].eke133){
			eke133=0;
		}else{
			eke133=(response.data[i])[0].eke133;
		}
		
		if(document.all.eae0201.value == "25"){
			grid1Data[i].data.ekb001 = 0;
			grid1Data[i].data.ekb001a = (response.data[i])[0].ekb001+eke133;
		}else{
			grid1Data[i].data.ekb001 = (response.data[i])[0].ekb001;
			grid1Data[i].data.ekb001a = eke133;
		}
		grid1Data[i].data.ekb001b = (response.data[i])[0].ekb001+eke133;
		
		grid1Data[i].data.ekb038 = (response.data[i])[0].ekb038;
		grid1Data[i].data.ekb039 = (response.data[i])[0].ekb039;
	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;	
	
	document.all.ekb103.value = ds.itemAt(rowIndex).get("ekb103");
	document.all.ekb104.value = ds.itemAt(rowIndex).get("ekb104");
	document.all.ekb105.value = ds.itemAt(rowIndex).get("ekb105");
	document.all.ekb106.value = ds.itemAt(rowIndex).get("ekb106");
	document.all.ekb108.value = ds.itemAt(rowIndex).get("ekb108");
	
	document.all.ekb036.value = ds.itemAt(rowIndex).get("ekb036");
	document.all.ekb034.value = ds.itemAt(rowIndex).get("ekb034");
	document.all.ekb016.value = ds.itemAt(rowIndex).get("ekb016");
	document.all.ekb001.value = ds.itemAt(rowIndex).get("ekb001");
	document.all.ekb001a.value = ds.itemAt(rowIndex).get("ekb001a");
	document.all.ekb001b.value = ds.itemAt(rowIndex).get("ekb001b");
	
	document.all.aaz272.value = ds.itemAt(rowIndex).get("aaz272");
 	document.all.aae044_1.value = ds.itemAt(rowIndex).get("aae044");
 	document.all.aae030_1.value = ds.itemAt(rowIndex).get("aae030");
	document.all.aae031_1.value = ds.itemAt(rowIndex).get("aae031");
	document.all.akb065.value = ds.itemAt(rowIndex).get("akb065");
	document.all.ekb009.value = ds.itemAt(rowIndex).get("ekb009");
	document.all.akb079.value = ds.itemAt(rowIndex).get("akb079");
	document.all.ekb014.value = ds.itemAt(rowIndex).get("ekb014");
	document.all.ekb015.value = ds.itemAt(rowIndex).get("ekb015");
	document.all.ake046.value = ds.itemAt(rowIndex).get("ake046");
	document.all.akb068.value = ds.itemAt(rowIndex).get("akb068");
	document.all.ekb001.value = ds.itemAt(rowIndex).get("ekb001");
	document.all.ekb002.value = ds.itemAt(rowIndex).get("ekb002");
	document.all.ekb005.value = ds.itemAt(rowIndex).get("ekb005");
	document.all.ekb003.value = ds.itemAt(rowIndex).get("ekb003");
	document.all.ekb017.value = ds.itemAt(rowIndex).get("ekb017");
	document.all.ekb004.value = ds.itemAt(rowIndex).get("ekb004");
	document.all.akb094.value = ds.itemAt(rowIndex).get("akb094");
	document.all.akb082.value = ds.itemAt(rowIndex).get("akb082");
	document.all.akb090.value = ds.itemAt(rowIndex).get("akb090");
	document.all.akb069.value = ds.itemAt(rowIndex).get("akb069");
	document.all.akc264.value = ds.itemAt(rowIndex).get("akc264");
	document.all.akc2641.value=ds.itemAt(rowIndex).get("akc264");
	document.all.aae013.value = ds.itemAt(rowIndex).get("aae013");
	document.all.eaz002.value = ds.itemAt(rowIndex).get("eaz002");
	document.all.ekb020.value = ds.itemAt(rowIndex).get("ekb020");
	document.all.ekb028.value = ds.itemAt(rowIndex).get("ekb028");
	document.all.ekb011.value = ds.itemAt(rowIndex).get("ekb011");
	document.all.ekb029.value = ds.itemAt(rowIndex).get("ekb029");
	document.all.ekb027.value = ds.itemAt(rowIndex).get("ekb027");
	document.all.ekb021.value = ds.itemAt(rowIndex).get("ekb021");
	document.all.ekb022.value = ds.itemAt(rowIndex).get("ekb022");
	document.all.aae016.value = ds.itemAt(rowIndex).get("aae016");
	document.all.akb070.value = ds.itemAt(rowIndex).get("akb070");
	document.all.akb071.value = ds.itemAt(rowIndex).get("akb071");
	
	document.all.ekb038.value = ds.itemAt(rowIndex).get("ekb038");
	document.all.ekb039.value = ds.itemAt(rowIndex).get("ekb039");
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
	
	odin.submit(document.AllocateMonthlyDrgsReverifyForm,saveSuccess,null);
}
function saveSuccess(){
	odin.formClear(AllocateMonthlyDrgsReverifyForm);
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
	odin.submit(document.AllocateMonthlyDrgsReverifyForm,saveNoPassSuccess,null);
}
function saveNoPassSuccess(){
	alert("审核不通过！");
	odin.formClear(AllocateMonthlyDrgsReverifyForm);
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

function ekb011change(obj){
	var ekb011=document.all.ekb011.value;
	var akc2641=document.all.akc2641.value;
	if(odin.round((ekb011),4)<0){
		if(!confirm("确认调增吗！"+"\n"+"执行修改点 “确定”")){
	   		document.all.ekb011.value='0';
	   		document.all.akc264.value=document.all.akc2641.value;
	   		return;	  
	  	}
	   	document.all.ekb011.style.background="#EEEE00"; 
	}
	if(odin.round((ekb011),4)>0){
		if(!confirm("确认调减吗！"+"\n"+"执行修改点 “确定”")){
   			document.all.ekb011.value='0';
   			document.all.akc264.value=document.all.akc2641.value;
			return;	  
	  	}
	    document.all.ekb011.style.color="#FF0000"; 	
	}
	if(odin.round((akc2641-ekb011),4)<0){
		alert("请输入正确扣款金额");
		document.all.ekb011.value='0';
		document.all.akc264.value=document.all.akc2641.value;
		return;
	}
 	document.all.akc264.value =odin.round((document.all.akc2641.value-document.all.ekb011.value),4);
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
	  	odin.submit(document.AllocateMonthlyDrgsReverifyForm,saveallSuccess,null);
  	}
}
function saveallSuccess(){
	alert("操作成功");
	odin.formClear(AllocateMonthlyDrgsReverifyForm);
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



