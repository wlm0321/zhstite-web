

function saveInfo(){//保存
	if(document.all.aae135.value==""){
		alert("身份证不能为空");
	}else if(document.all.elc024.value==""){
		alert("工伤鉴定编号不能为空");
	}else if(document.all.elc023.value==""){
		alert("工伤鉴定等级不能为空");
	}else if(document.all.elc026.value==""){
		alert("工伤鉴定类别不能为空");
	}else{
		odin.submit(document.InjuryInfoRegForm,saveSuccfun,null);
	}
}

////////////////确认身份证信息////////////////
function checkIdCard(){
	var aae135 = document.all.aae135.value;
	if(aae135!=""){
		getInfo(aae135,succfun,failfun,true,true);
	}
}

/////////////////返回人员信息////////////////
function succfun(response){
	if(response.data != null){
		document.all.aac003.value = response.data.aac003;
		odin.setSelectValue("aac004",response.data.aac004);
		document.all.aae044.value = response.data.aae044;
	}
}

function failfun(response){
	odin.showErrorMessage(response);
	odin.reset();
}

function saveSuccfun(){
	odin.alert("保存成功！");
}

