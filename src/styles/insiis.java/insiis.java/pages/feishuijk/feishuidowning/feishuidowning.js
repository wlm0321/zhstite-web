function setValue(){ 
	var aae002a=(document.all.aae002a.value).replace(/-/g,"");
	var aae002b=(document.all.aae002b.value).replace(/-/g,"");
	getFeiShuidowning(aae002a,aae002b,checkPersonInsureSuess,null);
	getDuiZhangdowning(aae002a,aae002b,duizhangDowningSuess,null)
	
}

function checkPersonInsureSuess(response){
	alert("下载完成！");
	//odin.reset();
}

function duizhangDowningSuess(response){
	document.all.certificateno_bd.value=response.data.certificateno_bd;
	document.all.paymoney_bd.value=response.data.paymoney_bd;
	document.all.paymoneyz_bd.value=response.data.paymoneyz_bd;
	document.all.paymoneyf_bd.value=response.data.paymoneyf_bd;
	
	document.all.certificateno_ty.value=response.data.certificateno_ty;
	document.all.paymoney_ty.value=response.data.paymoney_ty;
	document.all.paymoneyz_ty.value=response.data.paymoneyz_ty;
	document.all.paymoneyf_ty.value=response.data.paymoneyf_ty;
}

function clear(){}

