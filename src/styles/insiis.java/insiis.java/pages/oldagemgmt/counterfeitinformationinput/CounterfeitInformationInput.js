var aac001;
var aaz159;
var aaz001;


function checkEnterbenefitConfirm(record){
		document.all.aac001.value 	= record.aac001;
		aac001=record.aac001;
		checkperson(aac001,checkSucc,null);		
}

function checkSucc(response){
		document.all.aaz001.value = response.data.aaz001;		
		document.all.aaz159.value = response.data.aaz159;
}

function clear(){
	
}

function save(){
	
		if(document.all.aaz001.value == null || document.all.aaz001.value == "" || document.all.aac001.value==null  || document.all.aac001.value=="" || document.all.aaz159.value==null ||document.all.aaz159.value==""){
    		odin.alert("必须先选定人员！");
    		return;
    	}
		odin.submit(CounterInfoInputForm,doSuccess,doFail);
		
}
function doFail(){
		odin.showErrorMessage(response);
		odin.reset();
}

function doSuccess(){
	odin.alert("保存成功",dother);
}
function dother(){
	odin.reset();
}

