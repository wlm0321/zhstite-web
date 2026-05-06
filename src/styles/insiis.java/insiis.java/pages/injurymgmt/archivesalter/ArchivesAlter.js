
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		var aac001 = document.all.aac001.value;
		//检验是否为工残人员,并读取人员的工伤信息在页面显示
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);		
	}
	
	/**
	 * 加载工伤人员档案失败时调用的方法。
	 */
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	/**
	 * 加载工伤人员档案成功时调用的方法。
	 */
	function loadBasicMessageSucc(response){
		//工伤发生时间
		document.all.alc020.value=response.data.alc020;	
		//单位ID
		document.all.aaz001.value=response.data.aaz001;
		//人员参保关系ID
		document.all.aaz159.value=response.data.aaz159;
		//伤残等级
		odin.setSelectValue("ala040",response.data.ala040);
		//护理依赖等级
		odin.setSelectValue("alc060",response.data.alc060);
		//支付方式
		odin.setSelectValue("aae145",response.data.aae145);
		aae145Change();
		//银行行号
		odin.setSelectValue("aae008",response.data.aae008);
		//银行帐号
		document.all.aae010.value=response.data.aae010;
		//收款人姓名
		document.all.eac014.value=response.data.eac014;
		//收款人地址
		document.all.eac015.value=response.data.eac015;
		//收款人邮编
		document.all.eac016.value=response.data.eac016;
		//备注信息
		document.all.aae013.value=response.data.aae013;
		//手机号码
		document.all.eac101.value=response.data.eac101;
		//户口所在地
		document.all.aac010.value=response.data.aac010;
		odin.setSelectValue('aab301',response.data.aab301);
		//document.all.aab301.value=response.data.aab301;
		//所属镇/街道
		odin.loadDataForSelectStore('eab009','EAB009',response.data.aab301,null,true);
		odin.setSelectValue("eab009",response.data.eab009);
		//所属社区/村
		odin.loadDataForSelectStore('eab030','EAB030',response.data.eab009,null,true);
		odin.setSelectValue("eab030",response.data.eab030);
		//联系电子邮箱
		document.all.aae159.value=response.data.aae159;
		//联系电话(固话)
		//document.all.aae005_2.value=response.data.aae005_2;
		//联系电话(固话区号)
		document.all.aae005_1.value=response.data.aae005_1;
		//邮政编码
		document.all.aae007.value=response.data.aae007;
		//地址
		document.all.aae006.value=response.data.aae006;
		var aaz001 = document.all.aaz001.value;
		//根据组织ID检索到单位编码
		findCompanyCode(aaz001,findCompanyCodeSucc,findCompanyCodeFail);
	}		
	
	/**
	 * 加载工伤残人员单位信息失败时调用的方法。
	 */
	function findCompanyCodeFail(response){
		odin.showErrorMessage(response);
	}
	
	/**
	 * 加载工伤残人员单位信息成功时调用的方法。
	 */
	function findCompanyCodeSucc(response){
		document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
		aab001Change();	
	}
	
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		var aac001 = document.all.aac001.value;
		var aae145 = document.all.aae145.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
		if(aae145 == "2"){
			var aae008 = document.all.aae008.value;	
			if(aae008 == null || aae008 == ""){
    			alert("银行行号不能为空！");
    			return;
    		}	
		}
		if(aae145 == "3"){
			var eac014 = document.all.eac014.value;		
			var eac015 = document.all.eac015.value;	
			var eac016 = document.all.eac016.value;	
			if(eac014 == null || eac014 == "" || eac015 == null || eac015 == "" || eac016 == null || eac016 == ""){
				alert("收款人姓名、地址、邮编不能为空！");
    			return;
			}
		}
		odin.submit(archivesAlterForm,doSuccess,doFail);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(){
  		alert("修改成功！");
  		odin.reset();
  	}
  	
  	/**
	 * 保存失败之后的回调函数
	 */
	function doFail(response){
  		odin.showErrorMessage(response);
  	}
    
    function doReset(){
    	odin.reset();
    }
    
    /**
	 * 当单位发生变化时
	 */
    function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
    }
    
    function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
		}
	}
	
	function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae010.value = "";
		odin.setSelectValue("aae008",""); 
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
   function clearEab030(){
   	var store = odin.ext.getCmp("eab030_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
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
				document.all.aae005_1.value='0573';
				return false;
		}
	}
}

//检查联系电话(固话)
function checkPhone_gu2(){

	var aae005_1 = document.all.aae005_1.value;
	if(aae005_1 != null){
		if(!IsTel_2(aae005_1)){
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

	function getEab009(){
 	 odin.setSelectValue("eab009",null);
 	 clearEab009();
 	  odin.setSelectValue("eab030",null);
 	clearEab030();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

