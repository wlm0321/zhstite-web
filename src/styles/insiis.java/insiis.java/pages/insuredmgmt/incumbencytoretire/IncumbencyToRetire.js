/**
 * 在职转退休模块
 * @author 周兆巍
 *
 */
 
    //////////////////桌面清屏/////////////////
	function clear()
	{
       	odin.reset();	
	}
	
	//////////////////查找人员的险种信息/////////////////////
	var aac001;
	function findPersonInsureInfo(response)
	{    
        aac001=response.aac001;
    	document.all.eac001.value=response.eac001;
    	document.all.aac003.value=response.aac003;
    	if(aac001!=""){ 
    		checkRetirePersonIsJoinTownInsure(aac001,checkRetirePersonIsJoinTownInsureSuccess,failfun,true,true);	
    	    document.all.aac001.value=aac001;
    	}
	}
	///////////////////校验是否为200008自谋职业者/////////////////////////////////////
	function checkRetirePersonIsJoinTownInsureSuccess(response){
		if(response.data=="nothing"||response.data=="nomarker"){
			checkPersonStateIsRetireOrNot(aac001,checkPersonStateIsRetireOrNotSuccess,failfun);//根据人员ID校验人员是否是在职参保人员，是否可以做在职转退休业务   	 
		}else if(response.data=="marker"){
			odin.confirm("该人员是200008自谋职业者,但没参加城镇职工补助,是否手工参保该险种?",doOther3);
		}
	}
	function  doOther3(btn){
    	if(btn=="ok"){
  		    setRetirePersonTownInsure(aac001,"marker",setRetirePersonTownInsureSuccess,failfun,true,true);
    	}
    }
    function doOther4(){
    	odin.reset();
    }
    //////////////////////手工插入险种回调成功/////////////////////////////
    function setRetirePersonTownInsureSuccess(response){
    	odin.alert("手工插入城镇职工补助成功,刷新后请再输入社保编码!",doOther4);
    }
	////////////////////校验人员在职参保人员，是否可以做在职转退休回调成功//////////////////////////////
	function checkPersonStateIsRetireOrNotSuccess(response){
		if(response.data==true){
			getPersonInsureInfo(aac001,findPersonInsureInfoSuccess,findPersonInsureInfoFail);
		}
	}
	
	function findPersonInsureInfoSuccess(response){
  		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  			ab02Data[i].data.aae030=response.data[i].aae030;
            ab02Data[i].data.aae180=response.data[i].aae180;
            ab02Data[i].data.aaz157=response.data[i].aaz157;
            ab02Data[i].data.aab033=response.data[i].aab033;
  			ab02Data[i].data.aae044=response.data[i].aae044; 
  			ab02Data[i].data.aaz001=response.data[i].aaz001;			
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
  		var aac001=document.all.aac001.value;
  		getEab001KeyAndValue(aac001,findEab001KeyAndValueSuccess,getEab001KeyAndValueFail);	  
  	      
	}
	////////////////中断状态显示异常信息/////////////////////////
    function getEab001KeyAndValueFail(response){
    	odin.confirm("人员已经中断,是否继续操作",doOther);
    }
    function doOther(){
    	getTerminateEab001KeyAndValue(aac001,findEab001KeyAndValueSuccess2,null,true,true);
    	getCollectArrearage(aac001,openInsureCollect,null); 
    }
    ////////////////获取人员参保信息失败/////////////////////////
    function findPersonInsureInfoFail(response){
        odin.showErrorMessage(response);
    }
	function findEab001KeyAndValueSuccess(response){
	   odin.reSetSelectData('eab001',response.data); 
	   //alert(odin.encode(response.data));
	   odin.setSelectValue('eab001',response.data[0].value);
	   var aac001=document.all.aac001.value;
	   var eab001=response.data[0].value;
	   if(aac001!=""&&eab001!=""){
    	    getPersonnelInsuranceInfoByAaz001(aac001,eab001,getPersonnelInsuranceInfoByAaz001Success,failfun);
       } 
       getCollectArrearage(aac001,openInsureCollect,null);    
	}
	var terminateFlag=false;
	function findEab001KeyAndValueSuccess2(response){
	   odin.reSetSelectData('eab001',response.data); 
	   //alert(odin.encode(response.data));
	   odin.setSelectValue('eab001',response.data[0].value);
	   var aac001=document.all.aac001.value;
	   var eab001=response.data[0].value;
	   if(aac001!=""&&eab001!=""){
	   	    terminateFlag=true;
    	    getPersonnelTerminateInsuranceInfoByAaz001(aac001,eab001,getPersonnelInsuranceInfoByAaz001Success,null,true,true);
       }  		
	}
	//////////////////////获取变动类型成功/////////////////////////////
//	function getPersonChangeStateSuccess(response){
//		odin.setSelectValue("aac050",response.data)
//	}
	////////////////////获取欠费信息成功////////////////////////////
	function openInsureCollect(response){
		if(response.data!=null&&response.data.length>0){
		    document.all.qianfei.value=true;
			var rs=window.showModalDialog(contextPath+"/pages/common/OweConfirm.jsp",response.data,"help:no;status:no;dialogWidth:36;dialogHeight:26");
			if(!rs){
				odin.reset();
			}
			var aac001=document.all.aac001.value;
		    var aae035=document.all.aae035.value;
  	        getChargeNeedBackDetails(aac001,aae035,"0",getChargeNeedBackDetailsSuccess,null); 
		}	
    }
	////////////////////获取退费信息成功////////////////////////////
	function getChargeNeedBackDetailsSuccess(response){
		if(response.data!=null&&response.data.length>0){
			var rs=window.showModalDialog(contextPath+"/pages/insuredmgmt/terminatereg/TerminateReg_BackCharge.jsp",response,"help:no;status:no;dialogWidth:50;dialogHeight:28");
		}		
	}
	/////////////////////获取退费信息成功2//////////////////////////
	function getChargeNeedBackDetailsSuccess2(response){
//		if(response.data!=null&&response.data.length>0){
//			var rs=window.showModalDialog(contextPath+"/pages/insuredmgmt/terminatereg/TerminateReg_BackCharge.jsp",response,"help:no;status:no;dialogWidth:50;dialogHeight:28");
//		    if(!rs){
//		    	odin.confirm("保存成功,是否转入企业养老待遇核定？",doOther2,"提示"); 
//		    }
//		}
		
		if(response.data==null){
			return;
		}
  		var collectStore=Ext.getCmp("grid3").store;
  		var collectData=new Array(response.data.length);
  		collectStore.removeAll();
  		for(var i=0;i<response.data.length;i++){
  			collectData[i]=new Ext.data.Record({});
  			collectData[i].data.year=response.data[i].year;
            collectData[i].data.aae140=response.data[i].aae140;	
            collectData[i].data.aae002=response.data[i].aae002;
            collectData[i].data.aae003=response.data[i].aae003;
            collectData[i].data.aae180=response.data[i].aae180;
            collectData[i].data.eac003=response.data[i].eac003;	
            collectData[i].data.aae058=response.data[i].aae058;	  
            collectData[i].data.aae020=response.data[i].aae020;	
            collectData[i].data.aae022=response.data[i].aae022;
            collectData[i].data.aae021=response.data[i].aae021;	 	
            collectData[i].data.aae023=response.data[i].aae023;	
            collectData[i].data.eac002=response.data[i].eac002;
            collectData[i].data.aae078=response.data[i].aae078;	
            collectData[i].data.aae079=odin.Ajax.formatDateTime(response.data[i].aae079);
  		} 
  		collectStore.removeAll();
  		collectStore.add(collectData); 
  		onChangeFunkBack(); 		
	}
	///////////////////查找相应单位下委托的关系/////////////////////
	function getAae044(){
	  var aac001=document.all.aac001.value;
	  var eab001=document.all.eab001_combo.value;
	  if(aac001!=""&&eab001!=""&&terminateFlag==false){
    	    getPersonnelInsuranceInfoByAaz001(aac001,eab001,getPersonnelInsuranceInfoByAaz001Success,failfun);
      }  
      if(aac001!=""&&eab001!=""&&terminateFlag==true){
    	    getPersonnelTerminateInsuranceInfoByAaz001(aac001,eab001,getPersonnelInsuranceInfoByAaz001Success,null,true,true);
      }  
	}
	var aaz001;
	function getPersonnelInsuranceInfoByAaz001Success(response){
  		var ab02Store=Ext.getCmp("ab02").store;
  		ab02Store.removeAll();
  		var ab02Data=new Array();
  		if (response.data!="") { 
	  		document.all.aae044.value=response.data[0].aae044;
	  		aaz001=response.data[0].aaz001;
	  		for(var i=0;i<response.data.length;i++){
	  			if(response.data[i].aae140!='12'&&response.data[i].aae140!='13'&&response.data[i].aae140!='14'){
		  			ab02Data[i]=new Ext.data.Record({});
		  			ab02Data[i].data.check=true;
		  			ab02Data[i].data.aae140=response.data[i].aae140;
		  			ab02Data[i].data.aaz289=response.data[i].aaz289;
		  			ab02Data[i].data.aae030=response.data[i].aae030;
		            ab02Data[i].data.aae180=response.data[i].aae180;
		            ab02Data[i].data.aaz157=response.data[i].aaz157;
		            ab02Data[i].data.aab033=response.data[i].aab033;
		  			ab02Data[i].data.aae044=response.data[i].aae044; 
		  			ab02Data[i].data.aaz001=response.data[i].aaz001;	
	  			}		
	  		} 
	  		ab02Store.removeAll();
	  		ab02Store.add(ab02Data);
  		}	  
	}
	//////////////////////保存人员减少业务/////////////////////////
  	function save()
  	{    
  	    document.all.aaz001.value=aaz001;
  	    var eab001=document.all.eab001.value;
  	    var aae035=document.all.aae035.value;
  	    if(document.all.aac001.value==""){
  	    	alert("请输入人员信息，再点保存");
  	    	return false;
  	    }
  	    odin.ext.getCmp('ab02').stopEditing(); 
      	odin.getGridJsonData("ab02");   
  	    var aae140_10=null;//企业养老
  	    var aae140_11=null;//机关养老
  	    var aae140_20=null;//基本医疗
        var aae140_21=null;//大病
        var aae140_22=null;//公务员补助
        var aae140_23=null;//城填职工补助	
        var aaz157_20=null;	
        var aaz157_21=null;	
        var aaz157_22=null;	
        var aaz157_23=null;	
   		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(ab02Store.data.length);
  		if(ab02Store.data.length==0){
  			alert("没有减少的险种，请不要点击保存");
  			return false;
  		}
  	
  		for(var i=0;i<ab02Store.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			if(ab02Store.data.itemAt(i).get('check')==true&&ab02Store.data.itemAt(i).get('aae140')=="10"){
  			    aae140_10=null;
  			}else if(ab02Store.data.itemAt(i).get('check')!=true&&ab02Store.data.itemAt(i).get('aae140')=="10"){
  			    aae140_10=ab02Store.data.itemAt(i).get('aae140');		    
  			}
  			if(ab02Store.data.itemAt(i).get('check')==true&&ab02Store.data.itemAt(i).get('aae140')=="11"){
  			    aae140_11=null;
  			}else if(ab02Store.data.itemAt(i).get('check')!=true&&ab02Store.data.itemAt(i).get('aae140')=="11"){
  			    aae140_11=ab02Store.data.itemAt(i).get('aae140');		    
  			}  			
  			if(ab02Store.data.itemAt(i).get('check')==true&&ab02Store.data.itemAt(i).get('aae140')=="20"){
  			    aae140_20=null;
  			    aaz157_20=ab02Store.data.itemAt(i).get('aaz157');
  			}else if(ab02Store.data.itemAt(i).get('check')!=true&&ab02Store.data.itemAt(i).get('aae140')=="20"){
  			    aae140_20=ab02Store.data.itemAt(i).get('aae140');	
  			    aaz157_20=ab02Store.data.itemAt(i).get('aaz157');	    
  			}
  			if(ab02Store.data.itemAt(i).get('check')==true&&ab02Store.data.itemAt(i).get('aae140')=="21"){
  			    aae140_21=null;
  			    aaz157_21=ab02Store.data.itemAt(i).get('aaz157');
  			}else if(ab02Store.data.itemAt(i).get('check')!=true&&ab02Store.data.itemAt(i).get('aae140')=="21"){
  			    aae140_21=ab02Store.data.itemAt(i).get('aae140')
  			    aaz157_21=ab02Store.data.itemAt(i).get('aaz157');
  			}
  			if(ab02Store.data.itemAt(i).get('check')==true&&ab02Store.data.itemAt(i).get('aae140')=="22"){
  			    aae140_22=null;
  			    aaz157_22=ab02Store.data.itemAt(i).get('aaz157');
  			}else if(ab02Store.data.itemAt(i).get('check')!=true&&ab02Store.data.itemAt(i).get('aae140')=="22"){
  			    aae140_22=ab02Store.data.itemAt(i).get('aae140');
  			    aaz157_22=ab02Store.data.itemAt(i).get('aaz157');
  			}
  			if(ab02Store.data.itemAt(i).get('check')==true&&ab02Store.data.itemAt(i).get('aae140')=="23"){
  			    aae140_23=null;
  			    aaz157_23=ab02Store.data.itemAt(i).get('aaz157');
  			}else if(ab02Store.data.itemAt(i).get('check')!=true&&ab02Store.data.itemAt(i).get('aae140')=="23"){
  			    aae140_23=ab02Store.data.itemAt(i).get('aae140');
  			    aaz157_23=ab02Store.data.itemAt(i).get('aaz157');
  			}			 			
  		}
  		if(aae140_10!=null&&aae140_11!=null){
  			   alert("{企业养老}和{机关养老}不能同时参加!");
	           return;	
  		}
  		if(aae140_20==null&&(aaz157_20==null||aaz157_20=="")){//当基本医疗没参保的时候做增加
  	       if(aae140_21!=null){
	           alert("要参加{大病}必须先参保基本医疗保险!");
	           return;	
  		   } 
  	       if(aae140_22!=null){
	           alert("要参加{公务员补助}必须先参保基本医疗保险和大病!");
	           return;	
  		   } 
  		   if(aae140_23!=null){
	           alert("要参加{城填职工补助}必须先参保基本医疗保险和大病!");
	           return;	
  		   }   		   
	    }else if(aae140_20!=null&&(aaz157_20==null||aaz157_20=="")&&aae140_21==null){
		     alert("参保了基本医疗的同时必须同时参加大病!");
		     return;	 		    
	    }else if(aae140_20==null&&(aaz157_20!=null||aaz157_20!="")&&aae140_21==null&&aae140_22!=null&&aae140_23!=null){
		     alert("{公务员补助}必须和基本医疗大病一起减少!");
		     return; 
		}else if(aae140_20==null&&(aaz157_20!=null||aaz157_20!="")&&aae140_21==null&&aae140_22!=null&&aae140_23==null){
		     alert("{城填职工补助}必须和基本医疗大病一起减少!");
		     return; 
		}else if(aae140_20==null&&(aaz157_20!=null||aaz157_20!="")&&aae140_21==null&&aae140_22==null&&aae140_23!=null){
		     alert("{公务员补助}和{城填职工补助}不能同时参加,只能参加其中的一个!");
		     return; 
		}else if((aaz157_20!=null||aaz157_20!="")&&aae140_20==null){//当基本医疗已经参保的时候做减少
  	       if(aae140_21!=null){
	           alert("{大病}必须和基本医疗保险同时减少!");
	           return;	
  		   } 			
	    }else if(aae140_20!=null&&(aaz157_20!=null||aaz157_20!="")&&aae140_21==null){
		     alert("要减少{大病}必须同时减少基本医疗!");
		     return;	 		    
	    }else if(aae140_20!=null&&(aaz157_20!=null||aaz157_20!="")&&aae140_21!=null&&aae140_22!=null&&aae140_23!=null){
		     alert("{公务员补助}和{城填职工补助}不能同时参加,只能参加其中的一个!");
		     return; 
		} 
		if(check==true){//退费时才校验
		    onChangeFunkBack();	
		}		         	
  	    checkRetirePersonAge(aac001,eab001,aae035,checkRetirePersonAgeSuccess,null,true,true);
    }
    function checkRetirePersonAgeSuccess(response){

    	if(response.data=="success"){
    	    //odin.submit(document.incumbencyToRetireForm_ins,saveSuccess,saveFail); 
    	    var aae035=document.all.aae035.value; 
    	    checkRetirePersonMedicalCollectTime(aac001,aae035,checkRetirePersonMedicalCollectTimeSuccess,checkRetirePersonMedicalCollectTimeSuccessFail,true,true);	   		
    	}
    	if(response.data=="1"){
    		odin.confirm("男性人员退休的年龄为60周岁,该人员未达到60周岁，是否继续保存",check1);
    	}
    	if(response.data=="2"){
    		odin.confirm("被征地女性退休的年龄为55周岁,该人员未达到55周岁，是否继续保存",check1);
    	} 
    	if(response.data=="3"){
    		odin.confirm("女性退休的年龄为50周岁,该人员未达到50周岁，是否继续保存",check1);
    	}      	  	
    }
    function check1(btn){
    	if(btn=="ok"){
    		var aae035=document.all.aae035.value;
    		checkRetirePersonMedicalCollectTime(aac001,aae035,checkRetirePersonMedicalCollectTimeSuccess,checkRetirePersonMedicalCollectTimeSuccessFail,true,true);	  
    	}else{
    		return false;
    	}
    }
    function check2(btn){
    	if(btn=="ok"){
    		odin.submit(document.incumbencyToRetireForm_ins,saveSuccess,saveFail);
    	}else{
    		return false;
    	}   	
    }
    function checkRetirePersonMedicalCollectTimeSuccess(response){
    	odin.submit(document.incumbencyToRetireForm_ins,saveSuccess,saveFail);
    }
    function checkRetirePersonMedicalCollectTimeSuccessFail(response){
        var mainMessage=response.mainMessage;
        if(mainMessage.substr(0,10)=="医保退休缴费年限不够"){
        	odin.confirm(mainMessage+"，是否继续保存",check2);
        }else{
	    	odin.showErrorMessage(response);
	    	return false;
        }   	
    }
    var aae140; 
    var res;
    function saveSuccess(response)
    {
    	res=response;	
    	if(res.data[2]!=null&&res.data[2]!='null'){
    		odin.confirm("保存成功，是否打印社保基金交款单",doOtherX,"提示");	
    	}else{
    		odin.alert("保存成功",doOther2);	
    	}
    }
    function doOtherX(btn)
    {   
    	if(btn=="ok"){
            if(res.data.length==2){
            	odin.billPrint("YW01010044","", "sno "+res.data[0]+" xz "+res.data[1], true);
            }
            if(res.data.length==3){
            	odin.billPrint("YW01010044","", "sno "+res.data[0]+" xz "+res.data[1], true);
            	odin.billPrint("YW01010050","", "sno "+res.data[0]+" xz "+res.data[2], true);
            } 		
    		odin.reset();
    	}else{
    	    odin.reset();
    	}
    } 
    function doOther2(btn){
//    	if(btn=="ok"){
//  			if(aae140=="10"){
//  				odin.loadPageInTab("4028c97d16a7e6d20116a7e9c13e0003","/pages/oldagemgmt/enterbenefitconfirm/OpenEnterBenefitConfirmAction.do?method=RTTRMT_CALC_CORP&&aac001="+aac001+"",true,""); 
//  			}   		
//    		if(aae140=="11"){
//    			odin.loadPageInTab("DF4CC6ED9C89C844216DF92C0951D515","/pages/oldagemgmt/enterbenefitconfirm/OpenEnterBenefitConfirmAction.do?method=RTTRMT_CALC_GOV&&aac001="+aac001+"",true,""); 
//    		}
//    	}
    	odin.reset();
    }
    	
    function saveFail(response){
	   odin.showErrorMessage(response);
	   return false;

    }
    
   //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
	   var aac050=document.all.aac050.value;
	   var aae160="";
	   var filter = "";
	   switch (aac050){
        case "21" : filter="aaa102>210 and aaa102<220";
        break; 
        case "22" : filter="aaa102>220 and aaa102<230";
        break;
        case "23" : filter="aaa102>230 and aaa102<240";
        break;
        case "24" : filter="aaa102>240 and aaa102<250";
        break;        
        default :   filter="aaa102>250 and aaa102<260";
        }  
	   odin.loadDataForSelectStore('aae160','AAE160',null,filter);
	   odin.setSelectValue("aae160",aae160);
	}
	///////////////////更改退费标记///////////////////////////////
	var num=1,check=false;
	function changeCheck(){
	   num++;
	   if(num%2==0){
	   	  check=true;
	   	  var aae035=document.all.aae035.value;
	      document.all.check.value=true;
	      getChargeNeedBackDetails(aac001,aae035,"0",getChargeNeedBackDetailsSuccess2,failfun); 
	      return;
	   }else{
	   	  check=false;
	   	  document.all.check.value=false;
	   }
	}
	//////////////////////更改选择框编辑的方式///////////////////////////////
	var number=1;
	function insrueDelete(){
	   number++;
	   if(number%2==0){
	       var grid = Ext.getCmp("ab02");
	   	   grid.colModel.setRenderer(1,function(value, params, record,rowIndex,colIndex,ds)
	   	   {var rtn = '';rtn += '<div class="x-grid-editor">';
	   	   rtn += '<div class="x-form-check-wrap">';
	   	   if(value==true)
	   	   {rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\")'" +
	   	   		" checked />";}
	   	   else{rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\")' " +
	   	   		"/>";rtn += '</div></div>';}
	   	   		odin.checkboxds = ds;return rtn;
	       });
	       odin.getGridJsonData("ab02");
	       var ab02Data=document.all.ab02Data.value;
	       odin.setGridJsonData('ab02','ab02Data');
	   }else{
	   	   var grid = Ext.getCmp("ab02");
	   	   grid.colModel.setRenderer(1,function(value, params, record,rowIndex,colIndex,ds)
	   	   {var rtn = '';rtn += '<div class="x-grid-editor">';
	   	   rtn += '<div class="x-form-check-wrap">';
	   	   if(value==true)
	   	   {rtn += "<input type='checkbox' alowCheck='false' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\")'" +
	   	   		" checked />";}
	   	   else{rtn += "<input type='checkbox' alowCheck='false' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\")' " +
	   	   		"/>";rtn += '</div></div>';}
	   	   		odin.checkboxds = ds;return rtn;
	       });
	       odin.getGridJsonData("ab02");
	       var ab02Data=document.all.ab02Data.value;	       	
	       odin.setGridJsonData('ab02','ab02Data');   	
	   }
		
	}
	
	///////////////变动时间付初值//////////////////////
	function insertAae035(){
       var aae035=SysParam.sysdate;
       document.all.aae035.value=aae035.format('Y-m-d');
    }
    ///////////////////变动时间格式的控制///////////////////////
    function changeAae035(obj){
       var aae035=document.all.aae035.value;
       
       if(doChangeDate(obj,aae035)==false){
           document.all.aae035.value="";
       }
       var check=document.all.check.value;
       if(check=="true"){
	       if(aae035.indexOf("-")==-1){
	       		aae035=aae035.substr(0,4)+"-"+aae035.substr(4,2)+"-"+aae035.substr(6,2);
	       }
       	   getChargeNeedBackDetails(aac001,aae035,"0",getChargeNeedBackDetailsSuccess2,failfun); 
       }       
    }    
    //////////////对时间格式的控制///////////////////
    function doChangeDate(obj,time){
       var date=new Date();
       var year=date.getYear();
       var month=date.getMonth()+1;
       var day=date.getDate();
       if(month<10){
          month="0"+month;
       }
       if(day<10){
          day="0"+day;
       }
       if(time.length<8){
          alert("参保时间格式不对，手动输时正确的格式为『19841028』！");       
          return false;
       }      
	   if(obj.value.indexOf("-")==-1){
			date = Date.parseDate(obj.value,'Ymd');
	   }else{
			date = Date.parseDate(obj.value,'Y-m-d');
	   }
	   obj.value = date.format('Y-m-d');
		
    }   
    ////////////////////回调失败//////////////////////////
    function failfun(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    	return false;
    }
    
    function onChangeFunkBack(){
    	var grid2Store=Ext.getCmp("ab02").store;
		var collectStore=Ext.getCmp("grid3").store;
		var ab02Data=new Array();
		var collectData = new Array();
		var k=0;
		for(var i=0;i<grid2Store.data.length;i++){
			if(grid2Store.data.itemAt(i).get('check')==true){
				ab02Data[i]=grid2Store.data.itemAt(i).get('aae140');
			}
			for(var j=0;j<collectStore.data.length;j++){
				if(ab02Data[i]==collectStore.data.itemAt(j).get('aae140')){
		  			collectData[k]=new Ext.data.Record({});
		  			collectData[k].data.year=collectStore.data.itemAt(j).get('year');
		            collectData[k].data.aae140=collectStore.data.itemAt(j).get('aae140');
		            collectData[k].data.aae002=collectStore.data.itemAt(j).get('aae002');
		            collectData[k].data.aae003=collectStore.data.itemAt(j).get('aae003');
		            collectData[k].data.aae180=collectStore.data.itemAt(j).get('aae180');
		            collectData[k].data.eac003=collectStore.data.itemAt(j).get('eac003');	
		            collectData[k].data.aae058=collectStore.data.itemAt(j).get('aae058');	  
		            collectData[k].data.aae020=collectStore.data.itemAt(j).get('aae020');	
		            collectData[k].data.aae022=collectStore.data.itemAt(j).get('aae022');
		            collectData[k].data.aae021=collectStore.data.itemAt(j).get('aae021');	 	
		            collectData[k].data.aae023=collectStore.data.itemAt(j).get('aae023');	
		            collectData[k].data.eac002=collectStore.data.itemAt(j).get('eac002');
		            collectData[k].data.aae078=collectStore.data.itemAt(j).get('aae078');	
		            collectData[k].data.aae079=collectStore.data.itemAt(j).get('aae079');	
		            k++;				
				}
			}
		}
  		collectStore.removeAll();
  		collectStore.add(collectData);    	
    }    
    
    function query(){} 
    function compute(){}

