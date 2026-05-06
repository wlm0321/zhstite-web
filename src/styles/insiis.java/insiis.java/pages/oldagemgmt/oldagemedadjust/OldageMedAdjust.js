function clear(){
		odin.reset();
	}
	
	function save(){
		odin.submit(document.oldageMedAdjujstFrom, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		odin.reset();
	}
	
	function compute(){}
	
	function query(){}

