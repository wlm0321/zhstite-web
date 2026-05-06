
	var canSave = false; 
	
	function doSelect(record){
	   	var aac001 = record.aac001;
	   	document.all.aac001.value= record.aac001;
	   	document.all.aac006.value = record.aac006;
		document.all.aac004.value = record.aac004;
		document.all.aac003.value = record.aac003;
		document.all.aae135.value = record.aae135;
		
		var temp = new String(document.all.aac006.value).substr(0,6);
		var aac004 = document.all.aac004.value;
		if(aac004=="1"){
			document.all.retireYM.value=Date.addMonthYM(temp,60*12);
		}else{
			document.all.retireYM.value=Date.addMonthYM(temp,50*12);
		}
	
	    if(!isEmpty(document.all.aac001.value)){     
			calcUnemploymentCheck(aac001,calcUnemploymentCheckSuccess,calcUnemploymentCheckFail);		
		}
    }
    
    function calcUnemploymentCheckSuccess(response){
		document.all.ajc092.value= response.data.ajc092;
		document.all.ajc059.value= response.data.ajc059;//上次剩余享受月数
		document.all.aae005.value= response.data.aae005;//联系电话
		document.all.aae007.value= response.data.aae007;
		document.all.aae006.value= response.data.aae006;//联系地址
		document.all.ejc006.value= response.data.ejc006;//低标准累计缴费月数
		document.all.ejc001.value= response.data.ejc001;//失业证号
		odin.setSelectValue("eab036",response.data.eab036);
		odin.setSelectValue("eab037",response.data.eab037);
		
		var aac001 = document.all.aac001.value;
		var ajc092 = document.all.ajc092.value;
		var ajc059 = document.all.ajc059.value;
		var ejc006 = document.all.ejc006.value;
		calcUnemploymentBenefit(aac001,ajc092,ajc059,ejc006,calcUnemploymentBenefitSuccess,calcUnemploymentBenefitFail);
	}
	
	function calcUnemploymentCheckFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}	

	function isEmpty(e){
 		var newString  = trim(e);
 		if(newString==null||newString==""){
  			return true;
 		}else{
 			return false;
 		}
	}

	function trim(str){
    	var returnstr="";
    	if(str == ""){
    		return "";
    	}
    	var i = 0;
    	for(i = 0;i<str.length;i++){
        	if(str.charAt(i) == ' '){
            	continue;
         	}
        	break;
    	}
	
    	str = str.substring(i,str.length);
    	if(str ==""){
    		return "";
    	}
    	for(i=str.length-1;i>=0;i--){
        	if(str.charAt(i)==' '){
            	continue;
         	}
         	break;
     	}
     	returnstr = str.substring(0,i+1);
     	return returnstr;
	}
	
	function compute(){
		var aac001 = document.all.aac001.value;
		var ajc092 = document.all.ajc092.value;
		var ajc059 = document.all.ajc059.value;
		var ejc006 = document.all.ejc006.value;
		if(document.all.flag.checked){
	 		document.all.eje002.value="1";
	 		odin.setSelectValue("aae145","21");
	 		document.getElementById("aaa").style.display="none"; 
	 	}else{
	 		document.all.eje002.value="0";
	 		odin.setSelectValue("aae145","11");
	 		document.getElementById("aaa").style.display=""; 
	 	}
		if(!isEmpty(document.all.aac001.value)){
			var eje002 = document.all.eje002.value;
			calcUnemploymentBenefit1(aac001,ajc092,ajc059,ejc006,eje002,calcUnemploymentBenefitSuccess1,calcUnemploymentBenefitFail);
		}
	}
	
	function calcUnemploymentBenefitSuccess1(response){
		document.all.ajc151.value= response.data.ajc151;//本次核定失业金
		document.all.ajc076.value= response.data.ajc076;//本次核定医疗补助金
		document.all.ajc097.value= response.data.ajc097;//本次核定享受月数
		document.all.eac046.value= response.data.eac046;
		document.all.aaa111.value= response.data.aaa111;
		document.all.eae007.value=response.data.eae007;
		if(document.all.retireYM.value<response.data.eae008){
			document.all.eae008.value=document.all.retireYM.value;
		}else{
			document.all.eae008.value=response.data.eae008;
		}
		canSave = true; 
	}
	
	function calcUnemploymentBenefitSuccess(response){
		
		document.all.ajc151.value= response.data.ajc151;//本次核定失业金
		document.all.ajc076.value= response.data.ajc076;//本次核定医疗补助金
		document.all.ajc097.value= response.data.ajc097;//本次核定享受月数
		document.all.eac046.value= response.data.eac046;
		document.all.aaa111.value= response.data.aaa111;
		
		if(document.all.ajc092.value == "0"){
			document.all.flag.checked=true;
			odin.setSelectValue("aae145","21");
			document.getElementById("aaa").style.display="none"; 
		}else{
			document.all.flag.checked=false;
			odin.setSelectValue("aae145","11");
			document.getElementById("aaa").style.display="";
		}
		
		document.all.eae007.value=response.data.eae007;
		if(document.all.retireYM.value<response.data.eae008){
			document.all.eae008.value=document.all.retireYM.value;
		}else{
			document.all.eae008.value=response.data.eae008;
		}
		
		canSave = true;
	}
	
	
	function calcUnemploymentBenefitFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	
	function flagOncheck(){
		if(document.all.ajc092.value == "0"){
			if(!document.all.flag.checked){
				document.all.flag.checked=true;
				return;
			}
		}
		canSave = false;
	}
	
   
	function save(){
		
		if(!canSave){
			odin.alert("请先点击[计算]按钮计算待遇！");
			return;
		}
		
	 	if(document.all.flag.checked){
	 		document.all.eje002.value="1";
	 	}else{
	 		document.all.eje002.value="0";
	 	} 	
	  	odin.submit(document.unemployBenefitConfirmForm,doSaveSuccess,doSaveFail);
	  
	}
  
  
  	function doSaveSuccess(response){
		alert("失业待遇核定成功");
		if(document.all.flag.checked){
			print1(response.data);
		}else{
			print2(response.data);
		}
		odin.reset();
	}
	function print1(aaz002){
		if(confirm("是否打印农民工合同制工人一次性生活补助发放单？")){
			odin.billPrint("JX02010018","","YWRZID "+aaz002,true);
		}
	}
	function print2(aaz002){
		if(confirm("是否打印嘉兴市失业人员登记表？")){
			odin.billPrint("JX02010019","","YWRZID "+aaz002,true);
		}
		if(confirm("是否打印嘉兴市失业人员保险手册？")){
			odin.billPrint("JX02010020","","YWRZID "+aaz002,true);
		}		
	}

	function doSaveFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
    
    function doReset(){
    	odin.reset();
    }
	
	function eae007Change(){
		var eae007=document.all.eae007.value;
		var eae008=document.all.eae008.value;
		var ajc097=document.all.ajc097.value;
		document.all.eae008.value=Number(ajc097)+Number(eae007)-1;
	}
	
	function eae008Change(){
		var eae007=document.all.eae007.value;
		var eae008=document.all.eae008.value;
		var ajc097=document.all.ajc097.value;
		if((eae008-eae007)>(Number(ajc097)-1)){
			alert("待遇享受终止年月超过范围");
			document.all.eae008.value="";
		}else if(eae008<eae007){
			alert("终止年月小于开始年月");
			document.all.eae008.value="";
		}
	}
	
	function ajc059Cchange(){
		canSave = false;
	}
	


	function query(){}
	function clear(){}






