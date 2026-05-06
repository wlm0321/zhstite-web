////////////校验医疗年度是否符合年度的格式（要求为４位数字）////////////
  	function checkaae001(){ 
	     var re = /^[0-9]{4}$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/   
	     if (!re.test(document.all.aae001.value))
	     {
	        alert("请输入正确的年度(例:2008)");
	        return false;
	     }	
  	}
  	
  	////////////补助金额是否为数字和"."号，并规定第一个字符不允许为"."////////////
  	　function checkelc007(){
  	     var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字和.，规定出现的第一个字符不准为.   
	     if (!re.test(document.all.elc007.value))
	     {
	        alert("请输入正确的金额值(例:88.8)");
	        return false;
	     }	
	     var eka020 = document.all.eka020.value;
		 var eaa022 = document.all.eaa022.value;
		 document.all.elc007.value = Math.round(parseFloat(eka020*eaa022)*100)/100;
  	}
  	
	////////////提取人员ID////////////
     var aac001;
     function checkRetrieAdminAudit(response){
	   	 var flag = 0;
	   	 for(var i=0 ;i<response.insurances.length;i++){
	   	 	if(response.insurances[i].aae140 == "22"){
	   	 		flag = 1;
	   	 	}
	   	 } 
	   	 if(flag == 0){
	   	 	alert("该人员不是公务员，请输入公务员！");
	   	 	odin.reset();
	   	 }else{
	   	 	document.all.aac001.value = response.aac001;
	   	 	document.all.aac003.value = response.aac003;
	   	 }
   	 
   }
 
     function doSave(){
		odin.submit(document.payForEspeialServantForm,doSuccess,null); 
	}
	function doSuccess(response){
  		alert(document.all.aac003.value+response.data.aae001+"年度：公务员困难补助申请成功，补助金额："+response.data.elc007);
  		var eaz009 = response.data.ekz009;
  		odin.billPrint("YW03010007","","ID "+eaz009,true);
  	}
	
	
function isEmpty(){
	document.all.aae001.value="";
}
	
function doQuery(){
	var qemDTO = {};
	qemDTO.aae001 = document.all.aae001.value;
	qemDTO.aac001 = document.all.aac001.value;
	if(qemDTO.aac001 == "" || qemDTO.aac001 == null){
		alert("请先读卡或输入社保编号！");
	}
	if(qemDTO.aae001 == "" || qemDTO.aae001 == null){
		alert("请输入年度！");		
		document.all.aae001.focus();
		return false;
	}
	isAppGra(qemDTO,isAppGraSuccess,null);
	subCardNum(qemDTO,subCardNumSuccess,null);
	subPro(qemDTO,subProSuccess,null);
	var eka020 = document.all.eka020.value;
	var eaa022 = document.all.eaa022.value;
	document.all.elc007.value = Math.round(parseFloat(eka020*eaa022)*100)/100;
}
	
function isAppGraSuccess(response){
	if(response.data == true){
		alert("该人员今年已补助！");
	}else{
		document.all.elc007.focus();
	}
	
}

function subCardNumSuccess(response){
	document.all.eka020.value = response.data;
}

function subProSuccess(response){
	document.all.eaa022.value = response.data;
}
	
	
	
	
	
	

