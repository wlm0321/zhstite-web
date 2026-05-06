var canSave = false;

function query(){
	
}
function clear(){
	odin.reset();
}

function compute(){
	
}

function getPersonnelPropertys(record){
	document.all.aac001.value = record.aac001;
	document.all.aac003.value = record.aac003;
	document.all.aae135.value = record.aae135;
	var aac001 = record.aac001;
//	alert("aaaaaaa");
	if(aac001 == null || aac001 == ""){
		alert("请输入人员");
		return false;
	}
	getIf01(aac001,getIf01Success,getIf01Fail);
}


function getIf01Success(response){
//	alert("bbbb");
	if(response.data != null){
    	odin.setSelectValue("ifa001",response.data.ifa001);
	    odin.setSelectValue("ifa002",response.data.ifa002);
	    odin.setSelectValue("ifa003",response.data.ifa003);
	
	    document.all.aae007.value=response.data.aae007;
	    document.all.aae006.value=response.data.aae006;
	  
	    document.all.aae005.value=response.data.aae005;
	    odin.setSelectValue("eab009",response.data.eab009);
	    odin.setSelectValue("eab030",response.data.eab030);
	
	    odin.setSelectValue("ifa004",response.data.ifa004);
	    document.all.ifa006.value=response.data.ifa006;
	 
	    document.all.ifa005.value=response.data.ifa005;
	    odin.setSelectValue("ifa007",response.data.ifa007);
	    odin.setSelectValue("ifa008",response.data.ifa008);	
	}else{
		alert("该人员不是社会化管理人员");
		return false;
	}
}

function getIf01Fail(response){
	odin.showErrorMessage(response);
}

function save(){
	
		odin.submit(document.infoalterform_zt,saveSuccess,saveFail);

}

function saveSuccess(response){
	alert("保存成功");
	odin.reset();
}

function saveFail(response){
	odin.showErrorMessage(response);
}




	

