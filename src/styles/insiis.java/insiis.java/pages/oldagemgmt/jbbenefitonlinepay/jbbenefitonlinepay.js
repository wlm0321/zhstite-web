var canSave = false;

function doSelect(record){
	//人员ID
	document.all.aac001.value = record.aac001;
	var aac001 = document.all.aac001.value;
	var aac001 = document.all.aac001.value;
	//人员证件编码 
	document.all.aae135.value = record.aae135;
	//人员姓名
	document.all.aac003.value = record.aac003;
	document.all.aac004.value = record.aac004;
	document.all.aae133.value = record.aac003;
	document.all.aae136.value = record.aae135;
	odin.setSelectValue("eae021","01");
	var aac004 = record.aac004;
	if(aac004=="1")
		document.all.aac006.value=(parseFloat(record.aac006.toString().substring(0,4))+parseFloat(60)).toString()+""+record.aac006.toString().substring(4,6);
	else if(aac004=="2")
		document.all.aac006.value=(parseFloat(record.aac006.toString().substring(0,4))+parseFloat(50)).toString()+""+record.aac006.toString().substring(4,6);
	else
		document.all.aac006.value=(parseFloat(record.aac006.toString().substring(0,4))+parseFloat(60)).toString()+""+record.aac006.toString().substring(4,6);
	canSave = false;
	clearMoney();
	getCheckPerson(aac001,getCheckPersonSuccess,null);
	takeBindingBankCard(aac001,gettakeBindingBankCardSussess,null);
	cheakState(aac001,cheakstateSucc,null);
}
function cheakstateSucc(response){
	if(response.data!="正常"){
		alert(response.data);
	}
}
function gettakeBindingBankCardSussess(record){
		//document.all.aae008.value=record.aae008;
		odin.setSelectValue('aae008',record.data.aae008);
		document.all.aae010.value=record.data.aae010;
		document.all.eaz049.value=record.data.eaz049;
		document.all.aae009.value=record.data.aae009;	   
}
function getCheckPersonSuccess(response){
	odin.reSetSelectData("aae140","");
	odin.setSelectValue("aae140","");
	if(response.data!=null&&response.data.length>0){
	  odin.reSetSelectData("aae140",response.data);
	}
	if(response.data!=null&&response.data.length>1){
	  odin.setSelectValue("aae140","12");
	  //alert('可选择险种进行支付，默认全部支付！');
	}
	else if(response.data!=null&&response.data.length==1){
	  odin.setSelectValue("aae140",response.data[0].key);
	}
}
function doReset(){
    	odin.reset();
}

function aae140Change(){
	var aac001 = document.all.aac001.value;
	var aae140 = document.all.aae140.value;
	if(aac001==null||aac001==''){
		alert('请选择人员！');
		return false;
	}
	if(aae140=='-1')
	  return true;
	canSave = false;
	checkPersonInsure(aac001,aae140,checkPersonInsureSuccess,checkPersonInsureFail);
	
}
 function checkPersonInsureSuccess(response){
 	clearMoney();
 }
 function  checkPersonInsureFail(response){
 	canSave = false;
	clearMoney();
 	return false;
 }

function save(){
	var aac001 = document.all.aac001.value;
	var aae140 = document.all.aae140.value;
	var aae042 = document.all.aae042.value;
	var eac044 = document.all.eac044.value;
	if(aac001==null||aac001==''){
		alert('请选择人员！');
		return false;
	}
	if(aae140==null||aae140==''){
		alert('请选择险种！');
		return false;
	}
	if(aae042 == null || aae042 == ""){
    	alert("终止年月不能为空！");
    	return;
    }
    if(eac044 == null || eac044 == ""){
		alert("请先选择终止类型！");
    	return;
    }	
	if(!canSave){
		alert('请先计算-----');
		return false;
	}
	odin.submit(jbbform,doSuccess,null);
}
function doSuccess(response){
		aaz002 = response.data;
  		odin.alert("保存成功！",other(aaz002));
}

function other(aaz002){ 
	if(confirm("是否打印个人帐(专)户一次性支付审批表？")){
  		odin.billPrint("JX01010077","","aaz002 "+aaz002+" aae133 "+document.all.aae133.value+" eae021 "+document.all.eae021.value+" aae136 "+document.all.aae136.value+" aae005 "+document.all.aae005.value+" aae008 "+document.all.aae008.value+" aae010 "+document.all.aae010.value+" aae009 "+document.all.aae009.value,true);
		odin.billPrint("JX01010078","","aaz002 "+aaz002+" aae133 "+document.all.aae133.value+" eae021 "+document.all.eae021.value+" aae136 "+document.all.aae136.value+" aae005 "+document.all.aae005.value+" aae008 "+document.all.aae008.value+" aae010 "+document.all.aae010.value+" aae009 "+document.all.aae009.value,true);
		//odin.billPrint("JX01010079","","aaz002 "+aaz002+" aae133 "+document.all.aae133.value+" eae021 "+document.all.eae021.value+" aae136 "+document.all.aae136.value+" aae005 "+document.all.aae005.value+" aae008 "+document.all.aae008.value+" aae010 "+document.all.aae010.value+" aae009 "+document.all.aae009.value,true);
		odin.billPrint("JX01010080","","aaz002 "+aaz002+" aae133 "+document.all.aae133.value+" eae021 "+document.all.eae021.value+" aae136 "+document.all.aae136.value+" aae005 "+document.all.aae005.value+" aae008 "+document.all.aae008.value+" aae010 "+document.all.aae010.value+" aae009 "+document.all.aae009.value,true);
		
  	}
	odin.reset(); 
}
  	
function doCount(){
	var aac001 = document.all.aac001.value;
	var aae140 = document.all.aae140.value;
	var aae042 = document.all.aae042.value;
	var aac006 = document.all.aac006.value;
	var eac044 = document.all.eac044.value;
	if(aac001==null||aac001==''){
		alert('请选择人员！');
		return false;
	}
	if(aae140==null||aae140==''){
		alert('请选择险种！');
		return false;
	}
	if(aae042 == null || aae042 == ""){
    	alert("终止年月不能为空！");
    	return;
    }
    if(eac044 == null || eac044 == ""){
		alert("请先选择终止类型！");
    	return;
    }	
    
//    居保2015年新政
//       终止类型：死亡、不符合领取条件、其他
//       2015年3月15日（含）以后死亡的
//       其个人账户中个人缴费账户和缴费补贴账户资金余额及其利息可依法继承。要求新开模块窗口
    if(eac044 == "13"){
    	var date=document.all.eac157.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		if(date == null || date == ""){
			alert("请输入死亡时间");
			return false;
		}else{
			alert("2015年3月15日（含）以后死亡的,个人缴费账户本息和缴费补贴账户本息都可以退，否则只能退个人缴费账户本息，请仔细确认时间");
			if(date >= "20150315"){
				document.all.newPolicy.value = 1; //0为原来的政策 1为2015年新政
			}else{
				document.all.newPolicy.value = 0;				
			}
		}
    }
    if(eac044 == "16" || eac044 == "17"||eac044 == "21"){
    	document.all.newPolicy.value = 1;
    }
    
    calculateBenefitOnline(aac001,aae140,aae042,aac006,eac044,calculateSucc,null);
	canSave = true;
}

function calculateSucc(response){
	var eic005 = parseFloat(response.data.eic005);
	var eic006 = parseFloat(response.data.eic006);
	var eic007 = parseFloat(response.data.eic007);
	var eic008 = parseFloat(response.data.eic008);
	var eic014 = parseFloat(response.data.eic014);
	var aae041 = parseFloat(response.data.aae041);
	var aic249 = parseFloat(document.all.aic249.value);
	var aic250 = parseFloat(document.all.aic250.value);
	var eic015 = parseFloat(document.all.eic015.value);
	
	var grjfzh = parseFloat(response.data.grjfzh);
	var jfbtzh = parseFloat(response.data.jfbtzh);
	
	document.all.eic005.value = eic005;
	document.all.eic006.value = eic006;
	document.all.eic007.value = eic007;
	document.all.eic008.value = eic008;
	document.all.eic014.value = eic014;
	document.all.aae041.value = response.data.aae041;
	if(document.all.newPolicy.value == "1"){
		document.getElementById("eee").style.display="";
		document.all.eic007.value = odin.round(eic007+jfbtzh,2);
		document.all.grjfzh.value = grjfzh;
		document.all.jfbtzh.value = jfbtzh;
		document.all.eac046.value = odin.round(eic007+eic008+eic014+aic249+aic250-eic015+jfbtzh,2);
	}else{
		document.all.eac046.value = odin.round(eic007+eic008+eic014+aic249+aic250-eic015,2);
	}
}



function aic249Change(){
	var eic007 = parseFloat(document.all.eic007.value);
	var eic008 = parseFloat(document.all.eic008.value);
	var aic250 = parseFloat(document.all.aic250.value);
	var aic249 = parseFloat(document.all.aic249.value);
	var eic014 = parseFloat(document.all.eic014.value);
	var eic015 = parseFloat(document.all.eic015.value);
	var eac046 = parseFloat(eic007+eic008+aic250+aic249+eic014+eic015);
	document.all.eac046.value = odin.round(eac046,2);
}

function aae145Change(response){
		var aae145 = document.all.aae145.value;
		
		if(aae145 == "21"){	//社保直接发放
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display=""; 
//			document.getElementById("eee").style.display="";
			//getBankAccountInfo(aaz001,getInfoSucc,null); 
		}
		if(aae145 == "11"){	//银行委托发放
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		
	}
	
	function eac044Change(){
    	canSave = false;
    	clearMoney();
    	var eac044=document.all.eac044.value;
	 
	}
	function eae021Change(){
		if(document.all.eae021.value =='01'){
			document.all.aae133.value = document.all.aac003.value ;
			document.all.aae136.value = document.all.aae135.value ;
			aae136change();
		}else{
			document.all.aae133.value = '';
			document.all.aae136.value = '';
		}
		
	}
	function aae042Change(){
		var aae042 = document.all.aae042.value;//终止年月
    	if(aae042.length != 6){
    		odin.alert("请输入正确格式的时间！例如：201001");
    		document.all.aae042.value = "";
    		canSave = false;
    		return;
    	}
    	canSave = false;
    	var pyym = SysParam.pyym;
    	if(aae042>pyym){ 		
    		odin.alert("终止日期不能大于当前支付业务期!");
    		document.all.aae042.value = pyym;
    		return ;
    	}
    	clearMoney();
	}
	function clearMoney(){
		document.all.eic005.value =0;
		document.all.eic006.value =0;
		document.all.eic007.value =0;
		document.all.eic008.value =0;
		document.all.aic249.value =0;
		document.all.aic250.value =0;
		document.all.eic015.value =0;
		document.all.eac046.value =0;
		document.all.eic014.value =0;
		document.all.aae041.value ='';
		canSave = false;

	}
	
	  //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);


	}
	
	
	/**
	 * 根据领取人证件号获取银行账号信息
	 */
	function aae136change()
	{
		var aae136=document.all.aae136.value;
		
		getReciAcc(aae136,getReciAccSucc,null);
	}
	
	function getReciAccSucc(response)
	{
		odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		
		document.all.aae009.value=response.data.aae009;
		document.all.eaz049.value=response.data.eaz049;
	}


