
function querySendData(){

	var begin = document.all.begin.value;
	var end = document.all.end.value;
	var aaz001 = document.all.aaz001.value;
	
	if(aaz001 ==null || aaz001 == ""){
		alert("请选择单位！");
		return false;
	}
	odin.loadPageGridWithQueryParams("adf2list",{aaz001:aaz001,begin:begin,end:end});	
}


function failfun(){
	alert('发送失败');
}


function clear(){
	odin.reset();
}


function save(){
	odin.submit(document.financebatchcancelForm,doSuccess,null);
}


function doSuccess(rm){
	alert("发送成功！");
	odin.reset();
}


function clear(){
	odin.reset();
}


