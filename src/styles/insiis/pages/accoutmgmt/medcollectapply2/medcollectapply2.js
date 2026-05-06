/**
 * 医保个人账户提现申请JS 
 * @author 周兆巍
 */
    /////////根据人员ID从人员减少事件中获取变动日期和变更原因//////
    var aac001;
    var personObject;
    function getInsureEventInfo(response){
        aac001=response.aac001;
        personObject=response;
        var aac003=response.aac003;
        var eac001=response.eac001;
        var aae136=response.aae135;
   		document.all.aac003.value=aac003;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=eac001;
  		if(aae136!="")
  		{
  			getBankAcc(aae136,getBankAccSucc,null);
  		   
  		}
    }
    function getBankAccSucc(response)
    {
    	if(response.data.aae010==''||response.data.aae010==null)
		{
			
			alert('该人员未办理绑定市民卡业务，请先办理！');
		}
		else 
		{
			
			document.all.aae009.value=response.data.aae009;
			document.all.aae010.value=response.data.aae010;
//			document.all.aae136.value=aae135;
			odin.setSelectValue('aae008',response.data.aae008);
			
		}
		getInsureEventInfoFromAc05(aac001,getInsureEventInfoSuccess,fail);
    }
    
    function getInsureEventInfoSuccess(response){
        var date=response.data.aae035.toString();
//        var date1=Date.parseDate(date,'Ymd');
//		var date2=date1.format('Y-m-d');
//        document.all.aae035_str.value=date2;
        odin.setSelectValue("aae160",response.data.aae160);
        getAae140KeyAndValue(aac001,getAae140KeyAndValueSuccess,getAae140KeyAndValueFail);
    }
    
    function getAae140KeyAndValueSuccess(response){
	   odin.reSetSelectData('eae020',response.data); 
	   var eae020=document.all.eae020.value;
//	   if (odin.cueSelectArrayData.length > 0) {
//	   	
//	   alert(1);  
//			eval("window." + eae020 + "_select = odin.cueSelectArrayData; ");
//	   }
//       if(eval("window."+eae020+"_select")){
//            sel_data  = eval(eae020+"_select");
//             alert(2);  
//            for(i=0;i<sel_data.length;i++){
//            	 alert(3);  
//                if(sel_data[i][1] == value){
//                	 alert(4);  
//                    grid.store.getAt(row).set(eae020,sel_data[i][0]);
//                }
//            }
//       } 	
       odin.setSelectValue("eae020",response.data[0].key);  
       getAaz159_();  
    }
    
    function getAae140KeyAndValueFail(response){
       odin.showErrorMessage(response);
       odin.reset();
    }
    //////////////////计算人员的账户金额//////////////////
    function calculate(){
	     var eae020=document.all.eae020.value;  
	     var aae241=document.all.aae241.value;
	     if(aac001!=""&&eae020!=""){
	     	computeMedAccount(aac001,eae020,aae241,computeMedAccountSuccess,computeMedAccountFail); 
	     }
    }
    function computeMedAccountSuccess(response){
         document.all.aae019.value=Math.round(response.data.aae019*100)/100;
         document.all.aae239.value=Math.round(response.data.aae239*100)/100;
         document.all.money.value=Math.round(response.data.money*100)/100;
    }
    function computeMedAccountFail(response){
         odin.showErrorMessage(response);
         odin.reset();
    }
    ///////////////////保存医保一次性支付//////////////////////
    function save(){
         var money=document.all.money.value;
         var eae020=document.all.eae020_combo.value;
         var aae007=document.all.aae007.value;
         var aae010=document.all.aae010.value;
         if(money==""){
            alert("请先计算账户金额再保存");
            return false;
         } 
              	     
		 if(aae007!=""&&checkAae007()==false){
		   return false;
		 }
//		 if(aae010!=""&&checkAae010()==false){
//		   return false;
//		 }	 
		 
         odin.submit(document.medcollectapply2Form,saveSuccess,fail);
    }
    var aaz002;
    function saveSuccess(response)
    {
    	aaz002=response.data;
    	//odin.confirm("保存成功");
    	odin.confirm("保存成功，是否打印嘉兴市医疗保险个人账户提现（转移）申请表",doOther,"提示");		
    }
    function doOther(btn)
    {
    	 if(btn=="ok"){
    	 	//基本医疗的提现报表
//    	 	odin.billPrint("JX02020086","","aaz002 "+aaz002,true);
//    	 	odin.billPrint("JX02020087","","aaz002 "+aaz002,true);
//    	 	odin.billPrint("JX02020088","","aaz002 "+aaz002,true);
    	 	odin.billPrint("JX01010941","","aaz002 "+aaz002,true);
    	 	odin.billPrint("JX01010942","","aaz002 "+aaz002,true);
    	 	odin.billPrint("JX01010943","","aaz002 "+aaz002,true);
    	 	odin.billPrint("JX01010944","","aaz002 "+aaz002,true);
    	 	
    	 }
         odin.reset();
    }
    ////////////校验邮编是否是数字////////////
  	function checkAae007()
  	{
  	    var aae007=document.all.aae007.value;
	    if(IsNumeric(aae007)==false)
		{
		alert("请输入数字(例:310015)");
		document.all.aae007.value="";
		return false;
		}
		if(aae007.length<6){
		alert("邮编号码是6位的数字");
		return false;
		}
  	}
  	function checkAae136(){
  		var aae136=document.all.aae136.value;
  		if(aae136.length!=18){
  			alert("输入的身份证位数有误");
  		}
  	}
  	///////////////////校验银行行号//////////////////////
  	function checkAae010(){
  	    var aae010=document.all.aae010.value;
//	    if(IsNumeric(aae010)==false)
//		{
//		  alert("银行行号必须输入数字！");
//		  document.all.aae010.value="";
//		  return false;
//		} 	 	
  	} 
	/////////////数字判断函数IsNumeric()/////////////////
	function IsNumeric(oNum) 
	{ 
	  if(!oNum) return false; 
	  var strP= /^[0-9]+.?[0-9]*$/; 
	  if(!strP.test(oNum)) return false; 
	  try{ 
	  if(parseFloat(oNum)!=oNum) return false; 
	  } 
	  catch(ex) 
	  { 
	   return false; 
	  } 
	  return true; 
	}  
	//////////////////获取人员的参保关系ID///////////////////////
	function getAaz159_(){
        var eae020=document.all.eae020.value;           	     	
	    getAaz159(aac001,eae020,getAaz159Success,getAaz159Fail);
	}
	function getAaz159Success(response){
	   document.all.aaz159.value=response.data;
	}	
	function getAaz159Fail(response){
	   odin.showErrorMessage(response);
	   odin.reset();
	}
	////////////////回调失败///////////////////////////
	function fail(response){
	   odin.showErrorMessage(response);
	   odin.reset();		
	}
	//////////////////清屏/////////////////////////
	function clear(){
		odin.reset();
	}
	function query(){}	
	function compute(){
		calculate();
	}
	
    //////////////////时间的输入法控制/////////////////////
    function doChangeDate(obj){	
		var date;
		if(obj.value.indexOf("-")==-1){
			date = Date.parseDate(obj.value,'Ymd');
		}else{
			date = Date.parseDate(obj.value,'Y-m-d');
		}
		obj.value = date.format('Y-m-d'); 
    }
    function changeEae021(){
    	var eae021=document.all.eae021.value;
    	if(eae021=="01"&&personObject!=null){//本人
    		document.all.aae133.value=personObject.aac003;
    		document.all.aae136.value=personObject.aae135;
    		//document.all.aae006.value=document.all.t_aae006.value;
    		
    	}
    }
      function changetime(){
    	var aae035_str=document.all.aae035_str.value.replace(/\s|\-/g, "");
    	document.all.aae035_str.value=aae035_str.substring(0,4)+'-'+aae035_str.substring(4,6)+'-'+aae035_str.substring(6,8);
    }

