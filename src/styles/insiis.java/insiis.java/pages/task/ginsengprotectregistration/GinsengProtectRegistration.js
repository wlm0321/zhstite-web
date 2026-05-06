function query(){
	
	var projid = document.all.projid.value;
	
	if(projid != ""){
		
		projidQuery(projid,projidQueryResult,null);
		
	}else{
		alert("统一办件编码不能为空");
	}
	
}

function register(){
	
}

function projidQueryResult(response){
	
	document.all.aab301.value = response.data.aab301;
	document.all.bab010.value = response.data.bab010;
	odin.setSelectValue("bac133",response.data.bac133);
	odin.setSelectValue("bac134",response.data.bac134);
	odin.setSelectValue("bac161",response.data.bac161);
	document.all.bae040.value = response.data.bae040;
	document.all.bae041.value = response.data.bae041;
	document.all.bae042.value = response.data.bae042;
	odin.setSelectValue("bke330",response.data.bke330);
	document.all.aac002.value = response.data.aac002;
	document.all.aac003.value = response.data.aac003;
	document.all.aac058.value = response.data.aac058;
	document.all.aae005.value = response.data.aae005;
	
}

