//benefitOnlinePayAgainForm

function doSelect(record){
	//人员ID
	document.all.aac001.value = record.aac001;
	var aac001 = document.all.aac001.value;	
	canSave = false;
	getCheckPerson(aac001,getCheckPersonSuccess,null);
}

function getCheckPersonSuccess(response){
	//alert(response.data.aae140);
	odin.setSelectValue("aae140",response.data.aae140);
	document.all.aaz001.value = response.data.aaz001;
	document.all.aaz159.value = response.data.aaz159;
}

function doReset(){
    	odin.reset();
}

function doCount(){
	var aac001 = document.all.aac001.value;
	var aae140 = document.all.aae140.value;
	var eac044 = document.all.eac044.value;
	var eac157 = document.all.eac157.value;
	if(aac001==null||aac001==''){
		alert('请选择人员！');
		return false;
	}
	if(aae140==null||aae140==''){
		alert('请选择险种！');
		return false;
	}
    if(eac044 == null || eac044 == ""){
		alert("请先选择终止类型！");
    	return;
    }
    if(eac157 == null || eac157 == ""){
		alert("请先选择死亡时间！");
    	return;
    }	
	calculateBenefitAgain(aac001,eac044,aae140,eac157,calcSucc,null);
}

function calcSucc(response){
	document.all.aic249.value = response.data.aic249;
	document.all.aic250.value = response.data.aic250;
	document.all.eac046.value = odin.round(response.data.aic250+response.data.aic249,2);
}



function aae145Change(response){
		var aae145 = document.all.aae145.value;
		
		if(aae145 == "21"){	//社保直接发放
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display=""; 
			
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
	document.all.aic249.value =0;
	document.all.aic250.value =0;
	document.all.eac046.value =0;
	canSave = false;
}

function save(){
	odin.submit(benefitOnlinePayAgainForm,savaSucc,null);
}

function savaSucc(response){
    var aaz002 = response.data;
	if(confirm("是否打印个人帐(专)户一次性支付审批表？")){
  		odin.billPrint("JX01010126","","aaz002 "+aaz002,true);
		odin.billPrint("JX01010127","","aaz002 "+aaz002,true);
		odin.billPrint("JX01010128","","aaz002 "+aaz002,true);
  	}
	odin.reset(); 
}

