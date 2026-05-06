

function checkRetrieAdminAudit(response){
	document.all.thisForm.reset();  
	document.all.eac001.value = response.eac001;
	document.all.aac003.value = response.aac003;
	document.all.aac001.value = response.aac001;
	document.all.aae135.value = response.aae135;
	query();	
}

function query(){
	var aac001=document.all.aac001.value;
	var sql=" select ekz004,aae140,eae020,akc021,aae030,aae031,aae013 from kc51 a where aae100='1' and aac001=" + aac001 + 
			" and aae031 < to_char(sysdate,'yyyymmdd') " +
			" and aae030 = (select max(aae030) from kc51 where aac001=a.aac001 and aae100='1') ";
    var params = {};
    params.querySQL = sql;
    params.sqlType = "SQL";
    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
    var data = odin.ext.decode(req.responseText).data.data;  
    document.all.ekz004.value=data[0].ekz004;
    odin.setSelectValue("aae140",data[0].aae140);
    odin.setSelectValue("eae020",data[0].eae020);
    odin.setSelectValue("akc021",data[0].akc021);
    document.all.aae030.value=data[0].aae030;
    document.all.aae031.value=data[0].aae031;
    document.all.aae013.value=data[0].aae013;
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doAae031(obj){
	if(document.all.aac001.value=="null"){
		alert("请先选择人员");
		return;
	}
	doTime(obj);

	if(obj.value==""){
		return false;
	}
	 if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "")=="--"||document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "")<1){
	 	alert("开始时间为空");
	 	return;       
	 }
	var thisTime = obj.value.replace(/-/g,"");

	if(thisTime<document.all.aae030.value.replace(/-/g,"")){
		alert("结束时间不能小于开始时间！");
		obj.value="";
	}
}

function save(){
	var ekz004 = document.all.ekz004.value;
	if(ekz004==null||ekz004==""){
		alert("没有需要修改的数据");
	 	return;
	}
	odin.submit(document.all.thisForm,saveSuccess,saveFail);
}

function saveSuccess(){
	alert("保存成功！");
	odin.reset();
}

function saveFail(response){
   	odin.showErrorMessage(response);
}





