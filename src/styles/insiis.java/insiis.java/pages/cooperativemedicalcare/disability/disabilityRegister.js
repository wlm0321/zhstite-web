function clear(){
odin.reset();
}
function query(){
}
function compute(){
}
function save(){
odin.submit(DisbilityRegisterFrom,saveSucc,saveFail);
}
function saveSucc(response){

odin.alert(response.data);
}
function saveFail(response){

odin.alert("操作失败");
}
function getEac131(){
	 odin.setSelectValue("eac131",null);
	 clearEac131();
	 var eac130=document.all.eac130.value;
	 odin.loadDataForSelectStore('eac131','EAC131',eac130,null,true);
}
function clearEac131(){
   	var store = odin.ext.getCmp("eac131_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
function time(){
	var data=SysParam.sysdate;
	document.all.aac007_str.value=data.format('Y-m-d');
}
function setAac006(date){	
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		var aac006=parseInt(date); 
		document.all.aac006.value = aac006;
}
function setAac006a(){	
       var date=document.all.aac006a.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		var aac006=parseInt(date); 
		document.all.aac006.value = aac006;
}
function setAab008(){	
		var date=document.all.aab008a.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		var aab008=parseInt(date); 
		document.all.aab008.value = aab008;
}
function setAae041(){	
		var date=document.all.aae041a.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		var aae041=parseInt(date); 
		document.all.aae041.value = aae041;
}
function CheckIdCard(){

	var aae135 = document.all.aae135.value;
	if(aae135!=""&&aae135!=null){
			if(aae135.length != 15 && aae135.length != 18){
				alert("身份证输入位数有误!");
				return false;}
			else{
		  		checkIdCard(aae135, CheckIdCardSuccess, null);
		 	}
	}
}
function CheckIdCardSuccess(response){
	var aae135 = response.data;
	if(aae135 == "Error"){				//身份证输入无效
		alert("身份证无效!");
		return false;
	}
	else{					
		document.all.aae135.value = aae135;
		CheckIdCardRepeated();			//身份证输入有效,检查唯一性
		
	}}
	//检查身份证唯一性
function CheckIdCardRepeated(){
	var aae135 = document.all.aae135.value;
	checkIdCardRepeated(aae135, CheckIdCardRepeatedSuccess, CheckIdCardRepeatedFail);
}

//检查唯一性结果
function CheckIdCardRepeatedSuccess(response){
	var result = response.data;
	if(result == true){					//身份证有重复
		alert("身份证重复,请查询该人");
    	getPersonBasePropertyInfo();
	}
	else{	
	    GetSex();
        GetBirthday();;//查Ac06是否有人员信息							//身份证唯一,获取性别和出生日期
		createEac001(createSuccess,null);
		
	}
}
//获取重复身份证人员信息
function getPersonBasePropertyInfo(){
        var aae135=document.all.aae135.value;
		var rs=window.showModalDialog(contextPath+"/pages/insuredmgmt/archivereg/PersonProperty.jsp?aae135="+aae135+"",null,"scroll:no;help:no;status:no;dialogWidth:26;dialogHeight:22");
		if(!rs){
			document.all.aae135.value="";
		}

}
function createSuccess(response){
	document.all.eac001.value=response.data;
	createAac001(createAac001Success,null);
}

function createAac001Success(response){
	document.all.aac001.value=response.data;
	//alert(response.data);
}


function CheckIdCardRepeatedFail(response){
    odin.showErrorMessage(response);
        //odin.reset();
}
function PersonInfo(response){
seleOneAllInfo(response.aac001,getInfoSucc,null);}
function getInfoSucc(response){
	document.all.aac001.value = response.data.aac001;
	document.all.aac003.value = response.data.aac003;
	document.all.aae135.value = response.data.aae135;
	if(response.data.aac006!=null&&response.data.aac006!=""){
		var aac006=parseInt(response.data.aac006/10000)
		if(parseInt(response.data.aac006/100)%100<10)
			aac006=aac006+"-0"+parseInt(response.data.aac006/100)%100;
		else aac006=aac006+"-"+parseInt(response.data.aac006/100)%100;
		if(response.data.aac006%100<10)
			aac006=aac006+"-0"+response.data.aac006%100;
		else aac006=aac006+"-"+response.data.aac006%100;
	document.all.aac006a.value = aac006;}
	document.all.aac006.value = response.data.aac006;
	document.all.eac132.value = response.data.eac132;
	document.all.aae006.value = response.data.aae006;
//	document.all.ald001.value = response.data.ald001;
//	document.all.aab008a.value = response.data.aab008;
	odin.setSelectValue("aac004",response.data.aac004);
//	odin.setSelectValue("eac134",response.data.eac134);
	odin.setSelectValue("aac005",response.data.aac005);
	odin.setSelectValue("eac130",response.data.eac130);
	odin.setSelectValue("eac131",response.data.eac131);
	odin.setSelectValue("aac009",response.data.aac009);
	if(response.data.flag=='1'){
	if(response.data.ald004='1'){
	odin.alert("该人处于残疾状态");}
	else {odin.alert("该人未通过审核");
	}
	document.all.ald001.value = response.data.ald001;
	odin.setSelectValue("eac134",response.data.eac134);
	if(response.data.aab008!=null&&response.data.aab008!=""){
		var aab008=parseInt(response.data.aab008/10000)
		if(parseInt(response.data.aab008/100)%100<10)
			aab008=aab008+"-0"+parseInt(response.data.aab008/100)%100;
		else aab008=aab008+"-"+parseInt(response.data.aab008/100)%100;
		if(response.data.aab008%100<10)
			aab008=aab008+"-0"+response.data.aab008%100;
		else aab008=aab008+"-"+response.data.aab008%100;
	document.all.aab008a.value = aab008;
	document.all.aab008.value = response.data.aab008;}
	if(response.data.aae041!=null&&response.data.aae041!=""){
		var aae041=parseInt(response.data.aae041/10000)
		if(parseInt(response.data.aae041/100)%100<10)
			aae041=aae041+"-0"+parseInt(response.data.aae041/100)%100;
		else aae041=aae041+"-"+parseInt(response.data.aae041/100)%100;
		if(response.data.aae041%100<10)
			aae041=aae041+"-0"+response.data.aae041%100;
		else aae041=aae041+"-"+response.data.aae041%100;
	document.all.aae041a.value = aae041;
	document.all.aae041.value = response.data.aae041;}
	}
	
}
function getInfoFail(respense){
	alert(respense.data);
	odin.reset();
}
function GetSex(){
	var aae135 = document.all.aae135.value;
	getSex(aae135, GetSexSuccess, null);
}

//获取性别结果
function GetSexSuccess(response){
	var result = response.data;
	if(result == "1"){							//"M"为男性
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
	document.all.aac006a.value = response.data;
	setAac006(response.data);
}
function checkDisbilityNum(date){

}

