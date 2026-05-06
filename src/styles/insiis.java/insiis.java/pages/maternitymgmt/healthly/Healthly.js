var canSave= false;
var sum1;
var aac004;
var canWrite = false;

function doSelect(record){
	var aac001 =record.aac001;
	document.all.aac001.value = aac001;
	odin.setSelectValue("amc027","1");
	checkJoinInsurance(aac001,checkJoinInsuranceSuccess,checkJoinInsuranceFail);//判断是否参加生育保险
}

function checkJoinInsuranceSuccess(response){
	document.all.aaz001.value=response.data.aaz001;
	document.all.aab001.value=response.data.aab001;
	document.all.aab004.value=response.data.aab004;
	document.all.aaz159.value = response.data.aaz159;
}

function checkJoinInsuranceFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}
 
	
function save(){
    if(document.all.aac001.value==null||document.all.aac001.value==""){
		//alert("未选定相关人员信息，请输入社保编码，查询人员基本信息");
		return;
    }
	odin.submit(document.HealthlyForm,doSaveSuccess,doSaveFail); 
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

