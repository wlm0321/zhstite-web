//信息保存
function tj(){
	huitui(document.all.opseno.value,success,null); 
}

//信息保存
function tjjf(){
	huituijf(document.all.opseno.value,success,null); 
}

function checkRetrieAdminAudit(response){
	document.all.aac001.value=response.aac001;
	document.all.aac003.value=response.aac003;
	document.all.eac001.value=response.eac001;
	document.all.aae135.value=response.aae135;
}

function success(){
		odin.alert("回退成功!");
		odin.reset();
	}


