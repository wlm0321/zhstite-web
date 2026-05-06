//检查身份证输入有效性
function CheckIdCard(){
	document.all.aae006.value = document.all.aae044.value;
	var aae135 = document.all.aae135.value;
	if(aae135.length != 15 && aae135.length != 18){
			alert("身份证输入位数有误!");
			document.all.aae135.value="";
			return false;
		}
		else{
	  		checkIdCard(aae135, CheckIdCardSuccess, null, true, true);
	 	}
}

//检查有效性结果
function CheckIdCardSuccess(response){
	document.all.aac003.disabled = false;
	//alert(response.data.aac001);
	if(response.data.aac001 == "0"){
		document.all.aac001.value = response.data.aac001;
		document.all.aac003.value = "";
		document.all.eac001.value = "";
		alert("不存在该人员信息,请先做人员基本信息登记!");
		document.all.aac003.disabled = true;
		return false;
/*		document.all.aac001.value = "";
		document.all.aae135.value = response.data.aae135;
		var sex = response.data.aae135.substring(16,17);
		if(sex%2 == "1"){
			odin.setSelectValue('aac004', "1");
		}
		else{
			odin.setSelectValue('aac004', "2");
		}
		document.all.aac006.value = response.data.aae135.substring(6,14);*/
	}
	else{
		document.all.aac001.value = response.data.aac001;
		document.all.eac001.value = response.data.eac001;			
		document.all.aae135.value = response.data.aae135;
		document.all.aac003.value = response.data.aac003;
		odin.setSelectValue('aac004', response.data.aac004);
		document.all.aac005.value = response.data.aac005;
		document.all.aac006.value = response.data.aac006;
		document.all.aae005.value = response.data.aae005;
		//document.all.aae006.value = response.data.aae006;
		//document.all.aae007.value = response.data.aae007;
		
		document.all.aae013.value = response.data.aae013;
	}
}

function sure(){
	//alert("确定");
	var aac001 = document.all.aac001.value;
	if(aac001 == null || aac001 == "0"){
		alert("没有该人员基本信息,请先做人员基本信息登记!");
		return false;
	}
	if(aac001 != null && aac001 != "" && aac001 != "0"){
		checkOldReg(aac001, checkSucc, null);
	}
	else{
		odin.submit(document.landlessinrregForm, saveSucc, null);
	}
	
	//window.returnValue = dto;
}

function getCollection(){
	var aaz289 = document.all.aaz289.value;
	getCollectionPara(aaz289, getSucc, null, true, true);
}

function getSucc(response){
	document.all.total.value = response.data;
	document.all.person.value = response.data;
}

function remove(){
	window.close();
}

function checkSucc(response){
	if(response.data == false){	//没参加养老
		odin.submit(document.landlessinrregForm, saveSucc, null);
	}
	else{
		if(confirm("该人员已有养老参加,是否继续？"+"\n"+"继续操作点 “确定”")){
	      	odin.submit(document.landlessinrregForm, saveSucc, null);
	    }
	    else{
	    	window.close();
	    	return false;
	    }
	    /*
		odin.confirm('该人员已有养老参加,是否继续？',function(btn){     
			if(btn == 'ok') {
				odin.submit(document.landlessinrregForm, saveSucc, null);
			}
			else{
				return false;
			}    
		},'提示');*/
	}
}

function saveSucc(){
	//odin.submit(document.landlessinrregForm, saveSucc, null);
/*	var dto = {};
	dto.aac001 = document.all.aac001.value;
	dto.aac003 = document.all.aac003.value;
	dto.aac004 = document.all.aac004.value;
	dto.aac005 = document.all.aac005.value;
	dto.aac006 = document.all.aac006.value;
	dto.aae005 = document.all.aae005.value;
	dto.aae006 = document.all.aae006.value;
	dto.aae007 = document.all.aae007.value;
	dto.aae013 = document.all.aae013.value;
	dto.aae135 = document.all.aae135.value;
	dto.aac033 = document.all.aac033.value;
	dto.aaz289 = document.all.aaz289.value;*/
	window.close();
	//window.returnValue = dto;
}

