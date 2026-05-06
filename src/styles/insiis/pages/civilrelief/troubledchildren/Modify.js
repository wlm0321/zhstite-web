
function query(aac001){
	var dto={};
    dto.hkc001=document.all.hkc001.value;
    dto.aac001=aac001;
	checkPerson(dto,checkPersonSucc,checkPersonFail);
}

//校验人员信息
function checkPersonSucc(response){
	if(response.data==null){
		odin.alert("没查询到人员基本信息！");
		odin.reset();
		return;
	}
	
	odin.setSelectValue("hxk002",response.data.hxk002);
	odin.setSelectValue("aac004",response.data.aac004);
	var d = response.data.aae030;
	var d1 = response.data.aae031;
	//界面赋值基本信息
	document.all.aac001.value=response.data.aac001;
	document.all.aac004.value=response.data.aac004;
	document.all.aac003.value=response.data.aac003;
	document.all.aac006.value=response.data.aac006;
	document.all.aae135.value=response.data.aae135;
	document.all.hkc001.value=response.data.hkc001;
	document.all.aae030.value=d.toString().substring(0,4)+"-"+d.toString().substring(4,6)+"-"+d.toString().substring(6,8);
	document.all.aae031.value=d1.toString().substring(0,4)+"-"+d1.toString().substring(4,6)+"-"+d1.toString().substring(6,8);
	
	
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
	odin.submit(TroubledchildrensForm,saveSucc,saveFail);
}

function saveSucc(response){
	alert("修改成功！");
	var obj={};
	obj.aac001=document.all.aac001.value;
	obj.aac003=document.all.aac003.value;
	obj.aae135=document.all.aae135.value;
	obj.ok="ok";
	window.returnValue=obj;
	window.close();
}

function saveFail(response){
	odin.showErrorMessage(response);
	//odin.reset();
	return;
}

function getEab009(){
	//odin.setSelectValue("eab009",null);
	//clearEab009();
	//odin.setSelectValue("eab030",null);
 	//clearEab030();
    var aab301=document.all.eab030.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	//odin.setSelectValue("eab030","");
	//clearEab030();
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}



