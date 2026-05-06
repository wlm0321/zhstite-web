	var aaz001;
	var aac001;
	
	function doSelect(record){
			document.all.aac001.value = record.aac001;
			aac001=document.all.aac001.value;
	}
	function save(){
		if(aac001==null || aac001==''){
			alert("请先选中人员");
			odin.reset();
		}		
			 odin.submit(document.EnterpriseAlertUnemploymentForm,doSuccess,savefail);			
		}
		
   function doSuccess(response){
        alert("保存成功！");
		odin.reset();
    }
    	
	function retrieveOldAgeArchiveInfo(response){
		 aaz001=document.all.aaz001.value;			
	}	
	 function savefail(response){	 
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function doChangeDate(obj){
	var date=obj.value;
	if(date!=null && date!=""){
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2);
	}
}		

