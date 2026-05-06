
//校验失败
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}
//保存
function save()
{
 	odin.submit(document.BenefitBatchAdjustForm,doSuccess,null);
}
//提交数据并保存,审批成功
function doSuccess()
{
	alert("调资成功");
	odin.reset();
}

function query(){}
function clear(){}
function compute(){}



