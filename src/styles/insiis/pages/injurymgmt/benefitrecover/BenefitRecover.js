	 
	var canSave = true;  
	 
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		var aac001 = document.all.aac001.value;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);		
	}
	
	/**
	 * 加载工伤待遇恢复信息失败时调用的方法。
	 */
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	/**
	 * 加载工伤待遇恢复信息成功时调用的方法。
	 */
	function loadBasicMessageSucc(response){
		document.all.alc020.value=response.data.alc020;
		document.all.eac061.value=response.data.eac061;
		document.all.aaz001.value=response.data.aaz001;
		document.all.eab001.value=response.data.eab001;
		document.all.aae044.value=response.data.aae044;
		document.all.aaz159.value=response.data.aaz159;
		document.all.eac061s.value=response.data.eac061;
		odin.setSelectValue("ala040",response.data.ala040);
		odin.setSelectValue("alc060",response.data.alc060);
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.list.length);
  		for(i=0;i<response.data.list.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
	}
	
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		odin.alert("必须先选定人员！");
    		return;
    	}	
		if(!canSave){
			odin.alert("请先修改恢复年月！");
			return;
		}
		odin.submit(benefitRecoverForm,doSuccess,null);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(){
  		odin.alert("恢复操作成功！",other);
  	}
    function other(){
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
    		odin.alert("请输入正确格式的时间！例如：200805");
    		document.all.eac061.value = "";
    		return;
    	}
    	var eac061s = document.all.eac061s.value;
    	if(eac061 > Date.addMonthYM(SysParam.pjym,1)){
    		odin.alert("恢复年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
    		canSave = false;
    	}else{
    		if(eac061 < eac061s){
    			odin.alert("恢复年月不能早于"+eac061s);
    			canSave = false;
    		}else{
    			var aac001 = document.all.aac001.value;
    			var eac061 = document.all.eac061.value;
    			calculateBenefit(aac001,eac061,calculateBenefitSucc,calculateBenefitFail);
    		}
    	}
    }
    
    function calculateBenefitSucc(response){
    	var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.list.length);
  		for(i=0;i<response.data.list.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
    	canSave = true;
    }
    
    function calculateBenefitFail(response){
    	odin.showErrorMessage(response);
    }
    


