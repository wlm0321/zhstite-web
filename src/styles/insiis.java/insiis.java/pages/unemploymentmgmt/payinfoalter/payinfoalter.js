
function checkPerson1(record){
	
	
	document.all.aac001.value=record.aac001;
	checkPerson(record.aac001,retriveEab001Succ,doFail);
}
function retriveEab001Succ(response){
	var aae010=response.data;
	//alert(aae010);
	document.all.aae010.value=aae010;
}

function doFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}


function save(){
 	odin.submit(document.PayInfoAlterForm,doSuccess,null);
}

function doSuccess(){
	alert("修改成功");
	odin.reset();
}

function refresh(){
	odin.reset();
}
function query(){}
function clear(){}
function compute(){}

