	function doSelect(record){	
		document.all.aac001.value = record.aac001;
		document.all.eac001.value = record.eac001;
		document.all.aac003.value = record.aac003;
		document.all.aae135.value = record.aae135;
		var aac001 = document.all.aac001.value;	
		checkJoinInsurance(aac001,checkJoinInsuranceSucc,null);
	}
	
	function checkJoinInsuranceSucc(response){	
		document.all.aaz001.value = response.data.aaz001;
		document.all.aab001.value = response.data.aab001;
		document.all.aab004.value = response.data.aab004;
		odin.setSelectValue("aae140",response.data.aae140);	
		odin.setSelectValue("aaz289",response.data.aaz289);	
		var date3=response.data.aac007;
		if(date3!=null && date3!=""){
		    var date2=Date.parseDate(date3,'Ymd');
			var workdata=date2.format('Y-m-d');
			if(workdata==""){
	   			document.all.aac007.value="";
	 		}else{
	   		    document.all.aac007.value=workdata;
	 		}
		}
	}
	function save(){
	alert(1);
	    var aac001 = document.all.aac001.value;	
	    odin.submit(document.GradechangeForm, doSuccess, null);	
	}

	function doSuccess(response){
		aaz002 = response.data;
  		odin.alert("变更成功！");
  		doReset();
  	}
  
	function doFail(response){
  		odin.showErrorMessage(response);
  	}
    
    function doReset(){
    	odin.reset();
    }

