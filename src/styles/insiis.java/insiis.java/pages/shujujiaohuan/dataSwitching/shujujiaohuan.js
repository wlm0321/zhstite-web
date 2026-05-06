
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function query(record){
	    var aab301 = document.all.aab301.value;
	    var aab302 = document.all.aab302.value;
	    var aae042 = document.all.aae042.value;
		shujujiaohuan(aab301,aab302,aae042,shujujiaohuanSucc,shujujiaohuanFail);
				
	}
	
	function shujujiaohuanSucc(response){
		alert("数据上传成功！");
	}
	
	function shujujiaohuanFail(response){
		odin.showErrorMessage(response);
		//odin.reset();
	}
	
		  

