	  
	var canSave = false; 
	  
   function doSelect(record){
				//人员ID
		document.all.aac001.value = record.aac001;

		//人员姓名
		document.all.aac003.value = record.aac003;
		//出生日期
		document.all.aac006.value = record.aac006;
		//性别
		document.all.aac004.value = record.aac004;
		document.all.aae135.value = record.aae135;
		document.all.eac001.value = record.eac001;
		//支付方式默认为:社保直接发放
		odin.setSelectValue("aae145","21");
		
		aae145Change();
		
		canSave = false; 	
		var aac001 = document.all.aac001.value;
		var aac006 = document.all.aac006.value; 
		var aac004 = document.all.aac004.value; 
		basicVerify(aac001,aac006,aac004,basicVerifySucc,basicVerifyFail);
		takeBindingBankCard(aac001,gettakeBindingBankCardSussess,null);
		
	}  
	function basicVerifyFail(response){	
   		odin.showErrorMessage(response);
		odin.reset();
    
    }
    
    function basicVerifySucc(response){
  
    	document.all.aaz159.value = response.data.aaz159;   	
    	document.all.aab001.value=response.data.aab001;   	
		document.all.aab004.value=response.data.aab004;
		document.all.enc110.value=response.data.enc110;
		document.all.eac046_1.value=response.data.eac046_1;
		document.all.aic162.value=response.data.aic162;
		document.all.aae002s.value=response.data.aae002s;
		document.all.eac061.value=SysParam.pyym;
		aab001Change();		
    }  
	  
    function doReset(){
    	odin.reset();
    }

    	
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
	}	

	function basicVerifyFail(response){
   		
   		odin.showErrorMessage(response);
		odin.reset();
    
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
				
    	calculateBenefit(aac001,aic162,calculateSucc,calculateFail);
    						
	}
	
	function calculateFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
    
    function calculateSucc(response){
    	
    	document.all.eac046.value = response.data.eac046;
    	canSave = true; 		
   
    }
	
	function save(){
		var aac001 = document.all.aac001.value;
		var aae145 = document.all.aae145.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
		if(!canSave){
			alert("请先点击[计算]按钮计算待遇！");
			return;
		}
		document.all.eac046S.value=document.all.eac046_1.value;
		odin.submit(ruralBenefitOncePayForm,doSuccess,null);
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
		if(aae145 == "21"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display=""; 
			var aaz001 = document.all.aaz001.value;
			var aac001 = document.all.aac001.value;
			
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
    		takeBindingBankCard(aac001,gettakeBindingBankCardSussess,null);
    		
			//getBankAccountInfo(aaz001,getInfoSucc,null); 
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
	function gettakeBindingBankCardSussess(record){
		//document.all.aae008.value=record.aae008;
		odin.setSelectValue('aae008',record.data.aae008);
		document.all.aae010.value=record.data.aae010;
		document.all.eaz049.value=record.data.eaz049;
		document.all.aae009.value=record.data.aae009;	   
}

	//根据领取人证件号查询银行账号信号
    function aae136change()
    {
    	var aae136=document.all.aae136.value;
    	getReciAcc(aae136,getReciAccSucc,null);
    }
    function getReciAccSucc(response)
    {
    	odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		document.all.eaz049.value=response.data.eaz049;
		document.all.aae009.value=response.data.aae009;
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
	

