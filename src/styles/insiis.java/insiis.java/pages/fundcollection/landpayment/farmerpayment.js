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
    	 document.all.eac001.value=response.eac001;
    	 document.all.aae135.value=response.aae135;
    	     	 document.all.aac003.value=response.aac003;
    	 
    	 checkAac001(aac001,checkAac001Success,null);
 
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
	
	
	function getUnits(){
		var aac001 = document.all.aac001.value;
		var aaz001 = document.all.aaz001.value;
		if(aac001==null||aac001==''){
			alert('请输入人员！')
			return false;
		}
	}
	
	
	//保存补缴申请
	function save(){
		odin.submit(farmer_whForm, saveSuccess, null);
	}
		
	//保存成功
	function saveSuccess(rm){
		//alert(sno);
    	odin.alert("保存成功");
	}

