var aae135old;
var aae135new;
var aac003old;
var aac003new;
function findPersonInfo(response){
 var eac001=response.eac001;
 if(eac001!=""){
   getPersonInfo(eac001,findInfoSuccess,null);   
   document.all.aac001.value=response.aac001;
   document.all.eac001.value=response.eac001;
 } 
}
function findInfoSuccess(response){
 var eac001= document.all.eac001.value;
 document.all.aac003.value=response.data.aac003;
 aac003old=response.data.aac003;
 odin.setSelectValue('aaa029',response.data.aaa029);
 document.all.aae135.value=response.data.aae135;
 aae135old=response.data.aae135;
 odin.setSelectValue('aac004',response.data.aac004);
 var birthdata=response.data.aac006.toString();
 if(response.data.aac006==""){
	   document.all.aac006_str.value="";
	}else{
	document.all.aac006_str.value=birthdata.substring(0,4)+"-"+birthdata.substring(4,6)+"-"+birthdata.substring(6,8);
	}
 document.all.aac005.value=response.data.aac005;
 document.all.aac010.value=response.data.aac010;
 document.all.aaa130.value=response.data.aaa130;
 var workdata=response.data.aac007.toString();
 if(response.data.aac007==""){
   document.all.aac007_str.value="";
 }else{
    document.all.aac007_str.value=workdata.substring(0,4)+"-"+workdata.substring(4,6)+"-"+workdata.substring(6,8);
 }
 odin.setSelectValue('aac011',response.data.aac011);
 odin.setSelectValue('aac009',response.data.aac009);
 odin.setSelectValue('aac012',response.data.aac012);
 odin.setSelectValue('aac014',response.data.aac014);
 odin.setSelectValue('aac015',response.data.aac015);
 odin.setSelectValue('aac005',response.data.aac005);
 odin.setSelectValue('aaa130',response.data.aaa130);
 odin.setSelectValue('aac020',response.data.aac020);
 odin.setSelectValue('aac017',response.data.aac017);
 document.all.aab401.value=response.data.aab401;
 document.all.aae005.value=response.data.aae005;
 document.all.aae159.value=response.data.aae159;
 document.all.aae007.value=response.data.aae007;
 document.all.aae006.value=response.data.aae006;
 document.all.eac101.value=response.data.eac101;
 document.all.aae013.value=response.data.aae013;
 var aac001=document.all.aac001.value;
}
	//桌面清屏
function clear(){
       	odin.formClear(document.personArchiveAlterForm);	
	}
	//检查身份证输入有效性
function CheckIdCard(){
	var aaa029 = document.all.aaa029.value;
	var aae135 = document.all.aae135.value;
	if(aaa029 == "1"){
		if(aae135.length != 15 && aae135.length != 18){
			alert("身份证输入位数有误!");
			document.all.aae135.focus();
		}
		else{
			GetSex();
	        GetBirthday();
	  		checkIdCard(aae135, CheckIdCardSuccess, null);
	 	}
	}
}

//检查有效性结果
function CheckIdCardSuccess(response){
	var aae135 = response.data;
	if(aae135 == "Error"){				//身份证输入无效
		alert("身份证无效!");
		document.all.aae135.focus();
		//document.all.aae135.value = "";
	}
	else{					
		document.all.aae135.value = aae135;
		CheckIdCardRepeated();			//身份证输入有效,检查唯一性
	}		
}

//检查身份证唯一性
function CheckIdCardRepeated(){
	var aae135 = document.all.aae135.value;
	checkIdCardRepeated(aae135, CheckIdCardRepeatedSuccess, null);
}

//检查唯一性结果
function CheckIdCardRepeatedSuccess(response){
	var result = response.data;
    var aac001 = document.all.aac001.value;
	if(result == true){
	 odin.confirm('修改后的身份证重复是否查看重复人员信息？',function(btn){     
		 if(btn=='ok'){
		odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+aac001+"",false,"");
		}else{
		   // odin.reset();
			return false;
		}    
	        },'提示');					//身份证有重复	
	}
//	else{								//身份证唯一,获取性别和出生日期
//		GetSex();
//		GetBirthday();
//	}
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
///校验性别修改后是否跟身份证号码中获取的性别是否一致/////
function checkSex(){
  var aac004=document.all.aac004.value;
  var aae135=document.all.aae135.value;
  getSex(aae135, GetSuccess, null);
}
function GetSuccess(response){
   var result = response.data;
	if(result == "M"){							//"1"为男性
		var aac004_new="1";	
	}else{
	    var aac004_new="2";		//"2"为女性
	}
  var aac004=document.all.aac004.value;
  if(aac004!=""&&aac004!=aac004_new){
   odin.alert("修改后的性别跟身份证号码中获取的性别不一致是否继续？");
  }
}
/////获取出生日期////
function GetBirthday(){
	var aae135 = document.all.aae135.value;
	getBirthday(aae135, GetBirthdaySuccess, null);
}

//获取出生日期结果
function GetBirthdaySuccess(response){
	document.all.aac006_str.value = response.data;
}
////检查出生日期修改后是否跟身份证号码中获取的一致///
function checkBirthday(){
  var aac006=document.all.aac006_str.value;
  var aae135 = document.all.aae135.value;
  getBirthday(aae135, getBirthSucc, null);
}
function getBirthSucc(response){
   var birthday=response.data;
   var aac006=document.all.aac006_str.value;
   if(aac006!=""&&aac006!=birthday){
   odin.confirm('修改后的出生日期跟身份证中获取的日期不一致是否继续？',function(btn){     
		 if(btn=='ok'){
			 return true; 
		}else{
		    odin.reset();
			return false;
		}    
	        },'提示');
     //odin.alert("修改后的出生日期跟身份证中获取的日期不一致是否继续？");
   }
}
//检查年龄
function CheckAge(obj){
	var birthday = document.all.aac006_str.value;
	var workday = document.all.aac007_str.value;
	var birthdaynum = birthday.substring(0, 4) + birthday.substring(5,7) + birthday.substring(8, 10);
	var workdaynum = workday.substring(0, 4) + workday.substring(5,7) + workday.substring(8, 10);
	if(workdaynum < birthdaynum){
		alert("参加工作日期必须大于出生日期!");
	}
	else{
		if((workdaynum - birthdaynum) < 160000){
			alert("参加工作时小于16周岁!");
		}
	}
	if(controlDate(obj,workday.length)==false){
          document.all.aac007_str.value="";
       }        
}
  	////////////////////////////////////////
  	////////////////更新操作////////////////////////
 function save(){ 
    aae135new = document.all.aae135.value;
    aac003new = document.all.aac003.value;
    var aac001 = document.all.aac001.value;
    if(aae135new!=aae135old&&aac003old!=aac003new){
         odin.confirm('你同时修改了姓名跟身份证是否继续？',function(btn){     
		 if(btn=='ok'){
		   checkChangeOrNot(aac001,checkChangeOrNotSuccess,checkChangeOrNotFail);				   	
		}else{
		    odin.reset();
			return false;
		}    
	        },'提示');
    }else{
      checkChangeOrNot(aac001,checkChangeOrNotSuccess,checkChangeOrNotFail);		
    }
   } 
   function checkChangeOrNotSuccess(){
    saveok(); 
   }
   function checkChangeOrNotFail(response){
      odin.alert("该人员的姓名或身份证已经做过修改",showPersonInfo);
      }
      function showPersonInfo(){
      var aac001 = document.all.aac001.value;
      window.showModalDialog(contextPath+"/pages/insuredmgmt/archivealter/changedInfo.jsp?aac001="+aac001+"",null,"help:no;status:no;dialogWidth:50;dialogHeight:28");
      odin.confirm('该人员的姓名或身份证已经做过修改是否继续?',function(btn){     
		 if(btn=='ok'){
			    saveok(); 
		}else{
		    odin.reset();
			return false;
		}    
	        },'提示');
      	//odin.showErrorMessage(response);
   }
 var rs;  
 function saveInfoSuccess(response){ 
    odin.alert("保存成功",doOther);
    rs = response.data;
   }
   function doOther(){ 
   	if(rs==1){
   		odin.alert("你修改的人员信息无需两次审核，请去二审审核信息",doreset); 		  
   	}
   	else if(rs==2){
   		odin.alert("你修改的人员信息需要两次审核，请去一审审核信息",doreset);
   	}
   
   }
   function doreset(){
   	 odin.reset();
   }
   
   function saveok(){
   odin.submit(document.keyInfoAlterForm,saveInfoSuccess,null);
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
function checkPhone_gu(){
	var aae005 = document.all.aae005.value;
	if(aae005 != null){
		if(!IsTel(aae005)){
				alert("联系电话输入不合法!");
				document.all.aae005.value="";
				return false;
		}
	}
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

//检查普通电话
function IsTel(tel){
	var patrn=/^[+]{0,1}(\d){1,3}[ ]?([-]?((\d)|[ ]){1,12})+$/; 
	if (!patrn.exec(tel)) 
		return false;
	 else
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
function query(){} 
 function compute(){}  


