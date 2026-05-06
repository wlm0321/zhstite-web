	function search(response){
	    var aac001 = response.aac001;
	    var aac003 = response.aac003;
	    document.all.aac003.value = aac003;
	    document.all.aac001.value = aac001; 
	    findPersonInfo(aac001,findSucc,null);
		
	}
	function findSucc(response){
	    document.all.aac003.value = response.data.aac003;
		document.all.eab001.value = response.data.eab001;
		document.all.aae044.value = response.data.aae044;
		document.all.aaz001.value = response.data.aaz001;
	}
	function clear(){
		odin.reset();
	}
	
	function save(){
		odin.submit(document.medAccountAdjustForm, saveSucc, null);
	}
	
	function saveSucc(){
		odin.alert("保存成功");
		odin.reset();
	}
	
	function compute(){}
	
	function query(){}

