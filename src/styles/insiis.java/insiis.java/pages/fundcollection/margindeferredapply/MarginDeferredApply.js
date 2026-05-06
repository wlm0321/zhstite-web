function clear(){
	odin.reset();
}

function doSelect(rs){
	document.all.aac001.value =  rs.aac001;
	//var aac001 =document.all.aac001.value ;
	getMargin(rs.aac001,getMarginSucc,null);
}

function getMarginSucc(response){
	document.all.aae020.value = response.data.aae020;
}

function save(){
	odin.submit(document.margindeferredapplyForm, saveSucc, null);
}

function saveSucc(){
	odin.alert("保存成功");
	odin.billPrint("JX01010027","","aac001 "+document.all.aac001.value ,true);//无框打印
	odin.reset();
}



