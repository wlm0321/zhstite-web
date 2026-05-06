function query(aac001,aaz002,aaz308){
	//alert(aac001.value);
	takeInfo(aac001,aaz002,aaz308,takeSucc,takeFail);
}

//获取已登记信息成功
function takeSucc(response){
	
	//界面赋值基本信息
	document.all.aac001.value=response.data.aac001;
	document.all.aac004.value=response.data.aac004;
	document.all.aac003.value=response.data.aac003;
	document.all.aac006.value=response.data.aac006;
	document.all.aae135.value=response.data.aae135;
	document.all.hkc070.value=response.data.aac003;
	document.all.hkc071.value=response.data.aae135;
	
	document.all.aae006.value=response.data.aae006;
	
	odin.setSelectValue("aab301",response.data.aab301);
	getEab009();
	odin.setSelectValue("eab009",response.data.eab009);
	getEab030();
	odin.setSelectValue("eab030",response.data.eab030);
	document.all.hkc165.value=response.data.hkc165;
	document.all.hkc166.value=response.data.hkc166;
	
	
	//赋值申请人基本信息
	document.all.hkc001.value=response.data.hkc001;
	odin.setSelectValue("hkc009",response.data.hkc009);
	odin.setSelectValue("hkc010",response.data.hkc010);
	odin.setSelectValue("hkc012",response.data.hkc012);
	odin.setSelectValue("hkc013",response.data.hkc013);
	document.all.hkc014.value=response.data.hkc014;	   		
	odin.setSelectValue("hkc015",response.data.hkc015);
	odin.setSelectValue("hkc016",response.data.hkc016);
	odin.setSelectValue("hkc017",response.data.hkc017);
	document.all.hkc018.value=response.data.hkc018;
	document.all.hkc019.value=response.data.hkc019;
	document.all.hkc070.value=response.data.hkc070;
	document.all.hkc071.value=response.data.hkc071;
	odin.setSelectValue("hkc187",response.data.hkc187);
	
	document.all.hkc188.value=response.data.hkc188;
	document.all.eac061_apply.value=response.data.eac061;

	document.all.eac060.value=response.data.eac060;
	odin.setSelectValue("hkc303",response.data.hkc303);
	
	odin.setSelectValue("hkc053_z","1");
	document.all.aae013_z.value=response.data.hkc304;
	
	//用电户号
	document.all.hkc321.value=response.data.hkc321;
	//用电户名
	document.all.hkc322.value=response.data.hkc322;
}

function FnFormatLessTen(in_number)
{
   if (in_number<10)
   {
       return("0"+in_number)
   }else{
       return(in_number)
   }
}

function takeFail(response){
	alert("获取登记信息失败！");
}

//复选框值处理
function checkHKC020(){
	var hkc020_1=document.all.hkc020_1.checked;
	var hkc020_2=document.all.hkc020_2.checked;
	var hkc020_3=document.all.hkc020_3.checked;
	var hkc020_4=document.all.hkc020_4.checked;
	var hkc020_5=document.all.hkc020_5.checked;
	var hkc020="";
	if(hkc020_1){
		hkc020="1";
	}
	if(hkc020_2){
		hkc020=hkc020+"2";
	}
	if(hkc020_3){
		hkc020=hkc020+"3";
	}
	if(hkc020_4){
		hkc020=hkc020+"4";
	}
	if(hkc020_5){
		hkc020=hkc020+"5";
	}
	//alert(hkc020.length);
	document.all.hkc020.value=hkc020;
}


function audit(){
	var hkc053=document.all.hkc053.value;
	if(hkc053==""){
		alert("请选择审核结果！");
		return;
	}
	odin.submit(SpendingTypeApprovalForm,auditSucc,auditFail);
}


function auditSucc(response){
	alert("审核成功！");
	window.returnValue="ok";
	window.close();
}

function auditFail(response){
	alert("审核失败！");
}
//日期格式处理
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
function getEab009(){
	//odin.setSelectValue("eab009",null);
	//clearEab009();
	//odin.setSelectValue("eab030",null);
 	//clearEab030();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	//odin.setSelectValue("eab030","");
	//clearEab030();
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

