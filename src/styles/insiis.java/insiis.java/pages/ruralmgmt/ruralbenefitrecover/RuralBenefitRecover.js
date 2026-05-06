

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
		document.all.aac001.value=aac001;
		document.all.eac001.value=response.eac001;
		document.all.aac003.value=response.aac003;
		document.all.aae135.value=response.aae135;
		if(aac001!=""){ 
			canChange(aac001,canChangeSuccess,doFail);
		}
} 	
/*
能享受待遇
*/
function canChangeSuccess(response){

	document.all.aaz001.value=response.data.aaz001;
	if(response.data.eac061==null || response.data.eac061==""){
		document.all.eac061.value=Date.addMonthYM(SysParam.pjym,1);
	}else{
		document.all.eac061.value=response.data.eac061;
	}
	
	
	if(response.data.eac061==null || response.data.eac061==""){
			document.all.eac061.value=Date.addMonthYM(SysParam.pjym,1);
	}else{
			document.all.eac061.value=Date.addMonthYM(SysParam.pjym,1);
			document.all.eac061_pause.value=response.data.eac061;
	}
	document.all.eae003.value=response.data.eae003;
	document.all.eac059.value=response.data.eac059;
	document.all.aaz159.value=response.data.aaz159;

	var oldLst=response.data.oldLst;
	  	var gridItemStore=Ext.getCmp("gridItem").store;
  		var gridItemData=new Array(); 		
  		for(var i=0;i<oldLst.length;i++){	//显示待遇项目列表
  			gridItemData[i]=new Ext.data.Record({});
  			gridItemData[i].data.aaa036=oldLst[i].aaa036;
  			gridItemData[i].data.aaa037=oldLst[i].aaa037; 
  			gridItemData[i].data.aae019=oldLst[i].aae019;
  			gridItemData[i].data.eac062=0;
  			gridItemData[i].data.eac063=0;
  		}
  		gridItemStore.removeAll();
  		gridItemStore.add(gridItemData);

  	//	cal();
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
	if(document.all.eac061.value>Date.addMonthYM(SysParam.pjym,1)){
		alert("变动日期不能大于:"+Date.addMonthYM(SysParam.pjym,1));
		return;
	}
	//alert(document.all.eac001.value);
 	odin.submit(document.ruralbenefitrecoverform,doSuccess,null);
}
/*
提交数据并保存,审批成功

*/
function doSuccess()
{
	alert("恢复成功");
	odin.reset();
}
/*
刷新
*/
function refresh()
{
	odin.reset();
}
/*
计算待遇补发
*/
function cal()
{
	var eae003=document.all.eae003.value;
	var aac001=document.all.aac001.value;
	var eac061=document.all.eac061.value;
	calcOnceBenefit(aac001,eae003,eac061,calSucc,doFail);
}
/*

计算补发待遇成功
*/
function calSucc(response){		
	
	
	  	var eae003=document.all.eae003.value;
		var aac001=document.all.aac001.value;
		var eac061=document.all.eac061.value;
		var eac061_pause=document.all.eac061_pause.value;
		
		if(parseFloat(eac061) -parseFloat(eac061_pause)<0){
			odin.alert("恢复时间不能小于暂停时间！");
			document.all.eac061.value='';
			return;
		}
	
		if(document.all.eac061.value>Date.addMonthYM(SysParam.pjym,1)){
			odin.alert("变动日期不能大于:"+Date.addMonthYM(SysParam.pjym,1));
			document.all.eac061.value='';
			return;
		}
	

	var oldLst=response.data.items; //包含补发月数，补发金额
  	for(var i=0;i<oldLst.length;i++){
  		if(oldLst[i].aaa036!=null || oldLst[i].aaa036!=""){
  			var aaa036=oldLst[i].aaa036;
  			var line=Ext.getCmp("gridItem").store.find("aaa036",aaa036);
  			if(line!=-1)  
        	{ 					
  				odin.ext.getCmp("gridItem").store.getAt(line).set('eac062',oldLst[i].eac062); 					
  				odin.ext.getCmp("gridItem").store.getAt(line).set('eac063',oldLst[i].eac063);
  			}  
  		}
  			
  	}
  			

}
function query(){}
function clear(){}
function compute(){}

