function setInfo(){
	var aac001=document.all.aac001.value;
	seleReceipt(aac001,seleReceiptSucc,null);
}
function seleReceiptSucc(response){
	alert(response.data.aab301);
	document.all.aaz341.value=response.data.aaz341;
	odin.setSelectValue('aab301',response.data.aab301);
	odin.setSelectValue('aab299',response.data.aab299);
	odin.setSelectValue('aae140',response.data.aae140);
	document.all.aae270.value=response.data.aae270;
	document.all.aac003.value=response.data.aac003;
	document.all.aac002.value=response.data.aac002;
	document.all.aae011.value=response.data.aae011;
	document.all.aae036.value=response.data.aae036;
	document.all.aae013.value=response.data.aae013;
}
function setAae036(){
 var aae036=document.all.aae036f.value;
 document.all.aae036.value=aae036.replace(/-/g,"");
}
function save(){
odin.submit(RevokeUPForm,saveSucc,null);
}
function saveSucc(){
	alert("保存成功");
}
function saveFail(){
}
function clear(){
odin.reset();
}
function compute(){}
function query(){}

