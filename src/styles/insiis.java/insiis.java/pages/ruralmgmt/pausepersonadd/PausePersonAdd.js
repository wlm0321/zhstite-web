	  
	var canSave = false; 
	var aac006 ;
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
	}	
	
	    
	function doSelect(response){
		//人员ID
		document.all.aac001.value = response.aac001;
		
		aac006 = response.aac006;
		
		//支付方式默认为:社保直接发放
		odin.setSelectValue("aae145","11");
		aae145Change();		
		canSave = false; 	
		var aac001 = document.all.aac001.value;

		basicVerify(aac001,basicVerifySucc,basicVerifyFail);
		
	}
	
	function basicVerifyFail(response){
   		
   		odin.showErrorMessage(response);
		odin.reset();
    
    }
    
    function basicVerifySucc(response){
  
    	document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
		document.all.aaz001.value=response.data.aaz001;
		document.all.eae007jb.value=response.data.eae007s;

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
    	
    	var aic162s = document.all.aic162.value;
		var aic162ss = aic162s.replace("-","");
		aic162s = aic162ss.replace("-",""); 

		var begin = parseInt(aic162s/100);
	    if(begin < 200000){	//2000年前
	    	document.all.eae007.value = "19"+Date.addMonthYM(begin,1);
	    }else{
	    	document.all.eae007.value = Date.addMonthYM(begin,1);
	    }
		
			
		canSave = false; 	
	}
	
	
	function eae007Change(){
		var eae007 = document.all.eae007.value;//待遇享受开始年月
    		if(eae007.length != 6){
    			alert("请输入正确格式的时间！例如：200805");
    			document.all.eae007.value = "";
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
					
		var aic162 = document.all.aic162.value;
		if(aic162 == null || aic162 == ""){
    		alert("“退休时间”不能为空！");
    		return;
    	}
		
    	var eae007s = document.all.eae007s.value;	
		if(eae007s == null || eae007s == ""){
    		alert("“待遇享受开始年月”不能为空！");
    		return;
    	}
    	var eae007jb=null; 
    	eae007jb=document.all.eae007jb.value;	
    	  
    	var eic009 = document.all.eic009.value;			
    	calculateBenefit(aac001,aic162,eae007s,eae007jb,aac006,eic009,calculateSucc,calculateFail);			
	}
	
	function calculateFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
    
    function calculateSucc(response){
    	document.all.eac062.value = response.data.eac062;
    	document.all.eac063.value = response.data.eac063;
    	document.all.flag.value = response.data.flag;
    }
	
	function save(){
		var aac001 = document.all.aac001.value;
		var aae145 = document.all.aae145.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
		if(aae145 == "11"){
			var aae008 = document.all.aae008.value;		
			if(aae008 == null || aae008 == ""){
    			alert("银行行号不能为空！");
    			return;
    		}	
		}		
		odin.submit(PausePersonAddForm,doSuccess,null);
	}	
	
	function doSuccess(response){
  		alert("保存成功");
  		odin.reset();
  	}
    
    function doReset(){
    	odin.reset();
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
		if(aae145 == "14"){	//信汇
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
	
	function defaultSumRender(v, params, data){
		return odin.round(v,2);
	} 
	
	

