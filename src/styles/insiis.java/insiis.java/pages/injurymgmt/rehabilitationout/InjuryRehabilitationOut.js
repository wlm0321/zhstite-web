	/**
	 * 人员选择时的JS调用,判断该人员是否参加工伤,并查出该人所在单位
	 */
	function doSelect(record){
		document.all.aac001.value = record.aac001;
		document.all.aac003.value = record.aac003;
		document.all.aae135.value = record.aae135;
		odin.setSelectValue("aac004",record.aac004);
		var aac006=record.aac006;
		document.all.aac006.value=aac006.toString().substr(0,4)+"-"+aac006.toString().substr(4,2)+"-"+aac006.toString().substr(6,2);
		document.all.eac001.value=record.eac001;
		var aac001 = document.all.aac001.value;
		//检验是不是有参加险种
		checkJoinInsurance(aac001,doSuccess,doFail);
	}
	function doSuccess(response){
		document.all.aab001.value=response.data.aab001;
		document.all.aaz001.value=response.data.aaz001;
		//document.all.aab004.value=response.data.aab004;
		document.all.aac076.value = response.data.aab004;
		document.all.aaz159.value = response.data.aaz159;
		//aab001Change();
	}
	
	function doFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
function save(){
	odin.submit(document.injuryRehabilitationOutFrom,doSaveSuccess,doSaveFail); 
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
	

