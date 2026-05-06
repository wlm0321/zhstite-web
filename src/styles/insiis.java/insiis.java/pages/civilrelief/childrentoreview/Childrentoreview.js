var hkc001='';
var hkc142_temp='';
var documpute=true;
var expbxbl=0.5;
var bxqx=15000;
var selectedRow=null;
var canSave=false;
var deleteData = new Array();
var nCheck=true;
var cNum=0;
var nAac001;
var nAac003;
var nEac001;
var nAae135;

function doSelect(record){
	var aac001=record.aac001;
	if(aac001==null || aac001==''){
		alert("请先选择人员！");
		return;
	}
	
	
	checkPerson(aac001,checkPersonSucc,checkPersonFail);
}


//校验人员信息
function checkPersonSucc(response){
	
	if(response.data.aac001==null||response.data.aac001==0){
		if(confirm("人员身份不符合要求，是否继续？")){
			
		}else{
			odin.reset();
			return;
		}
	}
	if(response.data==null){
		odin.alert("没查询到人员基本信息！");
		odin.reset();
		return;
	}
	document.all.aae135.value=response.data.aae135;
	document.all.hkc038.value=response.data.hkc038;
	var hxk002 = response.data.hxk002;
	odin.setSelectValue("hxk002",hxk002);
	document.all.hkc001.value=response.data.hkc001;
	
}

function checkPersonFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}




function save(response){
	
	odin.submit(ChildrentoreviewForm,saveSucc,saveFail); 	
	
}

function saveSucc(response){
	alert("保存成功！");
	odin.reset();
}

function saveFail(response){
	odin.showErrorMessage(response);
	//odin.reset();
	return;
}




