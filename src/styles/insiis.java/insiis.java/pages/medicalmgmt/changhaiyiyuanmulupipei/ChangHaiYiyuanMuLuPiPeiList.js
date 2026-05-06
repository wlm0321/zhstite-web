function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doAae031(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
 	if(obj.value<document.all.aae030.value){
 		alert("开始时间不能大于结束时间！");
 		obj.value="";
 	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}


 function save(){
 if(!document.all.aae031.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
 	alert("失效时间不可为空");
 }else if (document.all.eaz002.value!='0'){
  alert("该药品已审核");
 } else if(!document.all.ake001.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
 alert("请输入中心编码");
 }else if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
 var dto={};
 dto.aae030=document.all.aae030.value;
 dto.aae031=document.all.aae031.value;
 dto.ake001=document.all.ake001.value;
  window.returnValue=dto;
  window.close();
 }else{
 alert("请输入开始时间");
 }
 }
 function getInfo(record,index){
 	//	Ext.getCmp("ake001_combo").setValue(record.get('key'));
 	//	Ext.getCmp("ake002_combo").setValue(record.get('value'));	
 	 document.getElementById('ake001_intelligentSearch_InputBox').value =record.ake001;
  	document.all.ake001.value =record.ake001;
  	   odin.setSelectValue("ake002",record.ake002); 
  }
 function savenopass(){
  if(!document.all.aae031.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
 	alert("失效时间不可为空");
  }else if (document.all.eaz002.value!='0'){
  alert("该药品已审核");
 }else { var dto={};
  dto.aae030=document.all.aae030.value;
 dto.aae031=document.all.aae031.value;
  dto.saveno='1';
  window.returnValue=dto;
  window.close();
 }
 }		  
		

