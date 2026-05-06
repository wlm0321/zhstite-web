	function doSelect(record){
		//人员ID
		
		var aac001 = record.aac001;
		document.all.aac001.value = record.aac001;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);		
	}
	
	function loadBasicMessageSucc(response){
		odin.setSelectValue("aab301",response.data.aab301);
		odin.setSelectValue("eab009",response.data.eab009);
		odin.setSelectValue("eab030",response.data.eab030);
		odin.setSelectValue("aac013",response.data.aac013);
		if(!(response.data.aic162==null||response.data.aic162=="")){
			document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
		}
	
    		//document.all.aaz001.value = response.data.aaz001;
    		document.all.aab001.value = response.data.aab001;
    		document.all.aab004.value = response.data.aab004;
    
	}
	
	




	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	
	
   function doReset(){
    	odin.reset();
    }
    
    function save(){
//		var aac001 = document.all.aac001.value;
		
		odin.submit(BackInputForm,doSuccess,loadBasicMessageFail);
	}
	function doSuccess(){
  		alert("保存成功！");
  		odin.reset();
  	}
  	function eic0071Change(){
		
		if(parseFloat(document.all.aae019.value)>0){
			odin.alert("扣减不能为正");
			
		}
	
	}
    
  	

