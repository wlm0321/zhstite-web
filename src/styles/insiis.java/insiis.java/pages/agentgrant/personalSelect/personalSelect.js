/**
 * 模块:养老待遇暂停
 * 作者 郭文峰
 * 时间:2008-3-18
 *功能:检查能否享受该待遇，录入暂停信息
 */

/**
检索能否享受待遇
*/
function selectquery(response){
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
	var grid=Ext.getCmp("grid").store;
	var mx_list=new Array(response.data.mxData.length);
//	alert(response.data.mxData.length);
	for(var i=0;i<response.data.mxData.length;i++){
		mx_list[i]=new Ext.data.Record({});
  		mx_list[i].data.aae002=response.data.mxData[i].aae002;
  		mx_list[i].data.eae003=response.data.mxData[i].eae003;
  		mx_list[i].data.eac046=response.data.mxData[i].eac046;
  		//alert(response.data.hkc2Data[i]);
  		mx_list[i].data.eic013=response.data.mxData[i].eic013;
  		mx_list[i].data.aae145=response.data.mxData[i].aae145;
  		mx_list[i].data.aae008=response.data.mxData[i].aae008;
  		mx_list[i].data.aae010=response.data.mxData[i].aae010;
  		mx_list[i].data.aae019=response.data.mxData[i].aae019;
  		mx_list[i].data.aaa037=response.data.mxData[i].aaa037;
	}
	grid.removeAll();
	grid.add(mx_list);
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



function refresh()
{
	odin.reset();
}
function query(){}
function clear(){}
function compute(){}

