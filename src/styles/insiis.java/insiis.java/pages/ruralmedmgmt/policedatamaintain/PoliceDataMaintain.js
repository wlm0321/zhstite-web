	//清屏
	function doReset(){
		odin.reset();
	}
	//根据户号，身份证或姓名查询
	function Search(){
		var aae001 = document.all.aae001_1.value;
		var eaz088 = document.all.eaz088_1.value;
		var aae135 = document.all.aae135_1.value;
		var aac003 = document.all.aac003_1.value;
		if(aae001 == null || aae001 == ""){
			alert("请输入年度!");
			return false;
		}
		if(eaz088 != "" || aae135 != "" || aac003 != ""){
			if(eaz088 != null && eaz088 != ""){
				document.all.aae135_1.value = "";
				document.all.aac003_1.value = "";
				getPoliceData(aae001, eaz088, "", "", searchSucc, null);
			}
			else if(aae135 != null && aae135 != ""){
				document.all.eaz088_1.value = "";
				document.all.aac003_1.value = "";
				getPoliceData(aae001, "", aae135, "", searchSucc, null);
			}
			else if(aac003 != null && aac003 != ""){
				document.all.eaz088_1.value = "";
				document.all.aae135_1.value = "";
				getPoliceData(aae001, "", "", aac003, searchSucc, null);
			}
		}
		else{
			alert("请输入查询条件！");
		}
	}
	
	function searchSucc(response){
		var ruralmedlistStore = Ext.getCmp("basicinfo").store;
		var ruralmedlistData = new Array(response.data.length);
		for(var i=0; i<response.data.length; i++){
			ruralmedlistData[i] = new Ext.data.Record({});
			ruralmedlistData[i].data.eaz089 = response.data[i].eaz089;
			ruralmedlistData[i].data.aae001 = response.data[i].aae001;
			ruralmedlistData[i].data.aae135 = response.data[i].aae135;
			ruralmedlistData[i].data.eaz088 = response.data[i].eaz088;
			ruralmedlistData[i].data.aac003 = response.data[i].aac003;
			ruralmedlistData[i].data.aac004 = response.data[i].aac004;
			ruralmedlistData[i].data.aac005 = response.data[i].aac005;
			ruralmedlistData[i].data.aac006 = response.data[i].aac006;
			ruralmedlistData[i].data.aac017 = response.data[i].aac017;
			ruralmedlistData[i].data.eaz079 = response.data[i].eaz079;
			ruralmedlistData[i].data.aaa156 = response.data[i].aaa156;
			ruralmedlistData[i].data.eab009 = response.data[i].eab009;
			ruralmedlistData[i].data.eaz076 = response.data[i].eaz076;
			ruralmedlistData[i].data.eaz077 = response.data[i].eaz077;
			ruralmedlistData[i].data.eac093 = response.data[i].eac093;
			ruralmedlistData[i].data.eac094 = response.data[i].eac094;
			ruralmedlistData[i].data.eac048 = response.data[i].eac048;
			ruralmedlistData[i].data.eac095 = response.data[i].eac095;
			ruralmedlistData[i].data.eac096 = response.data[i].eac096;
			ruralmedlistData[i].data.eac097 = response.data[i].eac097;
			ruralmedlistData[i].data.eac098 = response.data[i].eac098;
			ruralmedlistData[i].data.eac100 = response.data[i].eac100;
		}
		ruralmedlistStore.removeAll();
	  	ruralmedlistStore.add(ruralmedlistData);
	}
	//双击显示
	function getBasicInfo(){
		odin.setSelectValue("eab009", "");
		var grid=Ext.getCmp('basicinfo');
		var record=grid.getSelectionModel().getSelections()[0];	
		document.all.eaz089.value = record.data.eaz089;
		document.all.aae001.value = record.data.aae001;
		document.all.aae135.value = record.data.aae135;
		document.all.eaz088.value = record.data.eaz088;
		document.all.aac003.value = record.data.aac003;
		odin.setSelectValue("aac004", record.data.aac004);
		odin.setSelectValue("aac005", record.data.aac005);
		document.all.aac006.value = record.data.aac006;
		odin.setSelectValue("aac017", record.data.aac017);
		odin.setSelectValue("eaz079", record.data.eaz079);
		odin.setSelectValue("aaa156", record.data.aaa156);
		odin.setSelectValue("eab009", record.data.eab009);
		//alert(record.data.eab009+","+record.data.eaz076+","+record.data.eaz077);
		filterEaz076();
		odin.setSelectValue("eaz076", record.data.eaz076);
		filterEaz077();
		odin.setSelectValue("eaz077", record.data.eaz077);

		odin.setSelectValue("eac093", record.data.eac093);
		odin.setSelectValue("eac094", record.data.eac094);
		odin.setSelectValue("eac095", record.data.eac095);
		odin.setSelectValue("eac096", record.data.eac096);
		odin.setSelectValue("eac097", record.data.eac097);
		odin.setSelectValue("eac098", record.data.eac098);
		odin.setSelectValue("eac048", record.data.eac048);
		document.all.eac100.value = record.data.eac100;
	}
	//检查身份证输入合法性
	function checkAae135(){
		var aae135 = document.all.aae135.value;
		checkIdCard(aae135, checkIdCardSucc, null);
	}
	
	function checkIdCardSucc(response){
		if(response.data == "Error"){
			alert("身份证无效!");
			document.all.aae135.focus();
		}
		else{					
			document.all.aae135.value = response.data;
			checkAae135Repeated();			//身份证输入有效,检查唯一性
		}
	}
	//检查身份证唯一性
	function checkAae135Repeated(){
		var aae135 = document.all.aae135.value;
		var aae001 = document.all.aae001.value;
		checkIdCardRepeated(aae135,aae001,checkAae135Succ,null);
	}
	function checkAae135Succ(response){
		if(response.data != false){		//身份证有重复
			alert("身份证号重复！");
		}
		else{				//身份证唯一,获取性别和出生日期
			GetSex();
			GetBirthday();
		}
	}
	
	//获取性别
	function GetSex(){
		var aae135 = document.all.aae135.value;
		getSex(aae135, GetSexSuccess, null);
	}
	//获取性别结果
	function GetSexSuccess(response){
		var result = response.data;
		if(result == "M"){							//"M"为男性
			odin.setSelectValue("aac004",'1');	
		}
		else{
			odin.setSelectValue("aac004",'2');		//"F"为女性
		}
	}
	
	//获取出生日期
	function GetBirthday(){
		var aae135 = document.all.aae135.value;
		getBirthday(aae135, GetBirthdaySuccess, null);
	}
	
	//获取出生日期结果
	function GetBirthdaySuccess(response){
		var aac006 = response.data
		document.all.aac006.value = aac006.substring(0,4)+aac006.substring(5,7)+aac006.substring(8,10);
	}
	
	//保存
	function Save(){
		odin.submit(document.poldatamainForm, saveSucc, null);	
	}
	
	function saveSucc(){
		alert("修改成功");
		odin.reset();
	}
	
	//过滤街村委会
	function filterEaz076(){
		var eab009 = document.all.eab009.value;
		odin.loadDataForSelectStore('eaz076','EAZ076',eab009,null);
	}
	
	//过滤街路巷
	function filterEaz077(){
		var eaz076 = document.all.eaz076.value;
		if(eaz076 == null){
			alert("请选择街村委会");
		}
		else{
			var aae001 = document.all.aae001.value;
			getEaz077(eaz076,aae001, getEaz077Succ, null);
		}
	}
	
	function getEaz077Succ(response){
		odin.reSetSelectData('eaz077',response.data);
		//odin.setSelectValue('eaz077', response.data[0].key);
	}
	
	function clear(){
		doReset();
	}
	function query(){
		Search();
	}
	function save(){
		Save();
	}
	function compute(){}

