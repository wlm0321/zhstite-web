function Select(record){
		document.all.aac001.value = record.aac001;
	   	document.all.aac006.value = record.aac006;
		document.all.aac004.value = record.aac004;
		document.all.aac003.value = record.aac003;
		document.all.aae135.value = record.aae135;
		
		var temp = new String(document.all.aac006.value).substr(0,6);
		var aac004 = document.all.aac004.value;
		if(aac004=="1"){
			document.all.retireYM.value=Date.addMonthYM(temp,60*12);
		}else if (aac004=="2"){
			document.all.retireYM.value=Date.addMonthYM(temp,50*12);
		}
	
		var aac001 = document.all.aac001.value;
		
		 //alert("失败");
		shuxingDao(aac001,chPersonInfoSuccess,null);
		checkCanIns(aac001,checkCanRegSuccess,null);
	}
	
	function checkCanRegSuccess(response){
		
	//	odin.setSelectValue("ajc090",response.data.ajc090);
		document.all.ajc090.value=response.data.ajc090;
	//	document.all.aae013.value=response.data.aae013;
	//	odin.setSelectValue("ejc015","0"); 
	//	document.all.ejc015.value="0";
	//	var aac001 = document.all.aac001.value;
	  //  retrieveOweIns(aac001,retrieveOweSuccess,null);
	}
	
	function retrieveOweSuccess(response){
		var aac001 = document.all.aac001.value;

		calcTotalMonthsIns(aac001,calcTotalMonthsSuccess,calcTotalMonthsFail);
	
	}
	
	
	
	function chPersonInfoSuccess(response){
		
		var aae160=(response.data.list[0][0]).aae160;
		var aaz308=(response.data.list[0][0]).aaz308;
		document.all.aaz308.value=aaz308;
		document.all.ajc093.value=aae160;
		odin.setSelectValue("aae160",aae160);
		
		
		
	}
	
	function calcTotalMonthsSuccess(response){
		//document.all.ajc092.value=response.data.ajc092;
		//document.all.ejc006.value=response.data.ejc006;
		//document.all.ajc059.value=response.data.ajc059;
		document.all.aab001.value=response.data.aab001;
   		
	
	}
	
	function save(){
		
		odin.submit(document.UnempolymentInsForm,doSuccess,null);
	
	}
	function doSuccess(response){	
		//print2(response.data);
		alert("变更失业登记成功！");
		//odin.reset();
    }
		

