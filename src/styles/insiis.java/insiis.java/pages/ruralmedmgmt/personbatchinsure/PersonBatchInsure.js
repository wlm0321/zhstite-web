	//过滤街村委会
	function filterEaz076(){
		var eab009 = document.all.eab009.value;
		odin.loadDataForSelectStore('eaz076','EAZ076',eab009,null);
	}
	
	function query(){
		var aae001 = document.all.aae001.value;
		var eaz076 = document.all.eaz076.value;
		var eab009 = document.all.eab009.value;
		odin.loadPageGridWithQueryParams("grid",{aae001:aae001,eab009:eab009,eaz076:eaz076});
	}
	
	function clear(){}
	
	function save(){
		odin.submit(document.perbatchinsForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
	}
	
	function compute(){}

