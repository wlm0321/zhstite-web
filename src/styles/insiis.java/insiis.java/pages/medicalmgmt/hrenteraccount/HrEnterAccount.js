	
	function checkRetrieAdminAudit(response)
    {	
    	var aac001;
    	aac001=response.aac001;
    	document.all.aac001.value=aac001;
    	document.all.aac003.value=response.aac003;
    	if(aac001!=""){ 
			checkPeople(aac001,checkPeopleSuccess,null);
		}
    }
    
    function checkPeopleSuccess(response){
    	if(response.data.flag==-1){ 
    		alert("该人员不是离休二乙特殊人员，不能报销");
    		odin.reset();
    		return;
		}
		document.all.eke083.value=response.data.eke083;
	}
	
	function save(){
		var aac001;
    	aac001=document.all.aac001.value;
    	if(aac001 == "" || aac001 == null){
			alert("请先读卡或输入社保编号！");
			odin.reset(); 
		}
		checkInfo(aac001,checkInfoSuccess,null); 
	}

	function checkInfoSuccess(response){			
		if(response.data.flag==-1){
			if(!confirm("该人员目前还存在未核销的记录！"+"\n"+"继续操作点 “确定”")){
  				odin.reset();
	      		return;	  
	    	}
		}				
  		odin.submit(document.HrEnterAccountForm,doSuccess,null); 
  	}
  	
  	function doSuccess(){							
  		alert("保存成功");
  		odin.reset();
  	}
  	
  	function changeAkb0811()
     {	
     	//var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字和.，规定出现的第一个字符不准为. 
     	 var re = /^[-|+]?[0-9]+.?[0-9]*$/; 
	     if (!re.test(document.all.eke083.value))
	     {
	        alert("请输入正确的金额值(例:88.8)");
	        return false;
	     }		     	  	     
	  }
  	
  	function doQuery(){
  		var ekz030;
    	ekz030=document.all.ekz030.value;
  		if(ekz030!=""){ 
			subPro(ekz030,subProSuccess,null);
		}
	}
	
	function subProSuccess(response){
		document.all.elc007.value = response.data.elc007;
	}

