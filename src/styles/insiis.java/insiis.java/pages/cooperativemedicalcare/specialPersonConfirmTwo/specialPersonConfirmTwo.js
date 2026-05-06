function query(){
	
}
function doQuery(){
	
}

function clear(){
	odin.reset();
}


function compute(){
	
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

}

function save1(){
	//审核不通过
	var eac177 = document.all.eac177.value;
	if(eac177 == null || eac177 == ""){
		alert("缴费年度不能为空");
		return false;
	}
	var eac181 = document.all.eac181.value;
	if(eac181 == null || eac181 == ""){
		alert("人员类型不能为空");
		return false;
	}
	document.all.flag.value = 1;
	odin.getGridJsonData("list");
	odin.submit(document.specialPersonConfirmTwoForm,saveSuccess,saveFail);
}

function save2(){
	//审核通过
	var eac177 = document.all.eac177.value;
	if(eac177 == null || eac177 == ""){
		alert("缴费年度不能为空");
		return false;
	}
	var eac181 = document.all.eac181.value;
	if(eac181 == null || eac181 == ""){
		alert("人员类型不能为空");
		return false;
	}
	document.all.flag.value = 2;
	odin.getGridJsonData("list");
	odin.submit(document.specialPersonConfirmTwoForm,saveSuccess,saveFail);
}

function saveSuccess(){
	alert("保存成功");
	clear();
}

 function saveFail(response){
        odin.showErrorMessage(response);
 }

function getUnitsInsureInfo(record){
	document.all.aaz001.value = record.aaz001;
	//alert("aaaaaaa"+record.data.aaz001);
	//doQuery();

} 
function checkPersonInfo(record){
	var aac001 = record.aac001;
	document.all.aac001.value = aac001;

}

/////
function queryInfo(){
	var eac130 = document.all.eac130.value;
	var eac131 = document.all.eac131.value;
	var eac177 = document.all.eac177.value;
	var eac181 = document.all.eac181.value;
	getReturnInfo(eac130,eac131,eac177, eac181,getReturnInfoSuccess,getReturnInfoFail);
	
}
////
function getReturnInfoSuccess(response){
	var gridStore=Ext.getCmp("list").store;
  		var gridData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			gridData[i] = new Ext.data.Record({});
  			gridData[i].data.check=false;
  			gridData[i].data.aac001=response.data[i].aac001;
//  			alert(response.data[i].aac001);
  			gridData[i].data.eac130=response.data[i].eac130;
  			gridData[i].data.eac131=response.data[i].eac131;
  			gridData[i].data.eac001=response.data[i].eac001;
  			gridData[i].data.aac003=response.data[i].aac003;
  			gridData[i].data.aac004=response.data[i].aac004;
  			gridData[i].data.aae135=response.data[i].aae135;
  			gridData[i].data.eac133=response.data[i].eac133;
  			gridData[i].data.eac1332=response.data[i].eac1332;
  			gridData[i].data.eac134=response.data[i].eac134;
  			gridData[i].data.eac1342=response.data[i].eac1342;
  			gridData[i].data.eac135=response.data[i].eac135;
  			gridData[i].data.eac1352=response.data[i].eac1352;
  			gridData[i].data.eac166=response.data[i].eac166;
  			gridData[i].data.eac1662=response.data[i].eac1662;
  		}  		
  		gridStore.removeAll();
  		gridStore.add(gridData);
}
////
function getReturnInfoFail(){
	odin.showErrorMessage(response);
}


