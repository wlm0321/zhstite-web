var aac001;
var aaz159;
var aaz001;


function checkEnterbenefitConfirm(record){
		
		document.all.aac001.value 	= record.aac001;
		aac001=record.aac001;
		checkperson(aac001,checkSucc,null);		
}

function checkSucc(response){
		document.all.ice001.value = response.data.ice001;		
		document.all.ice002.value = response.data.ice002;
		document.all.ice003.value = response.data.ice003;
		document.all.ice004.value = response.data.ice004;
		document.all.ice005.value = response.data.ice005;
		document.all.ice006.value = response.data.ice006;
		document.all.ice007.value = response.data.ice007;
}

function clear(){
	
}

function save(){
	
}
function doFail(){
		odin.showErrorMessage(response);
		odin.reset();
}

function doSuccess(){
	//odin.alert("保存成功",dother);
}
function dother(){
	odin.reset();
}

