      	////////////控制日期格式////////////
function time(){
	var data=SysParam.sysdate;
	document.all.aac007_str.value=data.format('Y-m-d');
}

//检查身份证输入有效性
function CheckIdCard(){
	var aaa029=document.all.aaa029.value;
	var aae135 = document.all.aae135.value;
	if(aae135!=""&&aae135!=null){
		if(aaa029=="1"||aaa029=="6"){
			if(aae135.length != 15 && aae135.length != 18){
				alert("身份证输入位数有误!");
				return false;
			}
			else{
		  		checkIdCard(aae135, CheckIdCardSuccess, null);
		 	}
		}else{
			createEac001(createSuccess,null);
		}
	}
}

function failfun(response){
   odin.showErrorMessage(response);
   odin.reset();
}
function getInfoSuccess(response){
  document.all.aac003.value=response.data.aac003;
  odin.setSelectValue("aac005",response.data.aac005);
  odin.setSelectValue("aac017",response.data.aac017);
  GetSex();
  GetBirthday();
}
function getInfoFail(response){
 GetSex();
 GetBirthday();
}
//检查有效性结果
function CheckIdCardSuccess(response){
	var aae135 = response.data;
	if(aae135 == "Error"){				//身份证输入无效
		alert("身份证无效!");
		return false;
	}
	else{					
		document.all.aae135.value = aae135;
		getPerInfo_Qmcb(aae135,getPerInfo_QmcbSucc,null);
		CheckIdCardRepeated();			//身份证输入有效,检查唯一性
		
	}		
}

 function getEab009(){
 	 odin.setSelectValue("eab009",null);
 	 clearEab009();
 	  odin.setSelectValue("eab030",null);
 	clearEab030();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	 odin.setSelectValue("eab030",null);
	clearEab030();
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

 /////////清空镇/街道选项///////////
   function clearEab009()
   {
   	var store = odin.ext.getCmp("eab009_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   /////////清空村/社区选项///////////
   function clearEab030()
   {
   	var store = odin.ext.getCmp("eab030_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   
function getPerInfo_QmcbSucc(response){
	document.all.aac003.value=response.data.aac003;
	document.all.aab401.value=response.data.aab401;
	document.all.aac010.value=response.data.aac010;
	odin.setSelectValue("aac009",response.data.aac009);
}   

//检查身份证唯一性
function CheckIdCardRepeated(){
	var aae135 = document.all.aae135.value;
	checkIdCardRepeated(aae135, CheckIdCardRepeatedSuccess, CheckIdCardRepeatedFail);
}

//检查唯一性结果
function CheckIdCardRepeatedSuccess(response){
	var result = response.data;
	if(result == true){					//身份证有重复
		alert("身份证重复");
    	getPersonBasePropertyInfo();
	}
	else{	
	    GetSex();
        GetBirthday();;//查Ac06是否有人员信息							//身份证唯一,获取性别和出生日期
		createEac001(createSuccess,null);
		
	}
}

    function CheckIdCardRepeatedFail(response){
        odin.showErrorMessage(response);
        //odin.reset();
    }

function createSuccess(response){
	document.all.eac001.value=response.data;
	createAac001(createAac001Success,null);
}

function createAac001Success(response){
	document.all.aac001.value=response.data;
	//alert(response.data);
}
//获取重复身份证人员信息
function getPersonBasePropertyInfo(){
        var aae135=document.all.aae135.value;
		var rs=window.showModalDialog(contextPath+"/pages/insuredmgmt/archivereg/PersonProperty.jsp?aae135="+aae135+"",null,"scroll:no;help:no;status:no;dialogWidth:26;dialogHeight:22");
		if(!rs){
			document.all.aae135.value="";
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
	if(result == "1"){							//"M"为男性
		odin.setSelectValue("aac004",'1');	
	}
	else{
		odin.setSelectValue("aac004",'2');		//"F"为女性
	}
}


//获取临帐人员
function GetProvisional(){
	var aac009 = document.all.aac009.value;
	var aac004 = document.all.aac004.value;
	var aac006_str = document.all.aac006_str.value;
	getProvisionalPersonnel(aac004,aac009,aac006_str,GetProvisionalPersonnelSuccess,null);

}

//获取临帐人员结果
function GetProvisionalPersonnelSuccess(response){
	var result=response.data;
	var aac009=document.all.aac009.value;
	if(result=="0"){
		odin.setSelectValue("eac165","0");         //"0"为否
	}else{
		if(aac009=="31"||aac009=="32"||aac009=="40"){
			odin.setSelectValue("eac165","1");         //"1"为是
		}else{
			odin.setSelectValue("eac165","0");         //"0"为否
		}
	}
}

//获取出生日期
function GetBirthday(){
	var aae135 = document.all.aae135.value;
	getBirthday(aae135, GetBirthdaySuccess, null);
}

//获取出生日期结果
function GetBirthdaySuccess(response){
	document.all.aac006_str.value = response.data;
}

//保存操作
function save(){
	var aae135 = document.all.aae135.value;
	var enc110 = document.all.enc110.value;
	//alert(document.all.aac001.value);
	checkIdCardRepeated(aae135, IdCardRepeated, null);						
}

function IdCardRepeated(response){
	var aac003=document.all.aac003.value;
	document.all.aac003.value=aac003.replace(/\s/g, "");//对字符中的所有的空格去空格
	
	var aac010=document.all.aac010.value;
	document.all.aac010.value=aac010.replace(/\s/g, "");
	
	var aab401=document.all.aab401.value;
	document.all.aab401.value=aab401.replace(/\s/g, "");
	
	var aae006=document.all.aae006.value;
	document.all.aae006.value=aae006.replace(/\s/g, "");
	
	var aae013=document.all.aae013.value;
	document.all.aae013.value=aae013.replace(/\s/g, "");
	
	var aae005_1=document.all.aae005_1.value;
	var aae005_2=document.all.aae005_2.value;
	document.all.aae005.value=aae005_1+aae005_2;

	
	var result = response.data;
	if(result){					//身份证有重复
		alert("身份证重复");
	}
	else{	
	 
		var birthday = document.all.aac006_str.value;
		var workday = document.all.aac007_str.value;
		document.all.aac006.value =birthday.substring(0, 4) + birthday.substring(5,7) + birthday.substring(8,10);
		document.all.aac007.value =workday.substring(0, 4) + workday.substring(5,7) + workday.substring(8, 10);	
		odin.submit(document.all.archivereg_wanghForm,SaveSuccess,null);	//提交 
		
	}
}

//保存操作结果
var aac001;
 function SaveSuccess(response){ 
 	aac001=response.data.aac001;
 	opseno=response.data.prseno;
 	if(opseno!=null&&opseno!='')
 	sele(opseno,seleSucc,seleFail);
    odin.confirm("保存成功,是否转到人员参保增加？",turntoaddperson,'提示');
   }
 function seleSucc(response){
	if(response.data!='交易成功'&&!response.data.match('全民参保【交易成功】持卡库*')&&response.data!=''&&response.data!='此字段变更不发起交易'&&response.data!=null)
	alert(response.data);
	}
function seleFail(){
}
   function turntoaddperson(btn)
   {
    	if(btn=='ok'){
    		var tabs=top.main.tabs;
			var aid="18c0909ea200f68322cbd0624b35b87d"; //模块编码，非子系统编码 	   
			var tab=tabs.getItem(aid);
			if (tab){tabs.remove(tab);}
    		odin.loadPageInTab("18c0909ea200f68322cbd0624b35b87d","/pages/insuredmgmt/insurereg/OpenaddRegAction.do?aac001="+aac001+"",true,"");
    	}
    	odin.reset();
   }

/*function getAac001Success(response){
	var eac001=response.data.eac001;
	var aaa084=document.all.aaa084.value;
	if(aaa084=="2"){
	 	odin.confirm("是否转入异地转入联系函登记？",doOther2,"提示"); 
	}else{
	    odin.confirm("保存人员社保编码为"+eac001+"的人员信息成功,是否转入人员增加？",doOther,"提示"); 
	}
}
function doOther(btn){
	if(btn=="ok"){    
	    odin.loadPageInTab("4028c7bc16f055340116f0d036e70007","/pages/insuredmgmt/insurereg/OpenInsureRegAction.do?aac001="+aac001+"",true,"");
	}else{
			//doOther();
			//return false;
	}   
    odin.reset();
}

function doOther2(btn){
	if(btn=="ok"){
		odin.loadPageInTab("53255f017095763f47f85cdc569ca111","/pages/insuredmgmt/transinwarrantreg/OpenTransinWarrantRegAction.do?aac001="+aac001+"",true,"");
	}else{
		odin.confirm("保存人员社保编码为"+eac001+"的人员信息成功,是否转入人员增加？",doOther,"提示"); 
	}
	odin.reset();
}*/

function setAac006(){
	var birthday=document.all.aac006_str.value;
		birthday=birthday.replace(/\s|\-/g, "");//去掉所有空格及"-"
		document.all.aac006_str.value=birthday.substring(0, 4) + "-"+ birthday.substring(4,6) +"-"+ birthday.substring(6, 8);
}


//检查年龄
function CheckAge(obj){
 
    var birthday = document.all.aac006_str.value;
	var workday = document.all.aac007_str.value;
	var birthdaynum=birthday.substring(0, 4) + birthday.substring(5,7) + birthday.substring(8, 10);
	var workdaynum;	
    if(workday.indexOf('-')>-1){   
	   workdaynum= workday.substring(0, 4) + workday.substring(5,7) + workday.substring(8, 10);   
    }else{
       workdaynum=workday;
    }
	if(workdaynum < birthdaynum){
		alert("参加工作日期必须大于出生日期!");
		 document.all.aac007_str.value="";
		 return false;
	}
//	else{
//		if((workdaynum - birthdaynum) < 160000){
//			alert("参加工作时小于16周岁!");
//			document.all.aac007_str.value=document.all.aac007.value;
//			 //document.all.aac007_str.value="";
//			 //return false;
//		}
//	}
	if(controlDate(obj,workday.length)==false){
          document.all.aac007_str.value="";
    }     
      
}

//检查邮政编码
function CheckAae007(){

	var aae007 = document.all.aae007.value;
	if(aae007 != null){
		if(isNaN(aae007)||aae007.length!=6){
			alert("邮政编码输入错误,位数不够6位或者出现非数字字符!");
			document.all.aae007.value="";
			return false;
		}
	}
}

//检查Email
function CheckEmail(){

	var aae159 = document.all.aae159.value;
	var patrn =  /^[a-z]([a-z0-9]*[-_]?[a-z0-9]+)*@([a-z0-9]*[-_]?[a-z0-9]+)+[\.][a-z]{2,3}([\.][a-z]{2})?$/;
	if(aae159 != null){
		if(!patrn.exec(aae159)){
			alert("Email输入不合法!");
			document.all.aae159.value="";
			return false;
		}
	}
}

//检查联系电话(固话)
function checkPhone_gu1(){

	var aae005_1 = document.all.aae005_1.value;
	if(aae005_1 != null){
		if(!IsTel_1(aae005_1)){
				alert("区号输入不合法!");
				document.all.aae005_1.value="0573";
				return false;
		}
	}
}

//检查联系电话(固话)
function checkPhone_gu2(){

	var aae005_2 = document.all.aae005_2.value;
	if(aae005_2 != null){
		if(!IsTel_2(aae005_2)){
				alert("联系电话输入不合法!");
				document.all.aae005.value="";
				return false;
		}
	}
}

//检查普通电话区号
function IsTel_1(tel){
	
	var patrn=/^[+]{0,1}(\d){1,4}$/; 
	if (!patrn.exec(tel)) 
		return false;
	 else
	 	return true;
}
//检查普通电话
function IsTel_2(tel){
	
	var patrn=/^(\d){1,12}$/; 
	if (!patrn.exec(tel)) 
		return false;
	 else
	 	return true;
}


//检查手机
function checkPhone_shou(){

  var i,j,strTemp;
		 var TEL=document.all.eac101.value;;
		 strTemp="0123456789-－()#";
		 if(TEL.length<11)
		 {
		    alert("电话格式不对(例:13588445907)");
		   document.all.eac101.value="";
		   return false;
		 }
		 for (i=0;i<TEL.length;i++)
		 {
		  j=strTemp.indexOf(TEL.charAt(i)); 
		  if (j==-1)
		  {
		   alert("电话格式不对(例:13588445907)");
		   document.all.eac101.value="";
		   return false;
		  }
		 }
		 return true;
}


//检查手机号码
function IsMobile(mobile) { 
	
 	var patrn=/^[+]{0,1}(\d){1,3}[ ]?([-]?((\d)|[ ]){1,12})+$/; 
 	if (!patrn.exec(mobile))
 		return false;
 	else
 		return true;
} 

function clear(){
  odin.reset();
}


///////////////////////查询//////////////////////////
function query(){
}
function compute(){}

