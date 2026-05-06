	///////////获取单位信息///////////////
	function proAab001(){
    	produceAab001(proAab001Success,proAab001Fail);
    }
	 function proAab001Success(response){
    	document.all.aab001.value=response.data;
    	//document.all.aab002.value='100'+response.data;
    }
    
    function proAab001Fail(response){
    	
    }
    
     function chackaae058(){
     var aae007 = document.all.aae007.value;
   	 document.all.aae058.value = aae007*10;
    }
	
	////////////保存//////////// 
	function save(){
	    produceAaz001(getAaz001Succ,getAaz001Fail);
	}
	
	function getAaz001Succ(response){
    	document.all.aaz001.value=response.data;
		odin.submit(ProjectIsRegisteredForm,saveSuccess,failfun);
    }
    
    function getAaz001Fail(response){
    	odin.showErrorMessage(response);
    }
	
	
	function saveSuccess(){
	   alert("保存成功");
	   odin.reset();
	}
	function failfun(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	 function clear(){
		odin.reset();
	 }
	
	function contractDate(){
      var eae285=document.all.eae285.value;
      var eae287=document.all.eae287.value;
      var dt = new Date(eae285.replace(/-/,"/"));
      var dt1 = new Date(eae287.replace(/-/,"/"));
      var a=(dt1.getTime()-dt.getTime())/(24 * 60 * 60 * 1000);
      document.all.eae286.value=a;
    }
	
	function query(){}
	function compute(){}

