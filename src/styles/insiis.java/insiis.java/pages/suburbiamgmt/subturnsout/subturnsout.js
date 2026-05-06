 /*
 * 城乡居保的异地转出
 * @author zt1 copy 周兆巍
 */
 
    ///////////////////////校验人员是否做过养老基金的异地转出//////////////////
    var aac001;
    function checkPersonState(response){
        aac001=response.aac001;
        
        var aac003=response.aac003;
        var eac001=response.eac001;
   		document.all.aac003.value=aac003;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=eac001;
  		
		returnChenk();
    } 
    
  function returnChenk(){
    	var aae140=document.all.aae141.value;
    	if(aae140!=null&&aae140!=""){
    		 checkPersonIsOldageTransferOrNot(aac001,aae140,checkPersonIsOldageTransferOrNotSuccess,checkPersonIsOldageTransferOrNotFail); 
    	}
    }
    //////////////////校验人员是否做过养老基金的异地转入回调函数成功////////////////
    function checkPersonIsOldageTransferOrNotSuccess(response){
//    	alert("aaaaaaa");
        if(response.data==true){
             alert("该人员已经做过居保的转出");
             odin.reset();
             return false;
        }else{
        	var aae140=document.all.aae141.value;
    		checkPersonOldAgeInsureState(aac001,aae140,checkPersonOldAgeInsureStateSuccess,checkPersonOldAgeInsureStateFail);  
        }  
    }
    
    function checkifdo(btn){
    	if(btn=="ok"){
    		var aae140=document.all.aae141.value;
    		  checkPersonOldAgeInsureState(aac001,aae140,checkPersonOldAgeInsureStateSuccess,checkPersonOldAgeInsureStateFail);    	  
    	}else{
    		 		odin.reset();	
    	}
    }
    
    function checkOldAge(btn){
    	if(btn=="ok"){
    	   odin.loadPageInTab("7da2a2b16559a575453599868834b975","/pages/oldagemgmt/oldageelement/OpenOldAgeElementAction.do?aac001="+aac001+"",false,"");
    	   odin.reset();	
    	}else{
           /**
            * 校验人员是否终止养老保险，并返回人员参保信息
            */
    		var aae140=document.all.aae141.value;
    	    checkPersonOldAgeInsureState(aac001,aae140,checkPersonOldAgeInsureStateSuccess,checkPersonOldAgeInsureStateFail);    	  
    	}
    	
    }
    //////////////////校验人员是否做过养老基金的异地转入回调函数失败////////////////
    function checkPersonIsOldageTransferOrNotFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
    
    function checkPersonOldAgeInsureStateSuccess(response){
        document.all.aae140.value=response.data.oldageTransoutApplyPara.aae140;
        var aaz159=response.data.oldageTransoutApplyPara.aaz159;
        document.all.aaz159.value=aaz159;    
        document.all.aaz001.value=response.data.oldageTransoutApplyPara.aaz001; 
        
        //居保转出不需要低保补足
  		//DBaccoutAlert(aac001,"6",aaz159,OldAccountCalculateSuccess,null);
  		getAccountBalanceacCrual(aac001,aaz159,getAccountBalanceacCrualSuccess,getAccountBalanceacCrualFail);//获取养老保险个人帐户信息   	
    	getAccInfo(aaz159);
  		
    } 
  
    
//    function OldAccountCalculateSuccess(response){
//    	 var aaz159=document.all.aaz159.value;  
//    	 if(response.data){
//    	 	getAccountBalanceacCrual(aac001,aaz159,getAccountBalanceacCrualSuccess,getAccountBalanceacCrualFail);//获取养老保险个人帐户信息   	
//    	 	getAccInfo(aaz159);
//    	 }
//    	 
//    }
    
    function getAccInfo(aaz159)
    {
//    	var az159=document.all.aaz159.value;
//    	var sql="SELECT AVG(A.AAE001) aae001, sum(aae264+aae265) grjf, 0 jtbz, SUM(DECODE(A.AAA119, '17', EAC028 + EAC030, 0)) zfbt," +
//    			" SUM(AAE260 + AAE265 + EAC018 + EAC024) lx, SUM(EAC028 + EAC030) cxe, ' ' bz " +
//    			"FROM IC02 A WHERE A.AAA119 IN ('12', '17') and  a.aac001="+aac001+" and a.aaz159="+aaz159+" GROUP BY A.aae001 order by a.aae001 "
		var sql="SELECT AVG(A.AAE001) aae001, sum(decode(a.aaa119,'12',aae264,0)) grjf, 0 jtbz, SUM(DECODE(A.AAA119, '17', aae264, 0)) zfbt," +
    			" SUM(AAE260 + AAE265 + EAC018 + EAC024) lx, SUM(EAC028 + EAC030) cxe, ' ' bz " +
				"FROM IC02 A WHERE A.AAA119 IN ('12', '17') and  a.aac001="+aac001+" GROUP BY A.aae001 order by a.aae001 "
   		var params = {};
	    params.querySQL = sql;
	    params.sqlType = "SQL";
	    odin.loadPageGridWithQueryParams('accountout', params);
    }
    
    function getAccInfoFail(response){
    	odin.showErrorMessage(response);
    	return;
    }
    
    function checkPersonOldAgeInsureStateFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }

    ///////////////////////获取结息后金额//////////////////////////////////
    function getAccountBalanceacCrualSuccess(response){
    	
        document.all.lateryearmoney.value=response.data.archiveQueryOrgAccountPara2.lateryearmoney;//年末累计储存额		
		
    }
    function getAccountBalanceacCrualFail(response){
        odin.showErrorMessage(response);
        odin.reset();    
    }
    ///////////////////校验数据的有效性///////////////////////// 
    function check(){
        var aac078=document.all.aac078.value;//对方银行帐号
        var aac079=document.all.aac079.value;//对方邮编    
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
	///////////////////保存养老异地基金转出/////////////////////////

    function save(){	     
		 if(check()==false){
		   return false;
		 }
		 var documpute = true;
		 if(documpute == true){
		 	odin.getGridJsonData("accountout");
        	odin.submit(document.SubTurnsOutForm,saveSuccess,saveFail);
         	documpute = false;
		 }else{
		 	odin.alert("已点过保存不能多次保存");
		 }
    }
    var aaz002;
    function saveSuccess(response)
    {
    	aaz002=response.data;
  		odin.confirm("保存成功,是否打印单据",doOther,"提示");	
    }
    function doOther(btn)
    {
    	
    	var aac001=document.all.aac001.value;
    	var aaz159=document.all.aaz159.value;
    	if(btn=="ok")
    	{
    		odin.billPrint("JX01011201","","aac001 "+aac001+" aaz159 "+aaz159,true);
    		odin.billPrint("JX01011202","","aac001 "+aac001+" aaz159 "+aaz159,true);
    	}
        odin.reset();
    }
    function saveFail(response){
        odin.showErrorMessage(response);
    }
    function outprint()
    {
    	var aac001=document.all.aac001.value;
    	if(aac001!=null&&aac001!='')
    		odin.billPrint("JX04210003","","aac001 "+aac001+" aae011 "+aae011,true);
    	else{
    		alert('请选择人员');
    		return false;
    	}
    }
    ///////////////////////清屏//////////////////////////////////	 
    function clear(){
    	odin.reset();
    }  
    
    function query(){}
    function compute(){}
    
    
        ///////////////////获取历史银行信息///////////////////////// 
    function getBankMsg(){
        var aac078=document.all.aac078.value;//对方银行帐号
    	if(aac078!=""){
    		getTransinformation(aac078,getTransinformationSuess,null);
    	}else{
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
    
         ////////////自动获得到账日期//////////////////
 function changes(e){
 	var grid = e.grid;
    var row = e.row;
    var column = e.column;
    var columnData = grid.store.getAt(column);
    var rowData=grid.store.getAt(row);
	if(rowData.get("aae041")!=null){
		//2014年4月15日 16:54:20 修改[单位应缴比例]后[年度]和[到账日期]数据变动,且无法改动.改为全部手动填充.
    } 
 }
    function doAdd(){
    	
    }
    
    function doCancel(){
    	
    }
    
    function gridEdit(value, params, record, rowIndex, colIndex, ds){
		if(value == null || value == ""){
			
			return "<div style='background-color:rgb(180,200,220);'>请编辑</div>";
		}else{
			return value;
		}
	}
	
	        ///////////////////获取历史社保机构信息///////////////////////// 
    function getSIMsg(){
    	var aac079=document.all.aac079.value;//对方社保机构邮编
    	var aac078=document.all.aac078.value;//对方银行帐号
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
    }

