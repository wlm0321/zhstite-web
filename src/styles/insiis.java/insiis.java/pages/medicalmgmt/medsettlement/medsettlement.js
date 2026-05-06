var  clflag="0";//处理标志

function doChange1(){
	 
	var medDto={};
	medDto.aaz272=document.all.aaz272.value;
	 
	settlementFK(medDto,saveSuccess);
}

function doChange (){
		var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true&&(rs.get('ead102')=="0" )){
  	       isCheck = true;
  	    }
  	}
  	if(clflag=='1'){
  		alert("正在处理中请不要重复操作！");
  		return;
  	}
  	if(isCheck==false){
  	   alert("请选择可月结算数据");
  	}else{  	
  		  
	  	odin.getGridJsonData("grid1");
	  	clflag='1';
	 
 
	  	odin.submit(document.all.thisForm,saveSuccess,null);
  	}
} 
function saveSuccess(){
	alert("操作成功");
	clflag='0';
	onQuery();
}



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
 
}
 



function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}


function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}
function onQuery(){
 
 var querySQL=" select a.aaf001, a.aaz272,b.aae044,a.aaz107,a.aae030,a.aae031,a.ake056,a.aaf003,a.aaf004,a.aaf005,a.aaf006,a.aaf007,a.aaf008,a.ead102"+"" +
 		" from kf34 a,kb01  b where a.aaz107=b.aaz107   ";
 
 
 	 if(document.all.aaz107.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and a.aaz107="+document.all.aaz107.value;
	 }
	 if(document.all.aae030.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and a.aae030="+document.all.aae030.value;
	 }
	  	 if(document.all.aae031.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and a.aae031="+document.all.aae030.value;
	 }
	  	 if(document.all.ake056.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and a.ake056="+document.all.ake056.value;
	 }
	  	 if(document.all.aaz272.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and a.aaz272="+document.all.aaz272.value;
	 }
	 	  	 if(document.all.ead102.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and a.ead102="+document.all.ead102.value;
	 }
	 
	// document.all.aaz272.value=querySQL;
	 
		  var params = {};
	        params.querySQL =querySQL ;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid1', params);
	   
	//	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
	
}



