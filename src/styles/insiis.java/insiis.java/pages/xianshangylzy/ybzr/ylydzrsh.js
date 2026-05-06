/**
 * 医保基金的异地转入
 * @author 周兆巍
 */
    /////////校验人员是否做过医保的异地转入并根据人员ID从人员减少事件中获取变动日期和变更原因//////
    var aac001;
       function checkPersonTransinState(response){
        aac001=response.aac001;
        var aac003=response.aac003;
   		document.all.aac003.value=aac003;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=response.eac001;
  		if(aac001!=""){
  			checkPerson(aac001,checkPersonSuccess,null);
  		}
    }
    
    function getD12(){
       var aaz308_7106=document.all.aaz308_7106.value;
       if(aaz308_7106!="null"){
          getzyd12(aaz308_7106,succfun7106,null,null,null);
       }
       
    }
    
    function succfun7106(response){
    	document.getElementById("urlaaa").href = response.data[0].bke554;
    	document.all.b1dz.value = response.data[0].bke554;
    	document.getElementById("urlbbb").href = response.data[1].bke554;
    	document.all.b2dz.value = response.data[1].bke554;
    	
    }
    
    //判断是否转入过
    function checkPersonSuccess(response){
    	if(!response.data){
    		odin.confirm("已有转入记录，是否继续？",check10);
    	}else{
    					checkPersonIsMedicalTransferOrNot(aac001,checkPersonIsMedicalTransferOrNotSuccess,failfun);			
    	}
    }
    
    
    function check10(btn){
    	if(btn!="ok"){
			odin.reset();
		   	return false;
		}else{
			checkPersonIsMedicalTransferOrNot(aac001,checkPersonIsMedicalTransferOrNotSuccess,failfun);			
		}
    }
    
    /////////////////校验人员是否做过医保的异地转入成功/////////////////
    function checkPersonIsMedicalTransferOrNotSuccess(response){
        if(response.data==true){
           odin.alert("该人员已经做过医保的转入！");
           odin.reset();
           return false;
        }else{
        	/**
        	 * 根据人员ID从人员减少事件中获取变动日期和变更原因
        	 */
        	checkPersonMedicalInsureState(aac001,checkPersonMedicalInsureStateSuccess,checkPersonMedicalInsureStateFail);
        } 	
    }
    
    ///////////////////回调失败///////////////////////////////
    function failfun(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
    /////////////////////获取变动日期和变更原因回调成功//////////////////////////////
    function checkPersonMedicalInsureStateSuccess(response){
    	 var aaz159=response.data;
        document.all.aaz159.value=response.data;
    	var aac003=document.all.aac003.value;
        var record=window.showModalDialog(contextPath+"/pages/accoutmgmt/medtransinapply/FundTransInDetail.jsp",aac003,"help:no;status:no;dialogWidth:44;dialogHeight:32");
	    var ead137=null;
	    if(record==null){
	    	ead137="";
	    }else{
	        ead137=record[0];
            document.all.akc111.value=record[1];    	
	    }
	    if(ead137!=null&&ead137!=""){
             document.all.ead137.value=ead137;
	    }else{
	   	  //   alert('做医保基金转入前一定要选择财务转入记录！');
	   	       odin.confirm("没有财务转入记录，是否继续？",check4);
	    }
//        var aaz159=response.data;
//        document.all.aaz159.value=response.data;
//        getMedTransinApplyReason(aac001,aaz159,getMedTransinApplyReasonSuccess,getMedTransinApplyReasonFail);
    }
    
     function check4(btn){
		if(btn=="ok"){
			
		}else{
			odin.reset();
		   	return false;
		}
     }
    
    
   
    
    function checkPersonMedicalInsureStateFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }
    ///////////////////获取人员的变动原因//////////////////////// 
    function getMedTransinApplyReasonSuccess(response){
       // odin.setSelectValue("aae160",response.data.medTransinApplyPara.aae160);//变动原因
        if(response.data.medTransinApplyPara.aae200!=null&&response.data.medTransinApplyPara.aae200!=""){
        	document.all.aae200.value=response.data.medTransinApplyPara.aae200;//视同缴费月数
        }
        if(response.data.medTransinApplyPara.aae201!=null&&response.data.medTransinApplyPara.aae201!=""){
        	document.all.aae201.value=response.data.medTransinApplyPara.aae201;//实际缴费月数
        }
    }   
    function getMedTransinApplyReasonFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }  
    ///////////////////校验数据的有效性///////////////////////// 
    function check(){
        var aac078=document.all.aac078.value;//对方银行帐号
        var aae200=document.all.aae200.value;//视同缴费月数
        var aae201=document.all.aae201.value;//实际缴费月数
        var akc111=document.all.akc111.value;//医疗基金总额
        var aac079=document.all.aac079.value;//对方邮编
        if(aac078!=""){
		    if(IsNumeric(aac078)==false)
			{
			  alert("银行行号必须输入数字！");
			  document.all.aac078.value="";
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
        if(akc111!=""){
		    if(IsNumeric(akc111)==false)
			{
			  alert("医疗基金总额必须输入数字！");
			  document.all.akc111.value="";
			  return false;
			}            
        }     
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
    /////////////////直接办结操作///////////////////////
    function zjsave(){	     
		 document.all.zhij.value='1';
		 save();

    }

      /////////////////保存异地转入基金操作///////////////////////
    function save(){	     
		 if(check()==false){
		   return false;
		 }
		 
		 odin.ext.getCmp('accountin').stopEditing(); 
		 odin.getGridJsonData("accountin"); 
		 
//		 var ead137=document.all.ead137.value;
//		 if(ead137==null||ead137==""){
//		 	alert('财务异地转入基金事件明细ID为空,请确认财务操作是否正确！');
//		 	return false;
//		 }
         odin.submit(document.XMedTransinApplyForm,saveSuccess,saveFail);
    }
    function saveSuccess(response)
    {	
    	if(response.data=="本地已存在相同金额的转入记录"){
    		alert(response.data); 
    	}
  		odin.alert('保存成功',doOther); 
  				
    }
    function doOther(btn)
    {
        odin.reset();
    }
    function saveFail(response){
        odin.showErrorMessage(response);
    }
    //////////////////时间的输入法控制/////////////////////
    function doChangeDate(){
	 	var date=document.all.aae033.value;
		var date1=date.toString().substring(0,6);
		if(date1>SysParam.opym){
			alert("缴费截至时间不能大于业务期");
			document.all.aae033.value=SysParam.opym;
		}
    }
    function doChange80(){
	 	var date=document.all.aae080.value;
		var date1=date.toString().substring(0,6);
		if(date1>SysParam.opym){
			alert("缴费截至时间不能大于业务期");
			document.all.aae033.value=SysParam.opym;    	
  	 }
    }
    ////////////////////清屏////////////////////////////
    function clear(){
    	odin.reset();
    }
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
    	var eac073=document.all.eac073.value;
    	var aac080=document.all.aac080.value;
    	var aac078=document.all.aac078.value;
    	var aac079=document.all.aac079.value;
    	
    	var dto={};
    	dto.aac076=document.all.aac076.value;
    	dto.aac077=aac077;
    	dto.aac078=aac078;
    	dto.aac079=aac079;
    	dto.aae004=document.all.aae004.value;
    	dto.aac080=aac080;
    	dto.eac071=document.all.eac071.value;
    	dto.eac073=eac073;
//    	alert(1);
    	saveSIInfo(dto,saveSIInfoSuess,saveSIInfoFail);
    	odin.billPrint("JX0101001A",''," aac001 "+aac001+" aac077 "+aac077,'true');
    }
    function saveSIInfoSuess(){
    	
    }
    function saveSIInfoFail(){
    	
    }
     function outprint()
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
    	odin.billPrint("JX0101001B",''," aac001 "+aac001,'true');
    }
    function query(){
    var aga001=document.all.aga001.value;
    if(aga001!="null"){
         get2zyd01(aga001,succfunxx,null,null,null);
       }
    
    }
    
    function succfunxx(response){
        document.all.aaz308_7106.value=response.data[0].aaz308;
    	document.all.aac077.value = response.data[0].aab301;
    	document.all.aae033.value=response.data[0].aae031;
    	document.all.aae201.value=response.data[0].bac213;    	
    	document.all.aae080.value=response.data[0].sysdate;    	
    	document.all.akc111.value=response.data[0].akc336; 
    	var aac001q=document.all.aac001.value;
    	if(aac001q!="null"&&aac001q!=""){
    	aac001=aac001q;
    	}else{
    	
    	aac001=response.data[0].aac001;
    	document.all.aac001.value=aac001;
    	}
    	document.all.aac003.value=response.data[0].aac003;
    	    getD12();
    	    getg();
    	    getaae021();
    	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
    	  //  checkPersonTransinState(document.all.aac001.value);
    	    
    	
    	//document.getElementById("urlbbb").href = response.data[1].bke554;
    	//document.all.b2dz.value = response.data[1].bke554;
    	
    }
    function getaae021(){
    var aaz308_7106=document.all.aaz308_7106.value;
    var aac001=document.all.aac001.value;
       if(aaz308_7106!="null"){
          getzyd01(aaz308_7106,aac001,succfund01,null,null,null);
       }
    }
    
    function succfund01(response){
     document.all.aae201.value=response.data;
    }
    
    function getg(){
    var aaz308_7106=document.all.aaz308_7106.value;
    getgrid(aaz308_7106,gridsuccfun,null,null,null);
    }
    
    function gridsuccfun(response){
    if(response.data==null||response.data=="null"){
		var gridaccountin=Ext.getCmp("accountin").store;
		 gridaccountin.removeAll(); 
	}else{
	   var gridaccountin=Ext.getCmp("accountin").store;

  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
			ab02Data[i]=new Ext.data.Record({});
			ab02Data[i].data.aaa027=response.data[i].aab301;
			ab02Data[i].data.aae041=response.data[i].aae030;
			ab02Data[i].data.aae042=response.data[i].aae031;
		
  		}  	
  		gridaccountin.removeAll();
  		gridaccountin.add(ab02Data);  	
	}
    
    }
    
    function compute(){}
    
     function doAddAccount(){
    	odin.addGridRowData('accountin',{aaa027:'',aae041:'',aae042:''});  
    	canSave=false; 
    } 

    /////////////////////减少一行工资档案////////////////////////////////////////
    function doCancelAccount(){
    	var grid=Ext.getCmp('accountin').store;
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
	    	var grid=Ext.getCmp('accountin').store;
			var records = grid.data.length;
			var count = records;
			grid.remove(grid.data.itemAt(count-1));	
		}         
	}
    
       function gridEdit(value, params, record, rowIndex, colIndex, ds){
		if(value == null || value == ""){
			
			return "<div style='background-color: rgb(180, 200, 220);'>请编辑</div>";
		}else{
			//return "<div style='background-color: rgb(0, 0, 0);'>"+value+"</div>";    			
			return value;
		}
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
    	if(response.data.aae004!=""){
    		document.all.aae004.value=response.data.aae004;
    	}else{
//    		document.all.aae004.value="";
    	}
    }
    

