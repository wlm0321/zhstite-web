
function doSelect(aac001){
	//document.all.aac004.value=record.aac004;
	//界面赋值基本信息
	//document.all.aac001.value=record.aac001;
	//document.all.aac003.value=record.aac003;
	//document.all.aac006.value=record.aac006;
	//document.all.aae135.value=record.aae135;
	
	
	checkPerson(aac001,checkPersonSucc,checkPersonFail);
}

//校验人员信息
function checkPersonSucc(response){
	if(response.data==null){
		odin.alert("没查询到人员基本信息！");
		odin.reset();
		return;
	}
	
	//判断是否具有校验不通过的信息
	if(response.data.message!=null&&response.data.message!=""){
		alert(response.data.message);
		odin.reset()
		return;
	}
	document.all.aac004.value=response.data.aac004;
	//界面赋值基本信息
	document.all.aac001.value=response.data.aac001;
	document.all.aac003.value=response.data.aac003;
	document.all.aac006.value=response.data.aac006;
	document.all.aae135.value=response.data.aae135;
	//赋值申请信息
	document.all.hkc001.value=response.data.hkc001;
	//赋值经办人
	document.all.hkc078.value=response.data.hkc078;
	document.all.hkc079.value=response.data.hkc079;
	//alert(response.data.aac001);
	
	
}



function checkPersonFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}

function save(){
	var aac001=document.all.aac001.value;
	if(aac001==null||aac001==""){
		alert("请先选择人员！");
		return;
	}
	odin.submit(DemocraticReviewForm,saveSucc,saveFail);
}

function saveSucc(response){
	alert("保存成功！");
	odin.reset();
}

function saveFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}

function getEab009(){
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}



function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

//日期格式处理
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}



