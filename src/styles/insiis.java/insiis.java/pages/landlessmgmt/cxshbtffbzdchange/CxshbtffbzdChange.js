	function findPersonInfo(response){
		//alert("123");
		var aac001=response.aac001;
		if(aac001!=""){ 
			getPersonJbInfo(aac001,findInfoSuccess,findInfoFail);   
		}
	}
	
	function findInfoFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function findInfoSuccess(response){ 
		document.all.aac001.value=response.data.aac001;
		document.all.aac003.value=response.data.aac003;
		document.all.aae135.value=response.data.aae135;  
		odin.setSelectValue("aae145",response.data.aae145); 
		odin.setSelectValue("aae008",response.data.aae008); 
		document.all.aae010.value=response.data.aae010;
		document.all.aae009.value=response.data.aae009;
	}
	 
	//清屏
function clear(){
       	odin.formClear(document.CxshbtffbzdChangeForm);	
	}
 
function save(){  
	   odin.submit(document.CxshbtffbzdChangeForm,saveInfoSuccess,saveInfofail);

}
 function saveInfoSuccess(response){ 
	 alert("保存成功！");
     odin.reset();
   }
 
 function saveInfofail(){
 	odin.reset();
 }
   
   
 


