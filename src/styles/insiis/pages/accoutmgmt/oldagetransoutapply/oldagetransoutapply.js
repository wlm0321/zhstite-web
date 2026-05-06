 /*
 * 养老基金的异地转出
 * @author 周兆巍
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
  		getPersonJbInfo(aac001,findInfoSuccess,null); 
  
  		var aae140=document.all.aae141.value;
  		if(aae140==null||aae140==""){
  			alert("请选择要转出的险种");
  		}

    } 
    
    function returnChenk(){
    		 var aae140=document.all.aae141.value;
    	if(aae140!=null&&aae140!=""){
    		 checkPersonIsOldageTransferOrNot(aac001,aae140,checkPersonIsOldageTransferOrNotSuccess,checkPersonIsOldageTransferOrNotFail); 
    	}
    }
    
    	function findInfoSuccess(response){
    		if(response.data=="1"){
    				document.all.checked.checked=true;
	   				 document.all.checked.value="1";
	   				  document.all.eac165.value='1';
    		}else{
    			document.all.checked.checked=false;
	   				 document.all.checked.value="0";
	   				  document.all.eac165.value='0';    			
    		}
    	}
 
  function checkPP(){
 	if(document.all.checked.checked==true){
 		 document.all.checked.value="1";
 		 document.all.eac165.value='1';
 		 tcbfchang();
 	}else{
 		document.all.checked.value="0";
 		document.all.eac165.value='0';
 		tcbfchang();
 	}
 }
 
    //////////////////校验人员是否做过养老基金的异地转入回调函数成功////////////////
    function checkPersonIsOldageTransferOrNotSuccess(response){
        if(response.data==true){
//           odin.confirm("该人员已经做过养老的转出，是否继续操作？",checkifdo,"提示");
             alert("该人员已经做过养老的转出");
             odin.reset();
             return false;
        }else{
//           odin.confirm("转出前是否维护人员的养老指数？",checkOldAge,"提示");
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
        odin.setSelectValue("aac013",response.data.oldageTransoutApplyPara.aac013);
        if(response.data.oldageTransoutApplyPara.aae160=="0"){
        	    odin.setSelectValue("aae160","");  
        }else{
        	    odin.setSelectValue("aae160",response.data.oldageTransoutApplyPara.aae160);  
        }
    
        //getAccountBalanceacCrual(aac001,aaz159,getAccountBalanceacCrualSuccess,getAccountBalanceacCrualFail);//获取养老保险个人帐户信息   
    } 
    

    function tcbfchang(){
    	var aae140=document.all.aae141.value;
  		if(aae140==null||aae140==""){
  			alert("请选择要转出的险种");
  			return false;
  		}
    	
    	    	 var aaz159=document.all.aaz159.value; 
    	 var eac071=document.all.eac071.value;
    	 if(eac071=="2"){
    	 	odin.setSelectValue("aae160","62");
    	 	//OldAccountCalculate(aac001,"3",OldAccountCalculateSuccess,null);
    	 		//2014年7月24日 16:21:12 修改为省内转移补足11%
    	 		DBaccoutAlert(aac001,"6",aaz159,OldAccountCalculateSuccess,null);
    	 	document.all.tcbf.value=0;
    	 
    	 }else if(eac071=="3"){
    	 		var eac165=document.all.eac165.value;
    	 		odin.setSelectValue("aae160","60");
    	 		//OldAccountCalculate(aac001,"6",OldAccountCalculateSuccess,null);
    	 		DBaccoutAlert(aac001,"6",aaz159,OldAccountCalculateSuccess,null);
    	 	  var aaz159=document.all.aaz159.value;
        	  getAccounttcbf(aaz159,eac165,getAccounttcbfSuccess,null);//统筹部分
    	 }
    }
    
    function OldAccountCalculateSuccess(response){
    	 var aaz159=document.all.aaz159.value;    
    	 if(response.data){
    	 	getAccountBalanceacCrual(aac001,aaz159,getAccountBalanceacCrualSuccess,getAccountBalanceacCrualFail);//获取养老保险个人帐户信息   	
    	 	//获取历年缴费及个人账户记账信息
    	 	getAccInfo(aac001,aaz159,getAccInfoSucc,getAccInfoFail);
    	 }
    	 
    }
    
    function getAccInfoSucc(response){
//    	alert("获取成功!");
    	var accoutStore=Ext.getCmp("accountout").store;
  		var accoutData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			accoutData[i] = new Ext.data.Record({});
  			accoutData[i].data.aaa027=response.data[i].qdm;//aaa027 统筹区编码
  			var sj=response.data[i].sj;
  			if(sj==""){
  				accoutData[i].data.aae041="";
  				accoutData[i].data.aae042="";
  			}else{
	  			var yjsj=sj.split("~");
//	  			odin.alert(yjsj[0]+"----"+yjsj[1]);
	  			if(yjsj[0]!=""&&yjsj[0]!="undefined"){
	  				accoutData[i].data.aae041=yjsj[0];  //aae041 应缴开始时间
	  			}else{
	  				accoutData[i].data.aae041="";
	  			}
	  			if(yjsj[1]!=""&&yjsj[1]!="undefined"){
					accoutData[i].data.aae042=yjsj[1];  //aae042 应缴结束时间
	  			}else{
	  				accoutData[i].data.aae042="";
	  			}
  			}
			if(response.data[i].ys.substr(0,1)=="."){
				accoutData[i].data.eac003="0"+response.data[i].ys;     //eac003 缴费月数
			}else{
				accoutData[i].data.eac003=response.data[i].ys;     //eac003 缴费月数
			}
			if(response.data[i].yjs.substr(0,1)=="."){
				accoutData[i].data.aae180="0"+response.data[i].yjs;     //aae180 月缴费基数
			}else{
				accoutData[i].data.aae180=response.data[i].yjs;     //aae180 月缴费基数
			}
			if(response.data[i].dwbl.substr(0,1)=="."){
				accoutData[i].data.aaa042="0"+response.data[i].dwbl;    //aaa042 单位应缴比例
			}else{
				accoutData[i].data.aaa042=response.data[i].dwbl;    //aaa042 单位应缴比例
			}
			if(response.data[i].dwhrgz.substr(0,1)=='.'){
				accoutData[i].data.aaa043="0"+response.data[i].dwhrgz;  //aaa043 单位划入个帐比例
			}else{
				accoutData[i].data.aaa043=response.data[i].dwhrgz;  //aaa043 单位划入个帐比例
			}
			if(response.data[i].grbl.substr(0,1)=="."){
				accoutData[i].data.aaa041="0"+response.data[i].grbl;    //aaa041 个人应缴比例
			}else{
				accoutData[i].data.aaa041=response.data[i].grbl;    //aaa041 个人应缴比例
			}
			if(response.data[i].xj1.substr(0,1)=="."){
				accoutData[i].data.eac021="0"+response.data[i].xj1;     //eac021 当年记账小计
			}else{
				accoutData[i].data.eac021=response.data[i].xj1;     //eac021 当年记账小计
			}
			if(response.data[i].gr1.substr(0,1)=="."){
				accoutData[i].data.eac022="0"+response.data[i].gr1;     //eac022 当年记账个人部分
			}else{
				accoutData[i].data.eac022=response.data[i].gr1;     //eac022 当年记账个人部分
			}
			if(response.data[i].xj2.substr(0,1)=="."){
				accoutData[i].data.eac023="0"+response.data[i].xj2;     //eac023 当年记账利息小计
			}else{
				accoutData[i].data.eac023=response.data[i].xj2;     //eac023 当年记账利息小计
			}
			if(response.data[i].gr2.substr(0,1)=="."){
				accoutData[i].data.eac024="0"+response.data[i].gr2;     //eac024 当年记账利息个人部分
			}else{
				accoutData[i].data.eac024=response.data[i].gr2;     //eac024 当年记账利息个人部分
			}
			if(response.data[i].xj3.substr(0,1)=="."){
				accoutData[i].data.eac027="0"+response.data[i].xj3;     //eac027 累计储存额小计
			}else{
				accoutData[i].data.eac027=response.data[i].xj3;     //eac027 累计储存额小计
			}
			if(response.data[i].gr3.substr(0,1)=="."){
				accoutData[i].data.eac028="0"+response.data[i].gr3;     //eac028 累计储存额个人部分
			}else{
				accoutData[i].data.eac028=response.data[i].gr3;     //eac028 累计储存额个人部分
			}
			accoutData[i].data.aae001=response.data[i].nd;      //aae001 年度
			accoutData[i].data.aae079="";  //aae079 到账日期
  		}
  		accoutStore.removeAll();
  		accoutStore.add(accoutData); 
    }
    
    function getAccInfoFail(response){
    	odin.showErrorMessage(response);
    	return;
    }
    
    function getAccounttcbfSuccess(response){
    	    	var eac165=document.all.eac165.value;
    	    	var checked=document.all.checked.value;
    	if(response.data==null){
    			document.all.tcbf.value=0;
    			document.all.zyze.value=parseFloat(document.all.tcbf.value)+parseFloat(document.all.lateryearmoney.value);
    	}else{
    		if(eac165=="1" && checked != "1"){
    			document.all.tcbf.value=(Math.round(response.data.value*100))/100;
    		}else{
    			document.all.tcbf.value=(Math.round(response.data.key*100))/100;
    		}
    		document.all.zyze.value=(Math.round((parseFloat(document.all.tcbf.value)+parseFloat(document.all.lateryearmoney.value))*100))/100;
    	}
    }
    
    function checkPersonOldAgeInsureStateFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }

    ///////////////////////获取结息后金额//////////////////////////////////
    function getAccountBalanceacCrualSuccess(response){
    	document.all.lasttime.value=response.data.archiveQueryOrgAccountPara2.lasttime
        document.all.aae200.value=response.data.archiveQueryOrgAccountPara2.aae200;//视同缴费月数
        document.all.aic042.value=response.data.archiveQueryOrgAccountPara2.aic042;//上年末累计缴费月数
        document.all.aic079.value=response.data.archiveQueryOrgAccountPara2.aic079;//当年缴费月数  
        document.all.eac020.value=response.data.archiveQueryOrgAccountPara2.eac020;//当年缴费月数 
		document.all.lastyearmoney.value=response.data.archiveQueryOrgAccountPara2.lastyearmoney;//上年末累计储存额
		document.all.lastyearpersonmoney.value=response.data.archiveQueryOrgAccountPara2.lastyearpersonmoney;//上年末累计储存额个人部分
		document.all.lastyearaccrual.value=response.data.archiveQueryOrgAccountPara2.lastyearaccrual;//上年末累计储存额利息
		document.all.lastyearpersonaccrual.value=response.data.archiveQueryOrgAccountPara2.lastyearpersonaccrual;//上年末累计储存额利息个人部分					
		document.all.thisyearmoney.value=response.data.archiveQueryOrgAccountPara2.thisyearmoney;//本年累计储存额
		document.all.thisyearpersonmoney.value=response.data.archiveQueryOrgAccountPara2.thisyearpersonmoney;//本年末累计储存额个人部分			
        //document.all.thisyearaccrual.value=response.data.archiveQueryOrgAccountPara2.thisyearaccrual;//本年末累计储存额利息 
        //document.all.thisyearpersonaccrual.value=response.data.archiveQueryOrgAccountPara2.thisyearpersonaccrual;//本年末累计储存额利息个人部分 
        document.all.lateryearmoney.value=response.data.archiveQueryOrgAccountPara2.lateryearmoney;//年末累计储存额
		document.all.lateryearpersonmoney.value=response.data.archiveQueryOrgAccountPara2.lateryearpersonmoney;//年末累计储存额个人部  
		document.all.tzqzhys.value=response.data.archiveQueryOrgAccountPara2.tzqzhys;//统账前缴费月数
			document.all.zyze.value=parseFloat(document.all.tcbf.value)+parseFloat(document.all.lateryearmoney.value);
		/**
         * 查询人员养老指数信息
        */
  	    getOldAgePayBaseInfo(aac001,getOldAgePayBaseInfoSuccess,getOldAgePayBaseInfoFail);
    }
    function getAccountBalanceacCrualFail(response){
        odin.showErrorMessage(response);
        odin.reset();    
    }
	

    ///////////////////////获取缴费指数信息/////////////////////////////
    function getOldAgePayBaseInfoSuccess(response){
       var grid3Store=Ext.getCmp("grid3").store;
       var grid3Data=new Array(); 
  	   for(var i=0;i<response.data.oldagePayBaseParaLst.length;i++){
  			grid3Data[i]=new Ext.data.Record({});
  			grid3Data[i].data.aae001=response.data.oldagePayBaseParaLst[i].aae001;//年度
            grid3Data[i].data.aic080=response.data.oldagePayBaseParaLst[i].aic080;//实缴缴费基数和
            grid3Data[i].data.aic079=response.data.oldagePayBaseParaLst[i].aic079;//缴费月数
            grid3Data[i].data.eac020=response.data.oldagePayBaseParaLst[i].eac020;//缴费月数调整数
            grid3Data[i].data.eac013=response.data.oldagePayBaseParaLst[i].eac013;//补缴历年缴费月数
            grid3Data[i].data.eac012=response.data.oldagePayBaseParaLst[i].eac012;//补缴历年缴费基数和
            grid3Data[i].data.eaa023=response.data.oldagePayBaseParaLst[i].eaa023;//省年平均工资
  	   }  		
  	   grid3Store.removeAll();
  	   grid3Store.add(grid3Data);         
    }
    function getOldAgePayBaseInfoFail(response){
        odin.showErrorMessage(response);
        odin.reset();        
    }
    ///////////////////校验数据的有效性///////////////////////// 
    function check(){
        var aac078=document.all.aac078.value;//对方银行帐号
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
	///////////////////保存养老异地基金转出/////////////////////////

    function save(){	     
		 if(check()==false){
		   return false;
		 }
		 var documpute = true;
		 if(documpute == true){
		 	odin.getGridJsonData("accountout");
        	odin.submit(document.oldageTransoutApplyForm_acc,saveSuccess,saveFail);
         	documpute = false;
		 }else{
		 	odin.alert("已点过保存不能多次保存");
		 }
    }
    var aaz002;
    function saveSuccess(response)
    {
    	aaz002=response.data;
  		//odin.alert('保存成功',doOther); 	
  		odin.confirm("保存成功,是否打印单据",doOther,"提示");	
    }
    function doOther(btn)
    {
    	var eac071=document.all.eac071.value;
    	var aac001=document.all.aac001.value;
    	var eac165=document.all.eac165.value;
    	if(btn=="ok"){
    		odin.billPrint("JX01010129","","aaz002 "+aaz002,true);
    		if(eac071=='2'){
    			odin.billPrint("JX04210001","","aaz002 "+aaz002,true);
//    			odin.billPrint("JX04210002","","aaz002 "+aaz002,true);
    			odin.billPrint("JX04210015","","aaz002 "+aaz002+" aac001 "+aac001+" eac165 "+eac165,true);
    		}
    		else{
//    			if(eac165=='0'){
//    				odin.billPrint("JX04210005","","aaz002 "+aaz002+" aac001 "+aac001,true);
//    			}
//    			else{
//    				odin.billPrint("JX04210012","","aaz002 "+aaz002+" aac001 "+aac001,true);
//    			}
    			
    			odin.billPrint("JX04210008","","aaz002 "+aaz002+" aac001 "+aac001,true);
    			odin.billPrint("JX04210015","","aaz002 "+aaz002+" aac001 "+aac001+" eac165 "+eac165,true);
    		}
    		//odin.billPrint("JX04210002","","aaz002 "+aaz002,true);
    		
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
    
         ////////////自动获得到账日期//////////////////
 function changes(e){
 	var grid = e.grid;
    var row = e.row;
    var column = e.column;
    var columnData = grid.store.getAt(column);
    var rowData=grid.store.getAt(row);
	if(rowData.get("aae041")!=null){
		//2014年4月15日 16:54:20 修改[单位应缴比例]后[年度]和[到账日期]数据变动,且无法改动.改为全部手动填充.
//		if(column!=15){
//		  	rowData.set('aae079',rowData.get("aae041").substring(0,4)+"1201");
//		}
//		rowData.set('aae001',rowData.get("aae041").substring(0,4));
//		if(rowData.get("aaa027")!=null){
//	    	document.all.aaa027_1.value=rowData.get("aaa027");
//	    }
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
			//return "<div style='background-color: rgb(0, 0, 0);'>"+value+"</div>";    			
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
    	if(response.data.aae013!=""&&response.data.aae013!=null){
    		document.all.aae013.value=response.data.aae013;
    	}
    }

