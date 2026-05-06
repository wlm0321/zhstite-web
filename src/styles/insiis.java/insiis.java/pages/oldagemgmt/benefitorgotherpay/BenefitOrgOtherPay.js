	var aaz001;
	var aaz159;
	var aac001;
	var aaz002;
	var canSave = false;
	
	function doSelect(response){	
		document.all.aaz001.value = response.data.aaz001;
		canSave = true; 		        		
	}  
	
	function doChange(response){
    	document.all.aaz001.value = response.data.aaz001;
    	canSave = true;
    }
	
	
	function save(){
		if(!canSave){
			odin.alert("请先查找人员信息！");
			return;
		}
		odin.submit(benefitOrgOtherPayForm,saveSuccess,failfun);
	}
	
	function saveSuccess(response){
		aaz002 = response.data;
  		odin.alert("保存成功",doOther);
	}
	
	function doOther(){
		if(confirm("是否打印单位一次性支付结算单？")){
  			odin.billPrint("JX02010123","","YWRZID "+aaz002,true);
  			odin.billPrint("JX02010124","","YWRZID "+aaz002,true);
  			odin.billPrint("JX02010125","","YWRZID "+aaz002,true); 
  		}
		odin.reset();
	}
	
	function clear(){
  		odin.reset();
	}
	
	function failfun(response){	 
		odin.showErrorMessage(response);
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
	
 	

