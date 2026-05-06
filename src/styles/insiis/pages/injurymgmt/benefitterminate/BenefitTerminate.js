	 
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
		document.all.alc020.value=response.data.alc020;
		document.all.eac061.value=response.data.eac061;
		document.all.aaz001.value=response.data.aaz001;
		document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
		document.all.aaz159.value=response.data.aaz159;
		document.all.aaz127.value=response.data.aaz127;
		odin.setSelectValue("ala040",response.data.ala040);
		odin.setSelectValue("alc060",response.data.alc060);
//		var benefitListStore=Ext.getCmp("list").store;
//    	var rs=new Array(response.data.list.length);
//  		for(i=0;i<response.data.list.length;i++){
//    		rs[i] = new Ext.data.Record(response.data.list[i]);
//    	}
//		benefitListStore.removeAll();
//  		benefitListStore.add(rs);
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
			odin.alert("终止年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
			return;
		}
		odin.submit(terminateform,doSuccess,null);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(){
  		odin.alert("终止操作成功！",other);
  	}
    function other(){
    	odin.reset();
    }
    function doReset(){
    	odin.reset();
    }
    
    /**
	 * 当终止年月改变时调用
	 */
    function eac061Change(){
    	var eac061 = document.all.eac061.value;
    	if(eac061.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200805");
    		document.all.eac061.value = "";
    		return;
    	}
    	if(eac061 > Date.addMonthYM(SysParam.pjym,1)){
    		odin.alert("终止年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
    		canSave = false;
    	}else{
    		canSave = true;
    	}
    }
    //计算终止原因更改后所补发的项目
    function doCount(){
    	var eac061=document.all.eac061.value;
    	var eac060=document.all.eac060.value;
    	calculateBenefit(eac060,eac061,calculateBenefitSucc,calculateBenefitFail);
    }
    
    function calculateBenefitSucc(response){
    	document.all.eac046.value=response.data.eac046;
    	document.all.localavg.value=response.data.localavg;
    	document.all.eic015.value=response.data.eic015;
    	document.all.aic250.value=response.data.eac046;
    }
    
    function calculateBenefitFail(){
    	alert("该终止年月的市平工资不存在，请与管理员联系");
    	document.all.eac061.value="";
    	return;
    }
    
    
    function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "31"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "21"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="";
			//odin.setSelectValue("eae055","33");
			//eae055Change();
			//odin.setSelectValue("eae056","330400");
			var aaz001 = document.all.aaz001.value;
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
			getBankAccountInfo(aaz001,getInfoSucc,null); 
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
	}
    function getInfoSucc(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
		aae010Change();
	}
    function aae010Change(){
		var aae010 = document.all.aae010.value;
		var eaz049 = document.all.eaz049.value;
		var aae009 = document.all.aae009.value;
		if(aae010==null || aae010=="" || eaz049==null || eaz049=="" || aae009==null || aae009==""){
    		//document.all.ead184.value = "";
    		return;
    	}else{
    		var aac001 = document.all.aac001.value;
			//getEad184(aac001,getEad184Succ,getEad184Fail);		
    	}
	}
    
    function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae133.value = "";
		document.all.aae136.value = "";
		document.all.aae010.value = "";
		document.all.aae009.value = "";
		document.all.eaz049.value = "";
		odin.setSelectValue("aae008",""); 
		odin.setSelectValue("eae021",""); 
	}
    
    
    
    

