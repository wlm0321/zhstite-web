
	var canSave = false;
	var canSave2 = false;
	var flag1 = "1";
	var aaz002;
	var year;
	var month;
	var aaz159;
	var flagPrint = false;
    var eie999;
    var countnum;
	
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		var aac001 = document.all.aac001.value;

		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		//参加工作日期
		var aac007s = record.aac007;
		document.all.aac007.value = Math.round(aac007s/100);
		alert(aac001);
		checkJoinInsurance(aac001,MDParam.param1,checkJoinInsuranceSucc,checkJoinInsuranceFail);
		
	}
	


	function checkJoinInsuranceSucc(response){
		//if(response.data.err=='0'){
		//	alert("该人员已做人员转出业务不能办理该业务");
		//	odin.reset();
		//}
		document.all.eic022.value = response.data.eic022;
		
		eie999= response.data.eie999;
		if(eie999=='2'){
			document.getElementById("hide99").style.display="";
		}
		document.all.aaz001.value = response.data.aaz001;
		document.all.aae140.value = response.data.aae140;
		document.all.aab001.value = response.data.aab001;
		document.all.aab004.value = response.data.aab004;
		
		document.all.aaz159.value = response.data.aaz159;
		document.all.aac008.value = response.data.aac008;
		document.all.eac070.value = response.data.eac070;
		odin.setSelectValue("aic161",response.data.aic161);
		document.all.aic162.value = response.data.aic162;
		if(document.all.eac070.value=="2" || document.all.eac070.value=="4"){
			document.all.eae007.value = response.data.eae007;
		}else{
			document.all.eae007.value = "";
		}
		document.all.eac066.value = response.data.eac066;
		
		var aac001 = document.all.aac001.value;
		 aaz159 = document.all.aaz159.value;
		
		if(document.all.eac070.value=="2" && response.data.flag == "2"){
			document.all.aae116.value = "2";
			if(!confirm("该人员是待遇暂停状态的!"+"\n"+"继续操作点 “确定”")){
	      		odin.reset();
	      		return;
	    	}	
		}
		
		if(response.data.flagPay == "1"){
//			if(!confirm("该人员在当月存在随月结算的发放记录!"+"\n"+"继续操作点 “确定”")){
//	      		odin.reset();
//	      		return;
//	    	}	

			alert("该人员在当月存在随月结算的发放记录,不能终止！!");
			odin.reset();
		}		
		
	}
	
	

	
	function checkJoinInsuranceFail(response){
		odin.showErrorMessage(response);
		odin.reset();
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
    		odin.alert("业务期出错，先刷新后重新选择！");
    		return ;
    	}
	}
	

	function save(){		
		odin.submit(TradeStopFrom,doSuccess,null);
	}
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(response){
		aaz002 = response.data;
  		odin.alert("保存成功！",other);
  	}
  	
  	function other(){ 
  		odin.reset(); 
  	}
  	
  	/**
	 * 保存失败之后的回调函数
	 */
	function doFail(response){
  		odin.showErrorMessage(response);
  	}
    
    function doReset(){
    	odin.reset();
    }
    
 
	function getInfoSucc(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
		aae010Change();
	}
	
	function getInfoFail(response){
		var aaz001 = document.all.aaz001.value;
		getBankAccountInfo1(aaz001,getInfoSucc1,getInfoFail1);
	}
	
	function getInfoSucc1(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
		aae010Change();
	}
	
	function getInfoFail1(response){
		odin.showErrorMessage(response);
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
			var aac001 = document.all.aac001.value;
			
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
    		var aae136 = document.all.aae136.value;
    		if(aae136 != null && aae136 != ""){
    			takeBindingBankCard(aae136,gettakeBindingBankCardSussess,null);
    		}
			//getBankAccountInfo(aaz001,getInfoSucc,null); 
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
function gettakeBindingBankCardSussess(record){
		//document.all.aae008.value=record.aae008;
		odin.setSelectValue('aae008',record.data.aae008);
		document.all.aae010.value=record.data.aae010;
		document.all.eaz049.value=record.data.eaz049;
		document.all.aae009.value=record.data.aae009;	   
}
	
	

	 //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		
		var aae042 = document.all.aae042.value;
		var deadtime = date.substr(0,6);
		
		if(aae042!=null && aae042!=''){
			if(deadtime != aae042){
				odin.alert("死亡时间与终止年月不在同一月!");
				document.all.eac157.value='';
				return;
			}
		}
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);
    }
 

