function getPersonInfo(record){
	var aac001=record.aac001;
	document.all.aac003.value=record.aac003;
	document.all.aac001.value=aac001;
}


function query(){
	findStopInfo("",findSuccess,findFail);
}

function clear(){
	odin.reset();
}
function save(){}
function compute(){}

function saveSuccess(response){
	alert("保存成功");
	odin.reset();
}

function stopSave(){
	
	odin.submit(document.sixmonthsstop_wanghForm,saveSuccess,null);
}

