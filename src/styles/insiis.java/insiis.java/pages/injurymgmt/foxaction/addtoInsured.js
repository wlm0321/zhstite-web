 function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
    	document.all.biaoji.value=MDParam.param1;
    	if(document.all.aaz001.value == null || document.all.aaz001.value == ""){
    		canSave= false;
    		return;
    	}
    	if(document.all.aac001.value == null || document.all.aac001.value == ""){
    		canSave= false;
    		return; 
    	}
    }
 
 function saves(){
 	var eac001=document.all.eac001.value;
 	var aab001=document.all.aab001.value;
 	var biaoji=MDParam.param1;
 	
 	odin.submit(document.AddtoInsuredForm,dosucc,doFail);
 	//save(eac001,aab001,biaoji,dosucc,doFail);
 }
 function dosucc(){
 	alert("保存成功");
 	odin.reset();
 }
 function doFail(){
 	alert("保存错误");
 	odin.reset();
 }
   	/**
	 * 人员选择时的JS调用,判断该人员是否参加工伤,并查出该人所在单位
	 */
	function doSelect(record){
		document.all.aac001.value = record.aac001;
		var aac001 = document.all.aac001.value;
		document.all.eac001.value=record.eac001;
	}
	
	


