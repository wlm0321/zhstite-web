

function getPaidDiseases1(){
	var aaz308= document.all.aaz308.value;
	getPaidDiseases(aaz308,getSuccess,null);
}

function getSuccess(response){
	if(response.data != null && response.data != ""){
		document.all.aaz322.value = response.data.aaz322;
		odin.setSelectValue("aka120",response.data.aka120);
		odin.setSelectValue("ake001",response.data.ake001);
		document.all.eke008.value = response.data.eke008;
		document.all.aae013.value = response.data.aae013;
	}
}

function chooseSurgerys(){
	odin.setSelectValue("ake001","");
	document.all.eke008.value = "";
	var aka120= document.all.aka120.value;
	odin.loadDataForSelectStore('ake001','AKE001_BZ',aka120,null,true);
}

function chooseDiseases(){
	var aka120= document.all.aka120.value;
	var ake001= document.all.ake001.value;
	if (aka120 == null || aka120 == "") {
 		alert("请先选择病种！");
 	}
	if(aka120 != null && aka120 != "" 
		&& ake001 != null && ake001 != ""){
		getKa27(aka120,ake001,chooseSuccess,null);
	}
}

function chooseSuccess(response){
	if(response.data != null && response.data != ""){
		document.all.aaz321.value = response.data.aaz321;
		document.all.eke008.value = response.data.eke008;
		document.all.aae013.value = response.data.aae013;
	}
}

function doSave(){
	var aaz322 = document.all.aaz322.value;
	if (aaz322 != null && aaz322 != "" && aaz322 != 0) {
 		alert("该条记录已维护，不允许点新增！");
 		return;
 	}
 	document.all.flag.value = "1";
 	save();
}

function update(){
	var aaz322 = document.all.aaz322.value;
	if (aaz322 == null || aaz322 == "") {
 		alert("该条记录还未维护，不允许点修改！");
 		return;
 	}
 	document.all.flag.value = "2";
 	save();
}

function cancel(){
	var aaz322 = document.all.aaz322.value;
	if (aaz322 == null || aaz322 == "") {
 		alert("该条记录还未维护，不允许点取消！");
 		return;
 	}
 	document.all.flag.value = "3";
 	save();
}
	
function save(){
	var aka120= document.all.aka120.value;
 	var ake001= document.all.ake001.value;
 	if (aka120 == null || aka120 == "") {
 		alert("病种不能为空！");
 		return;
 	}
 	if (ake001 == null || ake001 == "") {
 		alert("手术不能为空！");
 		return;
 	}
 	odin.submit(document.DiseasesForm,doSaveSuccess,null);
// 	window.close();
}

function doSaveSuccess(){
	alert("保存成功！");
	window.close();
}
	
	

