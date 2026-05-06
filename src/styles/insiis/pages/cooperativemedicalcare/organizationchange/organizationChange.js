function query(){
	
}
function doQuery(){
	
}

function clear(){
	odin.reset();
}


function compute(){
	
}

function setAab001(){
	//alert("aaa");
	document.all.aab001_3.value = document.all.eac131.value;
	getAab004(document.all.eac131.value,getAab004Success,null);
}

function getAab004Success(response){
	document.all.aab004_1.value = response.data;
}

function getEac131(){

	 odin.setSelectValue("eac131",null);
	 clearEac131();
	 var eac130=document.all.eac130.value;
	 odin.loadDataForSelectStore('eac131','EAC131',eac130,null,true);
}

 /////////清空村/社区选项///////////
   function clearEac131()
   {
   	var store = odin.ext.getCmp("eac131_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }

function save(){
	var aaz001 = document.all.aaz001.value;
//	alert("aaz001 "+aaz001);
	odin.getGridJsonData("list");
	var aa=false
	odin.ext.getCmp('list').stopEditing(); 
	var listStore=Ext.getCmp("list").store;
	var ab02Data=new Array(listStore.data.length);
	if(listStore.data.length==0){
		alert("没有变更镇村人员，请不要点击保存");
		return false;
	}
	for(i=0;i<listStore.data.length; i++){
		if(listStore.data.itemAt(i).get("check")!=null && listStore.data.itemAt(i).get("check")!=false && listStore.data.itemAt(i).get("check")!="0"){
			aa=true;
			break;
		}
	}
	if(aa==false){
		alert("没有变更镇村人员，请不要点击保存");
		return false;
	}
	
	getAab001ByAaz001(aaz001,getAab001ByAaz001Success,null);
}

function getAab001ByAaz001Success(response){
//	alert("response.data "+response.data);
	
	if(response.data != null){
		//判断现单位是否为空
		var aab001_1 = response.data;
		var aab001_2 = document.all.eac131.value;
		if(aab001_2 == null || aab001_2 == ""){
			alert("没有要修改的单位，不能保存");
			return false;
		}
		//判断以前的单位和现在要修改的单位是否相同
		if(aab001_1 == aab001_2){
			alert("原单位跟现单位相同，不能修改");
			return false;
		}
		odin.submit(document.OrganizationChangeForm,saveSuccess,saveFail);
	}
}

function saveSuccess(){
	alert("保存成功");
	clear();
}

 function saveFail(response){
        odin.showErrorMessage(response);
 }

function getUnitsInsureInfo(record){
	//document.all.aaz001.value = record.aaz001;
	//alert("aaaaaaa"+record.data.aaz001);
	//doQuery();
	document.all.aab001_2.value = record.data.aab001;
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
		var aaz001 = document.all.aaz001.value;
//		getAcn2sByAaz001(aaz001,getAcn2sByAaz001Success,null);
		var aac001=0;
		getAcn2s(aac001,aaz001,getAcn2sByAaz001Success,null);
	}else{
		alert("该单位不是合保单位");
		clear();
	}
}

function getAcn2sByAaz001Success(response){
	var addStore = Ext.getCmp('list').store;
	addStore.removeAll();
	var addData = Array(response.data.length);
		
	for(var i=0;i<response.data.length;i++){
		addData[i] = new Ext.data.Record({});
		addData[i].data.check = false;
		addData[i].data.aac001 = response.data[i].aac001;
		addData[i].data.aaz001 = document.all.aaz001.value;
		addData[i].data.aac003 = response.data[i].aac003;
		addData[i].data.aac004 = response.data[i].aac004;
		addData[i].data.aae135 = response.data[i].aae135;
		addData[i].data.eac130 = response.data[i].eac130;
		addData[i].data.eac131 = response.data[i].eac131;
		addData[i].data.eac132 = response.data[i].eac132;		
	}		
	addStore.removeAll();
	addStore.add(addData);		
}


function checkPersonInfo(record){
	var aac001 = record.aac001;
	document.all.aac001.value = aac001;
	//alert("aac001 "+aac001);
//	getAcn2ByAcc001(aac001,getAcn2ByAcc001Success,null);
	var aaz001=0;
	getAcn2s(aac001,aaz001,getAcn2ByAcc001Success,null);
	getAaz001ByAac001(aac001,getAaz001ByAac001Success,null);
}
function getAaz001ByAac001Success(response){
	//alert(response.data);
	if(response.data != null){
		document.all.aaz001.value = response.data;
	}
}

function getAcn2ByAcc001Success(response){
	//alert("aaaa "+response.data.aac001);
	if(response.data.aac001 != -1 && response.data.aac001 != -2){
		//alert("response.data.length "+response.data.length);
//		var addStore = Ext.getCmp('list').store;
//		addStore.removeAll();
//		var addData = Array(1);
//		
//		addData[0] = new Ext.data.Record({});
//		addData[0].data.check = true;
//		addData[0].data.aac001 = response.data.aac001;
//		addData[0].data.aaz001 = document.all.aaz001.value;
//		addData[0].data.aac003 = response.data.aac003;
//		addData[0].data.aac004 = response.data.aac004;
//		addData[0].data.aae135 = response.data.aae135;
//		addData[0].data.eac130 = response.data.eac130;
//		addData[0].data.eac131 = response.data.eac131;
//		addData[0].data.eac132 = response.data.eac132;
//				
//		addStore.removeAll();
//		addStore.add(addData);		
	var addStore = Ext.getCmp('list').store;
	addStore.removeAll();
	var addData = Array(response.data.length);
		
	for(var i=0;i<response.data.length;i++){
		addData[i] = new Ext.data.Record({});
		addData[i].data.check = true;
		addData[i].data.aac001 = response.data[i].aac001;
		addData[i].data.aaz001 = document.all.aaz001.value;
		addData[i].data.aac003 = response.data[i].aac003;
		addData[i].data.aac004 = response.data[i].aac004;
		addData[i].data.aae135 = response.data[i].aae135;
		addData[i].data.eac130 = response.data[i].eac130;
		addData[i].data.eac131 = response.data[i].eac131;
		addData[i].data.eac132 = response.data[i].eac132;		
	}		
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


