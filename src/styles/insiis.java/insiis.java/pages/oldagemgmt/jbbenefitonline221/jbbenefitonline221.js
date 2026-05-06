var canSave = false;

function doSelect(record){
	//人员ID
	document.all.aac001.value = record.aac001;
	document.all.aae135.value = record.aae135;
	document.all.aac003.value = record.aac003;
	var aac001 = document.all.aac001.value;
//	var aac001 = document.all.aac001.value;
//	//人员证件编码 
//	document.all.aae135.value = record.aae135;
//	//人员姓名
//	document.all.aac003.value = record.aac003;
//	document.all.aac004.value = record.aac004;
//	document.all.aae133.value = record.aac003;
//	document.all.aae136.value = record.aae135;
//	odin.setSelectValue("eae021","01");
	
//	var aac004 = record.aac004;
//	if(aac004=="1")
//		document.all.aac006.value=(parseFloat(record.aac006.toString().substring(0,4))+parseFloat(60)).toString()+""+record.aac006.toString().substring(4,6);
//	else if(aac004=="2")
//		document.all.aac006.value=(parseFloat(record.aac006.toString().substring(0,4))+parseFloat(50)).toString()+""+record.aac006.toString().substring(4,6);
//	else
//		document.all.aac006.value=(parseFloat(record.aac006.toString().substring(0,4))+parseFloat(60)).toString()+""+record.aac006.toString().substring(4,6);
	canSave = false;
	clearMoney();
	
	getCheckPerson(aac001,getCheckPersonSuccess,CPfail);
	getac10(aac001,getac01Suc,null);
	aae140Change();
	eae021Change();
	cheakState(aac001,cheakstateSucc,null);
	checkJubaoArrears(aac001,checkJubaoArrearsSucc,null);
}
function checkJubaoArrearsSucc(response){
		if(response.data){
			alert(response.data);
		}
	}
function cheakstateSucc(response){
		if(response.data!="正常"){
			alert(response.data);
		}
	}

function CPfail(response){
	odin.showErrorMessage(response);
	odin.reset();
	
}
function getac01Suc(response){
	if(response.data==2){
					odin.confirm("是乡村医生不能再该模块中输入,清空！",check10);
	}
}
function check10(btn){
		if(btn=="ok"){
			odin.reset();
		}else{
			odin.reset();
		}
	}
	
function getCheckPersonSuccess(response){
	
//	odin.reSetSelectData("aae140","");
//	odin.setSelectValue("aae140","");
//	if(response.data!=null&&response.data.length>0){
//	  odin.reSetSelectData("aae140",response.data);
//	}
//	if(response.data!=null&&response.data.length>1){
//	  odin.setSelectValue("aae140","12");
//	  //alert('可选择险种进行支付，默认全部支付！');
//	}
//	else if(response.data!=null&&response.data.length==1){
//	  odin.setSelectValue("aae140",response.data[0].key);
//	}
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
	odin.submit(jbbenefitonline221Form,doSuccess,null);
}
function doSuccess(response){
		aaz002 = response.data;
//  		odin.alert("保存成功！",other(aaz002));
		alert("保存成功!");
		other();
}

function other( ){ 
	if(confirm("是否打印221号文件城乡居保划转（抵缴）审批表？")){	
		odin.billPrint("JX01010925",""," aac001 "+document.all.aac001.value +" eae021 "+ document.all.eae021.value+" aae136 "+document.all.aae136.value+" aae042 "+document.all.aae042.value,true);
//				odin.billPrint("JX01010926",""," aac001 "+document.all.aac001.value +" eae021 "+ document.all.eae021.value+" aae136 "+document.all.aae136.value+" aae042 "+document.all.aae042.value,true);
//				odin.billPrint("JX01010927",""," aac001 "+document.all.aac001.value +" eae021 "+ document.all.eae021.value+" aae136 "+document.all.aae136.value+" aae042 "+document.all.aae042.value,true);
//				odin.billPrint("JX01010928",""," aac001 "+document.all.aac001.value +" eae021 "+ document.all.eae021.value+" aae136 "+document.all.aae136.value+" aae042 "+document.all.aae042.value,true);
		
  	}
 	odin.reset(); 
}
  	
function doCount(){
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
    calculateBenefitOnline(aac001,aae140,aae042,eac044,calculateSucc,null);
	canSave = true;
}

function calculateSucc(response){
	document.all.aae020.value = parseFloat(response.data.aae020);
	document.all.aae022.value = parseFloat(response.data.aae022);
	document.all.eac046.value = (response.data.aae020+response.data.aae022).toFixed(2);
	

}


function aae145Change(response){
		var aae145 = document.all.aae145.value;
		
		if(aae145 == "21"){	//社保直接发放
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="none"; 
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
		document.all.aae020.value =0;
		document.all.aae022.value =0;
//		document.all.eac064.value =0;
//		document.all.eic008.value =0;
//		document.all.aic249.value =0;
//		document.all.aic250.value =0;
//		document.all.eic015.value =0;
		document.all.eac046.value =0;
//		document.all.eic014.value =0;
		document.all.aae041.value ='';
		canSave = false;
	}

