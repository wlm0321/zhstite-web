function retrivePersonInfo(response){
	var aac001=response.aac001;
	document.all.aac001.value=aac001; 
	retriveInfo(aac001,retriveInfoSuc,doFail);
}
function retriveInfoSuc(response){
	var eab001=response.data.eab001;
	document.all.eab001.value=response.data.eab001;
   	eab001Change();
	document.all.aae033.value=response.data.aae033;
	document.all.ejc002.value=response.data.ejc002;
}
//保存
function save()
{	
 	odin.submit(document.InsureTransOutForm,doSuccess,null);
}

//提交数据并保存
function doSuccess(response)
{
	alert("转出成功");
	print(response.data);
	odin.reset();
}
//校验失败
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
} 
function print(aaz002){
	if(confirm("是否打印失业关系转移单？")){
		odin.billPrint("YW02010015","","YWRZID "+aaz002,true);
	}
}
function query(){}
function clear(){}
function compute(){}

