	 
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
	 * 加载工伤待遇基本信息失败时调用的方法。
	 */
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	/**
	 * 加载工伤待遇基本信息成功时调用的方法。
	 */
	function loadBasicMessageSucc(response){
		
		document.all.aaz001.value=response.data.aaz001;
		document.all.aic162.value=response.data.aic162;
		document.all.eae007.value=response.data.eae007;
		document.all.aic165.value=response.data.aic165;
		document.all.elc001.value=response.data.elc001;
		document.all.elc002.value=response.data.elc002;
		document.all.aaz159.value=response.data.aaz159;
		document.all.eic009.value=response.data.eic009;
		document.all.eac061.value=response.data.eac061;
		document.all.eac061s.value=response.data.eac061;
		document.all.eac062.value=response.data.eac062;
		document.all.eac063.value=response.data.eac063;
		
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
		odin.submit(landtransBenefitRecoverForm,doSuccess,null);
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
    
    function calculateBenefitSucc(response){
    	document.all.eac062.value=response.data.eac062;
		document.all.eac063.value=response.data.eac063;
		canSave = true;  
    }
    
    function calculateBenefitFail(response){
    	odin.showErrorMessage(response);
    }


