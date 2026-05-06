
var canSave=false;

function eaa021Change(){
	var eaa021 = document.all.eaa021.value;
    if(eaa021.length != 6){
    	odin.alert("请输入正确格式的时间！例如：201101");
    	document.all.eaa021.value = "";
    	return;
    }
}

function doChange(response){
    document.all.aaz001.value=response.data.aaz001;
}

function query(){
	var aaz001 = document.all.aaz001.value;
	var eaa021 = document.all.eaa021.value;
	if(aaz001!=null && aaz001!='' && eaa021!=null && eaa021!=''){
		loadAvgSalary(aaz001,eaa021,loadAvgSalarySucc,loadAvgSalaryFail);
	}
}

function loadAvgSalarySucc(response){
	document.all.eaa023.value=response.data;
	document.all.eaa023s.value=response.data;
	canSave=true;
}

function loadAvgSalaryFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}

function save(){
	if(!canSave){
		odin.alert("请先“查询”!");
		return;
	}
	if(document.all.eaa023.value == document.all.eaa023s.value){
		odin.alert("数据未修改,不用保存!");
		return;
	}
	odin.submit(avgSalaryAlterForm,doSaveSuccess,null);
}	

function doSaveSuccess(response){
	odin.alert("保存成功",other);
}	

function other(){
  	odin.reset();
}



