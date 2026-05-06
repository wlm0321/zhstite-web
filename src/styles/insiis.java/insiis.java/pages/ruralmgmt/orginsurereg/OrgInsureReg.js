

	function eab001Change(){	
		var eab001 = document.all.eab001.value;
		eab001Verify(eab001,eab001VerifySucc,eab001VerifyFail);
	}

	function eab001VerifySucc(response){
		
	}
	
	function eab001VerifyFail(response){
		odin.showErrorMessage(response);
		document.all.eab001.value="";
	}
   
    
	function save(){
		odin.submit(orgInsureRegForm,doSuccess,doFail);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(){
  		alert("新增单位成功！");
  		odin.reset();
  	}
  	
  	/**
	 * 保存失败之后的回调函数
	 */
	function doFail(response){
  		odin.showErrorMessage(response);
  	}
    
    function doReset(){
    	odin.reset();
    }
		  

