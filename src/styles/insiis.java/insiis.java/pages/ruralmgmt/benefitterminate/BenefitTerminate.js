	 
	var canSave = true;  
	 
   	function openPersonInfoQuery(){
		var rs=window.showModalDialog(contextPath+"/pages/ruralmgmt/common/PersonInfoQuery.jsp",null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		if(rs){
			document.all.eac001.value=rs.eac001;
			eac001Change();
		}
	}    
	
	function eac001Change(){
		
		var eac001 = document.all.eac001.value;
		if(eac001 == null || eac001 == "" || eac001.length < 2){
			return;
		}
		
		var temp = checkIsNum(eac001);
		if(temp == '0' || temp == 0){	
			personInfoSearchByName(eac001,personInfoSearchByNameSucc,personInfoSearchFail);
		}else{
			personInfoSearch(eac001,personInfoSearchSucc,personInfoSearchFail);
		}
	}
   
	function personInfoSearchSucc(response){
		//人员ID
		document.all.aac001.value = response.data.aac001;
		//单位名称
		document.all.aae044.value = response.data.aae135;
		//人员姓名
		document.all.aac003.value = response.data.aac003;
		//出生日期
		document.all.aac006s.value = response.data.aac006s;
		document.all.aac006.value = response.data.aac006;
		//性别
		odin.setSelectValue("aac004",response.data.aac004);
		
		var aac001 = document.all.aac001.value;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);		
	}
	
	function personInfoSearchByNameSucc(response){
		if(response.data.length == 1){
			//人员ID
			document.all.aac001.value = response.data[0].aac001;
			//社保编码
			document.all.eac001.value = response.data[0].eac001;
			//单位名称
			document.all.aae044.value = response.data[0].aae135;
			//人员姓名
			document.all.aac003.value = response.data[0].aac003;
			//出生日期
			document.all.aac006s.value = response.data[0].aac006s;
			document.all.aac006.value = response.data[0].aac006;
			//性别
			odin.setSelectValue("aac004",response.data[0].aac004);
		
			var aac001 = document.all.aac001.value;
			loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);
		}else{
			var rs=window.showModalDialog(contextPath+"/pages/ruralmgmt/common/PersonInfoQueryByName.jsp",response.data,"help:no;status:no;dialogWidth:38;dialogHeight:22");
			
			if(rs){
				//人员ID
				document.all.aac001.value = rs.aac001;
				//社保编码
				document.all.eac001.value = rs.eac001;
				//单位名称
				document.all.aae044.value = rs.aae135;
				//人员姓名
				document.all.aac003.value = rs.aac003;
				//出生日期
				document.all.aac006s.value = rs.aac006s;
				document.all.aac006.value = rs.aac006;
				//性别
				odin.setSelectValue("aac004",rs.aac004);
		
				var aac001 = document.all.aac001.value;
				loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);		
			}else{
				odin.reset();
			}
		}
	}
	
	function personInfoSearchFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
	
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function loadBasicMessageSucc(response){
		
		document.all.aaz001.value=response.data.aaz001;
		document.all.aic162.value=response.data.aic162;
		document.all.eae007.value=response.data.eae007;
		document.all.aic165.value=response.data.aic165;
		document.all.aaz159.value=response.data.aaz159;
		document.all.eic009.value=response.data.eic009;
		document.all.eac061.value=response.data.eac061;
	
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
			alert("终止年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
			return;
		}
		odin.submit(ruralTerminateForm,doSuccess,null);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(){
  		alert("终止操作成功！");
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
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.eac061.value = "";
    		return;
    	}
    	if(eac061 > Date.addMonthYM(SysParam.pjym,1)){
    		alert("终止年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
    		canSave = false;
    	}else{
    		canSave = true;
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

