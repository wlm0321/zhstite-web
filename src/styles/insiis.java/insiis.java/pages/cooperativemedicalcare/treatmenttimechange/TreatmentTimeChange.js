//  需要修改
function clear(){
		var showResult = function(btn){    
			if(btn=="ok"){	
				odin.formClear(document.all.egrForm);
				document.getElementById("aae013").value = "";
			}        
		}
		odin.confirm("确定清空！",showResult,"提示!");	
	}
function checkRetrieAdminAudit(response){
	var aac001=response.aac001;
	document.all.aac003.value=response.aac003;
		document.all.eac001.value=response.eac001;
		document.all.aac001.value=aac001;
	 var qSQL="";

	
	  qSQL="select aae140,ekz004,eae020,akc021,aae030,aae031,aae100 from kc51 where aae140='25' and aac001='"+aac001+"' ";
	  document.all.aae030.value="";
	
	document.all.aae031.value="";
	
		
	odin.setSelectValue("aae100",""); 
	odin.setSelectValue("eae020",""); 
	odin.setSelectValue("akc021",""); 
	document.all.aae030s.value="";
	document.all.aae031s.value="";
	odin.setSelectValue("aae140",""); 
	   odin.loadPageGridWithQueryParams("grid1",{querySQL:qSQL,sqlType:"SQL"});
	 
}
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");		
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
		 
	}	
}

function success(response){
	alert("操作成功!"); 
	var aac001=	document.all.aac001.value ;
	 checkMsgInfo(aac001,isTheBodySuccess,null);
	  clear();
	}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
	}
var akc172;



function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
	document.all.aae030.value=document.all.aae030s.value.replace(/-/g,"");
	document.all.aae031.value=document.all.aae031s.value.replace(/-/g,"");
}
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function save(){
	
	var eac167 = document.all.eac167.value;
	var eac168 = document.all.eac168.value;
	if(eac167 != null && eac167 != ""){
		if(eac168 == null || eac168 == ""){
			alert("选择了参保类型，参保原因必须填");
			return false;
		}
	}
	var ekz004 = document.all.ekz004.value;
	var aae030s = document.all.aae030s.value;
	if(ekz004 != null && ekz004 != ""){
		if(aae030s == null && aae030s == ""){
			alert("选择了人员享受信息，必须填写生效时间");
			return false;
		}
	}
	
	if((eac167 == null || eac167 == "" )&& (ekz004 == null || ekz004 == "")){
//		alert(document.all.eac167.value);
//		alert(document.all.ekz004.value);
		alert("人员参保信息和人员待遇享受信息至少修改一处才能保存");
		return false;
	}

	odin.submit(document.TreatmentTimeChangForm, doSuccess, doFail);

}
function doSuccess(response){
	alert("保存成功!");
	odin.setSelectValue("aae100",""); 
	odin.setSelectValue("eae020",""); 
	odin.setSelectValue("akc021",""); 
	document.all.aae030s.value="";
	document.all.aae031s.value="";
	odin.setSelectValue("aae140",""); 

	var aac001=document.all.aac001.value;
	var qSQL="";

	
	  qSQL="select aae140,ekz004,eae020,akc021,aae030,aae031,aae100 from kc51 where aae140='25' and aac001='"+aac001+"' ";
	  odin.loadPageGridWithQueryParams("grid1",{querySQL:qSQL,sqlType:"SQL"});
}

function doFail(response){
	odin.showErrorMessage(response);
}

function deleteInfo(){
	document.all.flag.value="2";
	odin.submit(document.all.FamilyBedRegForm,success1,null);
}
function success1(response){
		alert("删除成功!");
		var aac001=	document.all.aac001.value ;
	 
	 	checkMsgInfo(aac001,isTheBodySuccess,null);	
		clear();
}
function checkItem(e){ 
    var grid = e.grid;
    var field = e.field;
    var row = e.row;
    var column = e.column;
    var rowData = grid.store.getAt(row);
    var value=odin.ext.getCmp('grid1').store.getAt(row).get('aka084');
    if(value=="1"){
    	 e.cancel=true;
    }
    var aae140 = rowData.get('aae140');
    if(field == 'aaa157'){
       odin.loadDataForSelectStore('aae140_filter','AAA157',aae140,null);
    }			
}
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
	document.all.aae030s.value=document.all.aae030.value.substr(0,4)+"-"+document.all.aae030.value.substr(4,2)+"-"+document.all.aae030.value.substr(6,2);
	document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
	if(document.all.aae031.value=="null"||document.all.aae031.value==""){
		document.all.aae031s.value="";
	}
	else{
		document.all.aae031s.value=document.all.aae031.value.substr(0,4)+"-"+document.all.aae031.value.substr(4,2)+"-"+document.all.aae031.value.substr(6,2);
		}
	document.all.ekz004.value=ds.itemAt(rowIndex).get("ekz004");
	odin.setSelectValue("aae100",ds.itemAt(rowIndex).get("aae100")); 
	odin.setSelectValue("eae020",ds.itemAt(rowIndex).get("eae020")); 
	odin.setSelectValue("akc021",ds.itemAt(rowIndex).get("akc021")); 
	odin.setSelectValue("aae140",ds.itemAt(rowIndex).get("aae140")); 
}
function clear(){
	document.all.aaz267.value="";
	document.all.aae030.value="";
	document.all.aaz308.value="";
	document.all.aae031.value="";
	odin.setSelectValue("aae044","");
	odin.setSelectValue("aka120","");
	document.all.eke072.value="";
	document.all.aka121.value="";
	 
	document.all.ake024.value ="";
}

 
function getInfo2(record,index){
	document.all.aka120.value=record.get('key');
	
	document.all.aka121.value=record.get('value'); 
	document.all.ake024.value=record.get('value'); 
	 
	 
	
}
function query(){}
function doAae031(obj){
 
	if(document.all.aac001.value=="null"){
		alert("请先选择人员");
		return;
	}
	doTime(obj);
	 
	if(obj.value==""){
		return false;
	}
	 if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "")=="--"||document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "")<1){
	 	alert("请选择开始时间");
	 	return;       
	 }
	 
	var thisTime = obj.value.replace(/-/g,"");
 
	if(thisTime<document.all.aae030.value.replace(/-/g,"")){
	alert("开始时间不能大于结束时间！");
	return;
		obj.value="";
	}
	var chrDTO={}
  
	chrDTO.aac001=document.all.aac001.value;
 
	chrDTO.aaz267=document.all.aaz267.value;
	chrDTO.aae031=thisTime;
	 
    chrDTO.aae030=document.all.aae030.value.replace(/-/g,"");
    
 checkFamBedRelReg(chrDTO,succfun1,null,null,null);
 }
   function succfun1 (response){
  	if(response.data.l1>0){
  		alert("此段时间已存在登记记录");
  		document.all.aae031.value="";
  	}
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
 	if(eac167 != null && eac167 =='04'){
 		odin.loadDataForSelectStore('eac168','EAC168','4',null);
 		odin.setSelectValue("eac168",'30');
 	}

 }
 
 function panduaneac168(){
 	if(document.all.eac167.value == null || document.all.eac167.value == ""){
 		alert("请先选择 参保类型 再选择参保原因");
 		odin.setSelectValue("eac168",'');
 	}
 }

