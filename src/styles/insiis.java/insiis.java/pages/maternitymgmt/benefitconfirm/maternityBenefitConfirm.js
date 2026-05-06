var canSave= false;
var sum1;
var aac004;
var canWrite = false;

function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){ 
		document.all.akb020.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044); 	
	}	
}
function openEmpInfoCommonQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openEmpInfoCommonQueryAction.do",null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	if(rs){
		document.all.eac079.value=rs.eac001;
		eac079Change();
	}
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
function doSelect(record){
//	if(record.aac004 !="2"){
//		odin.alert("该工不是女职工，不能享受待遇！",resets);
//		//odin.reset();
//		return;
//	}
	document.forms[0].reset();//清空页面form
	odin.setSelectValue("amc027","1");
	//Ext.getCmp("benefitList").store.removeAll();
	
	var aac001 =record.aac001;
	var aac004 =record.aac004;
	document.all.aac004.value = aac004;
	document.all.aac001.value = aac001;
	//人员证件编码
	document.all.aae135.value = record.aae135; 
	//人员姓名
	document.all.aac003.value = record.aac003;

	//如果此人已进行生育刷卡，则需弹窗提示
	var sql="SELECT COUNT(1),"+aac001+",1 FROM mc08 where aae100=1 and aac001="+aac001;
	query0(sql,query0Success,null);
}
function query0Success(response){
	var flag0 = response.data[0][0];
	var aac001 = response.data[0][1];
	if(flag0>=1){
		alert("此人已进行过生育刷卡，请勿重复进行手工申报！");
	}else{
	}
	checkJoinInsurance(aac001,checkJoinInsuranceSuccess,checkJoinInsuranceFail);//判断是否参加生育保险
}
function checkJoinInsuranceSuccess(response){
	document.all.aaz001.value=response.data.aaz001;
	document.all.aab001.value=response.data.aab001;
	document.all.aab004.value=response.data.aab004;
	odin.setSelectValue("aab019",response.data.aab019);
	odin.setSelectValue("aaz313",response.data.aaz313);
	aab001Change();
 	var aac001 = document.all.aac001.value;
 	checkAreadyConfirm(aac001,checkAreadyConfirmSuccess,checkAreadyConfirmFail);//检查是否已经办理过生育待遇核定
}

function checkJoinInsuranceFail(response){
	odin.showErrorMessage(response);
	odin.reset();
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
		}
			
		
	}
}

function retrieveOweFail(response){
	odin.showErrorMessage(response);
}

function loadMaternityBenefitSucc(response){	
		if(response.data){	
			//canSave= false;
		var aac001 = document.all.aac001.value;
		var amc020 = document.all.amc020.value;
		var aaz001 = document.all.aaz001.value; 
		get12AveragePay(aac001,amc020,aaz001,get12AveragePaySuccess,get12AveragePayFail);
	    
		}else{
			odin.alert("您没有这项权限！请联系管理员授权！",resets);
			
		}
		
	}
	function resets(){
		odin.reset();
	}
function selectBenefitSuccess(response){
	odin.setSelectValue("aae145","21");	
	aae145Change();
	//与参保人关系默认为:本人
	odin.setSelectValue("eae021","01");
	eae021Change();
	odin.setSelectValue('amc030','1');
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
    
    var amc020s = document.all.amc020.value;
//	checkContinuousCollect(aac001,amc020s,checkContinuousCollectSuccess,checkContinuousCollectFail);
	checkOneYear(aac001,amc020s,checkOneYearCollectSuccess,checkOneYearCollectFail);
	var  aaz001 = document.all.aaz001.value;
	checkaaz001(aac001,amc020s,aaz001,checkaaz001suss,null);
}
function checkaaz001suss(response){
	document.all.aaz001.value=response.data.aaz001;
	document.all.aab001.value=response.data.aab001;
	aab001Change();
}

function checkOneYearCollectSuccess(response){
	var  aac001 = document.all.aac001.value;
	var  amc020s = document.all.amc020.value;
	if(!response.data){	
	odin.confirm("生育前12个月有征缴未到账，是否继续?",checkConCollect1,"提示")}
	else checkContinuousCollect(aac001,amc020s,checkContinuousCollectSuccess,checkContinuousCollectFail);
}

function checkOneYearCollectFail(response){
	odin.showErrorMessage(response);
}

function checkConCollect1(bt){
  if(bt=='ok'){
  canSave=false;
	var  aac001 = document.all.aac001.value;
//	var  amc020 = document.all.amc020.value;
	var amc020s = document.all.amc020.value;
	checkContinuousCollect(aac001,amc020s,checkContinuousCollectSuccess,checkContinuousCollectFail);
  }else{
  	odin.reset();
 	return;
  }
}
function checkContinuousCollectSuccess(response){
 	var  aac001 = document.all.aac001.value;
	var  amc020 = document.all.amc020.value;
	var  aaz001 = document.all.aaz001.value;
    var  aac004 = document.all.aac004.value;
	if(!response.data){
		if(!confirm("参保不满12个月或生育前12个月没有连续缴费，是否继续核定生育待遇？")){
 			odin.reset();
 			return;
 		}
 		canWrite = true;
	}
    loadMaternityBenefitFlag(loadMaternityBenefitSucc,null);
}

function checkContinuousCollectFail(response){
	odin.showErrorMessage(response);
 	//odin.reset();
}

 
function get12AveragePaySuccess(response){
	var aac004=document.all.aac004.value;
	//alert(aac004.value);
	if(aac004=='2'){
		//alert('2');
		document.all.emc001.value=response.data;
		 
	}else if(aac004 =='1'){
		//alert('1');
		document.all.emc001.value=0; 
	
	}
	
	 var aac001 = document.all.aac001.value;
	 var amc020 = document.all.amc020.value;
	  //提取生育手术名
     selectBenefit(aac001,amc020,selectBenefitSuccess,selectBenefitFail,null);
	 return;
	
}

function get12AveragePayFail(response){
 	odin.showErrorMessage(response);
 	odin.reset();
}

function calBenefit(){ 
	var select3=document.all.select3.value;
	var ekb020='0';
	if(select3=='0'){
		document.all.ekb020.value="0";
	}else{
		if(document.all.ekb020.value==null||document.all.ekb020.value=='0'||document.all.ekb020.value==''){
			alert('请输入金额');
		}else{
			ekb020=document.all.ekb020.value;
		}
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
  	sum1=sum;
	var  aac001 = document.all.aac001.value;
	var  amc020 = document.all.amc020.value;
	var  amc026 = document.all.amc026.value;
	var  amc028 = document.all.amc028.value;
	var  emc001 = document.all.emc001.value;
	var  amc024 = document.all.amc024.value;
	var  amc030 = document.all.amc030.value;
	if(!aac001) return;
	if (amc026==null ||amc026==""){
		odin.alert("请选择生育津贴类别");
		document.all.amc026.focus();
		return;
	}
	if (amc030==null ||amc030==""){
		odin.alert("请选择是否符合计生政策");
		document.all.amc030.focus();
		return;
	}
	if(amc026 =="0104" && (amc028 == "0" || amc028 == "1")){
		odin.alert("请重新输入胎儿数");
		document.all.amc028.focus();
		return;
	}
	if(amc024==null ||amc024==""){
		odin.alert("请选择生育医疗类别");
		document.all.amc024.focus();
		return;
	}
	if (amc020==null ||amc020==""){
		odin.alert("请输入生育日期");
		document.all.amc020.focus();
		return;
	}	
	if (amc028 ==null||amc028==""){
		odin.alert("请输入胎儿数");
		document.all.amc028.focus();
		return;
	}
	
	var aaz313=document.all.aaz313.value;//1 为预算内 2 为预算外
	//计算生育待遇
 	calcMaternityBenefit(aac001,amc026,amc024,amc028,emc001,sum,amc020,amc030,aaz313,ekb020,calcMaternityBenefitSuccess,calcMaternityBenefitFail);
}
 
function  calcMaternityBenefitSuccess(response){
	document.all.eac046.value=odin.round(response.data.sumBenefit,2);
	var benefitListStore=Ext.getCmp("benefitList").store;
    var rs=new Array(response.data.benefitList.length);
  	for(i=0;i<response.data.benefitList.length;i++){
    	rs[i] = new Ext.data.Record(response.data.benefitList[i]);
    	rs[i].data.benefit=odin.round(rs[i].data.benefit,2);
    }
	benefitListStore.removeAll();
  	benefitListStore.add(rs);	
  	canSave= true;
}

function calcMaternityBenefitFail(response){
	odin.showErrorMessage(response);
 	//odin.reset();
}

function emc001Change(){
	canSave=false;
}

function amc026Change(){
	canSave=false;
}

function amc028Change(){
	canSave=false;
}

function eac079Change(){
	odin.setSelectValue("eac080","");
	document.all.eac081.value="";
	document.all.eac082.value="";
	var eac079=document.all.eac079.value;
	if(!eac079) return;
	
	querySpouseinfo(eac079,querySpouseinfoSuccess,querySpouseinfoFailure);
}

function querySpouseinfoSuccess(response){
	if(aac004==response.data.aac004){
		odin.alert("配偶性别不正确！");
		document.all.eac079.focus();
		document.all.eac079.select();
		return;
	}
	odin.setSelectValue("eac080",response.data.aaa029);
	document.all.eac081.value=response.data.aae135;
	document.all.eac082.value=response.data.aac003;
}

function querySpouseinfoFailure(response){
	odin.showErrorMessage(response);
	document.all.eac079.focus();
	document.all.eac079.select();
}

/*
function calBenefitNew(){
	if(confirm("您已经修改前12个月平均缴费基数，是否重新计算生育待遇？")){
		canSave= false;
		var  aac001 = document.all.aac001.value;
		var  amc020 = document.all.amc020.value;
		var  amc026 = document.all.amc026.value;
		var  amc028 = document.all.amc028.value;
		var  emc001 = document.all.emc001.value;
		if (amc020==null ||amc020==""){
			alert("输入生育日期");
			document.all.amc020.focus();
			return;
		}
		if (amc026==null ||amc026==""){
			alert("选择生育类型");
			document.all.amc026.focus();
			return;
		}
		if (amc028 ==null||amc028==""){
			alert("输入胎儿数");
			document.all.amc028.focus();
			return;
		}
			
	 	calcMaternityBenefit(aac001,amc026,amc028,emc001,amc020,calcMaternityBenefitSuccess,calcMaternityBenefitFail);
	}
}*/

function save(){
    if(document.all.aac001.value==null||document.all.aac001.value==""){
		//alert("未选定相关人员信息，请输入社保编码，查询人员基本信息");
		return;
    }
    if(document.all.eac046.value<=0){
				alert("本次发放金额为零或小于零不能办理");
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
  	
  		}       var aac004 = document.all.aac004.value;
  		  	    var eac082 = document.all.eac082.value;
  		        var eac080 = document.all.eac080.value;
  		        var eac081 = document.all.eac081.value; 
  		        if(aac004=='1'){
  		        if(eac082==null || eac082=="" || eac080==null || eac080=="" || eac081==null || eac081 == ""){
  		  	       odin.alert("配偶姓名和配偶证件类型不可以为空！");
  		  	       return;
  		  }
  		        
  		        }
  		      
  	if(sum != sum1){
  		odin.alert("请先点击[计算]按钮计算待遇！");
  		return;
  	}
	if(!canSave){
		odin.alert("请先点击[计算]按钮计算待遇！");
		return;
	}	
	if(document.all.amc021.value==null){
		if(!confirm("准生证号为空，是否继续保存？")){
 			odin.reset();
 			return;
		}
	}

	if(canWrite){
		var aae013 = document.all.aae013.value;
		if(aae013 == null || aae013 == ""){
			document.all.aae013.value = "参保不满12个月或生育前12个月没有连续缴费";
		}else{
			document.all.aae013.value = aae013.concat(";参保不满12个月或生育前12个月没有连续缴费");
		} 
	}	
	
	var aae010 = document.all.aae010.value;//开户名
	var eaz049 = document.all.eaz049.value;//开户银行名
	var aae009 = document.all.aae009.value;//开户名
	if(aae010==null || aae010=="" || eaz049==null || eaz049=="" || aae009==null || aae009==""){
    	odin.getGridJsonData("benefitList");
    	odin.getGridJsonData("benefitList1");
    	odin.getGridJsonData("benefitList2");
		odin.submit(document.maternityBenefitConfirmForm,doSaveSuccess,doSaveFail);  
    }else{
    	
    	var aac001 = document.all.aac001.value;
    	
    	odin.getGridJsonData("benefitList");
    	odin.getGridJsonData("benefitList1");
    	odin.getGridJsonData("benefitList2");
   
		odin.submit(document.maternityBenefitConfirmForm,doSaveSuccess,doSaveFail); 
    }
}

function doSaveSuccess(response){
	odin.alert("生育待遇核定成功",other);
	var aaz002 = response.data;
	document.all.aaz002.value=aaz002;
//	var aae010 = document.all.aae010.value;
//	var aae009 = document.all.aae009.value;
//	var eaz049 = document.all.eaz049.value;
//	
//	if(aae145 == "21"){	//社保直接发放
//		if(aae010==null || aae010=="" || aae009==null || aae009=="" || eaz049==null || eaz049==""){
//			if(confirm("是否打印社保基金一次性支付单？")){
//  				odin.billPrint("JX02010024","","YWRZID "+aaz002,true);
//  			}
//		}else{
//  			if(confirm("是否打印生育一次性支付单？")){
//  				odin.billPrint("JX02010024","","YWRZID "+aaz002,true);
//  			}
//		}	
//	}



}
function other(){
	var aae145 = document.all.aae145.value;
	var aaz002 = document.all.aaz002.value;
	if(aae145 == "21"){	//社保直接发放
  	if(confirm("是否打印生育保险待遇拨付单？")){
  			odin.billPrint("JX02010024","","YWRZID "+aaz002,true);
  			// 20181225添加 生育保险待遇核定表
  			odin.billPrint("JX20800885",''," aaz002 " + aaz002,true);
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

function emc003Change(obj){
	var emc003 = document.all.emc003.value;
    	if(emc003 == null || emc003 == ""){
    		return; 
    	}
    	if(controlDate(obj,emc003.length) == false){
    		document.all.emc003.value = "";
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


//点增加时触发事件
	function click(){
	  odin.addGridRowData('benefitList2',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aka069:'',akc228:'',akc268:'',aka070:'',eke022:'',eke023:'',eke024:'',akc268:'',eke022:'',aae013:'',费用分组:0});
	}
	
function getMedicineById1(record,index){
	
  		var aac001=document.all.aac001.value;
  		var akc021=document.all.akc021.value;
  		var eae020=document.all.eae020.value;
  		var aka130="52";
  		//var aae031=document.all.aae031.value;
  		//var aaz107=document.all.aaz107.value;
  		//var aae030=document.all.aae030.value;
  		//var jbbm=document.all.jbbm.value;
//  		var ake002;
//    	ake002=record.data.ake002;
//    	document.all.ake002.value=ake002;
//    	var aaz231;
//    	aaz231=record.data.aaz231;
//    	document.all.aaz231.value=aaz231;
  		var eiDTO = {};
//  		eiDTO.jbbm=document.all.jbbm.value;
  		eiDTO.aac001=document.all.aac001.value;
  		eiDTO.akc021=document.all.akc021.value;
  		eiDTO.eae020=document.all.eae020.value;
  		//eiDTO.aka130=document.all.aka130.value;
  		eiDTO.aka130="52";
  		//eiDTO.aaz107=document.all.aaz107.value;
  		//eiDTO.aae031=document.all.aae031.value;
  		//eiDTO.aae030=document.all.aae030.value;
  		eiDTO.ake001=record.data.ake001;
  		//根据拼音简码获取药品信息
  		getMedicineById(eiDTO,getMedicineByIdSuccess,'');
  	}
  	
  	function getMedicineByIdSuccess(response){
     	var kc24ListStore=Ext.getCmp("benefitList2").store.data;
     	var kc24ListData=response.data;
     	var ake004=response.data.ake004;
     	var rowItem=kc24ListStore.itemAt(document.all.rowId.value);
     	rowItem.beginEdit();
     	//rowItem.set('aka020',document.all.ake002.value);
     	rowItem.set('ake001',response.data.ake001);
  		rowItem.set('aka074',response.data.aka074);
  		rowItem.set('aka052',response.data.aka052);
  		rowItem.set('aka068',response.data.aka068);
  		rowItem.set('aka069',response.data.aka069);
	  	rowItem.set('aaz231',response.data.aaz231);
	  	rowItem.set('djxe',response.data.djxe);
	  	rowItem.set('eke010',response.data.eke010);
	  	rowItem.set('aka063',response.data.aka063);
	  	rowItem.set('aka065',response.data.aka065);	
	  	rowItem.set('ake003',response.data.ake003);
	  	rowItem.set('aka070',response.data.aka070);
	  	rowItem.set('aae019',0);
	  	rowItem.set('eke023',0);
  		rowItem.set('eke024',0);
  		rowItem.set('费用分组',0);
       	rowItem.set('aka069',response.data.aka069);
  		rowItem.endEdit();
  	}
  	
  	//点击删除时触发的事件
  	function click1(){
		var store = Ext.getCmp('benefitList2').store;
		var grid1Data=new Array();
 		grid1Data_old=new Array();
		var i=0;
		var k=0;	
 		while(i<store.data.length){ 
	    if(store.data.itemAt(i).get('check')==false||store.data.itemAt(i).get('check')==null){
	  		grid1Data[i]=new Ext.data.Record({});
		  	grid1Data[i].data.check=false;
		  	grid1Data[i].data.aka020=store.data.itemAt(i).get('aka020');
  			grid1Data[i].data.aka074=store.data.itemAt(i).get('aka074');
  			grid1Data[i].data.aka052=store.data.itemAt(i).get('aka052');
  			grid1Data[i].data.aka068=store.data.itemAt(i).get('aka068');
  			grid1Data[i].data.akc226=store.data.itemAt(i).get('akc226');
  			grid1Data[i].data.aae019=store.data.itemAt(i).get('aae019');
  	        grid1Data[i].data.djxe=store.data.itemAt(i).get('djxe');
  			grid1Data[i].data.aka069=store.data.itemAt(i).get('aka069');
  			grid1Data[i].data.akc228=store.data.itemAt(i).get('akc228');
  			grid1Data[i].data.eke010=store.data.itemAt(i).get('eke010');
  			grid1Data[i].data.aka070=store.data.itemAt(i).get('aka070');
  			grid1Data[i].data.eke022=store.data.itemAt(i).get('eke022');
  			grid1Data[i].data.akc268=store.data.itemAt(i).get('akc268');
  	    	grid1Data[i].data.aaz231=store.data.itemAt(i).get('aaz231');
  			grid1Data[i].data.aka063=store.data.itemAt(i).get('aka063');
  			grid1Data[i].data.aka065=store.data.itemAt(i).get('aka065');
  			grid1Data[i].data.ake003=store.data.itemAt(i).get('ake003');
  			grid1Data[i].data.ake007=store.data.itemAt(i).get('ake007');
  			grid1Data[i].data.ake001=store.data.itemAt(i).get('ake001');
  			grid1Data[i].data.aae013=store.data.itemAt(i).get('aae013');
			grid1Data[i].data.费用分组=store.data.itemAt(i).get('费用分组');	   
		  			i++;		
  			    }
  			    else if(store.data.itemAt(i).get('check')!=null){
  			        grid1Data_old[k]=new Ext.data.Record({});
		  			grid1Data_old[k].data.check=true;
		  			grid1Data_old[k].data.aka020=store.data.itemAt(i).get('aka020');
  			grid1Data_old[k].data.aka074=store.data.itemAt(i).get('aka074');
  			grid1Data_old[k].data.aka052=store.data.itemAt(i).get('aka052');
  			grid1Data_old[k].data.aka068=store.data.itemAt(i).get('aka068');
  			grid1Data_old[k].data.akc226=store.data.itemAt(i).get('akc226');
  			grid1Data_old[k].data.aae019=store.data.itemAt(i).get('aae019');
  	        grid1Data_old[k].data.djxe=store.data.itemAt(i).get('djxe');
  			grid1Data_old[k].data.aka069=store.data.itemAt(i).get('aka069');
  			grid1Data_old[k].data.akc228=store.data.itemAt(i).get('akc228');
  			grid1Data_old[k].data.eke010=store.data.itemAt(i).get('eke010');
  			grid1Data_old[k].data.aka070=store.data.itemAt(i).get('aka070');
  			grid1Data_old[k].data.eke022=store.data.itemAt(i).get('eke022');
  			grid1Data_old[k].data.akc268=store.data.itemAt(i).get('akc268');
  	    	grid1Data_old[k].data.aaz231=store.data.itemAt(i).get('aaz231');
  			grid1Data_old[k].data.aka063=store.data.itemAt(i).get('aka063');
  			grid1Data_old[k].data.aka065=store.data.itemAt(i).get('aka065');
  			grid1Data_old[k].data.ake003=store.data.itemAt(i).get('ake003');
  			grid1Data_old[k].data.ake007=store.data.itemAt(i).get('ake007');
  	//嘉兴新加
  		grid1Data_old[k].data.ake001=store.data.itemAt(i).get('ake001');
  		grid1Data_old[k].data.aae013=store.data.itemAt(i).get('aae013');
			  		grid1Data_old[k].data.费用分组=store.data.itemAt(i).get('费用分组');	   
 			        store.remove(store.data.itemAt(i));		        
  			        k++;
  			    } 		       
 		  }   
 		  store.removeAll();
	  	  store.add(grid1Data); 
		}
		function queryExpItem1(e){
  		var kc24ListStore=Ext.getCmp("benefitList2").store.data;
	    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var aka068_grid = rowData.get('aka068'); 
        var aka069_grid = rowData.get('aka069');
        var jkzfbl_grid = rowData.get('jkzfbl');
        var djxe_grid = rowData.get('djxe');
        if(field=='aka068'){
//        	var aae031=document.all.aae031.value;
//  			var date1 = aae031;
//			var yy = date1.toString().substr(0,4);
//			var mm= date1.toString().substr(5,2);
//			var dd= date1.toString().substr(8,2);
//			var sysdate=yy+mm+dd;
        	odin.addGridRowData('benefitList2',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aka069:'',akc228:'',akc268:'',aka070:'',eke022:'',eke023:'',eke024:'',akc268:'',eke022:'',aae013:'',费用分组:0});
        }
       if(field=='akc226'||field=='aka068'){
       		var akc226_grid = rowData.get('akc226');
       		if(djxe_grid==0){
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round(akc226_grid*aka068_grid,4));
        		var a = akc226_grid*aka068_grid;
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc228',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',0);
        	}
			if(aka068_grid<=djxe_grid){
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round((a*aka069_grid),4));
        		var b = akc226_grid*aka068_grid;
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc228',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',0);    	}
        	if(aka068_grid>djxe_grid&&djxe_grid!=0){
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round(akc226_grid*aka068_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc228',odin.round((((akc226_grid*aka068_grid)-(aka068_grid-djxe_grid)*akc226_grid))*aka069_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((((akc226_grid*aka068_grid)-(aka068_grid-djxe_grid)*akc226_grid))*aka069_grid+(aka068_grid-djxe_grid)*akc226_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',odin.round((aka068_grid-djxe_grid)*akc226_grid,4));
        	}  		
  		}else{
            return;
        }
	}
	
	function getRow(e){
	    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        document.all.rowId.value=row;
	}
	
function doChange(e){
	var grid = e.grid;
    var value = e.value;
    var row = e.row;
    var column = e.column;
    var rowData = grid.store.getAt(row);
   if((rowData.get('aaa036')!='400002') && (rowData.get('aaa036')!='400004')){
     e.cancel = true;
   }else{
   e.cancel =false;
   }
}
function doChange1(e){
	var grid = e.grid;
    var value = e.value;
    var field = e.field;
    var row = e.row;
    var column = e.column;
    var rowData = grid.store.getAt(row);
     if(rowData.get('benefit')>rowData.get('benefit2')){
    	field='benefit';
    	grid.store.getAt(row).set(field,rowData.get('benefit2'));
    }
    var benefitListStore=Ext.getCmp("benefitList").store;
    var eac046 = 0;
    if(document.all.aaz313.value=='1'){
     for(var i=0;i<benefitListStore.data.length;i++){
     	if(benefitListStore.data.itemAt(i).get('aaa036')=='400002'||benefitListStore.data.itemAt(i).get('aaa036')=='400004'){
     	  var ben=benefitListStore.data.itemAt(i).get('benefit');
    	  eac046=Math.round(parseFloat(eac046)*100)/100+Math.round(parseFloat(ben)*100)/100;
     	}
     
     }
    }else{
     for(var i=0;i<benefitListStore.data.length;i++){
    	var ben=benefitListStore.data.itemAt(i).get('benefit');
    	eac046=Math.round(parseFloat(eac046)*100)/100+Math.round(parseFloat(ben)*100)/100;
     }
    }
    document.all.eac046.value=odin.round(eac046,2);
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
function amc024Change(){
	var amc024=document.all.amc024.value;
	var amc030=document.all.amc030.value;
	//20200907 取消控制校验
//	if((amc024=='0208'||amc024=='0209') && amc030=='0'){
//		alert("无准生证宫外孕人员享受待遇按基本医疗保险处理");
//		odin.reset();
//	}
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
	

		

