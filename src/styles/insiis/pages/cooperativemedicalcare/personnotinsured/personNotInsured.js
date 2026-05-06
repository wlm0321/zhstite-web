function query(){
	
}

function clear(){
	odin.reset();
}


function compute(){
	
}

function save(){
	var aaz001 = document.all.aaz001.value;
	odin.getGridJsonData("list");
	var aa=false
	odin.ext.getCmp('list').stopEditing(); 
//	odin.getGridJsonData("list"); 
	var listStore=Ext.getCmp("list").store;
	var ab02Data=new Array(listStore.data.length);
	//alert(listStore.data.length);
	if(listStore.data.length==0){
		alert("没有增加的险种，请不要点击保存");
		return false;
	}
	for(i=0;i<listStore.data.length; i++){
		if(listStore.data.itemAt(i).get("check")!=null && listStore.data.itemAt(i).get("check")!=false && listStore.data.itemAt(i).get("check")!="0"){
			aa=true;
			break;
		}
	}
	for(i=0;i<listStore.data.length; i++){
		//alert(i+"  "+listStore.data.itemAt(i).get("check")+"  "+listStore.data.itemAt(i).get("eac136"));
		if(listStore.data.itemAt(i).get("check")==true){
			if(listStore.data.itemAt(i).get("eac136")==null || listStore.data.itemAt(i).get("eac136")==''){
				alert("勾选的人员请选择不参合保原因");
				return false;
			}
		}
	}
	
	if(aa==false){
		alert("没有增加的险种，请不要点击保存");
		return false;
	}
	
	//alert("qqqqqq "+document.all.aac001.value);
	odin.submit(document.PersonNotInsuredForm,saveSuccess,failfun);
}

function saveSuccess(){
	alert("保存成功");
	clear();
}

function failfun(){
	
}

function getUnitsInsureInfo(record){
	//document.all.aaz001.value = record.aaz001;
	//alert("aaaaaaa"+record.data.aaz001);
	//doQuery();
	opinion();
} 

function opinion(){
	var aaz001 = document.all.aaz001.value;
	//alert("bbbb"+aaz001);
	if(aaz001 == null || aaz001 == ''){
		alert("请输入查询单位");
		return false;
	}else{
		opinionOrganization(aaz001,opinionOrganizationSuccess,null);
	}
}

function opinionOrganizationSuccess(response){
	//alert(response.data);
	if(response.data == true){
		doQuery();
	}else{
		alert("该单位不是合保单位");
		clear();
	}
}

function checkPersonInfo(record){
	var aac001 = record.aac001;
	document.all.aac001.value = aac001;
	//alert("aac001 "+aac001);
	getAcn2ByAcc001(aac001,getAcn2ByAcc001Success,null);
}

function getAcn2ByAcc001Success(response){
	//alert("aaaa "+response.data.aac001);
	if(response.data.aac001 != -1 && response.data.aac001 != -2){
		//alert("response.data.length "+response.data.length);
		var addStore = Ext.getCmp('list').store;
		addStore.removeAll();
		var addData = Array(1);
		
		addData[0] = new Ext.data.Record({});
				addData[0].data.check = true;
				addData[0].data.aac001 = response.data.aac001;
				addData[0].data.aaz001 = response.data.aaz001;
				addData[0].data.aac003 = response.data.aac003;
				addData[0].data.aac004 = response.data.aac004;
				addData[0].data.aae135 = response.data.aae135;
				addData[0].data.eac132 = response.data.eac132;
				addData[0].data.eaz088 = response.data.eaz088;
				addData[0].data.eaz079 = response.data.eaz079;
				addData[0].data.aaa156 = response.data.aaa156;
				addData[0].data.aae006 = response.data.aae006;
				addData[0].data.aae005 = response.data.aae005;
				addData[0].data.aae013 = response.data.aae013;
				addData[0].data.eac136 = response.data.eac136;
				addData[0].data.aaz159 = response.data.aac001;
				
		addStore.removeAll();
		addStore.add(addData);		
		
	}else if(response.data.aac001 == -2){
		alert("该人员已经是不参保人员了");
		clear();
	}else if(response.data.aac001 == -1){
		alert("该人员不是合保人员");
		clear();
	}
}

function doQuery(){
	var aaz001 = document.all.aaz001.value;
	//alert("bbbb"+aaz001);
	if(aaz001 == null || aaz001 == ''){
		alert("请输入查询单位");
		return false;
	}else{
		var querySQL="Select a.aac001,a.aaz001,b.aac003,b.aac004,b.aae135,c.eac132,c.eaz088,c.eaz079,c.aaa156,c.aae006,c.aae005,c.aae013 From ac20 a,ac01 b,acn2 c Where a.aac001 = b.aac001 And a.aac001 = c.aac001 And a.aae140='25' And (c.eac136 Is Null Or c.eac136='') And Not exists(Select 1 From ac45 d Where d.aac001=a.aac001 And d.aae140='25' And a.aaz001=d.aaz001) And a.aaz001="+aaz001;
	}
	var params = {};
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);	
		canSave = true;
}

