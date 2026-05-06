 function openOutMedOrgMgmtQuery1 (){
 	var obj={}
 	obj.f=1;
 	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/outmedorgmgmt/outmedorgmgmt.jsp?",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:40");	
//	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
 	if(rs){
  	 var aae044 =rs.aae044.replace("~~","").split("~");
 	 if(aae044[0]==''){
 	 	return;
	 } 
	 var aaz107 =rs.aaz107.replace("~~","").split("~");
	 if(aae044.length!=aaz107.length){
	 	alert("数据异常");
	 }
 	 for (var k=0;k<aae044.length;k++){
  	 	if(document.all.akb021_1.value==''){
 	 		 document.all.akb021_1.value=aae044[k] ;
		     document.all.akb0201.value =aaz107[k];	
		     continue;
	 	}
	 		if(document.all.akb021_2.value==''){
 	 		 document.all.akb021_2.value=aae044[k] ;
		     document.all.akb0202.value =aaz107[k];	
		     continue;
	 	}
	 	
	 }
			
		}
		
 }
 
  function openOutMedOrgMgmtQuery2 (){
 	var obj={}
 	obj.f=1;
 	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/outmedorgmgmt/outmedorgmgmt.jsp?",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:40");	
//	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
 	if(rs){
  	 var aae044 =rs.aae044.replace("~~","").split("~");
 	 if(aae044[0]==''){
 	 	return;
	 } 
	 var aaz107 =rs.aaz107.replace("~~","").split("~");
	 if(aae044.length!=aaz107.length){
	 	alert("数据异常");
	 }
 	 for (var k=0;k<aae044.length;k++){
 	 		 document.all.aae044.value=aae044[k] ;
		     document.all.aaz286.value =aaz107[k];	
		     continue;

	 	
	 }
			
		}
		
 }
  
 
//  function   getKc49Success(response){
//   
//  	var size=response.data.length;
//   if(size==1){
//		document.all.ake004_1.value = response.data[0].aae004;
//		document.all.ake005_1.value = response.data[0].aae005;	 
//	}
//	 
//  }
  
 	 
  
 function getKc42Success(response){
	var size = response.data.length;
	 
	if(size==1 ){
		document.all.aaz286.value = response.data[0].aaz286;
		var params = {};
	  	params.querySQL = " select * from kb01 where aaz107="+response.data[0].aaz286;
	    params.sqlType = "SQL";
//	    odin.alert(params);
	    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	    var data = odin.ext.decode(req.responseText).data.data;   
    	if(data!=null&&data.length>0){
    		selectData = new Array(data.length);
    		document.all.aae044.value = data[0].aae044;
    	}
	}
 }
 
var click_name=1;
function checkRetrieAdminAudit(response){
    var projid =  document.all.projid.value;
 
	odin.ext.getCmp('grid1').store.removeAll();
	document.all.thisForm.reset();  
	
	var aac001 = response.aac001;
	document.all.eac001.value = response.eac001;
	document.all.aae135.value = response.aae135;
	document.all.aac003.value = response.aac003;
	document.all.aac001.value = aac001;
    if(projid != null && projid != "null"){
    	document.all.projid.value=projid;
    }
	  var qemDTO = {};
	  qemDTO.aac001 = aac001;
 
//      document.all.aae006.readOnly=false;
  	  odin.ext.getCmp('aaa170_combo').enable();
      odin.ext.getCmp('eae055_combo').enable();
      
      document.all.aka083.value ='32';
      qemDTO.aka083='32';
      
  	  getHisPatientInfo(qemDTO,succfun,null,null,null);
  	   
  	  //获取医保联系手机
	  getEac101yb(aac001,getEac101ybSuccess,null);
	  //获取医保其他联系电话
	  getAae014yb(aac001,getaae014ybSuccess,null);
	  //获取绑定手机
	  getTelToAcc001(aac001,getTelToAcc001Success,null);
	  //获取养老待遇联系电话
	  getAae005dy(aac001,getAae005dySuccess,null);
      //获取跑一次数据
      if(projid != null && projid != "null"){
    	getprojid(projid,getProjidSuccess,null);
    }
} 
function getProjidSuccess(response){
     
     var aae030=response.data[0].aae030;
	 var aae031=response.data[0].aae031;
	 var aaa027=response.data[0].aaa027;
	 var akb020=response.data[0].akb020;
	 var aae044=response.data[0].aae044;
	 
	 if(aae030!=null && aae030 != ""){ 
	  document.all.aae030.value= aae030;
	 }
	 if(aae031!=null && aae031 != ""){ 
	 	document.all.aae031.value = aae031;
	 }
     if(aaa027!=null && aaa027 != ""){ 
	 	odin.setSelectValue("eae055",aaa027.toString().substr(0,2)); 
	 	odin.setSelectValue("aaa170",aaa027);
	 }
	  if(aae044!=null && aae044 != ""){ 
	 	document.all.aae044.value = aae044
	 }
     if(akb020!=null && akb020 != ""){ 
	 	document.all.aaz286.value = akb020
	 }
	
//     odin.setSelectValue("aae044",response.data[0].aae044); 
//	 document.all.aaz107.value=akb020;  
}

function checkRetrieAdminAuditverify(response){
 
 
	odin.ext.getCmp('grid1').store.removeAll();
	document.all.PatientRelocatedRegForm1.reset();  
	
	
	if(response.aac001!=null){
		var aac001=response.aac001;
    	var aac003=response.aac003;	
	    document.all.aac001.value=aac001;
	    document.all.aac003.value=aac003;
   		document.all.eac001.value=response.eac001;
   		document.all.aae135.value=response.aae135;
	}else{
		var aac001 = 0;
	}
	  var qemDTO = {};
	  qemDTO.aac001 = aac001;
 
//      document.all.aae006.readOnly=false;
  	  odin.ext.getCmp('aaa170_combo').enable();
      odin.ext.getCmp('eae055_combo').enable();
      
      document.all.aka083.value ='32';
      qemDTO.aka083='32';
      
  	getHisPatientInfoverify(qemDTO,succfunverify,null);
  	   
  	//获取医保联系手机
	getEac101yb(aac001,getEac101ybSuccess,null);
	//获取医保其他联系电话
	getAae014yb(aac001,getaae014ybSuccess,null);
	//获取绑定手机
	getTelToAcc001(aac001,getTelToAcc001Success,null);
	//获取养老待遇联系电话
	getAae005dy(aac001,getAae005dySuccess,null);
 
}

function getEac101ybSuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.eac101.value = response.data;
	}
}
function getaae014ybSuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.aae0142.value = response.data;
	}
}
function getTelToAcc001Success(response){
	if(response.data !=null && response.data != "" ){
		document.all.tel.value = response.data;
	}
}
function getAae005dySuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.aae005dy.value = response.data;
	}
}

function checktime(){
	var temp=document.all.aae013.value;
	var aae030=document.all.aae030.value.replace(/\s|\-/g, "");
	var d = Date.parseDate(aae030,'Ymd');
	var fDate=new Date(d.valueOf());
	fDate.setMonth(fDate.getMonth()+24);
	document.all.aae031.value=fDate.format("Y-m-d");
}
 
function succfun (response){
	 if((response.data.flag == "-1")){
      if(!confirm("该人员当前时间不享受医疗待遇！"+"\n"+"执行修改点 “确定”")){
      	    odin.reset();
	  } 
  
	} 
	var gridStore=Ext.getCmp("grid1").store;
	var gridData=new Array(response.data.hisPatientRelocatedList.length);

	for(var i=0;i<response.data.hisPatientRelocatedList.length;i++){	
		gridData[i]=new Ext.data.Record({});
        gridData[i].data.aae016=(response.data.hisPatientRelocatedList[i][0]).aae016;
          gridData[i].data.aae013=(response.data.hisPatientRelocatedList[i][0]).aae013;
//		gridData[i].data.aae006=(response.data.hisPatientRelocatedList[i][1]).aae006;
		gridData[i].data.aae007=(response.data.hisPatientRelocatedList[i][1]).aae007;
	    gridData[i].data.aaa170=(response.data.hisPatientRelocatedList[i][1]).aaa130;
	 	 gridData[i].data.aac001=(response.data.hisPatientRelocatedList[i][1]).aac001;
	 	 gridData[i].data.aac003=(response.data.hisPatientRelocatedList[i][2]).aac003;
	  var aae030=(response.data.hisPatientRelocatedList[i][0]).aae030;
	  var aae031=(response.data.hisPatientRelocatedList[i][0]).aae031;
	 var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
	 var b="";
	 
	 if(aae031=="0"){
	 	b="";
	 }else{
	  b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
		
	 }
	    gridData[i].data.aae030=a;
	   gridData[i].data.aae031=b;
	
	    gridData[i].data.aaz267=(response.data.hisPatientRelocatedList[i][0]).aaz267;
	    gridData[i].data.aaz308=(response.data.hisPatientRelocatedList[i][0]).aaz308;
	    gridData[i].data.aae004=(response.data.hisPatientRelocatedList[i][1]).aae004;
	    gridData[i].data.aae005=(response.data.hisPatientRelocatedList[i][1]).aae005;
	if(gridData[i].data.aae016=='0'){
    		gridData[i].data.ywlx = "新增";
    	}else if(gridData[i].data.aae016=='4'){
    		gridData[i].data.ywlx = "修改";
    	}else if(gridData[i].data.aae016=='5'){
    		gridData[i].data.ywlx = "删除";
    	}
	}gridStore.removeAll();
	gridStore.add(gridData);
	
}
 
 function succfunverify (response){
	 if((response.data.flag == "-1")){
      if(!confirm("该人员当前时间不享受医疗待遇！"+"\n"+"执行修改点 “确定”")){
      	    odin.reset();
	  } 
  
	} 
	var gridStore=Ext.getCmp("grid1").store;
	var gridData=new Array(response.data.hisPatientRelocatedList.length);

	for(var i=0;i<response.data.hisPatientRelocatedList.length;i++){	
		gridData[i]=new Ext.data.Record({});
        gridData[i].data.aae016=(response.data.hisPatientRelocatedList[i][0]).aae016;
        gridData[i].data.aae013=(response.data.hisPatientRelocatedList[i][0]).aae013;
//		gridData[i].data.aae006=(response.data.hisPatientRelocatedList[i][1]).aae006;
		gridData[i].data.aae007=(response.data.hisPatientRelocatedList[i][1]).aae007;
	    gridData[i].data.aaa170=(response.data.hisPatientRelocatedList[i][1]).aaa130;
	 	gridData[i].data.aac001=(response.data.hisPatientRelocatedList[i][1]).aac001;
	 	gridData[i].data.aac003=(response.data.hisPatientRelocatedList[i][2]).aac003;
	    var aae030=(response.data.hisPatientRelocatedList[i][0]).aae030;
	    var aae031=(response.data.hisPatientRelocatedList[i][0]).aae031;
	    var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
	    var b="";
	    if(aae031=="0"){
		 	b="";
		 }else{
		  b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
			
		 }
	    gridData[i].data.aae030=a;
	    gridData[i].data.aae031=b;
	
	    gridData[i].data.aaz267=(response.data.hisPatientRelocatedList[i][0]).aaz267;
	    gridData[i].data.aaz308=(response.data.hisPatientRelocatedList[i][0]).aaz308;
	    gridData[i].data.aae004=(response.data.hisPatientRelocatedList[i][1]).aae004;
	    gridData[i].data.aae005=(response.data.hisPatientRelocatedList[i][1]).aae005;
	    gridData[i].data.aae189=(response.data.hisPatientRelocatedList[i][0]).aae189;
	if(gridData[i].data.aae016=='0'){
    		gridData[i].data.ywlx = "新增";
    	}else if(gridData[i].data.aae016=='4'){
    		gridData[i].data.ywlx = "修改";
    	}else if(gridData[i].data.aae016=='5'){
    		gridData[i].data.ywlx = "删除";
    	}
	}gridStore.removeAll();
	gridStore.add(gridData);
	
}
 
function doDbClick(grid,rowIndex,event){
		var ds=grid.store.data;
		
		 document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
		document.all.aac001.value=ds.itemAt(rowIndex).get("aac001");
		document.all.aac003.value=ds.itemAt(rowIndex).get("aac003");
	     document.all.aaz267.value=ds.itemAt(rowIndex).get("aaz267");
	   
	      document.all.aae007.value=ds.itemAt(rowIndex).get("aae007");
	      document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
 
	      document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
	      document.all.aaz308.value=ds.itemAt(rowIndex).get("aaz308");
//	      document.all.aae004.value=ds.itemAt(rowIndex).get("aae004");
//	      document.all.aae005.value=ds.itemAt(rowIndex).get("aae005");
	     var qemDTO={};
	    qemDTO.aaz267 = document.all.aaz267.value;
	    getKc42(qemDTO,getKc42Success,null);
//	   getKc45(qemDTO,getKc49Success,null);
	    
  
//  document.all.aae006.readOnly=true;
  	//  odin.ext.getCmp('aaa170_combo').disable();
  	//  odin.ext.getCmp('eae055_combo').disable();
  	  odin.loadDataForSelectStore('aaa170','EAE056',null,null);
      odin.setSelectValue("aaa170",ds.itemAt(rowIndex).get("aaa170"));
       	var params = {};
	  	params.querySQL = " select * from v_aa10 where aaa100='EAE056' and aaa102='"+ds.itemAt(rowIndex).get("aaa170")+"'";
	    params.sqlType = "SQL";
//	    odin.alert(params);
	    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	    var data = odin.ext.decode(req.responseText).data.data;   
    	if(data!=null&&data.length>0){
    		selectData = new Array(data.length);
    		odin.setSelectValue("eae055",data[0].aaa105);   		 
    	}
    	
    	 
	}
	

function clear(){
	var showResult = function(btn){    
		if(btn=="ok"){
			odin.reset();
			document.getElementById("aae013").value = "";
		}        
	}
	odin.confirm("确定清空！",showResult,"提示!");	
}

//信息保存
function doSave(){ 
	document.all.flag.value='2';
	if(document.all.aac001.value==null){
     	alert("人员不能为空！");
	    return false;   
    }
    if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
       alert("开始时间不能为空!");
       return false;   
    }
   
  	var chrDTO={}
    var thisTime =document.all.aae031.value.replace(/-/g,"");
	chrDTO.aac001=document.all.aac001.value;
 
	chrDTO.aaz267=document.all.aaz267.value;	
	chrDTO.aae031=thisTime;
	chrDTO.aka083=document.all.aka083.value;
//	 chrDTO.flaglbf=MDParam.param2;
//	 chrDTO.aka083=MDParam.param1;
    chrDTO.aae030=document.all.aae030.value.replace(/-/g,"");
    chrDTO.aaa130=document.all.aaa170.value;
 	checkPatRelReg(chrDTO,succfun1,null,null,null);
    
   
}	

//信息修改
function doSave1(){ 
	document.all.flag.value='3';
	if(document.all.aac001.value==null){
     	alert("人员不能为空！");
	    return false;   
    }
    if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
       alert("开始时间不能为空!");
       return false;   
    }
   
  	var chrDTO={}
    var thisTime =document.all.aae031.value.replace(/-/g,"");
	chrDTO.aac001=document.all.aac001.value;
 
	chrDTO.aaz267=document.all.aaz267.value;	
	chrDTO.aae031=thisTime;
	chrDTO.aka083=document.all.aka083.value;
//	 chrDTO.flaglbf=MDParam.param2;
//	 chrDTO.aka083=MDParam.param1;
    chrDTO.aae030=document.all.aae030.value.replace(/-/g,"");
 	checkPatRelReg(chrDTO,succfun1,null,null,null);
    
   
}
function audit(){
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
	  	   return false;
	  	}else{
			odin.getGridJsonData("grid1");
			document.all.auditFlag.value="1";
			odin.submit(document.all.PatientRelocatedRegForm1,auditsuccess,null);
	  	}
}

function auditsuccess(response){
	alert("审核成功!");
	checkRetrieAdminAuditverify(response);
	 
}

function audit1(){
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
	  	   return false;
	  	}else{
			odin.getGridJsonData("grid1");
			document.all.auditFlag.value="2";
			odin.submit(document.all.PatientRelocatedRegForm1,auditsuccess,null);
	  	}
}

function doSaveSuccess(){
	 
	alert("操作成功！");
	 
 
	  var qemDTO = {};
	  qemDTO.aac001 = document.all.aac001.value;
	    qemDTO.eae020 = document.all.eae020.value ;
	//    document.all.aae006.readOnly=false;
    	  odin.ext.getCmp('aaa170_combo').enable();
	  odin.ext.getCmp('eae055_combo').enable();
	  qemDTO.aka083=document.all.aka083.value;
	   qemDTO.flaglbf=MDParam.param2;
  	  getHisPatientInfo(qemDTO  ,succfun,null,null,null);
	
 	document.all.thisForm.reset();  
  	   document.all.aac001.value=qemDTO.aac001;
	  document.all.eae020.value  = qemDTO.eae020;
	
}
//删除信息
function deleteInfo(){
	
	if(document.all.aaz267.value != null){
		document.all.flag.value = "1";
		odin.submit(document.all.thisForm,delSuccess,dofail,null);
	}else{
		alert("请先选择异地安置登记信息！");
		
	}
 

	 
}
 
function delSuccess(){
	alert("操作成功！");
	 
	odin.ext.getCmp('grid1').store.removeAll();
var	qemDTO={}
qemDTO.aac001= document.all.aac001.value;
 
qemDTO.eae020= document.all.eae020.value; 
 
qemDTO.aka083=document.all.aka083.value;
qemDTO.flaglbf=MDParam.param2;
	 getHisPatientInfo(qemDTO,succfun,null,null,null);
	document.all.thisForm.reset();  
	   document.all.aac001.value=qemDTO.aac001;
	  document.all.eae020.value  = qemDTO.eae020;
//	  document.all.aae006.readOnly=false;
  	   	  odin.ext.getCmp('aaa170_combo').enable();
	  odin.ext.getCmp('eae055_combo').enable();
	
	 
	
}

function printInfo(){
	var aae013=document.all.aae013.value;
	var aaz267=document.all.aaz267.value;
	if(aaz267==""||aaz267==null){
		alert("请选择数据");
		return false;
	}
	odin.billPrint("JX03010049","","aaz267 "+aaz267,true);
}


//判断是不是电话号码
function isPhone(obj){
	var str=obj.value;
 
	var reg=/(^[0-9]{3,4}-[0-9]{3,8}$)|(^[0-9]{3,8}$)|(^([0-9]{3,4})[0-9]{3,8}$)|(^0{0,1}13[0-9]{9}$)/
	var flag = reg.test(str);
	if(flag == false){
		alert("电话号码有问题！");
		obj.value="";
	//	obj.focus();
	}
}

function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
	checktime();
}

function doAae031(obj){
 
	if(document.all.aac001.value=="null"){
		alert("请先选择人员");
		return;
	}
	doTime(obj);
	   
	if(obj.value==""){
		return false;
	}
	 if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "")=="--"||document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "")<1){
	 	alert("请选择开始时间");
	 	return;       
	 }
	var thisTime = obj.value.replace(/-/g,"");
 
	if(thisTime<document.all.aae030.value.replace(/-/g,"")){
	alert("开始时间不能大于结束时间！");
	 
		obj.value="";
	}

}
  function succfun1 (response){
  	if(response.data.l1>0){
  		alert("此段时间已存在登记记录");
  		document.all.aae031.value="";
  		return;
  	}
  //	alert(document.all.aaz267.value);
  	//if(document.all.aaz267.value!=null&&document.all.aaz267.value!=''){
	//	document.all.flag.value='3'; //修改
	//}else{
	//	document.all.flag.value='2'; //登记
	//}
   	
  //	 document.all.flag.value = "2";//登记 
//    document.all.aka083.value =MDParam.param1;
	odin.submit(document.all.thisForm,doSaveSuccess,dofail);	
  }
   function dofail (response){
   	odin.showErrorMessage(response);
   	odin.reset();
   }
  
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
} 
 
      function eae055Change(){
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('aaa170','EAE056',null,filter);
		odin.setSelectValue("aaa170","");
	}
	
	function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

 function checkdate(obj){
 	var names = window.event.srcElement.name;
 	var objleng =obj.value.length;
 	if(controlDate(obj,objleng)==false){
 		  document.all(names).value ="";
 		  document.all(names).focus();
 	}
 }
	
	 function open1 (){
	 document.all.akb021_1.value ='';
		document.all.akb0201.value  = '';
	 }
	 
	  function open2 (){
	 document.all.aae044.value ='';
		document.all.aaz286.value  = '';
	 }
	
	function printInfo1(){
	var aaz267=document.all.aaz267.value;
	if(aaz267==""||aaz267==null){
		alert("请选择数据");
		return false;
	}
	odin.billPrint("JX03010106","","aaz267 "+aaz267,true);
}  

function printInfoNew(){
	var aaz267=document.all.aaz267.value;
	if(aaz267==""||aaz267==null){
		alert("请选择数据");
		return false;
	}
	odin.billPrint("JX03010202","","aaz267 "+aaz267,true);
}
	
	

