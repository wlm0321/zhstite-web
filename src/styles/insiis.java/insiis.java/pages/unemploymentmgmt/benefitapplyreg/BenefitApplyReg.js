function appyRegInfo(response){
	var aac001=response.aac001;
	document.all.aac001.value=aac001;
	canApplyReg(aac001,canApplyRegSucc,doFail);
}
function canApplyRegSucc(response){
	if(response.data){
		document.all.ejc007.value=SysParam.sysdate.format('Y-m-d');
	}else{
		alert("该人员不在享受期内！");
		odin.reset();
	}
}
//保存
function save()
{
 	odin.submit(document.BenefitApplyRegForm,doSuccess,null);
}

//提交数据并保存
function doSuccess()
{
	alert("申领成功");
	odin.reset();
}
//校验失败
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}
function query(){}
function clear(){}
function compute(){}

