	//清屏
	function doReset(){
		odin.reset();
	}
	
	//获取人员信息
	function getPerInfo(response){
		document.all.eaz078.value = "";
		document.all.aae022.value = "";
		document.all.ekc001.value = "";
		document.all.aae239.value = "";
		document.all.medcard.value = "";
		document.all.total.value = "";
		document.all.aac001.value = "";
		document.all.aac003.value = "";
		document.all.aae135.value = "";
		odin.setSelectValue('eab009', "");
		odin.setSelectValue('eaz076', "");
		odin.setSelectValue('eaz077', "");
		odin.setSelectValue("eac094", "");
		odin.setSelectValue("eac095", "");
		odin.setSelectValue("eac096", "");
		odin.setSelectValue("eac097", "");
		odin.setSelectValue("eac098", "");
		odin.setSelectValue("eac048", "");
		odin.setSelectValue("aae140", "");
		//document.all.aae001.value = "";
		odin.setSelectValue('aaz289', "");
		
		document.all.aae022.value = "";
		document.all.ekc001.value = "";
		document.all.aae239.value = "";
		document.all.medcard.value = "";
		document.all.aae241.value = "";
		document.all.total.value = "";
		
		document.all.aac001.value = response.aac001;
		document.all.aac003.value = response.aac003;
		document.all.aae135.value = response.aae135;
		odin.setSelectValue('aac004', response.aac004);
		var aae001 = document.all.aae001.value;
		if(aae001 == null || aae001 == ""){
			alert("请输入年度");
			return false;
		}
		getVillageInfo(response.aac001,aae001,getVillInfoSucc,null);	//获取参保信息
	}
	
	function getVillInfoSucc(response){
		document.all.eaz078.value = response.data.eaz078;
		odin.setSelectValue('eab009', response.data.eab009);
		odin.setSelectValue('eaz076', response.data.eaz076);
		odin.setSelectValue('eaz077', response.data.eaz077);
		odin.setSelectValue("eac094", response.data.eac094);
		odin.setSelectValue("eac095", response.data.eac095);
		odin.setSelectValue("eac096", response.data.eac096);
		odin.setSelectValue("eac097", response.data.eac097);
		odin.setSelectValue("eac098", response.data.eac098);
		odin.setSelectValue("eac048", response.data.eac048);
		odin.setSelectValue("aae140", response.data.aae140);
		//document.all.aae001.value = response.data.aae001;
		odin.setSelectValue('aaz289', response.data.aaz289);
		//document.all.aae001.focus();
		Search();
	}
	
	//查询缴费信息
	function Search(){
		var aac001 = document.all.aac001.value;
		var aae001 = document.all.aae001.value;
		getRuralMedInfo(aac001,aae001,searchSucc,null);		//查询人员的缴费明细
	}
	
	function searchSucc(response){
		
		document.all.aae022.value = response.data.aae022;
		document.all.ekc001.value = response.data.ekc001;
		document.all.aae239.value = response.data.aae239;
		//document.all.aae028.value = response.data.aae028;
		document.all.medcard.value = Math.round((response.data.ekc001 + response.data.aae239)*100)/100
		document.all.aae241.value = document.all.medcard.value;
		document.all.total.value = response.data.aae022;
		document.all.eaz040.focus();
	}
	
	//保存
	function save(){
		odin.submit(document.ruralmedbackForm, saveSuccess, null);
	}
	
	function saveSuccess(rm){
		if(confirm("是否打印一次性支付单？")){
  			odin.billPrint("YW01010025","","sno "+rm.data,true);
  		}
		odin.reset();
	}
	
	function clear(){
		doReset();
	}
	
	function query(){
		var aac001 = document.all.aac001.value;
		var aae001 = document.all.aae001.value;
		document.all.eaz078.value = "";
		document.all.aae022.value = "";
		document.all.ekc001.value = "";
		document.all.aae239.value = "";
		document.all.medcard.value = "";
		document.all.total.value = "";
		odin.setSelectValue('eab009', "");
		odin.setSelectValue('eaz076', "");
		odin.setSelectValue('eaz077', "");
		odin.setSelectValue("eac094", "");
		odin.setSelectValue("eac095", "");
		odin.setSelectValue("eac096", "");
		odin.setSelectValue("eac097", "");
		odin.setSelectValue("eac098", "");
		odin.setSelectValue("eac048", "");
		odin.setSelectValue("aae140", "");
		odin.setSelectValue('aaz289', "");
		
		document.all.aae022.value = "";
		document.all.ekc001.value = "";
		document.all.aae239.value = "";
		document.all.medcard.value = "";
		document.all.aae241.value = "";
		document.all.total.value = "";
		getVillageInfo(aac001,aae001,getVillInfoSucc,null);
	}
	
	function compute(){}

