/**
 * 类说明：养老指数管理,管理指数信息
 * @author 郭文峰
 */

/**
获取参数列表
*/
var row;

function retriveInfo(response){
	document.all.aac001.value=response.aac001;
	var aac001=document.all.aac001.value;
	loadNXInfo(aac001,loadAzz001Succ,doFail);
}

function loadAzz001Succ(response){
	var aac001=document.all.aac001.value;
	document.all.eac003.value=response.data.eac003;
	document.all.eac004.value=response.data.eac004;
	document.all.eac005.value=response.data.eac005;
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
	var eac004=document.all.eac004.value;
	 
	if(eac004==null){
		odin.alert("医疗年限不能为空！");
		return;
	}
	 
 	odin.submit(document.YLnxForm,doSuccess,null);
}
/*
提交数据并保存,保存成功

*/
function doSuccess()
{
	alert("保存成功");
	odin.reset();
}



