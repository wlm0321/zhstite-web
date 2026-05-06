/**
 * 模块:养老待遇暂停
 * 作者 郭文峰
 * 时间:2008-3-18
 *功能:检查能否享受该待遇，录入暂停信息
 */

/**
检索能否享受待遇
*/
function canBenefitPause(response){
		var aac001=response.aac001;	 
		if(aac001!=""){
			canChange(aac001,canChangeSuccess,doFail);
		}
} 	
/*
能享受待遇
*/
function canChangeSuccess(response){
	document.all.aaz001.value=response.data.aaz001;
	document.all.aac003.value=response.data.aac003;
	document.all.aae135.value=response.data.aae135;
	  document.all.aab001.value=response.data.aab001;	
	  document.all.aab004.value=response.data.aab004;
	  document.all.aac001.value=response.data.aac001;

}
/*
校验失败
*/
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}
/*
保存

*/
function save()
{
 	odin.submit(RecoveryForm,doSuccess,null);
}
/*
提交数据并保存,审批成功

*/
function doSuccess()
{
	odin.alert("恢复成功",other);
}

function other(){
    odin.reset();
}

function defaultSumRender(v, params, data){
	return odin.round(v,2);
}

function refresh()
{
	odin.reset();
}
function query(){}
function clear(){}
function compute(){}

