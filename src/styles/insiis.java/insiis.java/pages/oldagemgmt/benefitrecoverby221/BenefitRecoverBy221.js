/**
 * 模块:养老待遇恢复
 * 作者 郭文峰
 * 时间:2008-3-18
 *功能:检查能否享受该待遇，计算待遇补发,录入恢复信息
 */

/**
检索能否享受待遇
*/
function canBenefitRecover(response){
		var aac001=response.aac001;	   
		odin.formClear(document.benefitRecoverBy221Form);
		document.all.aac001.value=aac001;
		if(aac001!=""){ 
			canChange(aac001,MDParam.param1,canChangeSuccess,doFail);
		}
} 	
/*
能享受待遇
*/
function canChangeSuccess(response){
	document.all.aaz001_old.value=response.data.aaz001_old;
	document.all.aab001_old.value=response.data.aab001_old;
	document.all.aab004_old.value=response.data.aab004_old;
	document.all.eae003_old.value=response.data.eae003_old;
	document.all.aaz159_old.value=response.data.aaz159_old;
	
	document.all.aaz001_land.value=response.data.aaz001_land;
	document.all.aab001_land.value=response.data.aab001_land;
	document.all.aab004_land.value=response.data.aab004_land;
	document.all.eae003_land.value=response.data.eae003_land;
	document.all.aaz159_land.value=response.data.aaz159_land;
	

	document.all.eac061.value=Date.addMonthYM(SysParam.pjym,1);

	
	document.all.eac059.value=response.data.eac059;
	
	
	var oldLst=response.data.oldlist;
	  	var gridItemStore1=Ext.getCmp("gridItem1").store;
  		var gridItemData1=new Array(); 		
  		for(var i=0;i<oldLst.length;i++){	//显示待遇项目列表
  			gridItemData1[i]=new Ext.data.Record({});
  			gridItemData1[i].data.aaa036=oldLst[i].aaa036;
  			gridItemData1[i].data.aaa037=oldLst[i].aaa037; 
  			gridItemData1[i].data.aae019=oldLst[i].aae019;

  		}
  		gridItemStore1.removeAll();
  		gridItemStore1.add(gridItemData1);
  		//cal();
  		
  	var landLst=response.data.landlist;
	  	var gridItemStore2=Ext.getCmp("gridItem2").store;
  		var gridItemData2=new Array(); 		
  		for(var i=0;i<landLst.length;i++){	//显示待遇项目列表
  			gridItemData2[i]=new Ext.data.Record({});
  			gridItemData2[i].data.aaa036=landLst[i].aaa036;
  			gridItemData2[i].data.aaa037=landLst[i].aaa037; 
  			gridItemData2[i].data.aae019=landLst[i].aae019;

  		}
  		gridItemStore2.removeAll();
  		gridItemStore2.add(gridItemData2);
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
function save(){
	var eac061_pause=document.all.eac061_pause.value;
	var eac061=document.all.eac061.value;
	
//	alert(eac061);
//	alert(eac061_pause);
//	
//	
//	if(parseFloat(eac061) -parseFloat(eac061_pause)<0){
//		odin.alert("恢复时间不能小于暂停时间！");
//		document.all.eac061.value='';
//		return;
//	}
//
//	if(document.all.eac061.value>Date.addMonthYM(SysParam.pjym,1)){
//		odin.alert("变动日期不能大于:"+Date.addMonthYM(SysParam.pjym,1));
//		document.all.eac061.value='';
//		return;
//	}
 	odin.submit(document.benefitRecoverBy221Form,doSuccess,null);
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
/*
刷新
*/
function refresh()
{
	odin.reset();
}

function defaultSumRender(v, params, data){
	return odin.round(v,2);
}
function query(){}
function clear(){}
function compute(){}

