var canSave= false;
var sum1;
var aac004;
var canWrite = false;

function doSelect(record){
	var aac001 =record.aac001;
	document.all.aac001.value = aac001;	
	//人员证件编码 
	document.all.aae135.value = record.aae135;
	//人员姓名
	document.all.aac003.value = record.aac003;
	checkJoinInsurance(aac001,checkJoinInsuranceSuccess,checkJoinInsuranceFail);//判断是否参加生育保险
}

function checkJoinInsuranceSuccess(response){
	document.all.aaz001.value=response.data.aaz001;
	document.all.aab001.value=response.data.aab001;
	document.all.aab004.value=response.data.aab004;
	document.all.aaz159.value = response.data.aaz159;
	odin.setSelectValue("aaz313",response.data.aaz313);
 	var aac001 = document.all.aac001.value;
 	checkAreadyConfirm(aac001,checkAreadyConfirmSuccess,checkAreadyConfirmFail);//检查是否已经办理过生育待遇核定
}

function checkJoinInsuranceFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}
 /*
 * 医院输入框
 */
function openHospitalInfoCommonQuery(){
    var aac001=document.all.aac001.value;
    var aka130=document.all.aka130.value;
    var aae031=document.all.aae031.value;
    var aae030=document.all.aae030.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?a="+aac001+"&b="+aka130+"&d="+aae031+"&e="+aae030+"&k=1" ,null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
	if(rs){
		document.all.aae044.value=rs.aae044;   
		document.all.aaz107.value=rs.aaz107;			
		odin.setSelectValue("akb020",rs.aae044);
	}	
}
function getInfo1(record,index){		
		document.all.aae044.value=record.get('value');
		document.all.aaz107.value=record.get('key');	 
		odin.setSelectValue("akb020",record.get('value'));	
}
function checkAreadyConfirmSuccess(response){
	if(response.data.length>0){
    	var s = "已有核定信息\n";
        for(var i = 0; i<response.data.length;i++){
            s+="生育类别: " + response.data[i].amc026Name+" 生育发生日期:"+response.data[i].amc020String+"\n";
        }
      
		if(!confirm(s+"是否继续？")){
	      	odin.reset();
	      	return;
	    }	    
	}
	
	
	retrieveOwe(document.all.aac001.value,retrieveOweSuccess,retrieveOweFail);//计算欠费信息
}

function checkAreadyConfirmFail(response){
	odin.showErrorMessage(response);
 	//odin.reset();
}

function retrieveOweSuccess(response){
	if(response.data.length>0){
		var rs=window.showModalDialog(contextPath+"/pages/common/OweConfirm.jsp",response.data,"help:no;status:no;dialogWidth:35;dialogHeight:25");
		if(!rs){
			odin.reset();
		}//else{
//			//检查是否有“欠费或连续缴费人员办理生育待遇核定”
//			loadMaternityBenefitFlag(loadMaternityBenefitSucc,null);
//		}
	}
//	else{
//	var aac001 = document.all.aac001.value;
//	selectBenefit(aac001,selectBenefitSuccess,selectBenefitFail,null);
//	}
}

function retrieveOweFail(response){
	odin.showErrorMessage(response);
}

function loadMaternityBenefitSucc(response){
		var aac001 = document.all.aac001.value;
		var amc020 = document.all.amc020.value;
		// 提取生育手术名
	    selectBenefit(aac001,amc020,selectBenefitSuccess,selectBenefitFail,null);
		return;
	}
function selectBenefitSuccess(response){
	var selectListStore=Ext.getCmp("benefitList1").store;
    var rs=new Array(response.data.selectList.length);
  	for(i=0;i<response.data.selectList.length;i++){
    	rs[i] = new Ext.data.Record(response.data.selectList[i]);
    }
	selectListStore.removeAll();
  	selectListStore.add(rs);	
  	canSave= true;
}

function selectBenefitFail(response){
		odin.showErrorMessage(response);
	}
	
function calBenefit(){ 
		var selectListStore=Ext.getCmp("benefitList1").store;    	
	    var sum=0;
		for(i=0;i<selectListStore.data.length;i++){  
  			var check = selectListStore.data.itemAt(i).get('check');
  			if(check==true){
  				var benefit = selectListStore.data.itemAt(i).get('benefit');
  			  	sum+=benefit;
  			
  			}
  		}   
	document.all.eac046.value = sum;
	odin.setSelectValue("aae145","21");	
	aae145Change();
	//与参保人关系默认为:本人
	odin.setSelectValue("eae021","01");
	eae021Change();
	canSave=true;
	}
	
	function save(){
    if(document.all.aac001.value==null||document.all.aac001.value==""){
		//alert("未选定相关人员信息，请输入社保编码，查询人员基本信息");
		return;
    }
    var selectListStore=Ext.getCmp("benefitList1").store;
	var sum=0;
		for(i=0;i<selectListStore.data.length;i++){  
  			var check = selectListStore.data.itemAt(i).get('check');
  			if(check==true){
  				var benefit = selectListStore.data.itemAt(i).get('benefit');
  			  	sum+=benefit;
  			}
  		}
  		var eac046 = document.all.eac046.value;
  	if(sum != eac046){
  		odin.alert("请先点击[计算]按钮计算待遇！");
  		return;
  	}
	if(!canSave){
		odin.alert("请先点击[计算]按钮计算待遇！");
		return;
	}	
	
	if(canWrite){
		var aae013 = document.all.aae013.value;
		if(aae013 == null || aae013 == ""){
			document.all.aae013.value = "参保不满12个月或生育前12个月没有连续缴费";
		}else{
			document.all.aae013.value = aae013.concat(";参保不满12个月或生育前12个月没有连续缴费");
		} 
	}	
    	odin.getGridJsonData("benefitList1");
		odin.submit(document.FretilityForm,doSaveSuccess,doSaveFail); 
}

	function doSaveSuccess(response){
		odin.alert("生育待遇核定成功",other);
		var aaz002 = response.data;
		document.all.aaz002.value=aaz002;
		
	}
	function other(){
		var aae145 = document.all.aae145.value;
		var aaz002=document.all.aaz002.value;
		if(aae145 == "21"){	//社保直接发放
  		if(confirm("是否打印生育保险待遇拨付单？")){
  			odin.billPrint("JX02010027","","YWRZID "+aaz002,true);
  			odin.billPrint("JX20800885","","YWRZID "+aaz002,true);
  		}	
	}
  		odin.reset();
  	}
	function doSaveFail(response){
		odin.showErrorMessage(response);
	}
	function aae145Change(response){
		var aae145 = document.all.aae145.value;
	if(aae145 == "31"){	//单位代发
			clearAll();
		document.getElementById("aaa").style.display="none"; 
		document.getElementById("bbb").style.display="none";
		document.getElementById("ccc").style.display="none"; 
		document.getElementById("ddd").style.display="none"; 
	}
	if(aae145 == "21"){	//社保直接发放
		clearAll();
		document.getElementById("aaa").style.display="";
		document.getElementById("bbb").style.display="none"; 
		document.getElementById("ccc").style.display="";
		document.getElementById("ddd").style.display="";
		var aaz001 = document.all.aaz001.value;
		if(aaz001 == null || aaz001 == ""){
    		return;
    	}
		getBankAccountInfo(aaz001,getInfoSucc,null);  
	}
	if(aae145 == "11"){	//银行委托发放
		clearAll();
		document.getElementById("aaa").style.display="";
		document.getElementById("bbb").style.display="none"; 
		document.getElementById("ccc").style.display="none";
		document.getElementById("ddd").style.display="none"; 
	}
	if(aae145 == "12"){	//委托邮寄发放
		clearAll();
		document.getElementById("aaa").style.display="none";
		document.getElementById("bbb").style.display=""; 
		document.getElementById("ccc").style.display="none";
		document.getElementById("ddd").style.display="none"; 
	}
}

function getInfoSucc(response){
	document.all.aae010.value = response.data.aae010;
	document.all.aae009.value = response.data.aae009;
	document.all.eaz049.value = response.data.eaz049;
	aae010Change();
}

function eae021Change(){
	var eae021 = document.all.eae021.value;
	if(eae021 == "01"){
		document.all.aae133.value = document.all.aac003.value;
		document.all.aae136.value = document.all.aae135.value;
	}else{
		document.all.aae133.value = "";
		document.all.aae136.value = "";
	}
}
function aae010Change(){
	var aae010 = document.all.aae010.value;
	var eaz049 = document.all.eaz049.value;
	var aae009 = document.all.aae009.value;
	if(aae010==null || aae010=="" || eaz049==null || eaz049=="" || aae009==null || aae009==""){
    	return;
    }else{
    	var aac001 = document.all.aac001.value;
    }
}

function clearAll(){
	document.all.eac014.value = "";
	document.all.eac015.value = "";
	document.all.eac016.value = "";
	document.all.aae133.value = "";
	document.all.aae136.value = "";
	document.all.aae010.value = "";
	document.all.aae009.value = "";
	document.all.eaz049.value = "";
	odin.setSelectValue("aae008",""); 
	odin.setSelectValue("eae021",""); 
}

 function doChange4(response){
    	document.all.aaz001.value=response.data.aaz001;
    	if(document.all.aac001.value == null || document.all.aac001.value == ""){
    		canSave= false;
    		return; 
    	}
    	if(document.all.aaz001.value == null || document.all.aaz001.value == ""){
    		canSave= false;
    		return;
    	}
    }
/*
 * 得到绑定银行账号
 */
function getBankAccount()
{
	odin.confirm("确定将报销费用发给个人账号？",doOther,"提示");	
	
}
function doOther()
{
	var aae136=document.all.aae136.value;

	if(aae136==''||aae136==null)
	{
		alert("请先确定领取人身份证！");
		return;
	}
	else
	{
		//获取绑定银行账号
		getBankAcc(aae136,getBankAccSucc,null);
	}

}
function getBankAccSucc(response)
{
	if(response.data.aae008==''||response.data.aae010==null)
	{
		alert("无绑定账号!");
	}
	else
	{
		odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		document.all.aae009.value=response.data.aae009;
		document.all.eaz049.value=response.data.eaz049;
	}
	
}
function checkConCollect(obj){
	canSave=false;
	var  aac001 = document.all.aac001.value;
	var  amc020 = document.all.amc020.value;
	if(!aac001||!amc020) return;
	/*if(aac001==null||aac001==""){
    	alert("必须先选定人员信息！");
     	return;
    }*/
    
    if(controlDate(obj,amc020.length) == false){
    	document.all.amc020.value = "";
    	return;
    }
    
     loadMaternityBenefitFlag(loadMaternityBenefitSucc,null);
	
}





