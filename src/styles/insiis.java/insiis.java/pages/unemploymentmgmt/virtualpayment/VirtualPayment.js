

function retrivePersonInfo(response){
	var aac001=response.aac001;
	document.all.aac001.value=aac001; 
	document.all.aab001.value=20100000;
   	aab001Change();
   	queryPerson(aac001,querySuccess,doFail);
}


function querySuccess(response){
	
}

function doChangeDate(obj){
	var date=obj.value;
	if(date!=null && date!=""){
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2);
	}
}

// 
// /保存
function save(){	
 	odin.submit(document.VirtualPaymentForm,doSuccess,null);
}

//提交数据并保存
function doSuccess(){
	alert("缴费记录增加成功！");
	odin.reset();
}
//校验失败
function doFail(response){
	odin.showErrorMessage(response);
} 
function query(){}
function clear(){}
function compute(){}

