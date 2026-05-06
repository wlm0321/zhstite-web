	function doreset(){
		odin.reset();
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
		odin.submit(document.policedataaddForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		odin.reset();
		//odin.confirm("保存成功,是否转入城乡居民医疗参保新增？",doOther,"提示");
	}
	
	function doOther(btn){
		if(btn=="ok"){    
	    	odin.loadPageInTab("48d71949dfb55fbd1f8c32c3da6d825e","/pages/ruralmedmgmt/ruralmedinsureadd/OpenRuralMedInsureAddAction.do?aae135="+document.all.aae135.value+"",true,"");
		}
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
		odin.setSelectValue('eaz077', response.data[0].key);
	}

	function clear(){
		doreset();
	}
	function compute(){}
	function query(){}
	function save(){
		Save();
	}
	

