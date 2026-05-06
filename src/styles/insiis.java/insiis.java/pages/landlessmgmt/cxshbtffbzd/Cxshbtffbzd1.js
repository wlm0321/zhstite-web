	function findPersonInfo(response){
		//alert("123");
		var aac001=response.aac001;
		if(aac001!=""){
			getPersonJbInfo(aac001,findInfoSuccess,findInfoFail);   
		}
	}
	function getPersonJbInfo(aac001,succfun,failfun,asynchronous,isMask){
		  var ODA_TRANSMIT_OBJECT = {};
		  ODA_TRANSMIT_OBJECT.aac001 = aac001;
		  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landlessmgmt/cxshbtffbzd/GetPersonJbInfoAction.do?method=getPersonJbInfo',
			  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
		} 
	
	function findInfoFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function findInfoSuccess(response){
		//alert("123");
		document.all.aaz001.value=response.data.aaz001;
		document.all.aaz159.value=response.data.aaz159; 
		document.all.bac150.value=response.data.bac150;  
		document.all.aaz289.value=response.data.aaz289;
		document.all.aaz157.value=response.data.aaz157;
		document.all.aac001.value=response.data.aac001;
		document.all.aac003.value=response.data.aac003;
		document.all.aae135.value=response.data.aae135; 
		document.all.eic112.value=response.data.eic112;
		document.all.aae041.value=response.data.aae041;
		document.all.aae042.value=response.data.aae042;
		document.all.eaa082.value=response.data.eaa082;
		document.all.eaa083.value=response.data.eaa083;
		document.all.eac149.value=response.data.eac149;
		document.all.bfje.value=response.data.bfje;
		document.all.bfys.value=response.data.bfys; 
	}
	 
	//娓呭睆
function clear(){
       	odin.formClear(document.CxshbtffbzdFrom);	
	}
 
 function save(){  
 	   odin.submit(document.CxshbtffbzdFrom,saveInfoSuccess,saveInfofail);

 }

 function saveInfoSuccess(){  
	 alert("淇濆瓨鎴愬姛锛?);
     odin.reset();
   }
 
 function saveInfofail(){
 	odin.reset();
 }
   
   
 


