function doQuery(){

	var aab030=document.all.aab030.value;
	if(aab030==""){
		alert("税号为空");
		return;
	}
	getAab069(aab030,succfun,null);
	//人员ID
	
}
function succfun(response){
	
	if(response.data.length>0){
		document.all.AAB069.value=response.data[0][1];
	}else{
		alert("该税号没有对应的单位");
	}
}

function save(){
	
    	odin.submit(shuihaochaxunForm,doSuccess,null)
}
function doSuccess(){
	alert("保存成功");
	odin.reset();
}
function clear(){
	odin.reset();
}

