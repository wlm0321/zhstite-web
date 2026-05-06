function query(record){
	var aac001 = document.all.aac001.value;
	if (aac001 ==null ||aac001==""){
		
		alert("请输入查询身份证号码");
		return ;
	}
	getinfo(aac001,succfun,failfun,null,null);
	}

function succfun(response){
	 
	var eac060 =  response.data.eac060;
 
	
	var eaa022 = response.data.eaa022;
	var aic020 = response.data.aic020;
 
	
    	document.all.eac060.value =eac060;
    	document.all.eaa022.value =eaa022;
    	document.all.aic020.value=1580;
        document.all.gf.value = "暂无数据";
        document.all.zfgjj.value = "暂无数据";
        document.all.gsdj.value = "暂无数据";
        document.all.car.value = "暂无数据";
        document.all.bank.value = "暂无数据";
     
     
     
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

