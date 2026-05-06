	  
	var canSave = false; 
	var canCount = true; 
	var death;
	
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		var aac001 = document.all.aac001.value;
		var aae145 = document.all.aae145.value;
		if(aac001 == null || aac001 == ""){
    		odin.alert("必须先选定人员！");
    		return;
    	}
		if(!canSave){
			odin.alert("请先点击[计算]按钮计算待遇！");
			return;
		}
		if(aae145 == "11"){
			var aae008 = document.all.aae008.value;		
			if(aae008 == null || aae008 == ""){
    			odin.alert("银行行号不能为空！");
    			return;
    		}	
		}
		if(aae145 == "12"){
			var eac014 = document.all.eac014.value;		
			var eac015 = document.all.eac015.value;	
			var eac016 = document.all.eac016.value;	
			if(eac014 == null || eac014 == "" || eac015 == null || eac015 == "" || eac016 == null || eac016 == ""){
				odin.alert("收款人姓名、地址、邮编不能为空！");
    			return;
			}
		}
		var aae010 = document.all.aae010.value;
		var eaz049 = document.all.eaz049.value;
		var aae009 = document.all.aae009.value;
		if(aae010==null || aae010=="" || eaz049==null || eaz049=="" || aae009==null || aae009==""){
    		document.all.ead184.value = "";
    		odin.getGridJsonData("list");
			odin.getGridJsonData("list1");
			odin.submit(benefitConfirmForm,doSuccess,null);
    	}else{
    		var aac001 = document.all.aac001.value;
    		getEad184(aac001,getEad184SaveSucc,getEad184SaveFail);
		}
	}		
	
	function getEad184SaveSucc(response){
		document.all.ead184.value = response.data;
		odin.getGridJsonData("list");
		odin.getGridJsonData("list1");
		odin.submit(benefitConfirmForm,doSuccess,null); 
	} 

	function getEad184SaveFail(){
		odin.showErrorMessage(response);
	} 
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(response){
  		odin.alert("保存成功");
  		odin.reset(); 		
  		var aaz002 = response.data;
		var aae145 = document.all.aae145.value;
		var aae010 = document.all.aae010.value;
		var aae009 = document.all.aae009.value;
		var eaz049 = document.all.eaz049.value;
		if(aae145 == "21"){	//社保直接发放
  			if(confirm("是否打印工伤一次性支付单？")){
  				odin.billPrint("YW02010003","","YWRZID "+aaz002,true);
  			}
		}
  	}
    
    function doReset(){
    	odin.reset();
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
	
	

	

