/**
 * 医保基金的异地转出
 * @author 周兆巍
 */
    /////////校验人员是否做过医保的异地转出和根据人员ID从人员减少事件中获取变动日期和变更原因//////
    var aac001;
    function checkPersonTransoutState(response){
        aac001=response.aac001;
        var aac003=response.aac003;
        var eac001=response.eac001;
   		document.all.aac003.value=aac003;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=eac001;
  		if(aac001!=""){
  		   checkPersonIsMedicalTransferOrNot(aac001,checkPersonIsMedicalTransferOrNotSuccess,failfun);
  		   
  		}
    }
    /////////////////校验人员是否做过医保的异地转出成功//////////////// 
    function checkPersonIsMedicalTransferOrNotSuccess(response){
        checkPersonMedicalInsureState(aac001,checkPersonMedicalInsureStateSuccess,checkPersonMedicalInsureStateFail);	
    }
    
    ///////////////////回调失败//////////////////////////
    function failfun(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
    
    
    function checkPersonMedicalInsureStateSuccess(response){
        //alert(odin.encode(response.data));
        document.all.aaz159.value=response.data.medTransoutApplyPara.aaz159;
        document.all.aaz001.value=response.data.medTransoutApplyPara.aaz001;
        odin.setSelectValue("aae160",response.data.medTransoutApplyPara.aae160);
        odin.setSelectValue("aac013",response.data.medTransoutApplyPara.aac013);
        
        //2012年11月1日 13:45:11 add 转入信息获取
        //aac001 = document.all.aac001.value;
        //alert(aac001);
        //getTransinformation(aac001,getTransinformationSuess,null);
    }
    
    //2012年11月1日 14:53:09 add 转入信息显示
    function getBankMsg(){
    	var aac078 = document.all.aac078.value; //对方银行帐号
    	if(aac078!=""){
    		getTransinformation(aac078,getTransinformationSuess,null);
    	}else{
//    		document.all.aac080.value="";
//    		document.all.eac073.value="";
//    		document.all.aac077.value="";
//    		document.all.aac076.value="";
//    		document.all.aac079.value="";
//    		document.all.aae004.value="";
    	}
    }
    
    function getTransinformationSuess(response){
    	//加载银行信息
    	if(response.data.aac080!=""&&response.data.aac080!=null){
    		document.all.aac080.value=response.data.aac080;
    	}
    	if(response.data.eac073!=""&&response.data.eac073!=null){
    		document.all.eac073.value=response.data.eac073;
    	}
    	if(response.data.aac076!=""&&response.data.aac076!=null){
    		document.all.aac076.value=response.data.aac076;
    	}
    	if(response.data.aac077!=""&&response.data.aac077!=null){
    		document.all.aac077.value=response.data.aac077;
    	}
    	if(response.data.aac079!=""&&response.data.aac079!=null){
    		document.all.aac079.value=response.data.aac079;
    	}
    	if(response.data.aae004!=""&&response.data.aae004!=null){
    		document.all.aae004.value=response.data.aae004;
    	}
    }
    
    function checkPersonMedicalInsureStateFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }
    ///////////////////校验数据的有效性///////////////////////// 
    function check(){
//        var aac078=document.all.aac078.value;//对方银行帐号
        var aac079=document.all.aac079.value;//对方邮编
//        if(aac078!=""){
//		    if(IsNumeric(aac078)==false)
//			{
//			  alert("银行行号必须输入数字！");
//			  document.all.aac078.value="";
//			  return false;
//			} 	           
//        }    
        if(aac079!=""){
		    if(IsNumeric(aac079)==false)
			{
			  alert("对方邮编必须输入数字！");
			  document.all.aac079.value="";
			  return false;
			} 
			if(aac079.length<6){
			  alert("对方邮编必须输入6位的数字！");
			  return false;
			}
        }                      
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
    /////////////////保存异地转入基金操作//////////////////////
    function save(){
         var akc111=document.all.akc111.value;
         if(akc111==""){
            alert("请先计算账户金额再保存");
            return false;
         } 	     
		 if(check()==false){
		   return false;
		 }
         odin.submit(document.medTransoutApplyForm_account,saveSuccess,saveFail);
    }
    var aaz002;
    function saveSuccess(response)
    {
    	aaz002=response.data;
    	odin.confirm("保存成功，是否打印医保转移情况表？",doOther,"提示");
  		//odin.alert('保存成功',doOther); 		
    }
    function doOther(btn)
    {
    	if(btn=="ok"){
    		//odin.billPrint("JX01010003","","aaz002 "+aaz002,true);
    		//odin.billPrint("JX01010007","","aaz002 "+aaz002,true);
    		
    		odin.billPrint("JX0101000B","","aaz002 "+aaz002,true);
    		odin.billPrint("JX1107220A","","aaz002 "+aaz002+" aac001 "+aac001,true);
    		odin.billPrint("JX01010013","","aaz002 "+aaz002,true); 
    		//odin.billPrint("JX01010014","","aaz002 "+aaz002,true);
    		odin.billPrint("JX01010129","","aaz002 "+aaz002,true);
    	}
        odin.reset();
    }
    function saveFail(response){
        odin.showErrorMessage(response);
    }
    
    function get7104(){
       var aaz308_7104=document.all.aaz308_7104.value;
       if(aaz308_7104!="null"){
          getzy7104(aaz308_7104,succfun7104,null,null,null);
       }
       
    }
    function succfun7104(response){
      
        document.all.aac077.value=response.data.aae009;
        document.all.aac076.value=response.data.bae214;
        document.all.eac073.value=response.data.aae009;
        document.all.aac080.value=response.data.eab218;
        document.all.aac078.value=response.data.aae010;
        document.all.aac079.value=response.data.aae007;
    
    }
    
    //////////////////计算人员的账户金额////////////////
    function calculate(){ 
    	 if(aac001!=""){
    	 	computeMedAccount(aac001,computeMedAccountSuccess,computeMedAccountFail);
    	 }	
    }
    function computeMedAccountSuccess(response){
         document.all.aae019.value=Math.round(response.data.aae019*100)/100;
         document.all.aae239.value=Math.round(response.data.aae239*100)/100;
         document.all.akc111.value=Math.round(response.data.money*100)/100;
    }
    function computeMedAccountFail(response){
         odin.showErrorMessage(response);
         odin.reset();
    } 
    //////////////////清屏//////////////////////////
    function clear(){
    	odin.reset();
    }
    
    function query(){}  
    function compute(){
    	calculate();
    }
    
            ///////////////////获取历史社保机构信息///////////////////////// 
    function getSIMsg(){
    	var aac079=document.all.aac079.value;//对方社保机构邮编
    	if(aac079!=""){
		    if(IsNumeric(aac079)==false)
			{
			  alert("对方邮编必须输入数字！");
			  document.all.aac079.value="";
			  return false;
			} 
			if(aac079.length<6){
			  alert("对方邮编必须输入6位的数字！");
			  return false;
			}	    
			getSIInfo(aac079,getSIInfoSuess,null);       
        }
    }
    
    function getSIInfoSuess(response){
    	//加载社保机构信息
    	if(response.data.aac076!=""&&response.data.aac076!=null){
    		document.all.aac076.value=response.data.aac076;
    	}
    	if(response.data.aac077!=""&&response.data.aac077!=null){
    		document.all.aac077.value=response.data.aac077;
    	}
    	if(response.data.aac078!=""&&response.data.aac078!=null){
    		document.all.aac078.value=response.data.aac078;
    	}
    	if(response.data.aae004!=""&&response.data.aae004!=null){
    		document.all.aae004.value=response.data.aae004;
    	}
    	if(response.data.aac080!=""&&response.data.aac080!=null){
    		document.all.aac080.value=response.data.aac080;
    	}
    	if(response.data.eac073!=""&&response.data.eac073!=null){
    		document.all.eac073.value=response.data.eac073;
    	}
    	if(response.data.aae013!=""&&response.data.aae013!=null){
    		document.all.aae013.value=response.data.aae013;
    	}
    }

