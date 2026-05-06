function getPerInfo(response){
	document.all.aac001.value = response.aac001;
	document.all.eac001.value = response.eac001;
	document.all.aac003.value = response.aac003;
	document.all.aae135.value = response.aae135;
	var aae001 = document.all.aae001.value;
	getInsinfo(response.aac001,aae001,getSucc,null,true,true);
}

function getSucc(response){
	document.all.eaz088.value = response.data.eaz088;
	odin.setSelectValue('eaz079', response.data.eaz079);
	odin.setSelectValue('aaa156', response.data.aaa156);
	odin.setSelectValue('eab009', response.data.eab009);
	odin.setSelectValue('eaz076', response.data.eaz076);
	odin.setSelectValue('eaz077', response.data.eaz077);
	odin.setSelectValue('aae140', response.data.aae140);
	odin.setSelectValue('aaz289', response.data.aaz289);
	document.all.eaz078.value = response.data.eaz078;
	document.all.aae022.value = response.data.aae022;	//个人缴纳
	document.all.ekc001.value = response.data.ekc001;	//医保卡余额
	document.all.aae239.value = response.data.aae239;	//利息
	document.all.medcard.value = Math.round((response.data.ekc001 + response.data.aae239)*100)/100
	document.all.aae241.value = "0";
	document.all.total.value = document.all.medcard.value;
	document.all.eaz040.focus();
}

function clear(){
	odin.reset();
}

function query(){
	document.all.eaz088.value = "";
	odin.setSelectValue('eaz079', "");
	odin.setSelectValue('aaa156', "");
	odin.setSelectValue('eab009', "");
	odin.setSelectValue('eaz076', "");
	odin.setSelectValue('eaz077', "");
	odin.setSelectValue('aae140', "");
	odin.setSelectValue('aaz289', "");
	document.all.aae022.value = "";	//个人缴纳
	document.all.ekc001.value = "";	//医保卡余额
	document.all.aae239.value = "";	//利息
	document.all.medcard.value = "";
	document.all.aae241.value = "";
	document.all.total.value = "";
	
	var aac001 = document.all.aac001.value;
	var aae001 = document.all.aae001.value;
	getInsinfo(aac001,aae001,getSucc,null,true,true);
}

function compute(){}

function save(){
	//alert("保存");
	odin.submit(document.ruralmedaccountpayForm, saveSucc, null);
}

function saveSucc(rm){
	if(confirm("是否打印一次性支付单？")){
  		odin.billPrint("YW01010025","","sno "+rm.data,true);
  	}
	clear();
}

