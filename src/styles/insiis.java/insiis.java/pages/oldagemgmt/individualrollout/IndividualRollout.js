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
		document.all.aac003.value=response.aac003;
		document.all.eac001.value=response.eac001;
		document.all.aae135.value=response.aae135;   
		//odin.formClear(document.oldBenefitPauseForm);
		document.all.aac001.value=aac001;
		//odin.alert(response.aac001);
		if(aac001!=""){
			canChange(aac001,MDParam.param1,canChangeSuccess,doFail);
		}
} 	
/*
能享受待遇
*/
function canChangeSuccess(response){
	document.all.aaz001.value=response.data.aaz001;
	document.all.eac061.value=Date.addMonthYM(SysParam.pjym,1); 
	document.all.eae003.value=response.data.eae003;
	document.all.eac059.value=response.data.eac059; 
	document.all.aaz159.value=response.data.aaz159;
	
	  document.all.aab001.value=response.data.aab001;	
	  document.all.aab004.value=response.data.aab004;
	  document.all.aae020.value=response.data.aae020;

	var oldLst=response.data.oldLst;
	  	var gridItemStore=Ext.getCmp("gridItem").store;
  		var gridItemData=new Array(); 	
  		var n=0;
  		var m=0;	
  		for(var i=0;i<oldLst.length;i++){	//显示待遇项目列表
  			gridItemData[i]=new Ext.data.Record({});
  			gridItemData[i].data.hz='';
  			gridItemData[i].data.aaa036=oldLst[i].aaa036;
  			gridItemData[i].data.aaa037=oldLst[i].aaa037; 
  			gridItemData[i].data.aae019=oldLst[i].aae019;
  		}
  		gridItemStore.removeAll();
  		gridItemStore.add(gridItemData);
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
 	odin.submit(IndividualRolloutForm,doSuccess,null);
}
/*
提交数据并保存,审批成功

*/
function doSuccess()
{
	odin.alert("暂停成功",other);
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

