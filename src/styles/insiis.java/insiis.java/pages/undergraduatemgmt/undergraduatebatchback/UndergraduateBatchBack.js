function clear(){
	odin.reset();
}

function compute(){
	
}

function save(){
	odin.submit(document.undergraduatebatchinsureForm, saveSucc, null);
}

function saveSucc(response){
	//alert(response.data);
	if(confirm("是否打印退费名单？")){
  		odin.billPrint("YW01010093","","aaz002 "+response.data+
  		 " eac116 "+document.all.eac116.value+" aae001 "+document.all.aae001.value,true);
  	}
	alert("保存成功！");
	odin.reset();
}

function query(){
	var aae001 = document.all.aae001.value;
	var eac116 = document.all.eac116.value;
	odin.loadPageGridWithQueryParams("grid",{aae001:aae001,eac116:eac116});
	
}



