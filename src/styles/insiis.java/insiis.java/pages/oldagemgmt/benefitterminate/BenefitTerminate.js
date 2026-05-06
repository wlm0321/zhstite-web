/**
 * 模块:养老待遇终止
 * 作者 郭文峰
 * 时间:2008-3-18
 *功能:检查能否享受该待遇，录入终止信息
 */

/**
检索能否享受待遇
*/
function canBenefitTerminate(response){
		var aac001=response.aac001;	   
		odin.formClear(document.oldBenefitTerminateForm);
		document.all.aac001.value=aac001;
		if(aac001!=""){
			isInHospital(aac001,inHospitalSucc,inHospitalFail);
		}
} 	

function inHospitalSucc(response){
	var aac001 = document.all.aac001.value;
	canChange(aac001,MDParam.param1,canChangeSuccess,doFail);
}

function inHospitalFail(response){
	if(!confirm("该人还在住院中！"+"\n"
				+"继续操作点 “确定”")){
	      	odin.reset();
	      	return;
	}	
	var aac001 = document.all.aac001.value;
	canChange(aac001,MDParam.param1,canChangeSuccess,doFail);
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
	var oldLst=response.data.oldLst;
	  	var gridItemStore=Ext.getCmp("gridItem").store;
  		var gridItemData=new Array(); 	
  		var n=0;
  		var m=0;	
  		for(var i=0;i<oldLst.length;i++){	//显示待遇项目列表
  			gridItemData[i]=new Ext.data.Record({});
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
 	odin.submit(document.oldBenefitTerminateForm,doSuccess,null);
}
/*
提交数据并保存,审批成功

*/
function doSuccess()
{
	odin.alert("终止成功",other);
}

function other(){
    odin.reset();
}
/*
刷新
*/
function refresh()
{
	odin.reset();
}
function query(){}
function clear(){}
function compute(){}

