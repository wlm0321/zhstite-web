  	   var aac001;
 function checkPersonInfo(record){
    	
       
  	   aac001=record.aac001;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=record.eac001;
  		document.all.aac003.value=record.aac003;
  		document.all.aac007.value=record.aac007;
  		document.all.aae135.value=record.aae135;
  		
  		
  		checkCareerMiddleMan(aac001,checkCareerMiddleManSuccess,saveFail);
		
  	}
  	
  	
  	function checkCareerMiddleManSuccess(response){
  		if(!response.data){
  			odin.confirm("该人员已存在养老，是否已经做过事业转企业请查实?",check10);
  		}
  	}
  	
  function check10(btn){
		if(btn!="ok"){
			odin.reset();
		}
	 }	
  	
  	function checkUnitsInsuresState(response)
	{	
		   var	aaz001=response.data.aaz001;
		   document.all.aaz001_1.value=aaz001;
	}
  	
  	  function clear(){
     	odin.reset();
     }
     
     function query(){}
     
     function compute(){}
     
       ////////////////////保存成功后回调成功////////////////////////////
	function save(response){
		if(aac001!=null&&aac001!=""){
					odin.submit(document.careermiddleman_wanghForm,saveSuccess,saveFail);
		}
	}
     
     
     function saveSuccess(response){
     	 alert("保存成功");
    				odin.reset();
    				}
    				
       function saveFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }

