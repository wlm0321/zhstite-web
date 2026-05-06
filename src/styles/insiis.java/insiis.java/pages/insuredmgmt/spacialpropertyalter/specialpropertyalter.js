
	function getPersonInfo(record){
 		var aac001 = record.aac001;
 		document.all.eac001.value=record.eac001;
 		if(aac001!=""){
   			getPersonnelShuXing(aac001,findInfoSuccess,null); 
   			document.all.aac001.value = aac001;
 			
 		} 
	}
	

	function findInfoSuccess(response){
		if(document.all.aac054_str.value==""){
 			document.all.aac054_str.value="1900-01";
 			odin.ext.getCmp('aac054_str').disable();
 		}
		
		
		document.all.aae135.value=response.data.aae135;
		document.all.aac003.value=response.data.aac003;
		odin.setSelectValue('aaa029',response.data.aaa029);
		odin.setSelectValue('aac004',response.data.aac004);
 			
		//出生日期
		var date=response.data.aac006;
		var date1=Date.parseDate(date,'Ymd');
		var birthdata=date1.format('Y-m-d');
 		if(birthdata==""){
	   		document.all.aac006_str.value="";
		}else{
			document.all.aac006_str.value=birthdata;
		}

		//参加工作日期
		var date3=response.data.aac007;
		var date2=Date.parseDate(date3,'Ymd');
		var workdata=date2.format('Y-m-d');
		if(workdata==""){
   			document.all.aac007_str.value="";
 		}else{
   		    document.all.aac007_str.value=workdata;
 		}
 		
 		//退休时间
 		var reDate=response.data.aic162;
// 		var reDate2=Date.parseDate(reDate,'Ymd');
// 		var reDate3=reDate2.format('Ym');
 		document.all.aic162.value =reDate ;
 		
 		if(response.data.aac014==''){
		var a="0";
		odin.setSelectValue('aac014',a);
	}else{
		odin.setSelectValue('aac014',response.data.aac014) ;
	}
		
		if(response.data.aac015==''){
		var a="0";
		odin.setSelectValue('aac015',a);
	}else{
		odin.setSelectValue('aac015',response.data.aac015) ;
	}
		
		if(response.data.aac020==''){
		var a="0";
		odin.setSelectValue('aac020',a);
	}else{
		odin.setSelectValue('aac020',response.data.aac020) ;
	}
 		
		if(response.data.aac028==''){
		var a="1";
		odin.setSelectValue('aac028',a);
	}else{
		odin.setSelectValue('aac028',response.data.aac028) ;
	}
		
		if(response.data.eac125==''){
		var a="0";
		odin.setSelectValue('eac125',a);
	}else{
		odin.setSelectValue('eac125',response.data.eac125) ;
	}
		
 		
	document.all.eac065.value=response.data.eac065;	
	document.all.aac022.value=response.data.aac022;
	
	if(response.data.aac019==''){
		var a="0";
		odin.setSelectValue('aac019',a);
	}else{
		odin.setSelectValue('aac019',response.data.aac019) ;
	}
	
	
//	if(response.data.aac013==''){
//		var a="9";
//		odin.setSelectValue('aac013',a);
//	}else{
//		odin.setSelectValue('aac013',response.data.aac013) ;
//	}
	
	if(response.data.aaa152==''){
		var a="00";
		odin.setSelectValue('aaa152',a);
	}else{
		odin.setSelectValue('aaa152',response.data.aaa152) ;
	}

	
	
	if(response.data.eac077==''){
		var a="0";
		odin.setSelectValue('eac077',a);
	}else{
		odin.setSelectValue('eac077',response.data.eac077) ;
	}
	
	if(response.data.eac078==''){
		var a="0";
		odin.setSelectValue('eac078',a);
	}else{
		odin.setSelectValue('eac078',response.data.eac078) ;
	}
	
	if(response.data.eac089==''){
		var a="0";
		odin.setSelectValue('eac089',a);
	}else{
		odin.setSelectValue('eac089',response.data.eac089) ;
	}
	
	if(response.data.aac085==''){
		var a="0";
		odin.setSelectValue('aac085',a);
	}else{
		odin.setSelectValue('aac085',response.data.aac085) ;
	}
	
	if(response.data.eac144==''){
		var a="0";
		odin.setSelectValue('eac144',a);
	}else{
		odin.setSelectValue('eac144',response.data.eac144) ;
	}
	
	if(response.data.eac145==''){
		var a="0";
		odin.setSelectValue('eac145',a);
	}else{
		odin.setSelectValue('eac145',response.data.eac145) ;
	}
	
	if(response.data.eac146==''){
		var a="0";
		odin.setSelectValue('eac146',a);
	}else{
		odin.setSelectValue('eac146',response.data.eac146) ;
	}
	
	if(response.data.eac200==''){
		var a="0";
		odin.setSelectValue('eac200',a);
	}else{
		odin.setSelectValue('eac200',response.data.eac200) ;
	}
	
	if(response.data.eac147==''){
		var a="0";
		odin.setSelectValue('eac147',a);
	}else{
		odin.setSelectValue('eac147',response.data.eac147) ;
	}
	
	if(response.data.eac148==''){
		var a="0";
		odin.setSelectValue('eac148',a);
	}else{
		odin.setSelectValue('eac148',response.data.eac148) ;
	}
	
	if(response.data.aaa154==''){
		var aa="00";
		odin.setSelectValue('aaa154',aa);
	}else{
		odin.setSelectValue('aaa154',response.data.aaa154) ;
	}
	
	if(response.data.akc021==''){
		var a="";
		odin.setSelectValue('akc021',a);
	}else{
		odin.setSelectValue('akc021',response.data.akc021) ;
	}
	if(response.data.eac076==''){
		var a="00";
		odin.setSelectValue('eac076',a);
	}else{
		odin.setSelectValue('eac076',response.data.eac076) ;
	}
	
	if(response.data.eac122==''){
		var a="0";
		odin.setSelectValue('eac122',a);
	}else{
		odin.setSelectValue('eac122',response.data.eac122) ;
	}
	
	
		var aaa154=response.data.aaa154;
		var time11=response.data.aac054;
		if(time11=='' || time11==null || aaa154=='' ||aaa154==null ){
			document.all.aac054_str.value="1900-01";
	  		odin.ext.getCmp('aac054_str').disable();
 		}else if(aaa154=="00"){
 			document.all.aac054_str.value="1900-01";
 			odin.ext.getCmp('aac054_str').disable();
 		}else{
 			var time13=Date.parseDate(time11.toString(),'Ym');
			var time14=time13.format('Y-m');
   		    document.all.aac054_str.value=time14;
 		}
 		
 	
 		document.all.eac151.value=response.data.eac151;
 		document.all.eac304.value=response.data.eac304;
 		
 		if(response.data.eac310==''){
		var a="0";
		odin.setSelectValue('eac310',a);
	}else{
		odin.setSelectValue('eac310',response.data.eac310) ;
	}
}


   
   function changaac054(){
   		var aac054_str=document.all.aac054_str.value.replace(/\s|\-/g, "");
   		document.all.aac054_str.value=aac054_str.substring(0,4)+'-'+aac054_str.substring(4,6);
   }
	



 /////////////////////回调失败//////////////////////////////
	function failfun(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
    //////////////////桌面清屏/////////////////
	function clear()
	{   
        odin.reset();
	}
	
	////////////////////保存////////////////////////////	
	function save(){
		
		var aac003=document.all.aac003.value;
	document.all.aac003.value=aac003.replace(/\s/g, "");
		
			var eac065=document.all.eac065.value;
	document.all.eac065.value=eac065.replace(/\s/g, "");
	
	var aac022=document.all.aac022.value;
	document.all.aac022.value=aac022.replace(/\s/g, "");
	
	
		
		var aae160=document.all.aae160.value;
		if(aae160.replace(/(^\s*)|(\s*$)/g, "")==""){
			alert("输入的修改原因为空，请检查！");
 			return ;
		}
		
		var birthday = document.all.aac006_str.value;
		var workday = document.all.aac007_str.value;
		var time = document.all.aae035_str.value;
		var rytime = document.all.aac054_str.value;
		document.all.aac006.value =birthday.substring(0, 4) + birthday.substring(5,7) + birthday.substring(8,10);
		document.all.aac007.value =workday.substring(0, 4) + workday.substring(5,7) + workday.substring(8, 10);		
		document.all.aae035.value =time.substring(0, 4) + time.substring(5,7) + time.substring(8, 10);			
		document.all.aac054.value = rytime.substring(0, 4) + rytime.substring(5,7);	
		odin.submit(document.spcialpropertyalterform,saveSuccess,failfun);
	}
	
	////////////////////保存成功后回调成功////////////////////////////
	function saveSuccess(response){
		odin.alert('保存成功',doOther);
	}
	function doOther(btn)
    {
       odin.reset();
    }
    
  	//检查身份证输入有效性
function CheckIdCard(){
	var aaa029 = document.all.aaa029.value;
	var aae135 = document.all.aae135.value;
	if(aaa029 == "1"){
		if(aae135.length != 15 && aae135.length != 18){
			alert("身份证输入位数有误!");
			document.all.aae135.focus();
			odin.reset();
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
		odin.reset();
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
	 alert('修改后的身份证重复!');					//身份证有重复	
		odin.reset();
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
		    odin.reset();
			return false;
		}    
	        },'提示');
   }
}
//检查年龄
function CheckAge(){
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
			document.all.aac007_str.value=workdaynum.substring(0,4)+"-"+ workdaynum.substring(4,6)+"-" + workdaynum.substring(6, 8);;
		}
	}
}

    function time(){
	var data=SysParam.sysdate;
	document.all.aae035_str.value=data.format('Y-m-d');
}
function query(){}
function compute(){}
 
 
 
 
/////////////////////激活荣誉时间///////////////////////////

	function fiterAac054(){	  
	  var aaa154=document.all.aaa154.value;
	  if(aaa154=="000" ){
	  	document.all.aac054_str.value="1900-01";
	  	odin.ext.getCmp('aac054_str').disable();
	  }else{
	  	odin.ext.getCmp('aac054_str').enable();
	  }	
	}
	

