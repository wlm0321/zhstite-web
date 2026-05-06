function query(){
	
}

function compute(){
	
}

function excuteExcel(){
	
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

  	////////////控制日期格式////////////
function time(){
	var data=SysParam.opym;
	document.all.aae035_str.value=data;
	document.all.systimes.value=SysParam.sysdate.format('Y-m-d');
}

function checkPersonInfo(record){
	document.all.aac001.value = record.aac001;
	document.all.aac003.value = record.aac003;
	document.all.aae135.value = record.aae135;
	document.all.eac001.value = record.eac001;
	var aac001=document.all.aac001.value;
	var aae140=25;
  	var flag=1;
	//alert(aac001);
	getACN2(aac001,getACN2Success,getACN2Fail);
	ybcbxy(aac001,aae140,flag,succ,fail);
}

function getACN2Fail(response){
	odin.showErrorMessage(response);
	odin.reset();
}

function getACN2Success(response){


	if(response.data.aac001 != -1 ){
		//alert("aaaaaaa");
		//document.all.aac001.value = response.data.aac001;
	document.all.eaz088.value = response.data.eaz088;
	//alert(response.data.aac001);
	//alert("response.data.eaz088 "+response.data.eaz088);
	
	document.all.aae005.value = response.data.aae005;
	document.all.aae006.value = response.data.aae006;
	document.all.aae013.value = response.data.aae013;
	document.all.eac132.value = response.data.eac132;
	
	//document.all.eac001_hu.value = response.data.eac001;
	document.all.eac137.value = response.data.eac137;
	document.all.eac138.value = response.data.eac138;
	
	var aaa156=response.data.aaa156;
	var eac133=response.data.eac133;
	var eac134=response.data.eac134;
	var eac135=response.data.eac135;
	var eac130=response.data.eac130;
	var eac131=response.data.eac131;
//	var eac132=response.data.eac132;
	var eaz079=response.data.eaz079;
	
	odin.setSelectValue("aaa156",aaa156);
	odin.setSelectValue("eac133",eac133);
	odin.setSelectValue("eac134",eac134);
	odin.setSelectValue("eac135",eac135);
	odin.setSelectValue("eac130",eac130);
	odin.setSelectValue("eac131",eac131);
	//odin.setSelectValue("eac132",eac132);
	odin.setSelectValue("eaz079",eaz079);
	}
	
}

function succ(response){
	  	
	 }
     function fail(response){
   		   if(response !=null){
   		 	 odin.showErrorMessage(response);
   		 	 odin.reset();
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

function getUnitsInsureInfo(record){
	//alert("record.aaz001 "+record.data.aaz001);
	document.all.aaz001.value = record.data.aaz001;
	document.all.aab001.value = record.data.aab001;
	document.all.aab004.value = record.data.aab004;
	
	var aaz001 = document.all.aaz001.value;
//	alert(record.data.aaz001);
//	alert(aaz001);
	opinionHZYL(aaz001,opinionHZYLSuccess,null);
	cheakEab026(record.data.aaz001,record.data.aab001,sessee,null);
}
function sessee(response){
	if(response.data.eab026=='1'){
	alert("该单位已注销");
	odin.reset();
	}
}
function opinionHZYLSuccess(response){
	if(!response.data){
		alert("请输入合作医疗类的单位");
		document.all.aaz001.value = '';
		document.all.aab001.value = '';
		document.all.aab004.value = '';
		return false;
	}
	var aaz001 = document.all.aaz001.value;
	zhenAndCunByAaz001(aaz001,zhenAndCunByAaz001Success,zhenAndCunByAaz001Fail);
}

function zhenAndCunByAaz001Success(response){
//	alert(response.data.eac130);
//	alert(response.data.eac131);
	odin.setSelectValue("eac130",response.data.eac130);
	odin.setSelectValue("eac131",response.data.eac131);
}

function zhenAndCunByAaz001Fail(response){
	 odin.showErrorMessage(response);
    odin.reset();
}
    
function save(){
	
//		//判断当参保类型为01（接续参保） 参保原因必填
//		if(document.all.eac167.value == '01'){
//			if(document.all.eac168.value == '' || document.all.eac168.value == null){
//				alert("当参保类型为接续参保时，参保原因必填");
//				return false;
//			}
//		}
	
		document.all.aae035.value = document.all.aae035_str.value;
     	var aac001 = document.all.aac001.value;
     	if(aac001 == null || aac001 == ""){
     		alert("请选择人员");
     		return false;
     	}
     	
     	var aaz001 = document.all.aaz001.value;
     	if(aaz001 == null || aaz001 == ""){
     		alert("请选择单位");
     		return false;
     	}
     	
     	var eaz088 = document.all.eaz088.value;
     	var eac138 = document.all.eac138.value;
     	var eac137 = document.all.eac137.value;
     	if((eaz088 == null || eaz088 == "") && (eac138 == null || eac138 == "")){
     		alert("户主信息和户号必须填写一个");
     		return false;
     	}
     	if(eaz088 == null || eaz088 == ""){
     		if((eac138 == null || eac138 == "") || (eac137 == null || eac137 == "")){
     			alert("请不户主信息填写完整");
     		}
     	}
     	
     	
     	//alert("aae035 "+document.all.aae035.value);
     	//alert("aaz001 "+document.all.aaz001.value);
     	//alert("aac001 "+document.all.aac001.value);
     	
     	
     	odin.submit(document.NewPeopleFormHZYL,saveSuccess,saveFail);

}

function saveSuccess(response){
	alert('保存成功');	
	odin.billPrint("JX02000190","","aac001 "+response.data,true);
    odin.reset();
}

function saveFail(response){
    odin.showErrorMessage(response);
    odin.reset();
}

function openEmpInfoCommonQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openEmpInfoCommonQueryAction.do",null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	if(rs){
		document.all.eac001_hu.value=rs.eac001;			
		document.all.eac137.value=rs.aae135;
		document.all.eac138.value=rs.aac003;		
	}
}

function aac001finds(){
		var eac001=document.all.eac001_hu.value;
		aac001_find(eac001,eac001Succ,null);
		
			
}
 function eac001Succ(response){
 	document.all.eac137.value=response.data.aae135;
 	document.all.eac138.value=response.data.aac003;
 }
 
 function changeEac168(){
 	var eac167 = document.all.eac167.value;
// 	alert(eac167);
	odin.setSelectValue("eac168","");
 	if(eac167 != null && eac167 =='01'){
 		odin.loadDataForSelectStore('eac168','EAC168','1',null);
 	}
 	if(eac167 != null && eac167 =='02'){
 		odin.loadDataForSelectStore('eac168','EAC168','2',null);
 		odin.setSelectValue("eac168",'10');
 	}
 	if(eac167 != null && eac167 =='03'){
 		odin.loadDataForSelectStore('eac168','EAC168','3',null);
 		odin.setSelectValue("eac168",'20');
 	}
 	if(eac167 != null && eac167 =='05'){
 		odin.loadDataForSelectStore('eac168','EAC168','5',null);
 		odin.setSelectValue("eac168",'40');
 	}
 	if(eac167 != null && eac167 =='06'){
 		odin.loadDataForSelectStore('eac168','EAC168','6',null);
 		odin.setSelectValue("eac168",'50');
 	}
 	if(eac167 != null && eac167 =='07'){
 		odin.loadDataForSelectStore('eac168','EAC168','7',null);
 		odin.setSelectValue("eac168",'60');
 	}
 	if(eac167 != null && eac167 =='08'){
 		odin.loadDataForSelectStore('eac168','EAC168','8',null);
 		odin.setSelectValue("eac168",'70');
 	}

 }
 
 function panduaneac168(){
 	if(document.all.eac167.value == null || document.all.eac167.value == ""){
 		alert("请先选择 参保类型 再选择参保原因");
 		odin.setSelectValue("eac168",'');
 	}
 }

