function query(record){
	var aac001 = document.all.aac001.value;
	getinfo(aac001,succfun,failfun,null,null);
	}

function succfun(response){
	 
	var eac060 =  response.data.eac060;
	if(eac060 ==0){
		eac060 ="否";
	}else{
		eac060 ="是";
	}
	
	var eaa022 = response.data.eaa022;
	
	if(eaa022 ==0){
		eaa022 ="否";
	}else{
		eaa022 ="是";
	}
	
    	document.all.eac060.value =eac060;
    	document.all.eaa022.value =eaa022;
     
	}


function doSelect(record){
		document.all.aac001.value=record.aac001;
}

function doReset(){
	  	odin.reset();
	}
	
function failfun(response){
		 
		document.all.eac060.value = response.eac060;
}

