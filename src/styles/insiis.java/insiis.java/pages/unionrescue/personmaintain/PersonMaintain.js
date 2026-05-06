

function checkRetrieAdminAudit(response){

//    var date=SysParam.sysdate;
//    var ym=date.format('Ym');
//    var sql1=" select aae001 from aa11 where Aae041<="+ym+" and Aae042>="+ym;
//    var params1 = {};
//    params1.querySQL = sql1;
//    params1.sqlType = "SQL";
//    var req1 = odin.commonQuery(params1,odin.ajaxSuccessFunc,null,false,false);
//    var data1 = odin.ext.decode(req1.responseText).data.data;  
//    document.all.aae001.value =data1[0].aae001;
	
	document.all.eac001.value = response.eac001;
	document.all.aae135.value = response.aae135;
	document.all.aac003.value = response.aac003;
	document.all.aac001.value = response.aac001;
	
	query();
}

function query(){
	document.all.aaz308.value="";
    odin.setSelectValue("aab301","");
    document.all.aab004.value="";
	odin.setSelectValue("eac184","");
	document.all.aae013.value="";
	
	var aac001 = document.all.aac001.value;
	var aae001 = document.all.aae001.value;
	var sql=" select aaz308,aab301,aab004,eac184,aae013 from kc84 where aae100='1' and aac001="+aac001+" and aae001="+aae001 ;
    var params = {};
    params.querySQL = sql;
    params.sqlType = "SQL";
    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
    var data = odin.ext.decode(req.responseText).data.data;  
    if(data!=null&&data.length>0){
	    document.all.aaz308.value=data[0].aaz308;
	    odin.setSelectValue("aab301",data[0].aab301);
	    document.all.aab004.value=data[0].aab004;
    	odin.setSelectValue("eac184",data[0].eac184);
    	document.all.aae013.value=data[0].aae013;
    	document.all.aae001_old.value=aae001;
    }
}

function aae001Change(){
	var aae001 = document.all.aae001.value;
	if(aae001.length != 4){
		odin.alert("请输入正确格式的年度！例如：2021"); 
		document.all.aae001.value = "";
		return;
    }
    var aac001 = document.all.aac001.value;
	var aae001_old = document.all.aae001_old.value;
	if(aac001!=null&&aae001!=aae001_old){
		query();
	}
}

//新增
function doSave(){ 
	document.all.flag.value='2';
	if(document.all.aac001.value==null||document.all.aac001.value==""){
     	alert("人员不能为空！");
	    return;
    }
    
	if(document.all.aaz308.value!=null&document.all.aaz308.value!=""){
     	alert("该人员已存在工会互助信息，不允许点新增！");
	    return;
    }
    
    odin.submit(document.all.PersonMaintainForm,doSaveSuccess,dofail);
}

//删除
function doDelete(){
	document.all.flag.value = "1";
	if(document.all.aac001.value==null||document.all.aac001.value==""){
     	alert("人员不能为空！");
	    return;
    }
	
	if(document.all.aaz308.value == null||document.all.aaz308.value == ""){
		alert("该人员不存在工会互助信息，不允许点修改！");
	    return;
	}
	
	odin.submit(document.all.PersonMaintainForm,doSaveSuccess,dofail);
}

//修改
function doUpdate(){
	document.all.flag.value = "3";
	if(document.all.aac001.value==null||document.all.aac001.value==""){
     	alert("人员不能为空！");
	    return;
    }
	
	if(document.all.aaz308.value == null||document.all.aaz308.value == ""){
		alert("该人员不存在工会互助信息，不允许点删除！");
	    return;
	}
	
	odin.submit(document.all.PersonMaintainForm,doSaveSuccess,dofail);
}

function doSaveSuccess(){
	alert("操作成功！");
	odin.reset();
}

function dofail(response){
   	odin.showErrorMessage(response);
   	odin.reset();
}

	

