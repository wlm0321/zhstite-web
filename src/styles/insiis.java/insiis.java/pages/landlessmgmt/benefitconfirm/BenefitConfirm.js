	  
	var canSave = false; 
	    
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		//出生日期
		document.all.aac006.value = record.aac006;
		//性别
		document.all.aac004.value = record.aac004;
		
		//支付方式默认为:银行委托发放
		odin.setSelectValue("aae145","2");
		aae145Change();
		
		//发放银行：邮政储蓄
		odin.setSelectValue("aae008","5000");
		document.all.aae010.value="0";
		
		canSave = false; 
		
		var aac001 = document.all.aac001.value;
		var aac006 = document.all.aac006.value; 
		var aac004 = document.all.aac004.value; 
		basicVerify(aac001,aac006,aac004,basicVerifySucc,basicVerifyFail);
		
	}
	
	function basicVerifyFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
    
    function basicVerifySucc(response){
    	
    	document.all.aic162.value = response.data.aic162;
    	document.all.eae007.value = response.data.eae007;
    	document.all.aaz159.value = response.data.aaz159;
    	
   		var aac001 = document.all.aac001.value;
   		checkJoinInsurance(aac001,checkJoinInsuranceSucc,checkJoinInsuranceFail);	
    }
	
	function checkJoinInsuranceSucc(response){
   		
    }
	
	function checkJoinInsuranceFail(response){
   		if(!confirm(response.mainMessage+"\n"+"继续操作点 “确定”")){
	      	odin.reset();
	      	return;
	    }	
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
		document.all.eae007.value = Date.addMonthYM((parseInt(aic162s)/100),1);
			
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
		
    	var eae007 = document.all.eae007.value;			
		if(eae007 == null || eae007 == ""){
    		alert("“待遇享受开始年月”不能为空！");
    		return;
    	}
    	
    	calculateBenefit(aac001,aic162,eae007,calculateSucc,calculateFail);
    						
	}
	
	function calculateFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
    
    function calculateSucc(response){
    	document.all.aic165.value = response.data.aic165;
    	document.all.elc001.value = response.data.elc001;
    	document.all.elc002.value = response.data.elc002;
    	document.all.eic009.value = response.data.eic009;
    	document.all.eac062.value = response.data.eac062;
    	document.all.eac063.value = response.data.eac063;
    	
    	if(document.all.elc002.value=="0" || document.all.elc002.value==0){
    		alert("错误:“个人账户养老金”不能为0!");
    		odin.reset();
    		return;
    	}
    	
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
		odin.submit(landLessBenefitConfirmForm,doSuccess,null);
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
		if(aae145 == "1"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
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
	

