//信息保存
function save(){
	odin.submit(ShenBaoForm,success,null);  
}

function checkRetrieAdminAudit(response){
	document.all.aac001.value=response.aac001;
	document.all.aac003.value=response.aac003;
	document.all.eac001.value=response.eac001;
	document.all.aae135.value=response.aae135;
}

function success(response){
        alert("保存成功!")
//		odin.alert();
		odin.reset();
	}


