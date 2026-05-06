var canSave = true;  
/**
检索能否享受待遇
*/
function canBenefitPause(response){
		var aac001=response.aac001;	   
		document.all.aac001.value=aac001;
		if(aac001!=""){ 
			canChange(aac001,canChangeSuccess,doFail);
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
function save(){
	
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
		if(!canSave){
			alert("暂停年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
			return;
		}
 	odin.submit(document.BenefitPauseForm,doSuccess,null);
}
/*
提交数据并保存,审批成功

*/
function doSuccess()
{
	alert("暂停成功");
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
    function eac061Change(){
    	var eac061 = document.all.eac061.value;
    	if(eac061.length != 6){
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.eac061.value = "";
    		return;
    	}
    	if(eac061 > Date.addMonthYM(SysParam.pjym,1)){
    		alert("暂停年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
    		canSave = false;
    	}else{
    		canSave = true;
    	}
    }

