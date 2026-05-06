var canSave = true;  
var aac033 = "";
var ljjfnx = "";
var ala040 = "";//伤残等级
var eac061 = "";//预计缴费到期时间
var aic001 = "";//视同缴费工龄
function save(){//EndYearsChangeForm
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		odin.alert("必须先选定人员！");
    		return;
    	}	
		if(!canSave){
			odin.alert("请先修改终止年月年月！");
			return;
		}
		aac033=document.all.aac033.value;
		ljjfnx=document.all.ljjfnx.value;
		ala040=document.all.ala040.value;
		eac061=document.all.eac061.value;
		aic001=document.all.aic001.value;
		
		odin.getGridJsonData("list");
		odin.submit(EndYearsChangeForm,doSuccess,null);
}
function doSuccess(response){
	var	aaz002 = response.data;
	if(confirm("是否打印工伤定期发放延期人员确认表？")){
		odin.billPrint("JX02010153",""," aaz002 "+aaz002+" ljjfnx "+ljjfnx+" aic001 "+aic001,true);
//		JX02010153 JX02010148
  	}
	alert("保存成功");
	odin.reset();
}
function eac061Change(){
	eac061 = document.all.eac061.value;
    	if(eac061.length != 6){
    		odin.alert("请输入正确格式的时间！例如：201004");
    		document.all.eac061.value = "";
    		return;
    	}
}
   /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		var aac001 = document.all.aac001.value;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);		
	}
	/**
	 * 加载工伤待遇恢复信息失败时调用的方法。
	 */
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	/**
	 * 加载工伤待遇恢复信息成功时调用的方法。
	 */
	function loadBasicMessageSucc(response){
		document.all.alc020.value=response.data.alc020;
		//document.all.eac061.value=response.data.eac061;
		document.all.aaz001.value=response.data.aaz001;
		document.all.eab001.value=response.data.eab001;
		document.all.aae044.value=response.data.aae044;
		document.all.aaz159.value=response.data.aaz159;
		document.all.eac061s.value=response.data.eac061;
		odin.setSelectValue("ala040",response.data.ala040);
		odin.setSelectValue("alc060",response.data.alc060);
		document.all.eae007.value=response.data.eae007;
		document.all.eae008.value=response.data.eae008;
		document.all.aae145.value=response.data.aae145;
		odin.setSelectValue("aae116",response.data.aae116);
		
		aac033=response.data.aac033.toString();
		document.all.aac033.value=aac033.substring(0,4)+"-"+aac033.substring(4,6)+"-"+aac033.substring(6,8);;
		document.all.ljjfnx.value=response.data.ljjfnx;
		document.all.eac061.value=response.data.eac061n;
		document.all.aic001.value=response.data.aic001;
		
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.list.length);
  		for(i=0;i<response.data.list.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
	}
	
	
	function doCount1(){
		var aac001 = document.all.aac001.value;
		var eac061 = document.all.eac061.value;
		var eae007 = document.all.eae008.value;
		if(eac061 == null || eac061 == ""){
    		odin.alert("请输入新待遇享受终止年月！");
    		return;
    	}
		doCount(aac001,eac061,eae007,doCountSucc,doCountFail);
	}

	function doCountSucc(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.list.length);
  		for(i=0;i<response.data.list.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
	}
	function doCountFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}

