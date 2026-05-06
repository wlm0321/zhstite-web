function clear(){
	odin.reset();
}
function query(){}

function compute(){}

function save(){
	odin.submit(document.jbinsrecoverForm,saveSucc,null);
}

function saveSucc(){
	alert("保存成功！");
	odin.reset();
}

function doselect(response){
		var aac001=response.aac001;	   
		document.all.aac001.value=aac001;
		if(aac001!=""){ 
			checkPerson(aac001,checkPersonSucc,null);
		}
}

function checkPersonSucc(response){
	
}

