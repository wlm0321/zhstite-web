	function clear(){
		odin.reset();
	}
	
	//根据身份证获取人员信息
	function query(){
		var aae135 = document.all.aae135.value;
		var aae001 = document.all.aae001.value;
		if(aae135 != null && aae135 != ""){
			getPoliceData(aae135, aae001, querySucc, null);
		}
		else{
			alert("请输入身份证号码！");
		}
	}
	
	function querySucc(response){
		document.all.eaz089.value = response.data.eaz089;
		document.all.aae135.value = response.data.aae135;
		document.all.aac003.value = response.data.aac003;
		odin.setSelectValue("aac004", response.data.aac004);
		odin.setSelectValue("aac005", response.data.aac005);
		document.all.aac006.value = response.data.aac006;
		odin.setSelectValue("aac017", response.data.aac017);
		document.all.eaz088.value = response.data.eaz088;
		odin.setSelectValue("eaz079", response.data.eaz079);
		odin.setSelectValue("aaa156", response.data.aaa156);
		odin.setSelectValue("eab009", response.data.eab009);
		var eab009 = document.all.eab009_hidden.value;
		var town_flag = document.all.town_flag.value; 
	  	if(MDParam.param1 == "Town" && town_flag == "1" && eab009 != response.data.eab009){
	  		alert("人员不在您所管辖范围，您无权进行操作！");
			odin.reset();
	  	}
		odin.setSelectValue("eaz076", response.data.eaz076);
		odin.setSelectValue("eaz077", response.data.eaz077);
		odin.setSelectValue('eac093', response.data.eac093);
		odin.setSelectValue('eac094', response.data.eac094);
		odin.setSelectValue('eac095', response.data.eac095);
		odin.setSelectValue('eac096', response.data.eac096);
		odin.setSelectValue('eac097', response.data.eac097);
		odin.setSelectValue('eac098', response.data.eac098);
		odin.setSelectValue('eac048', response.data.eac048);
		if(response.data.eac100 == "1"){
			alert("该人员已做过参保操作,如需修改参保类型请做参保修改!");
			odin.reset();
			return false;
		}
		if(response.data.eaz079 != "3" && response.data.eaz079 != "4"){	//非集体户
			getRuralMedInsureInfo(document.all.aae001.value,response.data.eaz088,response.data.eaz076,response.data.eaz077, getSucc, null);	//获取该人员所在户的人员参保信息
		}
		
	}
	
	function getSucc(response){
		var ruralmedlistStore = Ext.getCmp("ruralmedlist").store;
		var ruralmedlistData = new Array(response.data.length);
		for(var i=0; i<response.data.length; i++){
			ruralmedlistData[i] = new Ext.data.Record({});
			ruralmedlistData[i].data.eaz089 = response.data[i].eaz089;
			ruralmedlistData[i].data.eaz088 = response.data[i].eaz088;
			ruralmedlistData[i].data.aaa156 = response.data[i].aaa156;
			ruralmedlistData[i].data.aac003 = response.data[i].aac003;
			ruralmedlistData[i].data.aac004 = response.data[i].aac004;
			ruralmedlistData[i].data.aae135 = response.data[i].aae135;
			ruralmedlistData[i].data.eaz090 = response.data[i].eaz090;
			if(response.data[i].eac099 == "null"){
				ruralmedlistData[i].data.eac099 = "";
			}
			else
				ruralmedlistData[i].data.eac099 = response.data[i].eac099;
		}
		ruralmedlistStore.removeAll();
	  	ruralmedlistStore.add(ruralmedlistData);
	}
	
	function compute(){}
	
	function save(){
		var eac093 = document.all.eac093.value;
		var eaz090 = document.all.eaz090.value;
		if(eac093 == "1" && eaz090 != "0"){
			alert("城医人员不允许参加!");
			return false;
		}
		odin.submit(document.towninsaddForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		odin.reset();
	}

