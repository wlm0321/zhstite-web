	function doSelect(record){
		//人员ID
		
		var aac001 = record.aac001;
		document.all.aac001.value = record.aac001;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);		
	}
	
	function loadBasicMessageSucc(response){
		odin.setSelectValue("eac049",response.data.eac049);

    		document.all.aab001.value = response.data.aab001;
    		document.all.aab004.value = response.data.aab004;
    		document.all.eae003.value = response.data.eae003;
    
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
		
		odin.submit(dependantBackInputForm,doSuccess,loadBasicMessageFail);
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
    
  	

