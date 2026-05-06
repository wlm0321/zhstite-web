	
	var canSave = false;  
	 
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		var aac001 = document.all.aac001.value;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);		
	}
	
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function loadBasicMessageSucc(response){
		
		document.all.aaz159.value=response.data.aaz159;
		document.all.aaz001.value="";
		document.all.eac070.value=response.data.eac070;
		document.all.eac061.value=response.data.eac061;
		
		var eac070=document.all.eac070.value;
		if(eac070=="2"){
			document.all.aic162.value=response.data.aic162;
			document.all.eae007.value=response.data.eae007;
			document.all.aic165.value=response.data.aic165;
	
			var benefitListStore=Ext.getCmp("list").store;
    		var rs=new Array(response.data.list.length);
  			for(i=0;i<response.data.list.length;i++){
    			rs[i] = new Ext.data.Record(response.data.list[i]);
    		}
			benefitListStore.removeAll();
  			benefitListStore.add(rs);
  			
  			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="";
			
		}else{
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display="none";
		}	
	}
	
	function save(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
    	var aaz001 = document.all.aaz001.value;
    	if(aaz001 == null || aaz001 == ""){
    		alert("必须先选定单位！");
    		return;
    	}
		if(!canSave){
			alert("请先点击[计算]按钮计算待遇！");
			return;
		}
		odin.submit(suburbiaToLandtransForm,doSuccess,null);
	}	
	
	function doSuccess(response){
  		alert("变动操作成功！");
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
    		alert("变动年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
    		document.all.eac061.value = "";
    		return;
    	}
    	canSave = false;
    }
    
    
    function doCount(){
    	
    	var aac001 = document.all.aac001.value;
    	if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
    	var eac061 = document.all.eac061.value;
    	if(eac061 == null || eac061 == ""){
    		alert("必须先输入变动年月！");
    		return;
    	}
    	var aaz159 = document.all.aaz159.value;
    	
    	eac061 = Date.addMonthYM(eac061,-1);
    	calculateBenefit(aac001,aaz159,eac061,calculateBenefitSucc,calculateBenefitFail);
    		
    }
    
    function calculateBenefitSucc(response){
    	document.all.aae019.value=response.data.aae019;
    	document.all.aae239.value=response.data.aae239;
		document.all.eac046.value=response.data.eac046;
		
		var benefitListStore=Ext.getCmp("list1").store;
    	var rs=new Array(response.data.list1.length);
  		for(i=0;i<response.data.list1.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list1[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
		
		canSave = true;  
    }
    
    function calculateBenefitFail(response){
    	odin.showErrorMessage(response);
    }
    
    function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
    }
	

