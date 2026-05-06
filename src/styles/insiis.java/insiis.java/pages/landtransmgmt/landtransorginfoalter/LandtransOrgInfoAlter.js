function queryOrg(){
	var eab009 = document.all.eab009.value;
	getOrg(eab009, getSucc, null);
}

//获取单位ID和单位名称
function getSucc(response){
	if(response.data != null && response.data != ""){
		odin.reSetSelectData('aaz001',response.data);
	}	
}
function queryBasic(){
	var aaz001 = document.all.aaz001.value;
	document.all.aaz001_all.value = aaz001;
	getOrgBasic(aaz001, getOrgSucc, null);
}

function getOrgSucc(response){
	document.all.eab001.value = response.data.eab001;
	document.all.aae044.value = response.data.aae044;
	document.all.aae045.value = response.data.aae045;
	document.all.aae004.value = response.data.aae004;
	document.all.aae005.value = response.data.aae005;
}

function save(){
     odin.submit(document.landtransOrgInfoAlterForm,saveSuccess,null);
}
function saveSuccess(){
  odin.alert("保存成功",doOther);
}
function doOther(){
  odin.reset();
}
function clear(){
  odin.reset();
}
function query(){}
function compute(){}

function filterEaz076(){
	var eab009 = document.all.eab009.value;
	odin.loadDataForSelectStore('eaz100','EAZ100',eab009,null);
}

