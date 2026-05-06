var aac001;

function checkRetrieAdminAudit(response){
	aac001 = response.aac001;
   	document.all.aac001.value=aac001;
   	var qemDTO = {};
   	qemDTO.aac001 = aac001;
   	isTheMan(qemDTO,isTheManSuccess,null);
   	//getCompId(qemDTO,getCompIdSuccess,null);
}

function isTheManSuccess(response){
	var flag = response.data;
	if(flag == true){
		var qemDTO = {};
		qemDTO.aac001 = aac001;
		showMedAcc(qemDTO,showMedAccSuccess,null);
	}else{
		alert("该人员，没有异地安置登记！");
		odin.reset();
	}
}

function getCompIdSuccess(response){

}
function showMedAccSuccess(response){
	document.all.zhye.value = response.data;
	document.all.elc007.value = Math.floor(response.data/100)*100;
	document.all.elc007.focus();
}

function doSave(){
//	var qemDTO = {};
//	qemDTO.aac001 = aac001;
//	qemDTO.zhye = document.all.zhye.value;
//	qemDTO.elc007 = document.all.elc007.value;
//	save(qemDTO,saveSuccess,null);
	odin.submit(document.PayForPatientRelocatedForm,saveSuccess,null);
}

function saveSuccess(response){
	alert("保存成功！");
	odin.billPrint("YW03010018","","ID "+response.data,true);
}


