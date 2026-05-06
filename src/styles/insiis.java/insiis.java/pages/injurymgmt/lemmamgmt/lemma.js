
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		eab032Change1();
		odin.submit(LemmamgmtForm,doSaveSuccess,null);
	}
	function doSaveSuccess(){
		odin.alert("保存成功",other);
	}
	function other(){
		odin.reset();
	}
	function eab032Change1(){
		var eab032 = document.all.eab032.value;
		eab032Change(eab032,changeSucc,changeFail);
	}
	function changeSucc(){
		
	}
	function changeFail(){
		odin.alert("编码已存在，请重新输入");
		return;
	}

