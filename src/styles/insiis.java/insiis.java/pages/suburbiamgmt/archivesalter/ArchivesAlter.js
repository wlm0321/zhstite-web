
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
	 * 加载工伤人员档案失败时调用的方法。
	 */
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	/**
	 * 加载工伤人员档案成功时调用的方法。
	 */
	function loadBasicMessageSucc(response){
		//退休时间
		document.all.aic162_o.value=response.data.aic162;	
		document.all.aic162s.value=response.data.aic162;
		//待遇享受开始年月
		document.all.eae007_o.value=response.data.eae007;	
		document.all.eae007.value=response.data.eae007;
		//单位ID
		document.all.aaz001.value=response.data.aaz001;
		//人员参保关系ID
		document.all.aaz159.value=response.data.aaz159;
		//个人账户总额
		document.all.aic165.value=response.data.aic165;
		//基础养老金
		document.all.elc001.value=response.data.elc001;
		//个人账户养老金
		document.all.elc002.value=response.data.elc002;
		//基本养老金
		document.all.eic009.value=response.data.eic009;
		//支付方式
		odin.setSelectValue("aae145",response.data.aae145);
		aae145Change();
		//银行行号
		odin.setSelectValue("aae008",response.data.aae008);
		//银行帐号
		document.all.aae010.value=response.data.aae010;
//		//收款人姓名
//		document.all.eac014.value=response.data.eac014;
//		//收款人地址
//		document.all.eac015.value=response.data.eac015;
//		//收款人邮编
//		document.all.eac016.value=response.data.eac016;
		//备注信息
		document.all.aae013.value=response.data.aae013;
		document.all.aae006.value=response.data.aae006;
		document.all.aic167.value=response.data.aic167;
		
		
		
		
		odin.setSelectValue("enc010",response.data.enc010);
		odin.setSelectValue("enc001",response.data.enc001);
		
		odin.setSelectValue("aae116",response.data.aae116);
		
		var aaz001 = document.all.aaz001.value;
		findCompanyCode(aaz001,findCompanyCodeSucc,findCompanyCodeFail);
	}		
	
	/**
	 * 加载工伤残人员单位信息失败时调用的方法。
	 */
	function findCompanyCodeFail(response){
		odin.showErrorMessage(response);
	}
	
	/**
	 * 加载工伤残人员单位信息成功时调用的方法。
	 */
	function findCompanyCodeSucc(response){
		document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
		aab001Change();	
	}
	
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		var aac001 = document.all.aac001.value;
		var aae145 = document.all.aae145.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
		if(aae145 == "2"){
			var aae008 = document.all.aae008.value;	
			if(aae008 == null || aae008 == ""){
    			alert("银行行号不能为空！");
    			return;
    		}	
		}
		if(aae145 == "3"){
			var eac014 = document.all.eac014.value;		
			var eac015 = document.all.eac015.value;	
			var eac016 = document.all.eac016.value;	
			if(eac014 == null || eac014 == "" || eac015 == null || eac015 == "" || eac016 == null || eac016 == ""){
				alert("收款人姓名、地址、邮编不能为空！");
    			return;
			}
		}
		odin.submit(subArchivesAlterForm,doSuccess,doFail);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(){
  		alert("修改成功！");
  		odin.reset();
  	}
  	
  	/**
	 * 保存失败之后的回调函数
	 */
	function doFail(response){
  		odin.showErrorMessage(response);
  	}
    
    function doReset(){
    	odin.reset();
    }
    
    /**
	 * 当单位发生变化时
	 */
    function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
    }
    
    function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "2"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
		}
		if(aae145 == "3"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
		}
	}
	
	function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae010.value = "";
		odin.setSelectValue("aae008",""); 
	}
	
	function aic162Change(obj){
		var aic162s = document.all.aic162s.value;
        if(aic162s == null || aic162s == ""){
    		return; 
    	}
    	if(controlDate(obj,aic162s.length) == false){
    		document.all.aic162s.value = "";
    		return;
    	}
	}	
		  

