	 
	var canSave = false;  
	 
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
		
		var aac001 = document.all.aac001.value;
		basicVerify(aac001,basicVerifySucc,basicVerifyFail);		
	}
	
	/**
	 * 加载工伤待遇基本信息失败时调用的方法。
	 */
	function basicVerifyFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	/**
	 * 加载工伤待遇基本信息成功时调用的方法。
	 */
	function basicVerifySucc(response){
		
		//终止年月
		document.all.eac061.value = SysParam.pjym;
		
		//支付方式默认为:银行委托发放
		odin.setSelectValue("aae145","11");
		aae145Change();
		
		//与参保人关系默认为:本人
		odin.setSelectValue("eae021","01");
		eae021Change();
		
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
			alert("请先点击[计算]按钮计算待遇！");
			return;
		}
		odin.submit(suburInBenefitTerminateForm,doSuccess,null);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(response){
  		alert("终止操作成功！");
  		print(response.data);
  		odin.reset();
  	}
    
    function print(aaz002){
		if(confirm("是否打印城乡居民养老一次性支付单？")){
			odin.billPrint("YW02010018","","YWRZID "+aaz002,true);
		}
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
    	canSave = false;
    }
    
    
    function doCount(){
    	var aac001 = document.all.aac001.value;
    	if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
    	var eac060 = document.all.eac060.value;
    	if(eac060 == null || eac060 == ""){
    		alert("必须先选定终止原因！");
    		return;
    	}
    	var eac061 = document.all.eac061.value;
    	if(eac061 == null || eac061 == ""){
    		alert("必须先输入终止年月！");
    		return;
    	}
    	calculateBenefit(aac001,eac061,calculateBenefitSucc,calculateBenefitFail);
    		
    }
    
    function calculateBenefitSucc(response){
//    	if(document.all.eac060.value=="600390"){
//    		document.all.eic007.value=response.data.aic165;
//	    	document.all.eic006.value=response.data.enc003;
//	    	document.all.eic009.value=response.data.enc005;
//	    	var eic007=document.all.eic007.value;
//	    	var eic006=document.all.eic006.value;
//	    	var eic009=document.all.eic009.value;
//	    	document.all.eac046.value=parseFloat(eic007)+parseFloat(eic006)+parseFloat(eic009);
//    	}else{
    		document.all.eic007.value=response.data.aic165;
    		var eic007=document.all.eic007.value;
//	    	document.all.eic006.value=0;
//	    	document.all.eic009.value=0;
	    	document.all.eac046.value=parseFloat(eic007);
//    	}
    	
    	
    	
		canSave = true;  
    }
    
    function calculateBenefitFail(response){
    	odin.showErrorMessage(response);
    }
    
    function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "1"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "0"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="";
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display=""; 
		}
		if(aae145 == "3"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "4"){	//信汇
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display=""; 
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
	
	function eae021Change(){
		var eae021 = document.all.eae021.value;
		if(eae021 == "01"){
			document.all.aae133.value = document.all.aac003.value;
			document.all.aae136.value = document.all.aae135.value;
		}else{
			document.all.aae133.value = "";
			document.all.aae136.value = "";
		}
	}
    


