    function clear(){
         odin.reset();
    
    }
	function save1(){
    	odin.submit(ConfirmForm,doSuccess,null)
		}
		

    
    function doSuccess(response){
  		odin.alert("保存成功",other);
    }	
    
    function other(){
    	odin.reset();
	}
    
  

