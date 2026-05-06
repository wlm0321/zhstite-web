

function save(){
	odin.submit(document.injuryRehabilitationForm,doSaveSuccess,doSaveFail); 
}
function doSaveSuccess(response){
		odin.alert("保存成功",other);
	}
	function other(){
  		odin.reset();
  	}
	function doSaveFail(response){
		odin.showErrorMessage(response);
	}
	function aac006Change(){
		var aac006 = document.all.aac006.value;
    		if(controlDate(obj,aac006.length) == false){
    		document.all.aac006.value = "";
    		return;
    	}
	}
	 //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);
}
	

