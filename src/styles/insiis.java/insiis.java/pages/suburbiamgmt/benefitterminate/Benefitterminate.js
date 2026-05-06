	 
	var canSave = false;  
	 var aac001;
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		
		 aac001 = document.all.aac001.value;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);
		findOther(aac001, findOtherSucc, null);	
	}
	
	function findOtherSucc(response){
		if(response!=null || response!=""){
			for(var i=0;i<response.data.length;i++){
	  			alert("该人员还有"+response.data[i]+"待遇正常享受！");
	  			
	  		}
		}
	}
	
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function loadBasicMessageSucc(response){
			
		 if(response.data.aa==1){
		 	if(!confirm("该人员在本业务期有一次性支付项目,请慎重做终止"+"\n"+"继续操作点 “确定”")){
	      		odin.reset();
	      		return;
			 }
		 }
		 if(response.data.bb==1){
		 	if(!confirm("该人员为正常缴费人员,请慎重做终止"+"\n"+"继续操作点 “确定”")){
	      		odin.reset();
	      		return;
			 }
		 }
	
			document.all.aaz001.value=response.data.aaz001;
			document.all.aaz159.value=response.data.aaz159;
			document.all.aic162.value=response.data.aic162;
			document.all.eae007.value=response.data.eae007;
			document.all.eac061.value=response.data.eac061;
			odin.setSelectValue("aab301",response.data.aab301);
			odin.setSelectValue("eab009",response.data.eab009);
			odin.setSelectValue("eab030",response.data.eab030);
			odin.setSelectValue("aac013",response.data.aac013);
			
		//取历史发放信息
		
    	var querySQL="select t.eaz047,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010 from ac82 t where t.aac001="+aac001+" and t.eae003 in ('12','13','15') order by t.aae002 desc";
								
		var params = {};
    		params.querySQL = querySQL;
    		params.sqlType = "SQL";
    		odin.loadPageGridWithQueryParams('grid3', params);
    		
			
	}
	
	
	function save(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
		odin.submit(OldBenefitterminateForm,doSuccess,null);
	}	
	
	
	function doSuccess(response){
  		alert("终止操作成功！");
  		odin.reset();
  	}
  	
	   function doReset(){
    	odin.reset();
    }
    
	 function eac061Change(){
    	var eac061 = document.all.eac061.value;
    	if(eac061.length != 6){
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.eac061.value = "";
    		return;
    	}
    	if(eac061 > Date.addMonthYM(SysParam.pjym,1)){
    		alert("终止年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
    		document.all.eac061.value = "";
    		return;
    	}
    	canSave = false;
    }
    
	 function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}
	 function doDbClick(grid,rowIndex,event){
    	var ds=grid.store.data;
		var eaz047=ds.itemAt(rowIndex).get("eaz047");
		var aac001=document.all.aac001.value;
		window.showModalDialog(contextPath+"/pages/suburbiamgmt/allaroundquery/HistoryPayInfo.jsp?eaz047="+eaz047+"&aac001="+aac001,null,"help:no;status:no;dialogWidth:49;dialogHeight:31");     
	}
    
	
	
	
	
	
	

