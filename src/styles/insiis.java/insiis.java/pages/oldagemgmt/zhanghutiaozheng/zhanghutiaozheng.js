
	var aac001;
	function findPersonInfo(response){
	  aac001=response.aac001;
	  var eac001=response.eac001;
	  var aac003=response.aac003;
	  var aae135=response.aae135;
	  
	  document.all.aac001.value = aac001;
	   document.all.eac001.value = eac001;
	    document.all.aac003.value = aac003;
	     document.all.aae135.value = aae135;
     
	}
	

   function save(){
	//	document.all.aaz159.value = response.data;
		odin.submit(ZhangHTZForm,saveSuccess,null);  
   }
   
	function clear(){
	  odin.reset();
	}
	
	function saveSuccess(){
		alert("保存成功！");
		odin.reset();
	}
	
	


