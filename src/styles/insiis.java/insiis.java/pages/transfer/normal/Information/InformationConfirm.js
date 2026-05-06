/** 
 * 养老基金的异地转入
 * @author 周兆巍
 */
 var documpute = false;
     
  function compute(){
   	var eac071=document.all.eac071.value;
   	if(eac071!=""&&eac071!=null){
   		if(eac071=="1"||eac071=="6"){
   			var ab02Store=Ext.getCmp("list1").store;
      		var aic001=0;
  			for(var i=0;i<ab02Store.data.length;i++){
  				var aae041=ab02Store.data.itemAt(i).get("aae041"); 				
  				if(aae041>=199801){
  					var aae042=ab02Store.data.itemAt(i).get("aae042");
	  				var aae180=ab02Store.data.itemAt(i).get("aae180");
	  				var aic002 =aae180*(parseFloat(aae042)-parseFloat(aae041)+1)*0.12;
	  				aic001=aic001+aic002;
  				}
  			}	
  			document.all.aic334.value=Math.round(aic001*100)/100;
   		}	
   	}else{
   		alert("请先选择转移类型再点计算");
   		return false;
   	}
     documpute=true;
   }
 
 
 function eac071alert(){
 	var eac071=document.all.eac071.value;
 	if(eac071=="0"||eac071=="4"){
 		odin.setSelectValue("aae160","31");
 			document.all.checked.checked=false;
	   				 document.all.checked.value="0";
 	}else{
 		odin.setSelectValue("aae160","30");
 		if(document.all.flagcheck.value=="1"){
 			 document.all.checked.checked=true;
	   				 document.all.checked.value="1";
 		}else{
 			document.all.checked.checked=false;
	   				 document.all.checked.value="0";
 		}
 	}
 	
 	var grid=Ext.getCmp("list1");
 	if(eac071=="6"){
 		grid.getColumnModel().setHidden(10,true);
 		grid.getColumnModel().setHidden(11,true);
// 		grid.getColumnModel().setHidden(3,true);
 	}else{
 		grid.getColumnModel().setHidden(10,false);
 		grid.getColumnModel().setHidden(11,false);
// 		grid.getColumnModel().setHidden(3,false);
 	}
 }
 
 
 var aaz001;
 function getUnitsInsureInfo(response){
 	aaz001=document.all.aaz001.value;
 }
 
 function checkPP(){
 	if(document.all.checked.checked==true){
 		 document.all.checked.value="1";
 	}else{
 		document.all.checked.value="0";
 	}
 }
 
    ///////////////////校验人员是否做过养老基金的异地转入/////////////////
    var aac001;
    function checkPersonState(response){
        aac001=response.aac001;
        var aac003=response.aac003;
        var eac001=response.eac001;
   		document.all.aac003.value=aac003;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=eac001;
  		document.all.aae135.value=response.aae135;
		setgrid2();
  		 	var eac071=document.all.eac071.value;
  		var aac004=response.aac004;
  		var aac006=response.aac006;
  		var data=SysParam.sysdate.format('Ymd');
  		var birth=parseFloat(aac006.toString().substring(0,4))*12*30+parseFloat(aac006.toString().substring(4,6))*30+parseFloat(aac006.toString().substring(6,8));
  		var today=parseFloat(data.toString().substring(0,4))*12*30+parseFloat(data.toString().substring(4,6))*30+parseFloat(data.toString().substring(6,8));
  		var nl=parseInt(parseInt(today)-parseInt(birth));
  		if(aac004=="1"){
  			if(parseInt(nl)>18000){
  				document.all.flagcheck.value="1";
  				if(eac071=="1"){
  							 document.all.checked.checked=true;
	   				 document.all.checked.value="1";
  				}
  			}else{
  				document.all.flagcheck.value="0";
  				document.all.checked.checked=false;
	   				 document.all.checked.value="0";
  			}
  		}else if(aac004=="2"){
  			if(parseInt(nl)>14400){
  				document.all.flagcheck.value="1";
  				if(eac071=="1"){
  							 document.all.checked.checked=true;
	   				 document.all.checked.value="1";
  				}
  			}else{
  				document.all.flagcheck.value="0";
  				document.all.checked.checked=false;
	   				 document.all.checked.value="0";
  			}
  		}else{
  			odin.alert("该人员不能识别其性别请选择是否临时账户人员");
  			 document.all.checked.checked=false;
	   				 document.all.checked.value="0";
	   				 document.all.flagcheck.value="0";
  		}
  		
  		if(aac001!=""){
  			aae140check(aac001,checkaae140Success,checkPersonIsOldageTransferOrNotFail);  
  			checkPersonAae140(aac001,checkPersonAae140Success,null); 
  		}
  		
    } 
    function setgrid2(){
       var sql="select a.aaz341 aaz341f, a.aab301 aab301f,a.aab299 aab299f,a.aae270 aae270f,a.aae405 aae405f,a.aae140 aae140f,a.aic113 aic113f,a.aae173 aae173f,"
       +"a.aae473 aae473f,a.aac028 aac028f,a.aac001 aac001f,a.aac003 aac003f,a.aac004 aac004f,a.aac006 aac006f,a.aac002 aac002f,a.aac010 aac010f,"
       +"a.aab004 aab004f,a.aac007 aac007f,a.aab305 aab305f,a.aac049 aac049f,a.aac032 aac032f,a.aae030 aae030f,a.aae031 aae031f,a.aae201 aae201f,"
       +"a.aae035 aae035f,a.aae011 aae011f,a.aae036 aae036f,a.aic093 aic093f,a.aic089 aic089f,a.aic082 aic082f,a.aic083 aic083f, a.aic084 aic084f,"
       +"a.aic102 aic102f,a.aad109 aad109f,a.aae013 aae013f "
 	   +"from Bpt_ic90 a where a.lxhlx2 is not null and aac002='"+document.all.aae135.value+"'";
 	   odin.loadPageGridWithQueryParams("list2",{querySQL:sql,sqlType:"SQL"});
    }
    function setInfo(grid,rowIndex,event){
	var gridItemStore=Ext.getCmp("list2").store;
	for(var i=0;i<gridItemStore.data.length;i++){
		odin.ext.getCmp('list2').store.data.itemAt(i).set('isselect',false);
		}
	var aa= odin.ext.getCmp('list2').store.data.itemAt(rowIndex);
	aa.set('isselect',true);
	getInfo(aa.get("aac002f"),aa.get("aae270f"),getInfoSucc,null);
	getAaa027(aa.get("aab301f"),getAaa027Succ,null);
//	aa.set('isselect',true);
//	seleInfo(aa.get("aae270d"),aa.get("aac002d"),seleInfoSucc,null);
//	document.all.aae013.value="嘉兴";//备注
//	document.all.aac002.value=aa.get("aac002d");
//	document.all.aac077.value=aa.get("aae009d");//对方社保机构名称
//	document.all.aac076.value=aa.get("aae006d");//对方社保机构地址
//	document.all.eac073.value=aa.get("aae009d");//对方开户名
//	document.all.aac080.value=aa.get("aac155d");//对方开户银行名称
//	document.all.aac078.value=aa.get("aac078d");//对方银行帐号
//	document.all.aae004.value=aa.get("aae011d");//收件人
//	document.all.aac079.value=aa.get("aae007d");//对方邮编
//	document.all.aac076.value=aa.get("aae006d");//对方社保机构地址
    }
    function getAaa027Succ(response){
    	document.all.aac077.value=response.data;
    }
    function getInfoSucc(response){
   // 	document.all.aac077.value=response.data.aae009;//aa.get("aae009d");//对方社保机构名称
  //    document.all.aac076.value=response.data.aae006;//aa.get("aae006d");//对方社保机构地址
//		document.all.eac073.value=response.data.aae009;//aa.get("aae009d");//对方开户名
//		document.all.aac080.value=response.data.aac155;//aa.get("aac155d");//对方开户银行名称
//		document.all.aac078.value=response.data.aac078;//aa.get("aac078d");//对方银行帐号
//		document.all.aae004.value=response.data.aae011;//aa.get("aae011d");//收件人
//		document.all.aac079.value=response.data.aae007;///aa.get("aae007d");//对方邮编
//		document.all.aac076.value=response.data.aae006;//aa.get("aae006d");//对方社保机构地址
    	document.all.enterA10.value=response.data.aic093;
    	document.all.enterA11.value=response.data.aic089;
    	document.all.enterA3.value=response.data.aic082;
    	
    	document.all.lastyearmoney.value=response.data.aic089;
    	document.all.aic334.value=response.data.aic084;
    	document.all.aae200.value=response.data.aae201;
    	document.all.lasttime.value=response.data.aae031;
    	document.all.aae261.value=response.data.aic093;
    	document.all.aac001.value=response.data.aac001;
    	document.all.aaz159.value=response.data.aaz159;
    	odin.setSelectValue("aae473",response.data.aae473);
    	var aae035=(response.data.aae035+"").substring(0,4);
    	var aae036=aae035-1;
    	var AlertQueryLst=response.data.ic91;
		var gridItemStore=Ext.getCmp("list1").store;
		var itemData = new Array(AlertQueryLst.length);	
		for(var i=0;i<AlertQueryLst.length;i++){
			itemData[i] = new Ext.data.Record({});
			itemData[i].data.aaa027 = AlertQueryLst[i].aab301;
			itemData[i].data.aae041 = AlertQueryLst[i].aae041;
			if(AlertQueryLst[i].aae042==''||AlertQueryLst[i].aae042==null){
				itemData[i].data.aae042 = 0+"";
			}else itemData[i].data.aae042 = AlertQueryLst[i].aae042;
			if(AlertQueryLst[i].aae180==''||AlertQueryLst[i].aae180==null){
				itemData[i].data.aae180=0+"";
			}else itemData[i].data.aae180 = AlertQueryLst[i].aae180+"";
			if(AlertQueryLst[i].aaa042==''||AlertQueryLst[i].aaa042==null){
				itemData[i].data.aaa042=0+"";
			}else itemData[i].data.aaa042 = AlertQueryLst[i].aaa042+"";
			if(AlertQueryLst[i].aaa043==''||AlertQueryLst[i].aaa043==null){
				itemData[i].data.aaa043=0+"";
			}else itemData[i].data.aaa043 = AlertQueryLst[i].aaa043+"";
			if(AlertQueryLst[i].aaa041==''||AlertQueryLst[i].aaa041==null){
				itemData[i].data.aaa041 = 0+"";
			}else itemData[i].data.aaa041 = AlertQueryLst[i].aaa041+"";
			if(AlertQueryLst[i].aae381==''||AlertQueryLst[i].aae381==null){
				itemData[i].data.eac021 = 0+"";
			} else itemData[i].data.eac021 = AlertQueryLst[i].aae381+"";
			if(AlertQueryLst[i].aae264==''||AlertQueryLst[i].aae264==null){
				itemData[i].data.eac022 = 0+"";
			}else itemData[i].data.eac022 = AlertQueryLst[i].aae264+"";
			if(AlertQueryLst[i].aae269==''||AlertQueryLst[i].aae269==null){
				itemData[i].data.eac023 = 0+"";
			} else itemData[i].data.eac023 = AlertQueryLst[i].aae269+"";
			if(AlertQueryLst[i].aae265==''||AlertQueryLst[i].aae265==null){
				itemData[i].data.eac024 = 0+"";
			}else itemData[i].data.eac024 = AlertQueryLst[i].aae265+"";
			if(AlertQueryLst[i].aae382==''||AlertQueryLst[i].aae382==null){
				itemData[i].data.eac027 = 0+"";
			}else itemData[i].data.eac027 = AlertQueryLst[i].aae382+"";
			if(AlertQueryLst[i].aae273==''||AlertQueryLst[i].aae273==null){
				itemData[i].data.eac028 = 0+"";
			}else itemData[i].data.eac028 = AlertQueryLst[i].aae273+"";
			if(AlertQueryLst[i].aae001==''||AlertQueryLst[i].aae001==null){
				itemData[i].data.aae001 = 0+"";
			}else itemData[i].data.aae001 = AlertQueryLst[i].aae001+"";
			itemData[i].data.aae079 = AlertQueryLst[i].aae001+"1231";
			if(aae035==AlertQueryLst[i].aae001){
				document.all.aae201.value=response.data.aae201-AlertQueryLst[i].aae202;
				document.all.aic079.value=response.data.aae201-AlertQueryLst[i].aae202;
				document.all.lastyearaccrual.value=AlertQueryLst[i].aae269;
				document.all.thisyearpersonmoney.value=AlertQueryLst[i].aae264;
				document.all.lastyearpersonaccrual.value=AlertQueryLst[i].aae265;
				document.all.lastyearunitsaccrual.value=AlertQueryLst[i].aae269-AlertQueryLst[i].aae265;								
				//document.all.thisyearmoney.value=(response.data.aic102-AlertQueryLst[i].aae269-response.data.aic089).toFixed(2);
				document.all.thisyearmoney.value=response.data.aic082;
				}
			if(aae036==AlertQueryLst[i].aae001){
				document.all.lastyearpersonmoney.value=AlertQueryLst[i].aae273;
				document.all.lastyearmoney.value=AlertQueryLst[i].aae382;
				document.all.lastyearunitsmoney.value=AlertQueryLst[i].aae382-AlertQueryLst[i].aae273;  
			}
			}
		gridItemStore.removeAll();
		gridItemStore.add(itemData);
		var aac001=document.all.aac001.value;
		var aae140=document.all.aae140.value; 
		document.all.lateryearmoney.value= parseFloat(document.all.thisyearmoney.value)
		+parseFloat(document.all.lastyearmoney.value)+parseFloat(document.all.enterA3.value); 
		document.all.lateryearunitsmoney.value= parseFloat(document.all.lastyearunitsmoney.value)
		+parseFloat(document.all.lastyearunitsaccrual.value)+parseFloat(document.all.thisyearunitsmoney.value);
		document.all.lateryearpersonmoney.value= parseFloat(document.all.lastyearpersonmoney.value)
		+parseFloat(document.all.lastyearpersonaccrual.value)+parseFloat(document.all.thisyearpersonmoney.value);    
		computeEnter();
		check();
      //  checkPersonOldAgeInsureState(aac001,aae140,checkPersonOldAgeInsureStateSuccess,checkPersonOldAgeInsureStateFail);
    }
    function checkPersonAae140Success(response){
    	if(response.data==true){
    		alert("已做过一次养老转入请核查是否是这笔");
    	}
    }
    
    
    function checkaae140Success(response){
    	if(response.data!=null&&response.data.length>0){
    		odin.reSetSelectData('aae140',response.data);
    		odin.setSelectValue('aae140',response.data[0].key);
    		var aae140=response.data[0].value;
    		checkPersonIsOldageTransferOrNot(aac001,aae140,checkPersonIsOldageTransferOrNotSuccess,checkPersonIsOldageTransferOrNotFail); 		
    	}else{
    		alert("该人员的养老险种没有没有正常参保不能做人员转入！");
    		odin.reset();
    	}
    	
    }
    
    function changeAae140(){
    	var aae140=document.all.aae140.value;
    	checkPersonIsOldageTransferOrNot(aac001,aae140,checkPersonIsOldageTransferOrNotSuccess,checkPersonIsOldageTransferOrNotFail); 	
    }
    
    //////////////////校验人员是否做过养老基金的异地转入回调函数成功////////////////
    function checkPersonIsOldageTransferOrNotSuccess(response){
//        if(response.data==true){
//           alert("该人员已经做过养老的转入！");
//           odin.reset();
//        }else{ 
//////////////////////////////////////////////////////////////////////////////
 //          var aac003=document.all.aac003.value;    	
//		   var ead137=window.showModalDialog(contextPath+"/pages/accoutmgmt/oldagetransinapply/FundTransInDetail.jsp",aac003,"scroll:no;help:no;status:no;dialogWidth:44;dialogHeight:32");
//		   if(ead137!=null&&ead137!=""){
//               document.all.ead137.value=ead137;
//		   }else{
		   	  // alert('做养老基金转入前一定要选择财务转入记录！');
//		   	   odin.confirm("没有财务转入记录，是否继续？",check4);
		   	   //odin.reset();
		   	   //return false;
//		   }
///////////////////////////////////////////////////////////////////////////////
		    //校验人员是否参保养老保险       
       //    checkPersonOldAgeInsureState(aac001,checkPersonOldAgeInsureStateSuccess,checkPersonOldAgeInsureStateFail);
//        }
    }
    
    
     function check4(btn){
		if(btn=="ok"){
			 //校验人员是否参保养老保险 
			var aae140=document.all.aae140.value;      
           checkPersonOldAgeInsureState(aac001,aae140,checkPersonOldAgeInsureStateSuccess,checkPersonOldAgeInsureStateFail);					
		}else{
			odin.reset();
		   	return false;
		}
     }
    
    
    ////////////////////校验人员是否做过养老基金的异地转入回调函数失败///////////////
    function checkPersonIsOldageTransferOrNotFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }
    ///////////////////校验人员是否参保养老保险回调函数成功////////////////////////////////
    function checkPersonOldAgeInsureStateSuccess(response){
        document.all.aae140.value=response.data.oldageTransinApplyPara.aae140;
        var aaz159=response.data.oldageTransinApplyPara.aaz159;
        document.all.aaz159.value=aaz159;    
        document.all.aae200.value=response.data.oldageTransinApplyPara.aae200; 
        //odin.setSelectValue("aae160",response.data.oldageTransinApplyPara.aae160);          
    }
    ////////////////////校验人员是否参保养老保险回调函数失败///////////////
    function checkPersonOldAgeInsureStateFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }  
    ////////////////////计算人员账户金额//////////////////////////
    function computeAccount(){
    	if(check()==false){
    		return false;
    	}
   	
    	var accountData=new Ext.data.Record({});
    	 aaccountData.data.thisyearmoney=document.all.thisyearmoney.value;//上年末本金(A1);
        accountData.data.thisyearunitsmoney=document.all.thisyearunitsmoney.value;//其中个人部分(P1)
        document.all.thisyearpersonmoney.value=(Math.round((document.all.thisyearmoney.value-document.all.thisyearunitsmoney.value)*100))/100;
       	accountData.data.thisyearpersonmoney=document.all.thisyearpersonmoney.value;//其中个人部分(P1)
       	
    	
        accountData.data.lastyearmoney=document.all.lastyearmoney.value;//上年末本金(A1);
        accountData.data.lastyearunitsmoney=document.all.lastyearunitsmoney.value;//其中个人部分(P1)
        document.all.lastyearpersonmoney.value=(Math.round((document.all.lastyearmoney.value-document.all.lastyearunitsmoney.value)*100))/100;
          accountData.data.lastyearpersonmoney=document.all.lastyearpersonmoney.value;//其中个人部分(P1)
        
        accountData.data.lastyearaccrual=document.all.lastyearaccrual.value;//利息(A2)
             accountData.data.lastyearunitsaccrual=document.all.lastyearunitsaccrual.value;
        document.all.lastyearpersonaccrual.value=(Math.round((document.all.lastyearaccrual.value-document.all.lastyearunitsaccrual.value)*100))/100;
          accountData.data.lastyearpersonaccrual=document.all.lastyearpersonaccrual.value;//其中个人部分(P2)
        computeOldAgeAccount(accountData,computeOldAgeAccountSuccess,computeOldAgeAccountFail);
    }
    ////////////////////计算人员账户金额回调成功////////////////////////
    function computeOldAgeAccountSuccess(response){
        document.all.lateryearpersonmoney.value=response.data.oldageTransinApplyPara.aic099;//个人缴费金额小计(P=P1+P2+P3)
        document.all.lateryearmoney.value=response.data.oldageTransinApplyPara.aic102;//基本养老保险基金转移总额(U+P)
   		document.all.lateryearunitsmoney.value=response.data.oldageTransinApplyPara.aic100;//单位缴费金额小计(U=U1+U2+U3);
    }
    ////////////////////计算人员账户金额回调失败////////////////////////
    function computeOldAgeAccountFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }
    
   function checkss(){
   		var aae140=document.all.aae140.value;
    	var aac001=document.all.aac001.value;
    	var ab02Store=Ext.getCmp("list1").store;
    	var eac071=document.all.eac071.value;
   		if(eac071=="1" || eac071=="0" || eac071=="4"){  //省内转移提醒重复 2013年1月11日 10:39:58 liyd
  			for(var i=0;i<ab02Store.data.length;i++){
  				var aae041=ab02Store.data.itemAt(i).get("aae041");
  				var aae042=ab02Store.data.itemAt(i).get("aae042"); 	
  			    var aae180=ab02Store.data.itemAt(i).get("aae180"); 		
  				if(aae041!=""&&aae042!=""&&aae041!=null&&aae042!=null){
  					if(aae180!=null&&aae180!=""&&aae180!="0"){
  						 document.all.saveflag.value="1";
  					     cheakAc43(aae041,aae042,aae140,aac001,checkSusse,null);
  					}
  				}		
  			}
   		}else{
   				 document.all.saveflag.value="1";
   		}
  			
   }
    
    
    /////////////////保存异地转入基金操作///////////////////////
    function save(){ 
    			var eac071=document.all.eac071.value;
   					if(eac071=="1" || eac071=="0" || eac071=="4"){ //省内转移 保存前提醒计算和检查 2013年1月11日 10:42:11 liyd
   						
    					if(documpute != true){
							alert("请先计算后,再保存!");
							return false;
						}else{
								if(document.all.saveflag.value=="1"){
					   					     odin.ext.getCmp('list1').stopEditing(); 
											 odin.getGridJsonData("list1");
											 odin.submit(document.InformationConfirmForm,saveSuccess,saveFail);  
									      //   odin.submit(document.oldageTransinApply_wanghForm,saveSuccess,saveFail);
					   				
					  			}else{
					  				alert("请先检查再点保存");
					  				return false;
					  			}	
							
						}
   					}else{
   						odin.ext.getCmp('list1').stopEditing(); 
						 odin.getGridJsonData("list1"); 
				         odin.submit(InformationConfirmForm,saveSuccess,saveFail);
   					}
   			
    }
    
   
    
    
    
     function checkSusse(response){
  					if(response.data!=null){
  						alert(response.data+"这段时间在嘉兴本地有交费");
  						document.all.saveflag1.value="1";
  						return false;
  					}else{
  						
						 if(check()==false){
						    return false;
						 }
  					}
  	}
    
    
    var aaz002;
	function saveSuccess(response){
		aaz002=response.data;
  		odin.confirm("保存成功,是否打印单据",doOther,"提示");	
	}
	
	function doOther(btn){
		if(btn=="ok"){
			odin.billPrint("JX04210014","","aaz002 "+aaz002,true);
		}
		odin.reset();
	}
    function saveFail(response){
        odin.showErrorMessage(response);
    }        
    ///////////////////校验数据的有效性///////////////////////// 
    function check(){
        var aac078=document.all.aac078.value;//对方银行帐号
        var aac079=document.all.aac079.value;//对方邮编		          
        var lastyearmoney=document.all.lastyearmoney.value;//本金(A1)
        var lastyearpersonmoney=document.all.lastyearpersonmoney.value;//其中个人部分(P1)
        var lastyearaccrual=document.all.lastyearaccrual.value;//利息(A2)
        var lastyearpersonaccrual=document.all.lastyearpersonaccrual.value;//其中个人部分(P2)


        var lateryearmoney=document.all.lateryearmoney.value;//基本养老保险基金转移总额(A1+A2)
        var lateryearpersonmoney=document.all.lateryearpersonmoney.value;//个人缴费金额小计(P=P1+P2)        
        var aae200=document.all.aae200.value;//视同缴费月数
        var aae201=document.all.aae201.value;//实际缴费月数
        var aic079=document.all.aic079.value;//当年缴费月数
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
        if(lastyearmoney!=""){
 		    if(IsNumeric(lastyearmoney)==false)
			{
			  alert("本金必须输入数字！");
			  document.all.lastyearmoney.value="";
			  return false;
			}        	
        }
        if(lastyearpersonmoney!=""){
 		    if(IsNumeric(lastyearpersonmoney)==false)
			{
			  alert("本金其中个人部分必须输入数字！");
			  document.all.lastyearpersonmoney.value="";
			  return false;
			}        	
        }
        if(lastyearaccrual!=""){
 		    if(IsNumeric(lastyearaccrual)==false)
			{
			  alert("利息必须输入数字！");
			  document.all.lastyearaccrual.value="";
			  return false;
			}        	
        }
        if(lastyearpersonaccrual!=""){
 		    if(IsNumeric(lastyearpersonaccrual)==false)
			{
			  alert("利息其中个人部分必须输入数字！");
			  document.all.lastyearpersonaccrual.value="";
			  return false;
			}        	
        }

        if(aae200!=""){
 		    if(IsNumeric(aae200)==false)
			{
			  alert("视同缴费月数必须输入数字！");
			  document.all.aae200.value="";
			  return false;
			}        	
        }
        if(aae201!=""){
 		    if(IsNumeric(aae201)==false)
			{
			  alert("实际缴费月数必须输入数字！");
			  document.all.aae201.value="";
			  return false;
			}        	
        }
        if(aic079!=""){
 		    if(IsNumeric(aic079)==false)
			{
			  alert("当年缴费月数输入数字！");
			  document.all.aic079.value="";
			  return false;
			}        	
        }       
//         getSIMsg();                  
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
	
   ///////////////////////添加缴费工资档案////////////
    function doAdd(){
    	var aae035=SysParam.sysdate;
		aae035=aae035.format('Ymd');
		var aaa027_2=document.all.aaa027_1.value;
		if(aaa027_2==null||aaa027_2==""){
			var eac071=document.all.eac071.value;
			if(eac071=="6"){
				aaa027_2='910000';
			}else{
				aaa027_2='';
			}
		}
		odin.addGridRowData('list1',{aaa027:aaa027_2,aae041:'',aae042:'',aae180:'',aaa042:'0',aaa043:'0',aaa041:'0',eac021:'0',eac022:'0',eac023:'0',eac024:'0',eac027:'0',eac028:'0',aae079:aae035});  
				    
    }



			


      ////////////自动获得到账日期//////////////////
 function changes(e){
 	var grid = e.grid;
    var row = e.row;
    var column = e.column;
    var columnData = grid.store.getAt(column);
    var rowData=grid.store.getAt(row);
	if(rowData.get("aae041")!=null){
		if(column!=15){
		  rowData.set('aae079',rowData.get("aae041").substring(0,4)+"1201");
		}
		rowData.set('aae001',rowData.get("aae041").substring(0,4));
		if(rowData.get("aaa027")!=null){
	    	document.all.aaa027_1.value=rowData.get("aaa027");
	    }
    }
    var eac071=document.all.eac071.value;
    if(eac071=='6'){
    	var eac021=rowData.get("eac021").replace(/(^\s*)|(\s*$)/g, "");
    	if(eac021!=null){
    		var gridSet = odin.ext.getCmp('list1');
			var view  = gridSet.getView();
			var eac021Sum=0;
			for(var j=0;j<gridSet.store.getCount();j++){
				if(j<=row||1==1){
					eac021Now=gridSet.store.getAt(j).get('eac021');
					eac021Sum=accAdd(eac021Sum,eac021Now);
					gridSet.store.getAt(j).set('eac022',eac021Now);
					gridSet.store.getAt(j).set('eac027',eac021Sum);
					gridSet.store.getAt(j).set('eac028',eac021Sum);
				}
			}
    	}
    } 
 }

function accAdd(arg1,arg2){ 
var r1,r2,m; 
try{r1=arg1.toString().split(".")[1].length}catch(e){r1=0} 
try{r2=arg2.toString().split(".")[1].length}catch(e){r2=0} 
m=Math.pow(10,Math.max(r1,r2)) 
return (arg1*m+arg2*m)/m 
} 
    /////////////////////减少一行工资档案////////////////////////////////////////
    function doCancel(){
    	var grid=Ext.getCmp('list1').store;
		var records = grid.data.length;
		var count = records;
		if(count>=1){
			if(grid.data.itemAt(count-1).get('aae079')!=""||grid.data.itemAt(count-1).get('aae041')!=""||
			grid.data.itemAt(count-1).get('aae042')!=""||grid.data.itemAt(count-1).get('aae180')!=""){
				odin.confirm('是否删除最后一行？',showResult2,'提示');
			}else{
				showResult2("ok");
			}
		}
    }  
    
  
    
	showResult2 = function(btn){
		if(btn=="ok"){     
	    	var grid=Ext.getCmp('list1').store;
			var records = grid.data.length;
			var count = records;
			grid.remove(grid.data.itemAt(count-1));	
		}         
	}

	////////////////////计算缴费指数////////////////////////////////
	var row;
	function computeOldAgePayBase(e){
	    var grid = e.grid;
	    var record = e.record;
	    var field = e.field;
	    var originalValue = e.originalValue;
	    var value = e.value;
	    row = e.row;
	    var column = e.column;
	    var rowData=grid.store.getAt(row);
	    var year=rowData.get('year');//年度
	    var eac003=rowData.get('eac003');//缴费月数
	    var aae180=rowData.get('aae180');//月缴费基数
	    var eae026=rowData.get('eae026');//省月平均工资
	    var eic004=rowData.get('eic004');//缴费指数
	    var aae058=rowData.get('aae058');//缴费总额
	    if(aae180==""){
	    	aae180=1;	
	    }
	    if(eae026==""){
	    	eae026=1;	
	    }
	    if(field=='year'){
	    	if(!IsNumeric(year)){
	              odin.alert("年度必须是数字");
	              rowData.set('year','');	
	              return false;    		
	    	}
	    	var date=new Date();
	    	var y=date.getYear();
	    	if(year>y){
	              odin.alert("年度不能大于当前年度:"+y+"");
	              rowData.set('year','');	
	              return false;	    		
	    	}
	    	getProvinceAveragePayBase(year,getProvinceAveragePayBaseSuccess,null);
	    }
	    if(field=='eac003'){
	    	if(!IsNumeric(eac003)){
	              odin.alert("缴费月数必须是数字");
	              rowData.set('eac003','');	    		
	    	}
	    	if(eac003>12){
	              odin.alert("年缴费月数不能大于12个月");
	              rowData.set('eac003','');		    		
	    	}
	    	getAverageOldAgePayBase(aae058,eac003,getAverageOldAgePayBaseSuccess,failfun,true,true);
	    	//computeOldAgePayBaseExponent(aae180,eae026,eac003,computeOldAgePayBaseExponentSuccess,failfun);
	    }
	    if(field=='aae180'){
		    if(!IsNumeric(aae180)){
	              odin.alert("月缴费基数必须是数字");
	              rowData.set('aae180','');
		    }
		    computeOldAgePayBaseExponent(aae180,eae026,eac003,computeOldAgePayBaseExponentSuccess,failfun);
	    }
	    if(field=='eae026'){
		    if(!IsNumeric(eae026)){
		              odin.alert("省月平均工资必须是数字");
		              rowData.set('eae026','');
		    }
		    computeOldAgePayBaseExponent(aae180,eae026,eac003,computeOldAgePayBaseExponentSuccess,failfun);	
	    }
	    if(field=='eic004'){
		    if(!IsNumeric(eic004)){
		              odin.alert("缴费指数必须是数字");
		              rowData.set('eic004','');
		    }  	    		    
	    }    	    		
	}
	
    ////////////////////计算补缴缴费指数////////////////////////////////
	function computeOldAgePayBase2(e){
	    var grid = e.grid;
	    var record = e.record;
	    var field = e.field;
	    var originalValue = e.originalValue;
	    var value = e.value;
	    row = e.row;
	    var column = e.column;
	    var rowData=grid.store.getAt(row);
	    var year=rowData.get('year');//年度
	    var eac003=rowData.get('eac003');//缴费月数
	    var aae180=rowData.get('aae180');//月缴费基数
	    var eae026=rowData.get('eae026');//省月平均工资
	    var eic004=rowData.get('eic004');//缴费指数
	    var aae058=rowData.get('aae058');//缴费总额
	    if(aae180==""){
	    	aae180=1;	
	    }
	    if(eae026==""){
	    	eae026=1;	
	    }
	    if(field=='year'){
	    	if(!IsNumeric(year)){
	              odin.alert("年度必须是数字");
	              rowData.set('year','');	
	              return false;    		
	    	}
	    	var date=new Date();
	    	var y=date.getYear();
	    	if(year>y){
	              odin.alert("年度不能大于当前年度:"+y+"");
	              rowData.set('year','');	
	              return false;	    		
	    	}
	    	getProvinceAveragePayBase(year,getProvinceAveragePayBaseSuccess2,null);
	    }
	    if(field=='eac003'){
	    	if(!IsNumeric(eac003)){
	              odin.alert("缴费月数必须是数字");
	              rowData.set('eac003','');	    		
	    	}
	    	if(eac003>12){
	              odin.alert("年缴费月数不能大于12个月");
	              rowData.set('eac003','');		    		
	    	}
	    	getAverageOldAgePayBase(aae058,eac003,getAverageOldAgePayBaseSuccess2,failfun,true,true);
	    	//computeOldAgePayBaseExponent(aae180,eae026,eac003,computeOldAgePayBaseExponentSuccess,failfun);
	    }
	    if(field=='aae180'){
		    if(!IsNumeric(aae180)){
	              odin.alert("月缴费基数必须是数字");
	              rowData.set('aae180','');
		    }
		    computeOldAgePayBaseExponent(aae180,eae026,eac003,computeOldAgePayBaseExponentSuccess2,failfun);
	    }
	    if(field=='eae026'){
		    if(!IsNumeric(eae026)){
		              odin.alert("省月平均工资必须是数字");
		              rowData.set('eae026','');
		    }
		    computeOldAgePayBaseExponent(aae180,eae026,eac003,computeOldAgePayBaseExponentSuccess2,failfun);	
	    }
	    if(field=='eic004'){
		    if(!IsNumeric(eic004)){
		              odin.alert("缴费指数必须是数字");
		              rowData.set('eic004','');
		    }  	    		    
	    }    	    		
	}
	
	////////////////获取平均缴费////////////////////////
	function getAverageOldAgePayBaseSuccess(response){
		var accountinStore=Ext.getCmp("list1").store;
  		var accountinData=new Array(accountinStore.data.length); 
        accountinStore.data.itemAt(row).set("aae180",response.data); 
        var aae180=response.data;
        var eae026=accountinStore.data.itemAt(row).get("eae026");
        var eac003=accountinStore.data.itemAt(row).get("eac003");
        computeOldAgePayBaseExponent(aae180,eae026,eac003,computeOldAgePayBaseExponentSuccess,failfun);		
	}
	////////////////////计算指数回调成功/////////////////////////
	function computeOldAgePayBaseExponentSuccess(response){
		var accountinStore=Ext.getCmp("list1").store;
  		var accountinData=new Array(accountinStore.data.length);  
        accountinStore.data.itemAt(row).set("eic004",response.data.oldAgePayBaseExponentPara.eic004); 
	}
	//////////////////////获取省平均缴费基数回调成功////////////////////////////////
	function getProvinceAveragePayBaseSuccess(response){
		var accountinStore=Ext.getCmp("list1").store;
  		var accountinData=new Array(accountinStore.data.length);  
        accountinStore.data.itemAt(row).set("eae026",response.data); 				
	}
	
	////////////////获取补缴历年的平均缴费////////////////////////
	function getAverageOldAgePayBaseSuccess2(response){
		var accountinStore=Ext.getCmp("accountin2").store;
  		var accountinData=new Array(accountinStore.data.length); 
        accountinStore.data.itemAt(row).set("aae180",response.data); 
        var aae180=response.data;
        var eae026=accountinStore.data.itemAt(row).get("eae026");
        var eac003=accountinStore.data.itemAt(row).get("eac003");
        computeOldAgePayBaseExponent(aae180,eae026,eac003,computeOldAgePayBaseExponentSuccess2,failfun);		
	}
	////////////////////获取补缴历年的计算指数回调成功/////////////////////////
	function computeOldAgePayBaseExponentSuccess2(response){
		var accountinStore=Ext.getCmp("accountin2").store;
  		var accountinData=new Array(accountinStore.data.length);  
        accountinStore.data.itemAt(row).set("eic004",response.data.oldAgePayBaseExponentPara.eic004); 
	}
	//////////////////////获取补缴历年的省平均缴费基数回调成功////////////////////////////////
	function getProvinceAveragePayBaseSuccess2(response){
		var accountinStore=Ext.getCmp("accountin2").store;
  		var accountinData=new Array(accountinStore.data.length);  
        accountinStore.data.itemAt(row).set("eae026",response.data); 				
	}
		
	/////////////////////////////////////////////////
	function failfun(response){
		odin.showErrorMessage(response);
	}	
	
	////////////////////清屏//////////////////////////////
	function clear(){
		odin.reset();
	}
	
	function query(){}
  
    
	function gridEdit(value, params, record, rowIndex, colIndex, ds){
		if(value == null || value == ""){
			
			return "<div style='background-color: rgb(180, 200, 220);'>请编辑</div>";
		}else{
			//return "<div style='background-color: rgb(0, 0, 0);'>"+value+"</div>";    			
			return value;
		}
	}	   
	//打印联系函
    function inprint()
    {
    	var aac001=document.all.aac001.value;
    	if(aac001==null||aac001==''){
    		alert("请选择人员");
    		return false;
    	}
    	var aac077=document.all.aac077.value;
    	if(aac077==null||aac077==''){
    		alert("请输入对方社保机构名称");
    		return false;
    	}
    	var aae013=document.all.aae013.value;
    	if(aae013==null||aae013==''||aae013.replace(/[ ]/g,"")==''){
    		aae013="0";
    	}
    	var dto={};
    	dto.aac076=document.all.aac076.value;
    	dto.aac077=aac077;
    	dto.aac078=document.all.aac078.value;
    	dto.aac079=document.all.aac079.value;
    	dto.aae004=document.all.aae004.value;
    	dto.aac080=document.all.aac080.value;
    	dto.eac071=document.all.eac071.value;
    	dto.eac073=document.all.eac073.value;
//    	alert(1);
    	saveSIInfo(dto,saveSIInfoSuess,saveSIInfoFail);
//    	alert(2);
    	odin.billPrint("JX04210006",''," aac001 "+aac001+" aac077 "+aac077+" aae011 "+aae011+" aae013 "+aae013,'true');
    }
    function saveSIInfoSuess(){
    	
    }
    function saveSIInfoFail(){
    	
    }
    //打印申请函
    function inprint2()
    {
    	var aac001=document.all.aac001.value;
    	if(aac001==null||aac001==''){
    		alert("请选择人员");
    		return false;
    	}
    	odin.billPrint("JX04210007",''," aac001 "+aac001,'true');
    }
    	//打印临帐人员联系函
    function inprint3()
    {
    	var aac001=document.all.aac001.value;
    	if(aac001==null||aac001==''){
    		alert("请选择人员");
    		return false;
    	}
    	var aac077=document.all.aac077.value;
    	if(aac077==null||aac077==''){
    		alert("请输入对方社保机构名称");
    		return false;
    	}
    	var aae013=document.all.aae013.value;
    	if(aae013==null||aae013==''||aae013.replace(/[ ]/g,"")==''){
    		aae013="0";
    	}
    	odin.billPrint("JX04210011",''," aac001 "+aac001+" aac077 "+aac077+" aae011 "+aae011+" aae013 "+aae013,'true');
    }
    //打印临帐人员申请函
    function inprint4()
    {
    	var aac001=document.all.aac001.value;
    	if(aac001==null||aac001==''){
    		alert("请选择人员");
    		return false;
    	}
    	odin.billPrint("JX04210010",''," aac001 "+aac001,'true');
    }
    //打印临帐人员通知书
    function inprint5()
    {
    	var aac001=document.all.aac001.value;
    	if(aac001==null||aac001==''){
    		alert("请选择人员");
    		return false;
    	}
    	var aae013=document.all.aae013.value;
    	if(aae013==null||aae013==''||aae013.replace(/[ ]/g,"")==''){
    		aae013="0";
    	}
    	odin.billPrint("JX04210009",''," aac001 "+aac001+" aae011 "+aae011+" aae013 "+aae013,'true');
    }
    
    function computeEnter(){
    	var enterA10=document.all.enterA10.value;
    	var enterA11=document.all.enterA11.value;
    	var enterA3=document.all.enterA3.value;
    	if(enterA10!=''&&enterA11!=''&&enterA3!=''&&IsNumeric(enterA10)==true&&IsNumeric(enterA11)==true&&IsNumeric(enterA3)==true){
	    	document.all.enterA10.value=parseFloat(enterA10);
	    	document.all.enterA11.value=parseFloat(enterA11);
	    	document.all.enterA3.value=parseFloat(enterA3);
	    	document.all.lastyearmoney.value=parseFloat(enterA10)+parseFloat(enterA11);
	    	document.all.thisyearmoney.value=parseFloat(enterA3);
	    	document.all.aae261.value=parseFloat(enterA10);
    	}else{
    		alert("请输入数字!");
    		if(enterA10==''||IsNumeric(enterA10)==false){
    			document.all.enterA10.value=0;
    		}
    		if(enterA11==''||IsNumeric(enterA11)==false){
    			document.all.enterA11.value=0;
    		}
    		if(enterA3==''||IsNumeric(enterA3)==false){
    			document.all.enterA3.value=0;
    		}
    	}
    	computeAccount();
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
    	if(response.data.aac076!=""){
    		document.all.aac076.value=response.data.aac076;
    	}else{
//    		document.all.aac076.value="";
    	}
    	if(response.data.aac077!=""){
    		document.all.aac077.value=response.data.aac077;
    	}else{
//    		document.all.aac077.value="";
    	}
//    	if(response.data.aac079!=""){
//    		document.all.aac079.value=response.data.aac079;
//    	}else{
//    		document.all.aac079.value="";
//    	}
    	if(response.data.aae004!=""){
    		document.all.aae004.value=response.data.aae004;
    	}else{
//    		document.all.aae004.value="";
    	}
    }
    
    function computeAae080(){

    	var aae080=document.all.aae080_temp.value;
    	document.all.aae080.value=aae080;
    	/*
    	var gridItemStore=Ext.getCmp("list1").store;
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list1').store.data.itemAt(i).set('aae079',aae080);
			}*/

    }
//function checklength(e){
//	var grid = e.grid;
//    var value = e.value;
//    var row = e.row;
//    var column = e.column;
//    var columnData = grid.store.getAt(column);
//    var rowData=grid.store.getAt(row);
//    var aaa027=rowData.get("aaa027");
//    if(aaa027.toString().length>6){
//    	alert("统筹区编码的长度不能大于6位");
//    	rowData.set("aaa027",'');
//    }
//}
    
     

