function query(){
	
}

function compute(){
	
}

function excuteExcel(){
	
}
var aaz289f='2501';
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
	//alert(aac001);
	opinionExistsAc45(aac001,opinionExistsAc45Success,null);
	
	
}

function opinionExistsAc45Success(response){
	if(response.data){
		alert("该人员已经缴费核定了");
	}
	var aac001=document.all.aac001.value;
	getACN2(aac001,getACN2Success,null);
}

function getACN2Success(response){

	if(response.data.aac001 == null || response.data.aac001 == ""){
		alert("该人员居民医保信息有误");
	}else{
		document.all.eaz088.value = response.data.eaz088;
		document.all.aae005.value = response.data.aae005;
		document.all.aae006.value = response.data.aae006;
		document.all.aae013.value = response.data.aae013;
		document.all.eac132.value = response.data.eac132;
		document.all.eac138.value = response.data.eac138;
		document.all.eac137.value = response.data.eac137;
		document.all.aaz2891.value = response.data.aaz289;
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
		odin.setSelectValue("eac4011",response.data.eac401);
		odin.setSelectValue("aaz289",response.data.aaz289);
		if(eac133 != null && eac133 !=""){
			odin.setSelectValue("eac1331",eac133);
		}
		if(eac134 != null && eac134 !=""){
			odin.setSelectValue("eac1341",eac134);
		}
		if(eac135 != null && eac135 !=""){
			odin.setSelectValue("eac1351",eac135);	
		}
		if(eac166 != null && eac166 !=""){	
			odin.setSelectValue("eac1661",eac166);
		}
	}
	


	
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
     	var eac1331 = document.all.eac1331.value;
     	var eac1341 = document.all.eac1341.value;
     	var eac1351 = document.all.eac1351.value;
     	var eac1661 = document.all.eac1661.value;

	 	
     	if(aac001 == null || aac001 == ""){
     		alert("请选择人员");
     		return false;
     	}

	var eac4011=document.all.eac4011.value;//特困人员

	var aaz289=document.all.aaz289.value;  
	if(aaz289!="2504"){
				if(eac1331=="01"||eac1331=="02"||eac1331=="04"||eac1331=="05"||eac1331=="06"||eac1331=="07"){
					if(confirm('已选择低保、低保边缘户人员,应属于免交档次，是否保存')){
					}else{
						return;
					}
				}
				if(eac1341=="02"||eac1341=="03"||eac1341=="04"){
					if(confirm('已选择残疾人员,应属于免交档次，是否保存')){
					}else{
						return;
					}
				}
				if(eac4011=="1"){			
					if(confirm('已选择择特困人员,应属于免交档次，是否保存')){
					}else{
						return;
					}
				}
				if(eac1661=="02"){
					if(confirm('已选择择计生特殊家庭,应属于免交档次，是否保存')){
					}else{
						return;
					}
				}
		}
	if(aaz289=="2504"){
		if(eac1331!="01"&&eac1331!="02"&&eac1331!="04"&&eac1331!="05"&&eac1331!="06"&&eac1331!="07"
			&&eac1341!="02"&&eac1341!="03"&&eac1341!="04"&&eac4011!="1"&&eac1661!="02"
		){
			if(confirm('不是低保、低保边缘户、残疾人员、特困、计生特殊家庭等免缴档次，是否保存')){
				
			}else{
			return;
			}
		}
		
	}
		if(eac1331!=null && eac1331!="" && eac1341!=null && eac1341!="" && eac1351!=null && eac1351!="" && eac1661!=null && eac1661!=""){
			if(eac1331=="00" && eac1341=="01" && eac1351=="01" && eac1661=="01"){
				if(confirm("特殊属性都无 是否继续保存")){
  				   	odin.submit(document.SpecialPropertyAlter,saveSuccess,null);
 				}
			}else{
				odin.submit(document.SpecialPropertyAlter,saveSuccess,null);
			}
		}
		
}

function saveSuccess(response){
	alert('保存成功');	
    odin.reset();
}

function saveFail(response){
    odin.showErrorMessage(response);
    odin.reset();
}
function mianzhengcheck(){

	var eac1331=document.all.eac1331.value;//低保类型
	var eac1341=document.all.eac1341.value;//残疾人

	var eac4011=document.all.eac4011.value;//特困人员

	var eac1661=document.all.eac1661.value;//计生特殊家庭
	var aaz289=document.all.aaz289.value;
	if(eac1331=="01"||eac1331=="02"||eac1331=="04"||eac1331=="05"||eac1331=="06"){//低保、低保边缘户
		aaz289='2504';
	}else
	if(eac1341=="02"||eac1341=="03"||eac1341=="04"){//残疾人
		aaz289='2504';
	}else
	if(eac4011=="1"){//特困人员
		aaz289='2504';
	}else if(eac1661=="02"){//计生特殊家庭
		aaz289='2504';
	}else {
		aaz289=aaz289f;
	}
	odin.setSelectValue("aaz289",aaz289);
}


function checkaaz289(){
	var eac1331=document.all.eac1331.value;//低保类型
	var eac1341=document.all.eac1341.value;//残疾人
	var eac4011=document.all.eac4011.value;//特困人员
	var eac1661=document.all.eac1661.value;//计生特殊家庭
	var aaz289=document.all.aaz289.value;
	
	if(aaz289!="2504"){
		if(eac1331=="01"||eac1331=="02"||eac1331=="04"||eac1331=="05"||eac1331=="06"){
			odin.confirm('已选择低保、低保边缘户人员,应属于免交档次，是否需要修改成其他档次',showResult,'提示');
		}
		if(eac1341=="02"||eac1341=="03"||eac1341=="04"){
			odin.confirm('已选择残疾人员,应属于免交档次，是否需要修改成其他档次',showResult,'提示');
		}
		if(eac4011=="1"){
			odin.confirm('已选择特困人员,应属于免交档次，是否需要修改成其他档次',showResult,'提示');
		}
		if(eac1661=="02"){
			odin.confirm('已选择计生特殊家庭,应属于免交档次，是否需要修改成其他档次',showResult,'提示');
		}
	}
	if(aaz289=="2504"){
		if(eac1331!="01"&&eac1331!="02"&&eac1331!="04"&&eac1331!="05"&&eac1331!="06"
			&&eac1341!="02"&&eac1341!="03"&&eac1341!="04"&&eac4011!="1"&&eac1661!="02"
		){
			odin.confirm('不是低保、低保边缘户、残疾人员、特困、计生特殊家庭等免缴档次，是否需要修改成免缴档次',showResult2,'提示');
		}
		
	}
}
showResult = function(btn){     
				if(btn=="ok"){
					odin.setSelectValue("aaz289",aaz289f);
				}else{
					odin.setSelectValue("aaz289",2504);
				}           
			}
showResult2 = function(btn){     
				if(btn=="ok"){
					odin.setSelectValue("aaz289",2504);
				}else{
					odin.setSelectValue("aaz289",aaz289f);
				}           
			}

