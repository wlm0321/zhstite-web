var aac001;
var aae140_10;
var aae140_20;
	function getpersonHjandState(response)
	{
		document.all.aac001.value=response.aac001;
		document.all.aac003.value=response.aac003;
		document.all.aae135.value=response.aae135;
		document.all.eac001.value=response.eac001;
		aac001=document.all.aac001.value;
		personHjandState(aac001,getSuccess,null);
		checkChargeOrNot(aac001,checkSuccess,null);
		checkAae140(aac001,checkAae140Succ,null);
		checkAe140_20(aac001,checkAae140_20Succ,null);
	}
	function checkAae140Succ(response){
		aae140_10=response.data;
		//if(tip){
		//	alert(tip);
		//	odin.reset();
		//}
	}
	function checkAae140_20Succ(response){
	
		aae140_20=response.data;
	}
	function getSuccess(response)
	{
		document.all.aac010.value=response.data.key;
		document.all.state.value=response.data.value;
		retriveInfo();
	}
	function checkSuccess(response)
	{
		document.all.charge.value=response.data;
	}
	function retriveInfo(){
		retriveElementsInfo(aac001,retriveElementsInfoSucc,doFail);
	}
	function retriveElementsInfoSucc(response){
		var deadLst=response.data;
		var gridItemStore=Ext.getCmp("gridItem").store;
	  	var gridItemData=new Array(); 		
	  	for(var i=0;i<deadLst.length;i++){	//显示项目列表
	  		gridItemData[i]=new Ext.data.Record({});
	  		gridItemData[i].data.hz="明细";
	  		gridItemData[i].data.aac001=deadLst[i].aac001;
	  		gridItemData[i].data.aaz001=deadLst[i].aaz001;
	  		gridItemData[i].data.aae001=deadLst[i].aae001;
	  		gridItemData[i].data.aic020=deadLst[i].aic020;
	  		gridItemData[i].data.eac003=deadLst[i].eac003; 
	  		gridItemData[i].data.eae026=deadLst[i].eae026;
	  		gridItemData[i].data.eic003=deadLst[i].eic003;
	  		gridItemData[i].data.eic002=deadLst[i].eic002;
	  	}
	  	gridItemStore.removeAll();
	  	gridItemStore.add(gridItemData);
	
	}
	function doFail(response)
	{
		odin.showErrorMessage(response);
		odin.reset();
	}
	function outprint()
	{	
		if(aae140_10){
			alert(aae140_10);
			//odin.reset();
			return;
		}
		if(aac001==null||aac001==''){
			alert('请先选择人员');
			return false;
		}
		var charge=document.all.charge.value;
		if(charge.match('该人员以下月份养老存在欠费*')){
			alert("该人员存在欠费不能打印");
		}else{
	 		odin.submit(document.all.PrintOldAgeElementForm,doSuccess,null);
	 		}
	}
	function doSuccess()
	{
		var aac010=document.all.aac010.value;
		if(aac010==null||aac010=='')
			aac010="0";
		odin.billPrint("JX04210003","","aac001 "+aac001+" aae011 "+aae011+" aac010 "+aac010,true);
		other();
	}
	function other(){
		odin.reset();
	}
	 
	function daying(){
		if(aae140_20){
			alert(aae140_20);
			//odin.reset();
			return;
		}
		odin.billPrint("JX0101000C",""," aac001 "+aac001,true);
	}
	
function query(){}
function clear(){}
function compute(){}

