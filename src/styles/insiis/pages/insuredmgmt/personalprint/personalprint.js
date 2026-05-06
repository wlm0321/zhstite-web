var aac001;
function findPersonInfo(response){
	aac001=response.aac001;
}


function print(){
	var aic008=document.all.aic008.value;
	var aic009=document.all.aic009.value;
	odin.billPrint("JX01010924",''," aac001 "+aac001+" aic008 "+aic008+ " aic009 "+aic009,'true');
}

