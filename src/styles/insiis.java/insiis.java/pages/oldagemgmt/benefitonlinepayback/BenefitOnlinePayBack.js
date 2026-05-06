	var aaz001;
	var aaz159;
	var aac001;
	var canSave = false;
	function doSelect(record){		
		aac001 = record.aac001;
		loadBasicMessage(aac001,loadBasicMessageSucc,failfun);		
	}
	
	function loadBasicMessageSucc(response){
		 aaz159=response.data.aaz159;
		 aaz001=response.data.aaz001;
		 document.all.aab001.value=response.data.aab001;
		 document.all.eae003.value=response.data.eae003;
		 odin.setSelectValue("aae145","21");
		 aab001Change();
		 canSave = true;
	}
	
	function save(){
		
		if(!canSave){
			odin.alert("请先查找人员信息！");
			return;
		}
		
		document.all.aac001.value=aac001;
		document.all.aaz159.value=aaz159;
		document.all.aaz001.value=aaz001;
		odin.submit(benefitoncepaybackForm,saveSuccess,failfun);
	
	}
	
	function saveSuccess(response){
		
		var	aaz002 = response.data;
  		
  		if(confirm("是否打印企业养老收回表？")){
  			odin.billPrint("JX02010142",""," aaz002 "+aaz002 ,true);
  			odin.billPrint("JX02010143",""," aaz002 "+aaz002 ,true);
  			odin.billPrint("JX02010144",""," aaz002 "+aaz002 ,true);
  			odin.billPrint("JX02010145",""," aaz002 "+aaz002 ,true);

  		}
  		odin.alert("保存成功",doOther);
	}
		
		
		
	function doOther(){
		odin.reset();
	}
	
	function clear(){
  		odin.reset();
	}
	
	function failfun(response){	 
		odin.showErrorMessage(response);
		odin.reset();
		return false;
	}	
   
     function doCount(){
     	
     }
     
		
	function doReset(){
    	odin.reset();
    }
	
  
 	

