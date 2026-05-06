//获取人员信息
	function getPerInfo(response){
		
		document.all.aac001.value = response.aac001;
		document.all.aac003.value = response.aac003;
		document.all.aae135.value = response.aae135;
		odin.setSelectValue('aac004', response.aac004);
		var aae001 = document.all.aae001.value;
		if(aae001 == null || aae001 == ""){
			alert("请输入年度");
			return false;
		}
		getInsureInfo(response.aac001,aae001,qyerySucc,null);	//获取参保信息
	}

function clear(){
	odin.reset();
}

function compute(){
	
}

function query(){
	var aac001 = document.all.aac001.value;
	var aae001 = document.all.aae001.value;
	if(aae001 == null || aae001 == ""){
		alert("请输入年度");
		return false;
	}
	getInsureInfo(aac001,aae001,qyerySucc,null);	//获取参保信息
}

function qyerySucc(response){
	document.all.aaz159.value = response.data.aaz159;
	document.all.eac117.value = response.data.eac117;
	document.all.eac118.value = response.data.eac118;
	document.all.eac119.value = response.data.eac119;
}

function save(){
	odin.submit(document.undergraduateinsureterminateForm, saveSucc, null);
}

function saveSucc(){
	alert("保存成功！");
	odin.reset();
}



