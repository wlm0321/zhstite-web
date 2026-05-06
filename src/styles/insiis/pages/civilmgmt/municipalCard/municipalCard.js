
	////////////保存//////////// 
	function save(){
		odin.submit(rareForm,saveSuccess,failfun);
	}
	
	
	function querySuccess(){
	   alert("推送成功");
	   odin.reset();
	}
	
	 function clear(){
		odin.reset();
	 }
	 
	 function queryFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	 
	function doSelect(record){
		var aac001=record.aac001;
		if(aac001==null || aac001==''){
			alert("请先选择人员！");
			return;
		}
		document.all.aac001.value = aac001;
		document.all.aae135.value = record.aae135;
		document.all.aac003.value = record.aac003;
	}
	function doReset(){
		
	}
	
	function doquery(){
		var aae135 = document.all.aae135.value;
		query(aae135,querySuccess,queryFail);
	}
	function compute(){}
	
	function getEab009(){
	//odin.setSelectValue("eab009",null);
	//clearEab009();
	//odin.setSelectValue("eab030",null);
 	//clearEab030();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	//odin.setSelectValue("eab030","");
	//clearEab030();
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

