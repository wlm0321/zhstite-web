	 
	var canSave = true;  

	 
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		var aac001 = document.all.aac001.value;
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
	 	
	 	
	 	odin.setSelectValue("aab301",response.data.aab301);
		odin.setSelectValue("eab009",response.data.eab009);
		odin.setSelectValue("eab030",response.data.eab030);
		//odin.setSelectValue("aac009",response.data.aac009);
		odin.setSelectValue("aac013",response.data.aac013);
	 	
	 	
	 	
	 	
	 	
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
		
		
		var oldLst=response.data.oldLst;
		  	var gridItemStore=Ext.getCmp("gridItem").store;
	  		var gridItemData=new Array(); 		
	  		for(var i=0;i<oldLst.length;i++){	//显示待遇项目列表
	  			gridItemData[i]=new Ext.data.Record({});
	  			gridItemData[i].data.hz='';
	  			gridItemData[i].data.aaa036=oldLst[i].aaa036;
	  			gridItemData[i].data.aaa037=oldLst[i].aaa037; 
	  			gridItemData[i].data.aae019=oldLst[i].aae019;
	  			
	  		}
	  		gridItemStore.removeAll();
	  		gridItemStore.add(gridItemData);

	}
	
	function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}
	
	function query(){
		
	}
	function clear(){}
	function compute(){}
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
			alert("暂停年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
			return;
		}
		odin.submit(suburbiaBenefitPauseForm,doSuccess,null);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(){
  		alert("暂停操作成功！");
  		odin.reset();
  	}
    
    function doReset(){
    	odin.reset();
    }
    
    /**
	 * 当暂停年月改变时调用
	 */
    function eac061Change(){
    	var eac061 = document.all.eac061.value;
    	if(eac061.length != 6){
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.eac061.value = "";
    		return;
    	}
    	if(eac061 > Date.addMonthYM(SysParam.pjym,1)){
    		alert("暂停年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
    		canSave = false;
    	}else{
    		canSave = true;
    	}
    }


