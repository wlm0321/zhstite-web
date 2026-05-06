	function clear(){
		odin.reset();
	}
	
	function query(){
		var aae001 = document.all.aae001.value;
		var aae135 = document.all.aae135.value;
		if(aae001 == null || aae001 == ""){
			alert("请输入年度");
			return false；
		}
		if(aae135 == null || aae135 == ""){
			alert("请输入身份证");
			return false；
		}
		getInsInfo(aae135, aae001, getSucc, null);
	}
	
	function getSucc(response){
		document.all.eaz089.value = response.data.eaz089;
		document.all.aac003.value = response.data.aac003;
		odin.setSelectValue('aac004', response.data.aac004);
		document.all.aac006.value = response.data.aac006;
		odin.setSelectValue('aac017', response.data.aac017);
		
		document.all.eaz088.value = response.data.eaz088;
		odin.setSelectValue('eaz079', response.data.eaz079);
		odin.setSelectValue('aaa156', response.data.aaa156);
		
		odin.setSelectValue('eab009', response.data.eab009);
		odin.setSelectValue('eaz076', response.data.eaz076);
		odin.setSelectValue('eaz077', response.data.eaz077);
		
		odin.setSelectValue('eac094', response.data.eac094);
		odin.setSelectValue('eac095', response.data.eac095);
		odin.setSelectValue('eac096', response.data.eac096);
		odin.setSelectValue('eac097', response.data.eac097);
		odin.setSelectValue('eac098', response.data.eac098);
		odin.setSelectValue('eac048', response.data.eac048);
		
		odin.setSelectValue('eae036', response.data.eaz090);
		if(response.data.eaz090 != "0"){
			odin.loadDataForSelectStore('eaz099','AAZ289',response.data.eaz090,null);
			odin.setSelectValue('eaz099', response.data.aaz289);
		}
		else{
			odin.setSelectValue('eaz099', '0');
		}
		odin.loadDataForSelectStore('aac050','AAC050',response.data.eaz090,null);
	}
	
	function compute(){}
	
	function save(){
		odin.submit(document.wininsmodForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		odin.reset();
	}
	
	function filertAaz289(){
		var aac050 = document.all.aac050.value;
		if(aac050 == "404" || aac050 == "414" || aac050 == "424" || aac050 == "434"){
			odin.setSelectValue('eaz090', "0");
			odin.setSelectValue('aaz289', "0");
			return false;
		}
		else if(aac050 == "401" || aac050 == "402" || aac050 == "411" || aac050 == "412"){
			odin.setSelectValue('eaz090', "25");
			odin.loadDataForSelectStore('aaz289','AAZ289',"25",null);
		}
		else if(aac050 == "422" || aac050 == "423" || aac050 == "432" || aac050 == "433"){
			odin.setSelectValue('eaz090', "26");
			odin.loadDataForSelectStore('aaz289','AAZ289',"26",null);
			odin.setSelectValue('aaz289', "");
		}
		else{
			var eae036 = document.all.eae036.value;
			odin.setSelectValue('eaz090', eae036);
			odin.loadDataForSelectStore('aaz289','AAZ289',eae036,null);
		}
		
		var eac048 = document.all.eac048.value;	//低保
		var eac094 = document.all.eac094.value;	//失地
		var eac095 = document.all.eac095.value;	//独生子女
		var eac096 = document.all.eac096.value;	//复员军人
		var eac097 = document.all.eac097.value;	//民办退休教师
		var eac098 = document.all.eac098.value;	//农村劳模
		var eae049;
		if(eac048 != "0" || eac094 != "0" || eac095 != "0" || eac096 != "0"){
			eae049 = "1";
		}
		else if(eac097 != "0" || eac098 != "0"){
			eae049 = "2";
		}
		else{
			eae049 = "3";
		}
		var eaz090 = document.all.eaz090.value;
		getAaz289(eaz090, eae049, getAaz289Succ, null);
	}
	
	function getAaz289Succ(response){
		odin.setSelectValue('aaz289', response.data);
	}

