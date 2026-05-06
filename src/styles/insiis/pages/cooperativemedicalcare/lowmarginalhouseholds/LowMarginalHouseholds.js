function query(){
	
}

function compute(){
	
}

function excuteExcel(){
	
}

//  	////////////控制日期格式////////////
//function time(){
//	var data=SysParam.opym;
//	document.all.systimes.value=SysParam.sysdate.format('Y-m-d');
//}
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

function checkPersonInfo(record){
	document.all.aac001.value = record.aac001;
	document.all.aac003.value = record.aac003;
	document.all.aae135.value = record.aae135;
	
	var aac001=document.all.aac001.value;
//	alert(aac001);
	
	
	//judgeLowMarginalHouseholds(aac001,judgeLowMarginalHouseholdsSuccess,judgeLowMarginalHouseholdsFail);
	opinionExistsAc45(aac001,opinionExistsAc45Success,null);
}

function opinionExistsAc45Success(response){
	if(response.data){
		alert("该人员已经做了缴费核定了");
	}
	var aac001=document.all.aac001.value;
		getACN2(aac001,getACN2Success,null);
}

function judgeLowMarginalHouseholdsSuccess(response){
	if(response.data){
		var aac001=document.all.aac001.value;
		getACN2(aac001,getACN2Success,null);
		
	}
	
}

function judgeLowMarginalHouseholdsFail(response){
	odin.showErrorMessage(response);
}
function getACN2Success(response){

	document.all.eaz088.value = response.data.eaz088;
	
	document.all.aae005.value = response.data.aae005;
	document.all.aae006.value = response.data.aae006;
	document.all.aae013.value = response.data.aae013;
	document.all.eac132.value = response.data.eac132;
	
	document.all.eac138.value = response.data.eac138;
	document.all.eac137.value = response.data.eac137;
	
	var aaa156=response.data.aaa156;
	var eac133=response.data.eac133;
	var eac134=response.data.eac134;
	var eac135=response.data.eac135;
	var eac130=response.data.eac130;
	var eac131=response.data.eac131;
	var eaz079=response.data.eaz079;
	var eac166=response.data.eac166;
	
	odin.setSelectValue("aaa156",aaa156);
	odin.setSelectValue("eac133",eac133);
	odin.setSelectValue("eac134",eac134);
	odin.setSelectValue("eac135",eac135);
	odin.setSelectValue("eac130",eac130);
	odin.setSelectValue("eac131",eac131);
	odin.setSelectValue("eaz079",eaz079);
	odin.setSelectValue("eac166",eac166);


	
}

function clear(){
	odin.reset();
}

 function checkaae035(){
 	var time = document.all.aae035_str.value;
 	var time1=time.replace(/\s|\-/g, "");//去掉所有空格及"-"

 
     	var data=SysParam.opym.format('Ym');
     	if(time1>data){
     		alert("变动时间大于经办时间");
     		document.all.aae035_str.value=data;
				return;
     	}else{
     		document.all.aae035_str.value=time1.substring(0,4)+'-'+time1.substring(4,6);
     	}
 }


function getEab030(){
	var eab030;
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

 //////////////////根据变动类型过滤变动原因////////////////////
function filterAae160(){
	  var aac050=document.all.aac050.value;
	   odin.loadDataForSelectStore('aae160','AAE160',aac050,null);
		if(aac050=="01"){
		   odin.setSelectValue("aae160",'15');
		}else{
		   odin.setSelectValue("aae160",'20');
		}
} 
   
function save(){
     	var aac001 = document.all.aac001.value;
     	var sfmz = document.all.sfmz.value;     	
     	if(aac001 == null || aac001 == ""){
     		alert("请选择人员");
     		return false;
     	}
     	if(sfmz == null || sfmz == ""){
     		alert("请选择要修改的属性");
     		return false;
     	}
     	odin.submit(document.LowMarginalHouseholdsFrom,saveSuccess,saveFail);

}

function saveSuccess(response){
	alert('保存成功');	
    odin.reset();
}

function saveFail(response){
    odin.showErrorMessage(response);
    odin.reset();
}


