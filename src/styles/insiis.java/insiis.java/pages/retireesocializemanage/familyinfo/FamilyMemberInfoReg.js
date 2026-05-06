function doSelect(record){
	
	var obj=window.dialogArguments;
	var flag = obj.flag;
	if(flag == "1"){
		alert("不能改变人员");
		return false;
	}
	
	var aac001_2=record.aac001;
	document.all.aac0012.value = aac001_2;
	if(aac001_2==null || aac001_2==''){
		alert("请先选择人员！");
		return;
	}
	checkPerson(aac001_2,checkPersonSuccess,checkPersonFail);
}

function initialize(){
	var obj=window.dialogArguments;
	if(obj.flag == "1"){
		var aac0012 = obj.aac001_2;
		var ifa011 = obj.ifa011;
		var aaa156 = obj.aaa156;
		var ifa012 = obj.ifa012;
		var ifa003 = obj.ifa003;
		var aae005 = obj.aae005;
		var ifa013 = obj.ifa013;
		var aae007 = obj.aae007;
		
		document.all.aac0012.value = aac0012;
		if(ifa011 == null){
			ifa011 = "";
		}
		document.all.ifa011.value = ifa011;
		if(aaa156 == null){
			aaa156 = "";
		}
		odin.setSelectValue("aaa156",aaa156);
		if(ifa012 == null){
			ifa012 = "";
		}
		odin.setSelectValue("ifa012",ifa012);
		if(ifa003 == null){
			ifa003 = "";
		}
		odin.setSelectValue("ifa003",ifa003);
		if(aae005 == null){
			aae005 = "";
		}
		document.all.aae005.value = aae005;
		if(ifa013 == null){
			ifa013 = "";
		}
		document.all.ifa013.value = ifa013;
		if(aae007 == null){
			aae007 = "";
		}
		document.all.aae007.value = aae007;
		
		checkPerson(aac0012,checkPersonSuccess,checkPersonFail);
	}
}

function checkPersonSuccess(response){
	document.all.aac003.value = response.data.aac003;
	odin.setSelectValue("aac004",response.data.aac004);
	document.all.aae135.value = response.data.aae135;
	document.all.aac006.value=response.data.aac006;
}

function checkPersonFail(response){
	odin.showErrorMessage(response);
}

function save(){
	var aac001=document.all.aac0012.value;
	if(aac001==null||aac001==""){
		alert("请先选择人员！");
		return;
	}
	var medDTO={};
		medDTO.aac001_2=document.all.aac0012.value;
		medDTO.aac003=document.all.aac003.value;
		medDTO.aac004=document.all.aac004.value;
		medDTO.aae135=document.all.aae135.value;
		medDTO.aac006=document.all.aac006.value;
		medDTO.ifa011=document.all.ifa011.value;
		medDTO.aaa156=document.all.aaa156.value;
		medDTO.ifa012=document.all.ifa012.value;
		medDTO.ifa003=document.all.ifa003.value;
		medDTO.aae005=document.all.aae005.value;
		medDTO.ifa013=document.all.ifa013.value;
		medDTO.aae007=document.all.aae007.value;
		medDTO.flag=true;	    
		window.returnValue=medDTO;
		window.close();
}

function doReset(){
	odin.reset();
}


