	var birth=0;
	var today=0;
	var aac001;
	//清空操作
	function reset(){
		odin.reset();
	}

	function query(){
		search();
	}
	function clear(){
		reset();
	}
	function compute(){
	}
	
	//获取个人信息
	function findPersonInfo(response){
    	 aac001 = response.aac001;
    	 document.all.aac001.value=aac001;
    	 document.all.aac001_1.value=aac001;
    	 document.all.eac001.value=response.eac001;
    	 document.all.aae135.value=response.aae135;
    	 document.all.aac003.value=response.aac003;
    	 
    	 checkAac001Ac38(aac001,checkAac001Ac38Success,null);
    	 
    	 checkAac001(aac001,checkAac001Success,null);
 
	}
	
	
	function checkAac001Ac38Success(response){
		if(!response.data){
			odin.confirm("已做过此土征2000/8000抵扣操作！",check10);
		}
	}
	
	
	
	function checkAac001Success(response){
		if(!response.data){
			odin.confirm("城乡居保险种要求先退保,清空！",check10);
		}
	}

	function check10(btn){
		if(btn=="ok"){
			clear();
		}else{
			clear();
		}
	}
	
	//保存补缴申请
	function save(){
		odin.submit(landincome_whForm, saveSuccess, null);
	}
		
	
	
	
	//保存成功
	function saveSuccess(rm){
		//alert(sno);
    	odin.confirm("保存成功，,是否打印单据",doOtherSucc,"提示");
	}
	

	function doOtherSucc(btn)
	{
		
		if(btn=="ok"){
    		    odin.billPrint("JX01019009","","aac001 "+aac001,true);//养老
				odin.billPrint("JX01019010","","aac001 "+aac001,true);//养老
				//odin.billPrint("JX01019011","","aac001 "+aac001,true);//养老
				//odin.billPrint("JX01019012","","aac001 "+aac001,true);//养老
		}
   	
		odin.reset();
	}
	

