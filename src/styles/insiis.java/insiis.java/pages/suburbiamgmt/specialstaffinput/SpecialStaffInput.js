	function save(){}

    function doReset(){
    	odin.reset();
    }
     function doCount(){}
     
     	 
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
		
		//支付方式默认为:银行委托发放
		odin.setSelectValue("aae145","0");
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
		odin.submit(suburRetireTerminateForm,doSuccess,null);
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
    	if(eac061 > Date.addMonthYM(SysParam.pjym,1)){
    		alert("终止年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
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
    		alert("必须先输入终止年月！");
    		return;
    	}
    	var aaz159 = document.all.aaz159.value;
    	calculateBenefit(aac001,aaz159,eac061,calculateBenefitSucc,calculateBenefitFail);
    		
    }
    
    function calculateBenefitSucc(response){
    	document.all.eic007.value=response.data.eic007;
    	document.all.eic007s.value=response.data.eic007s;
		document.all.eic015.value=response.data.eic015;
		document.all.eac046.value=response.data.eac046;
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
		if(aae145 == "2"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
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
    
    function eic007Change(){
		
		var eic007 = document.all.eic007.value;
		var eic007s = document.all.eic007s.value;
		var eic015 = document.all.eic015.value;
		document.all.eac046.value = Math.round(parseFloat(parseFloat(eic007) + parseFloat(eic007s) - parseFloat(eic015))*100)/100;
		
	}
    
    
     
























