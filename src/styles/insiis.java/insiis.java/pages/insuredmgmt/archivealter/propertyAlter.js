
function findPersonInfo(response){
 var aac001=response.aac001;
 if(aac001!=""){
   getPersonJbInfo(aac001,findInfoSuccess,findInfoFail);   
   document.all.aac001.value=response.aac001;
   document.all.eac001.value=response.eac001;
 }
}

 function findInfoFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }
	
	function findInfoSuccess(response){
			document.all.aae135.value=response.data.aae135;
			document.all.aac003.value=response.data.aac003;
			odin.setSelectValue('aaa029',response.data.aaa029);
			odin.setSelectValue('aac004',response.data.aac004);
			//出生日期
			var date0=response.data.aac006;
			var date1=Date.parseDate(date0,'Ymd');
			var birthdata=date1.format('Y-m-d');
	 		if(birthdata==""){
		   		document.all.aac006_str.value="";
			}else{
				document.all.aac006_str.value=birthdata;
			}	
			odin.setSelectValue('aac005',response.data.aac005);
			odin.setSelectValue('aac009',response.data.aac009);
			document.all.aac010.value=response.data.aac010;
			odin.setSelectValue('aac011',response.data.aac011);
			
			//参加工作日期
			var date3=response.data.aac007;
			var date2=Date.parseDate(date3,'Ymd');
			var workdata=date2.format('Y-m-d');
			if(workdata==""){
	   			document.all.aac007_str.value="";
	 		}else{
	   		    document.all.aac007_str.value=workdata;
	 		}
	 		odin.setSelectValue('aae147',response.data.aae147);
	 		//odin.setSelectValue('aac012',response.data.aac012);
	 		odin.setSelectValue('aab301',response.data.aab301);
	 		odin.loadDataForSelectStore('eab009','EAB009',response.data.aab301,null,true);
	 		odin.setSelectValue('eab009',response.data.eab009);
	 		odin.loadDataForSelectStore('eab030','EAB030',response.data.eab009,null,true);
	 		odin.setSelectValue('eab030',response.data.eab030);
	 		odin.setSelectValue('aac014',response.data.aac014);
	 		odin.setSelectValue('aac015',response.data.aac015);
	 		odin.setSelectValue('aac020',response.data.aac020);
	 		odin.setSelectValue('aac017',response.data.aac017);
	 		document.all.aab401.value=response.data.aab401;
	 		document.all.aae006.value=response.data.aae006;
	 		var aae005=response.data.aae005;
	 		document.all.aae005_1.value=aae005.toString().substring(0,4);
	 		document.all.aae005_2.value=aae005.toString().substring(4,13);
	 		document.all.eac101.value=response.data.eac101;
	 		document.all.aae007.value=response.data.aae007;
	 		document.all.aae159.value=response.data.aae159;
	 		document.all.aae013.value=response.data.aae013; 
	 		odin.setSelectValue('eac068',response.data.eac068);
	 			odin.setSelectValue('eac165',response.data.eac165);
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
	 alert('修改后的身份证重复!');	
	 document.all.aae135.value=null;				//身份证有重复	
	}
	else{								//身份证唯一,获取性别和出生日期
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
	if(result == "1"){							//"M"为男性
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
		  
			return false;
		}    
	        },'提示');
   }
}
//检查年龄
function CheckAge(obj){
	var birthday = document.all.aac006_str.value;
	var workday = document.all.aac007_str.value;
		var birthdaynum=birthday.replace(/\s|\-/g, "");//去掉所有空格及"-"
	var workdaynum=workday.replace(/\s|\-/g, "");//去掉所有空格及"-"
	if(workdaynum < birthdaynum){
		alert("参加工作日期必须大于出生日期!");
	}
	else{
		if((workdaynum - birthdaynum) < 160000){
			odin.confirm("参加工作时小于16周岁!是否继续？",check4);
			function check4(btn){
			if(btn=="ok"){
					document.all.aac007_str.value=workdaynum.substring(0,4)+"-"+ workdaynum.substring(4,6)+"-" + workdaynum.substring(6, 8);
				}else{
					document.all.aac007_str.value="";
				}
			}
		}else{
			document.all.aac007_str.value=workdaynum.substring(0,4)+"-"+ workdaynum.substring(4,6)+"-" + workdaynum.substring(6, 8);
		}
	}
	if(workday.length==6){
          document.all.aac007_str.value="";
       }        
}


  	////////////////////////////////////////
  	////////////////更新操作////////////////////////
 function save(){ 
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
	document.all.aae005.value=aae005_1+""+aae005_2;
 		
 		var aae160=document.all.aae160.value;
 		//对字符两边的空格去掉
		if(aae160.replace(/(^\s*)|(\s*$)/g, "")==""){
			alert("输入的修改原因为空，请检查！");
 			return ;
		}
 
 		var birthday = document.all.aac006_str.value;
		var workday = document.all.aac007_str.value;
		var time = document.all.aae035_str.value;
		document.all.aac006.value =birthday.substring(0, 4) + birthday.substring(5,7) + birthday.substring(8,10);
		document.all.aac007.value =workday.substring(0, 4) + workday.substring(5,7) + workday.substring(8, 10);		
		document.all.aae035.value =time.substring(0, 4) + time.substring(5,7) + time.substring(8, 10);		
 	   odin.submit(document.propertyJbForm,saveInfoSuccess,saveInfofail);

 }

 function saveInfoSuccess(){ 
    alert("保存成功");
   odin.reset();
   }
 
 function saveInfofail(){
 	odin.reset();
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

//检查联系电话(固话)
function checkPhone_gu1(){
	var aae005_1 = document.all.aae005_1.value;
	if(aae005_1 != null){
		if(!IsTel_1(aae005_1)){
				alert("区号输入不合法!");
				document.all.aae005_1.value='0573';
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
   
   function time(){
	var data=SysParam.sysdate;
	document.all.aae035_str.value=data.format('Y-m-d');
}


