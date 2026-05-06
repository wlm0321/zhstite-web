
function clear(){
	odin.reset();
}
function compute(){
}
function query(){
}

function save(){
	odin.submit(document.IncreInsuranceForm,saveSuccess,null);
}

function saveSuccess(response){
	
	alert("险种增加成功");
	
	
	clear();
}

