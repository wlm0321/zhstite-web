var rowNum = null;
	  
	function doClick(grid,rowIndex,e){
		rowNum = rowIndex;  
		alert(rowNum);
	}
function checkRetrieAdminAudit(response){
	document.all.aac001.value = response.aac001;
	document.all.eac001.value = response.eac001;
	document.all.aac003.value = response.aac003;
}
//信息保存
function save(){
	var aaz267=document.all.aaz267.value;
	if(aaz267!=null && aaz267!=''){
		odin.alert("修改数据不允许点新增");
		return;
	}
	odin.submit(transactMedicinalRecordRegisterForm,doSaveSuccess,dofail);
}

function update(){
	var aaz267=document.all.aaz267.value;
	if(aaz267==null || aaz267=='' || aaz267<=0 ){
		odin.alert("请选择记录修改之后再进行更新操作");
		return;
	}
	document.all.flag.value="1";
	odin.submit(transactMedicinalRecordRegisterForm,doSaveSuccess,dofail);
}

function deleteInfo(){
	document.all.flag.value="2";
	odin.submit(transactMedicinalRecordRegisterForm,doSaveSuccess,dofail);
}

function getInfo(){
	
}
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
} 

function doSaveSuccess(){
	 
	alert("谈判药品备案登记成功！");
	odin.reset();
 
//	  var qemDTO = {};
//	  qemDTO.aac001 = document.all.aac001.value;
//	    qemDTO.eae020 = document.all.eae020.value ;
//	    document.all.aae006.readOnly=false;
//    	  odin.ext.getCmp('aaa170_combo').enable();
//	  odin.ext.getCmp('eae055_combo').enable();
//	  qemDTO.aka083=document.all.aka083.value;
//	   qemDTO.flaglbf=MDParam.param2;
//  	  getHisPatientInfo(qemDTO  ,succfun,null,null,null);
//	
 	document.all.thisForm.reset();  
//  	   document.all.aac001.value=qemDTO.aac001;
//	  document.all.eae020.value  = qemDTO.eae020;
}

   function dofail (response){
   	odin.showErrorMessage(response);
   	odin.reset();
   }
//查询人员之后调用校验程序
function doSelect(record){
	var aac001=record.aac001;
	if(aac001==null || aac001==''){
		alert("请先选择人员！");
		return;
	}
	document.all.flag.value="";
	checkPerson(aac001,checkPersonSucc,checkPersonFail);
}
function doReset(){
	odin.reset();
	return;
}

//校验人员信息
function checkPersonSucc(response){
	if(response.data==null){
		alert("没查询到人员基本信息！");
		odin.reset();
		return;
	}
    document.all.aac001.value=response.data.aac001;
	
	var message=response.data.message;
	if(message!=null&&message!=""){
		if(confirm(message)){
			takeInfo(response.data.aac001,takeSucc,takeFail);
		}
	}
}

function takeFail(response){
	odin.showErrorMessage(response);
}

function takeSucc(response){
	if(response.data==null){
		alert("没查询到人员基本信息！");
		odin.reset();
		return;
	}
	
	//判断是否具有校验不通过的信息
	if(response.data.message!=null&&response.data.message!=""){
		alert(response.data.message);
		odin.reset();
		return;
	}
	//alert(response.data.aac001);
	
	//界面赋值基本信息
	document.all.aac001.value=response.data.aac001;
	
}


function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}


function succfun1 (response){
  	if(response.data.l1>0){
  		alert("此段时间已存在登记记录");
  		document.all.aae031.value="";
  		return;
  	}
  	else if(response.data.lbfflag>0){
  		odin.confirm("该人员为老办法人员，请注意！选'确定'继续保存，否则选'取消'",docheck,"提示");
  	}
  	else{
		document.all.flag.value = "2";//登记
	    document.all.aka083.value = MDParam.param1;
		odin.submit(document.all.thisForm,doSaveSuccess,dofail);	
  	}
}
function docheck(btn){
	if(btn=="ok"){
		document.all.flag.value = "2";//登记
    	document.all.aka083.value =MDParam.param1;
		odin.submit(document.all.thisForm,doSaveSuccess,dofail);	
    }
    else{
    	odin.reset();
	}
}
function dofail (response){
   	odin.showErrorMessage(response);
//   	odin.reset();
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
 
function doDbClick(grid,rowIndex,event){
	var gridStore=Ext.getCmp("grid1").store;	
	var ds=grid.store.data;
 	document.all.aaz267.value=ds.itemAt(rowIndex).get("aaz267");
 	document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
 	document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
	var qemDTO={};
    	qemDTO.aaz267 = document.all.aaz267.value;
    	odin.setSelectValue("ake001a",null);
		odin.setSelectValue("saka120a",null);
		document.all.aae030a.value ='';
		document.all.aae031a.value ='';
		document.all.aka074a.value = '';
		 odin.setSelectValue("ake001b",null);
		odin.setSelectValue("saka120b",null);
		document.all.aae030b.value ='';
		document.all.aae031b.value ='';
		document.all.aka074b.value = '';
		 odin.setSelectValue("ake001c",null);
		odin.setSelectValue("saka120c",null);
		document.all.aae030c.value ='';
		document.all.aae031c.value ='';
		document.all.aka074c.value = '';
		odin.setSelectValue("ake001d",null);
		odin.setSelectValue("saka120d",null);
		document.all.aae030d.value ='';
		document.all.aae031d.value ='';
		document.all.aka074d.value = '';
	getKc56(qemDTO,getKc56Success,null);
}
function checkRetrieAdminAudit(response){
	odin.ext.getCmp('grid1').store.removeAll();
	//document.all.thisForm.reset();  
	var aac001 = response.aac001;
	
	document.all.aac001.value = aac001;
	document.all.flaglbf.value = MDParam.param2; 
	
	var qemDTO = {};
		qemDTO.aac001 = aac001;
		qemDTO.flaglbf=MDParam.param2;
	getTMRRInfo(qemDTO,succfun,null,null,null);	
}
 
function succfun (response){
	if((response.data.flag == "-1")){
		if(!confirm("该人员当前时间不享受医疗待遇！"+"\n"+"执行修改点 “确定”")){
			odin.reset();
	  	} 
	} 
	var gridStore=Ext.getCmp("grid1").store;
	var gridData=new Array(response.data.transactMedicinalRecordRegisterList.length);

	for(var i=0;i<response.data.transactMedicinalRecordRegisterList.length;i++){	
		gridData[i]=new Ext.data.Record({});
        gridData[i].data.aae016=(response.data.transactMedicinalRecordRegisterList[i]).aae016;
		gridData[i].data.aae013=(response.data.transactMedicinalRecordRegisterList[i]).aae013;
	  	var aae030=(response.data.transactMedicinalRecordRegisterList[i]).aae030;
	  	var aae031=(response.data.transactMedicinalRecordRegisterList[i]).aae031;
	 	var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
	 	var b="";
	 
	 	if(aae031=="0"){
	 		b="";
	 	}else{
	 		b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
	 	}
		gridData[i].data.aae030=a;
		gridData[i].data.aae031=b;
		gridData[i].data.aaz267=(response.data.transactMedicinalRecordRegisterList[i]).aaz267;
		gridData[i].data.aaz308=(response.data.transactMedicinalRecordRegisterList[i]).aaz308;
		gridData[i].data.aae011=(response.data.transactMedicinalRecordRegisterList[i]).aae011;
//		if(response.data.transactMedicinalRecordRegisterList[i][2]!=null){
//			gridData[i].data.aae011=(response.data.transactMedicinalRecordRegisterList[i][2]).operatorname;
//		}
		gridData[i].data.aae036=odin.Ajax.formatDate((response.data.transactMedicinalRecordRegisterList[0]).aae036);
	}
	gridStore.removeAll();
	gridStore.add(gridData);
	
}


function getKc56Success(response){
	var size = response.data.transactMedicinalRecordRegisterList.length;
	if(size>4){
		alert("药品选择超过四种");
	}
	if(size==1 ){
	    odin.setSelectValue("ake001a",(response.data.transactMedicinalRecordRegisterList[0]).ake001);
		odin.setSelectValue("saka120a",(response.data.transactMedicinalRecordRegisterList[0]).aka121);
		document.all.aae030a.value =(response.data.transactMedicinalRecordRegisterList[0]).aae030;
		if((response.data.transactMedicinalRecordRegisterList[0]).aae031!=0){
			document.all.aae031a.value =(response.data.transactMedicinalRecordRegisterList[0]).aae031;
		}
		document.all.aka074a.value = (response.data.transactMedicinalRecordRegisterList[0]).aka074;
	}
	if(size==2 ){
		  odin.setSelectValue("ake001a",(response.data.transactMedicinalRecordRegisterList[0]).ake001);
		odin.setSelectValue("saka120a",(response.data.transactMedicinalRecordRegisterList[0]).aka121);
		document.all.aae030a.value =(response.data.transactMedicinalRecordRegisterList[0]).aae030;
		if((response.data.transactMedicinalRecordRegisterList[0]).aae031!=0){
			document.all.aae031a.value =(response.data.transactMedicinalRecordRegisterList[0]).aae031;
		}
		document.all.aka074a.value = (response.data.transactMedicinalRecordRegisterList[0]).aka074;
		 odin.setSelectValue("ake001b",(response.data.transactMedicinalRecordRegisterList[1]).ake001);
		odin.setSelectValue("saka120b",(response.data.transactMedicinalRecordRegisterList[1]).aka121);
		document.all.aae030b.value =(response.data.transactMedicinalRecordRegisterList[1]).aae030;
		if((response.data.transactMedicinalRecordRegisterList[1]).aae031!=0){
			document.all.aae031b.value =(response.data.transactMedicinalRecordRegisterList[1]).aae031;
		}
		document.all.aka074b.value = (response.data.transactMedicinalRecordRegisterList[1]).aka074;
 	}
	if(size==3 ){
		odin.setSelectValue("ake001a",(response.data.transactMedicinalRecordRegisterList[0]).ake001);
		odin.setSelectValue("saka120a",(response.data.transactMedicinalRecordRegisterList[0]).aka121);
		document.all.aae030a.value =(response.data.transactMedicinalRecordRegisterList[0]).aae030;
		if((response.data.transactMedicinalRecordRegisterList[0]).aae031!=0){
			document.all.aae031a.value =(response.data.transactMedicinalRecordRegisterList[0]).aae031;
		}
		document.all.aka074a.value = (response.data.transactMedicinalRecordRegisterList[0]).aka074;
		 odin.setSelectValue("ake001b",(response.data.transactMedicinalRecordRegisterList[1]).ake001);
		odin.setSelectValue("saka120b",(response.data.transactMedicinalRecordRegisterList[1]).aka121);
		document.all.aae030b.value =(response.data.transactMedicinalRecordRegisterList[1]).aae030;
		if((response.data.transactMedicinalRecordRegisterList[1]).aae031!=0){
			document.all.aae031b.value =(response.data.transactMedicinalRecordRegisterList[1]).aae031;
		}
		document.all.aka074b.value = (response.data.transactMedicinalRecordRegisterList[1]).aka074;
		 odin.setSelectValue("ake001c",(response.data.transactMedicinalRecordRegisterList[2]).ake001);
		odin.setSelectValue("saka120c",(response.data.transactMedicinalRecordRegisterList[2]).aka121);
		document.all.aae030c.value =(response.data.transactMedicinalRecordRegisterList[2]).aae030;
		if((response.data.transactMedicinalRecordRegisterList[2]).aae031!=0){
			document.all.aae031c.value =(response.data.transactMedicinalRecordRegisterList[2]).aae031;
		}
		document.all.aka074c.value = (response.data.transactMedicinalRecordRegisterList[2]).aka074;
	}
	if(size==4||size>4){
		odin.setSelectValue("ake001a",(response.data.transactMedicinalRecordRegisterList[0]).ake001);
		odin.setSelectValue("saka120a",(response.data.transactMedicinalRecordRegisterList[0]).aka121);
		document.all.aae030a.value =(response.data.transactMedicinalRecordRegisterList[0]).aae030;
		if((response.data.transactMedicinalRecordRegisterList[0]).aae031!=0){
			document.all.aae031a.value =(response.data.transactMedicinalRecordRegisterList[0]).aae031;
		}
		document.all.aka074a.value = (response.data.transactMedicinalRecordRegisterList[0]).aka074;
		 odin.setSelectValue("ake001b",(response.data.transactMedicinalRecordRegisterList[1]).ake001);
		odin.setSelectValue("saka120b",(response.data.transactMedicinalRecordRegisterList[1]).aka121);
		document.all.aae030b.value =(response.data.transactMedicinalRecordRegisterList[1]).aae030;
		if((response.data.transactMedicinalRecordRegisterList[1]).aae031!=0){
			document.all.aae031b.value =(response.data.transactMedicinalRecordRegisterList[1]).aae031;
		}
		document.all.aka074b.value = (response.data.transactMedicinalRecordRegisterList[1]).aka074;
		 odin.setSelectValue("ake001c",(response.data.transactMedicinalRecordRegisterList[2]).ake001);
		odin.setSelectValue("saka120c",(response.data.transactMedicinalRecordRegisterList[2]).aka121);
		document.all.aae030c.value =(response.data.transactMedicinalRecordRegisterList[2]).aae030;
		if((response.data.transactMedicinalRecordRegisterList[2]).aae031!=0){
			document.all.aae031c.value =(response.data.transactMedicinalRecordRegisterList[2]).aae031;
		}
		document.all.aka074c.value = (response.data.transactMedicinalRecordRegisterList[2]).aka074;
		odin.setSelectValue("ake001d",(response.data.transactMedicinalRecordRegisterList[3]).ake001);
		odin.setSelectValue("saka120d",(response.data.transactMedicinalRecordRegisterList[3]).aka121);
		document.all.aae030d.value =(response.data.transactMedicinalRecordRegisterList[3]).aae030;
		if((response.data.transactMedicinalRecordRegisterList[3]).aae031!=0){
			document.all.aae031d.value =(response.data.transactMedicinalRecordRegisterList[3]).aae031;
		}
		document.all.aka074d.value = (response.data.transactMedicinalRecordRegisterList[3]).aka074;
	}
}


function printInfo(){
	var aae013=document.all.aae013.value;
	var aaz267=document.all.aaz267.value;
	if(aaz267==""||aaz267==null){
		alert("请选择数据");
		return false;
	}
	odin.billPrint("JX03010102","","aaz267 "+aaz267,true);
}

