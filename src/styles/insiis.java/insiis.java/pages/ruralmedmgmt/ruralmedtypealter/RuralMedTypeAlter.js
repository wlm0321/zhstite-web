	function getPerInfo(response){
		document.all.aac001.value = response.aac001;
		document.all.aac003.value = response.aac003;
		document.all.aae135.value = response.aae135;
		odin.setSelectValue('aac004',response.aac004);
		var aae001 = document.all.aae001.value;
		getInsureInfo(response.aac001, aae001, getSucc, null);
	}
	
	function getSucc(response){
		odin.setSelectValue('eac094', response.data.eac094);
		odin.setSelectValue('eac095', response.data.eac095);
		odin.setSelectValue('eac096', response.data.eac096);
		odin.setSelectValue('eac097', response.data.eac097);
		odin.setSelectValue('eac098', response.data.eac098);
		odin.setSelectValue('eac048', response.data.eac048);
		odin.setSelectValue('eab009', response.data.eab009);
		odin.setSelectValue('eaz076', response.data.eaz076);
		odin.setSelectValue('eaz077', response.data.eaz077);
		document.all.eaz088.value = response.data.eaz088;
		odin.setSelectValue('eaz079', response.data.eaz079);
		odin.setSelectValue('aaa156', response.data.aaa156);
		odin.setSelectValue('eae036', response.data.aae140);
		odin.loadDataForSelectStore('eaz099','AAZ289',response.data.aae140,null);
		odin.loadDataForSelectStore('aaz289','AAZ289',response.data.aae140,null);
		//alert(response.data.aaz289);
		odin.setSelectValue('eaz099', response.data.aaz289);
		odin.loadDataForSelectStore('aac050','AAC050',response.data.aae140,null);
	}
	
	function filertAaz289(){
		var aac050 = document.all.aac050.value;
		if(aac050 == "404" || aac050 == "414" || aac050 == "424" || aac050 == "434"){
			odin.setSelectValue('eaz090', "0");
			odin.setSelectValue('aaz289', "0");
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
			odin.setSelectValue('aaz289', "");
		}
	}

	//保存
	function save(){
		var eaz090 = document.all.eaz090.value;
		var eae036 = document.all.eae036.value;
		var eaz099 = document.all.eaz099.value;
		var aaz289 = document.all.aaz289.value;
		if(eaz090 == eae036 && eaz099 == aaz289){
			alert("该人员的险种和缴费档次未发生改变，无需变动！");
			return;
		}
		if(document.all.eae037_check.checked == true){
			document.all.eae037.value = "1";
		}
		if(document.all.eae038_check.checked == true){
			document.all.eae038.value = "1";
		}
		if(document.all.eae039_check.checked == true){
			document.all.eae039.value = "1";
		}
		if(document.all.eae040_check.checked == true){
			document.all.eae040.value = "1";
		}
		if(document.all.eae041_check.checked == true){
			document.all.eae041.value = "1";
		}
		if(document.all.eae042_check.checked == true){
			document.all.eae042.value = "1";
		}
		if(document.all.eae043_check.checked == true){
			document.all.eae043.value = "1";
		}
		if(document.all.eae044_check.checked == true){
			document.all.eae044.value = "1";
		}
		odin.submit(document.rmtypealterForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		odin.reset();
	}
	
	function clear(){
		odin.reset();
	}
	function compute(){}
	function query(){
		var aac001 = document.all.aac001.value;
		var aae001 = document.all.aae001.value;
		getInsureInfo(aac001, aae001, getSucc, null);
	}


