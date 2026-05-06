
   
	function doSelect(response){
		//人员ID
		document.all.aac001.value = response.aac001;
		//人员姓名
		document.all.aac003.value = response.aac003;
		//出生日期
		document.all.aac006s.value = response.aac006s;
		document.all.aac006.value = response.aac006;
		//性别

		
		var aac001 = document.all.aac001.value;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);		
	}
	
	
	
	
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	
	function loadBasicMessageSucc(response){
		
		document.all.aaz001.value=response.data.aaz001;
		document.all.aic162.value=response.data.aic162;
		document.all.eae007.value=response.data.eae007;
		document.all.aaz159.value=response.data.aaz159;
		document.all.eic009.value=response.data.eic009;
		//支付方式
		odin.setSelectValue("aae145",response.data.aae145);
		//银行行号
		odin.setSelectValue("aae008",response.data.aae008);
		//银行帐号
		document.all.aae010.value=response.data.aae010;

		//备注信息
		document.all.aae013.value=response.data.aae013;
		
		//老农保编号
		document.all.enc110.value=response.data.enc110;
		
		var aaz001 = document.all.aaz001.value;
		findCompanyCode(aaz001,findCompanyCodeSucc,findCompanyCodeFail);
	}		
	
	function findCompanyCodeFail(response){
		odin.showErrorMessage(response);
	}
	
	function findCompanyCodeSucc(response){
		document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
		aab001Change();	
	}
	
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
		odin.submit(ruralArchivesAlterForm,doSuccess,doFail);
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
    
   
	
	function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae010.value = "";
		odin.setSelectValue("aae008",""); 
	}
	
	function aic162Change(obj){
		var aic162 = document.all.aic162.value;
        if(aic162 == null || aic162 == ""){
    		return; 
    	}
    	if(controlDate(obj,aic162.length) == false){
    		document.all.aic162.value = "";
    		return;
    	}
	}	
	
	function checkIsNum(str){ 
  		var i,j,strTemp; 
  		strTemp="0123456789"; 
  		for (i=0;i<str.length;i++){ 
    		j=strTemp.indexOf(str.charAt(i));  
    		if (j==-1){ 
    			//说明有字符不合法 
    			return 0; 
    		} 
  		} 
		//说明合法 
		return 1; 
	}  
		  

