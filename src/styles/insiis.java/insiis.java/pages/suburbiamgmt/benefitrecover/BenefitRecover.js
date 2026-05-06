	 
	var canSave = true;  
	 var aac001;
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		aac001=record.aac001;
	    aac001 = document.all.aac001.value;
		loadMessage(aac001,loadMessageSucc,loadBasicMessageFail);		
	}
	
	/**
	 * 加载工伤待遇基本信息失败时调用的方法。
	 */
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	/**
	 * 加载工伤待遇基本信息成功时调用的方法。
	 */
	function loadMessageSucc(response){
		document.all.aaz001.value=response.data.aaz001;
		if(response.data.eac061==null || response.data.eac061==""){
			document.all.eac061.value=Date.addMonthYM(SysParam.pjym,1);
		}else{
			document.all.eac061.value=Date.addMonthYM(SysParam.pjym,1);
			document.all.eac061_pause.value=response.data.eac061;
		}
		document.all.eae003.value=response.data.eae003;
		document.all.eac059.value=response.data.eac059;
		document.all.aaz159.value=response.data.aaz159;
		document.all.aab001.value=response.data.aab001;	
		 document.all.aab004.value=response.data.aab004;
		odin.setSelectValue("aab301",response.data.aab301);
		odin.setSelectValue("eab009",response.data.eab009);
		odin.setSelectValue("eab030",response.data.eab030);
		odin.setSelectValue("aac013",response.data.aac013);
	 	
	 	
	 	
		
		var oldLst=response.data.oldLst;
		  	var gridItemStore=Ext.getCmp("gridItem").store;
	  		var gridItemData=new Array(); 		
	  		for(var i=0;i<oldLst.length;i++){	//显示待遇项目列表
	  			gridItemData[i]=new Ext.data.Record({});
	  			gridItemData[i].data.aaa036=oldLst[i].aaa036;
	  			gridItemData[i].data.aaa037=oldLst[i].aaa037; 
	  			gridItemData[i].data.aae019=oldLst[i].aae019;
	  			gridItemData[i].data.eac062=0;
	  			gridItemData[i].data.eac063=0;
	  		}
	  		gridItemStore.removeAll();
	  		gridItemStore.add(gridItemData);
	  		//cal();
		
		    	//取历史发放信息
    	var querySQL="select t.eaz047,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010 from ac82 t where t.aac001="+aac001+" and t.eae003 in ('12','13','15') order by t.aae002 desc";
								
		var params = {};
    		params.querySQL = querySQL;
    		params.sqlType = "SQL";
    		odin.loadPageGridWithQueryParams('grid3', params);
    	
	}
	
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
		if(!canSave){
			alert("请先修改“恢复年月”");
			return;
		}
		odin.submit(suburbiaBenefitRecoverForm,doSuccess,null);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(){
  		alert("恢复操作成功！");
  		odin.reset();
  	}
    
    function doReset(){
    	odin.reset();
    }
    
      /**
	 * 当恢复年月改变时调用
	 */
    function eac061Change(){
    	var eac061 = document.all.eac061.value;
    	if(eac061.length != 6){
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.eac061.value = "";
    		return;
    	}
    	var eac061s = document.all.eac061s.value;
    	if(eac061 > Date.addMonthYM(SysParam.pjym,1)){
    		alert("恢复年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
    		canSave = false;
    	}else{
    		if(eac061 < eac061s){
    			alert("恢复年月不能早于暂停年月"+eac061s);
    			canSave = false;
    		}else{
    			var aac001 = document.all.aac001.value;
    			var eac061 = document.all.eac061.value;
    			calculateBenefit(aac001,eac061,calculateBenefitSucc,calculateBenefitFail);
    		}
    	}
    }
    function cal(){
    	var eae003=document.all.eae003.value;
		var aac001=document.all.aac001.value;
		var eac061=document.all.eac061.value;
		var eac061_pause=document.all.eac061_pause.value;
		
		if(parseFloat(eac061) -parseFloat(eac061_pause)<=0){
			odin.alert("恢复时间不能小于或等于暂停时间！");
			document.all.eac061.value='';
			return;
		}
	
		if(document.all.eac061.value>Date.addMonthYM(SysParam.pjym,1)){
			odin.alert("变动日期不能大于:"+Date.addMonthYM(SysParam.pjym,1));
			document.all.eac061.value='';
			return;
		}
		
		calcOnceBenefit(aac001,eae003,eac061,calSucc,doFail);
    }
    
    function calSucc(response)
	{		
		var oldLst=response.data.items; //包含补发月数，补发金额
	  	for(var i=0;i<oldLst.length;i++){
	  		if(oldLst[i].aaa036!=null || oldLst[i].aaa036!=""){
	  			var aaa036=oldLst[i].aaa036;
	  			var line=Ext.getCmp("gridItem").store.find("aaa036",aaa036);
	  			if(line!=-1)       //girid里面有该行
	        	{ 					
	  				odin.ext.getCmp("gridItem").store.getAt(line).set('eac062',oldLst[i].eac062); 					
	  				odin.ext.getCmp("gridItem").store.getAt(line).set('eac063',oldLst[i].eac063);
	  			}  
	  		}
	  	}
	}
    
    function doFail(response)
	{
		odin.showErrorMessage(response);
		odin.reset();
	}
	
    function query(){
    	
    }
    
    function clear(){
    	
    }
    
    function compute(){
    	
    }
    function calculateBenefitSucc(response){
    	document.all.eac062.value=response.data.eac062;
		document.all.eac063.value=response.data.eac063;
		canSave = true;  
    }
    
    function calculateBenefitFail(response){
    	odin.showErrorMessage(response);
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


