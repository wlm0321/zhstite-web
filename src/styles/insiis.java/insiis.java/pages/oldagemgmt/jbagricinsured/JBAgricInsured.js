var aaz001 ;
function checkPersonInfo(record){	
	document.all.aac001.value = record.aac001;
	document.all.aae135.value = record.aae135;
	document.all.aac003.value = record.aac003;
	document.all.eac001.value = record.eac001;
	aac001 = record.aac001;
	personinfo(aac001,personinfosuc,null);
	getAc02Info(aac001,ac02infosuc,null);
}
function ac02infosuc(response){
	if(response.data ){
		alert("该人员已有农保信息，请核实");
		odin.reset();	
	}
	}

function getUnitsInsureInfo(response){
	aaz001 = response.data.aaz001;
}
function personinfosuc(response){
	document.all.enc110.value = response.data.enc110;
	odin.setSelectValue("aab301",response.data.aab301);
	odin.setSelectValue("eab009",response.data.eab009);
	odin.setSelectValue('eab030',response.data.eab030);
	odin.setSelectValue('eac068',response.data.eac068);
	document.all.eac101.value = response.data.eac101;
	document.all.aae006.value = response.data.aae006;
}
   function getEab009(){
   	var eab009,eab030;
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	var eab030,eab009;
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

  function checkaae035(){
 	var time = document.all.aae002.value;
 	var time1=time.replace(/\s|\-/g, "");//去掉所有空格及"-"

 
     	var data=SysParam.opym.format('Ym');
     	if(time1>data){
     		alert("变动时间大于经办时间");
     		document.all.aae002.value=data;
				return;
     	}else{
     		document.all.aae002.value=time1.substring(0,4)+'-'+time1.substring(4,6);
     	}
 }
function query(){}
function clear(){}
function compute(){}


function save(){	
	aac001 = document.all.aac001.value;
	aae135 = document.all.aae135.value;
	aac003 = document.all.aac003.value;
	eac001 = document.all.eac001.value;
//	aaz001 = document.all.aaz001.value;
	enc110 = document.all.enc110.value;
	aab301 = document.all.aab301.value;
	eab009 = document.all.eab009.value;
	eab030 = document.all.eab030.value;
	eac068 = document.all.eac068.value;
	eac101 = document.all.eac101.value;
	aae006 = document.all.aae006.value;
//	alert("sfdsfss"+document.all.aaz001.value);
//	alert(aaz001);
	odin.submit(document.all.JBAgricInsuredForm,saveSuccess,saveFail);
}

      function saveSuccess(response){
    		alert('保存成功');	
    			odin.reset();
    }
    
     function saveFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }

