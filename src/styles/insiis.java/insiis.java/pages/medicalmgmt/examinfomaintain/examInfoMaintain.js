

function checkRetrieAdminAudit(response){
	
	document.all.thisForm.reset();

    var date=SysParam.sysdate;
    var ym=date.format('Ym');
    var sql1=" select aae001 from aa11 where Aae041<="+ym+" and Aae042>="+ym;
    var params1 = {};
    params1.querySQL = sql1;
    params1.sqlType = "SQL";
    var req1 = odin.commonQuery(params1,odin.ajaxSuccessFunc,null,false,false);
    var data1 = odin.ext.decode(req1.responseText).data.data;  
    document.all.aae001.value =data1[0].aae001;
	
	var aac001 = response.aac001;
	document.all.eac001.value = response.eac001;
	document.all.aae135.value = response.aae135;
	document.all.aac003.value = response.aac003;
	document.all.aac001.value = aac001;
	var aae001 = document.all.aae001.value;
	
	var sql=" select aaz326,aab301,eab009,aae140,aae040,aae050,aae052,aae053,aae054,aae055,eab030 from kc74 where aae100='1' and aac001="+aac001+" and aae001="+aae001 ;
    var params = {};
    params.querySQL = sql;
    params.sqlType = "SQL";
    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
    var data = odin.ext.decode(req.responseText).data.data;  
    if(data!=null&&data.length>0){
	    document.all.aaz326.value=data[0].aaz326;
	    odin.setSelectValue("aab301",data[0].aab301);
    	odin.setSelectValue("eab009",data[0].eab009);
    	odin.setSelectValue("aae140",data[0].aae140);
    	odin.setSelectValue("aae040",data[0].aae040);
    	odin.setSelectValue("aae050",data[0].aae050);
    	odin.setSelectValue("aae052",data[0].aae052);
    	odin.setSelectValue("aae053",data[0].aae053);
    	odin.setSelectValue("aae054",data[0].aae054);
    	odin.setSelectValue("aae055",data[0].aae055);
    	document.all.aae040_old.value=data[0].aae040;
    	odin.setSelectValue("eab030",data[0].eab030);
    	
    	odin.setComboReadOnly("aae140", true);
    	odin.setComboReadOnly("aae050", true);
    	odin.setComboReadOnly("aae052", true);
    }
    
    //获取医保联系手机
	getEac101yb(aac001,getEac101ybSuccess,null);
	//获取医保其他联系电话
	getAae014yb(aac001,getaae014ybSuccess,null);
	//获取绑定手机
	getTelToAcc001(aac001,getTelToAcc001Success,null);
	//获取养老待遇联系电话
	getAae005dy(aac001,getAae005dySuccess,null);
}

function getEac101ybSuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.eac101.value = response.data;
	}
}
function getaae014ybSuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.aae0142.value = response.data;
	}
}
function getTelToAcc001Success(response){
	if(response.data !=null && response.data != "" ){
		document.all.tel.value = response.data;
	}
}
function getAae005dySuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.aae005dy.value = response.data;
	}
}

function aae040Change(){
	var aac001 = document.all.aac001.value;
	var aae001 = document.all.aae001.value;
	var aae040 = document.all.aae040.value;
	var aae040_old = document.all.aae040_old.value;
	if(aae040!=aae040_old){
		checkAae040(aac001,aae001,aae040,aae040ChangeSucess,null);
	}
}

function aae040ChangeSucess(response){
	var flag = response.data;
	var aae040 = document.all.aae040.value;
	if(flag=="1"){
		if(aae040=="1"){
			alert("该人员已存在异地体检费数据，不能改成本地体检!");
		} else {
			alert("该人员已存在本地体检结算数据，不能改成异地体检!");
		}
		odin.setSelectValue("aae040",document.all.aae040_old.value);
	}
}

function getEab009(){
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

//新增
function doSave(){ 
	document.all.flag.value='2';
	if(document.all.aac001.value==null){
     	alert("人员不能为空！");
	    return;
    }
	var aaz326 = document.all.aaz326.value;
	if(aaz326!=null&&aaz326!=""){
     	alert("该人员已存在体检信息，不允许点新增！");
	    return;
    }
    
    odin.submit(document.all.ExamInfoMaintainForm,doSaveSuccess,dofail);
}

//删除
function doDelete(){
	document.all.flag.value = "1";
	
	if(document.all.aaz326.value == null){
		alert("该人员不存在体检信息，不允许点删除！");
	    return;
	}
	
	odin.submit(document.all.ExamInfoMaintainForm,doSaveSuccess,dofail);
}

//修改
function doUpdate(){
	document.all.flag.value = "3";
	
	if(document.all.aaz326.value == null){
		alert("该人员不存在体检信息，不允许点修改！");
	    return;
	}
	
	odin.submit(document.all.ExamInfoMaintainForm,doSaveSuccess,dofail);
}

function doSaveSuccess(){
	alert("操作成功！");
	odin.reset();
}

function dofail(response){
   	odin.showErrorMessage(response);
   	odin.reset();
}

	

