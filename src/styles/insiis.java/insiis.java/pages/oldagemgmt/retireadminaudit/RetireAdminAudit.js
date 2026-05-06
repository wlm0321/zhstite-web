
function checkRetrieAdminAudit(response){
	document.all.aac001.value=response.aac001;
	var aac001=response.aac001;
	checkAudit(aac001,checkAuditSuccess,doFail);
} 	

function checkAuditSuccess(response){
	if(response.data){	
		document.all.aaz001n.value=response.data.aaz001n;
		document.all.aab001n.value=response.data.aab001n;
		document.all.aab004n.value=response.data.aab004n;
		document.all.aaz159.value=response.data.aaz159;
	}		
}

function doFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}


function save(){
	var aac001=document.all.aac001.value;
	if(aac001==null || aac001==""){
		odin.alert("请先输入人员!");
		return;
	}
	
	var aaz001=document.all.aaz001.value;
	if(aac001==null || aac001==""){
		odin.alert("请先输入变更单位!");
		return;
	}
	
	var eac120=document.all.eac120.value;
	if(eac120==null || eac120==""){
		odin.alert("请先输入变更原因!");
		return;
	}
	
 	odin.submit(document.RetireAdminAuditForm,doSuccess,doFail);
}

function doSuccess(){
	odin.alert("单位变更成功！",other);
}

function other(){
	odin.reset();
}

function refresh(){
	odin.reset();
}


function doChange(response){
	document.all.aaz001.value = response.data.aaz001;	 	        		
}

function query(){}
function clear(){}
function compute(){}

