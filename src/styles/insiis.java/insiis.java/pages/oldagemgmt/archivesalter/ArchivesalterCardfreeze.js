	function retrieveOldAgeArchiveInfo(response){
		var aac001=response.aac001;  
	//	odin.formClear(document.OldAgeArchivesAlterForm);
		document.all.aac001.value=aac001;
		 document.all.aac003.value=response.aac003;
		  document.all.eac001.value=response.eac001;
		if(aac001!=""){ 
			checkMsg(aac001,checkMsgSuccess,doFail);
		}
	} 	
	
	function checkMsgSuccess(response){
		 
		document.all.aae010.value=response.data.aae010;
		 
		 odin.setSelectValue("aae008",response.data.aae008);
		  odin.setSelectValue("aae100",response.data.aae100);
		 
	}
		function doFail(response){
			 
		odin.showErrorMessage(response);
		odin.reset();
	}
	function clear(){
	
	odin.reset();
}
function save(){
	
	 odin.submit(document.archivesaltercardfreezeform,doSuccess,doFail);
}

function doSuccess()
{
	 alert("修改成功"); 
	odin.reset();
	
}


