///////////////////定点医疗机构查询///////////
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
////////////////时间格式调整///////////////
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
	if(obj.value<document.all.ake010bg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
//查询信息
function onQuery(){
    if(document.all.aae001.value==""){
    	alert("年度不能为空");
    	return;
    }
    if(document.all.ake010bg.value==""){
    	alert("结算开始日期不能为空");
    	return;
    }
    if(document.all.ake010ed.value==""){
    	alert("结算结束日期不能为空");
    	return;
    }
	var queryDTO = {};
	queryDTO.aae001 = document.all.aae001.value; 
	queryDTO.ake010bg = document.all.ake010bg.value; 
	queryDTO.ake010ed = document.all.ake010ed.value; 
	queryDTO.aaz107 = document.all.aaz107.value; 
	query(queryDTO,querySuccess,null);
}

function querySuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.aae001=(response.data[i]).aae001;	
		grid1Data[i].data.aaz107=(response.data[i]).aaz107;
		grid1Data[i].data.aae044=(response.data[i]).aae044;
		grid1Data[i].data.eke087=(response.data[i]).eke087;
		grid1Data[i].data.eke090=(response.data[i]).eke090;	
		grid1Data[i].data.eke088=(response.data[i]).eke088;
		grid1Data[i].data.eke089=(response.data[i]).eke088;
	} 		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

function onSave(){
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	var iCount = 0;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true){
  	       isCheck = true;
  	       iCount++;
  	    }
  	}
  	if(isCheck==false){
  	   alert("请选择数据");
  	}else{  	
  		if(iCount>=2){
  			alert("请选择单挑数据结算");
  			return;
  		}
  		//document.all.flag.value = "1";
	  	odin.getGridJsonData("grid1");
		odin.submit(document.AllocateExamForm,saveSuccess,null);
  	}
}

function saveSuccess(){
	alert("保存成功");
	var aaz107 = null;
	var store = odin.ext.getCmp('grid1').store;
	var isCheck = false;
	for (i = 0; i < store.getCount(); i++) {
		var rs = store.getAt(i);
		if (rs.get('check') == true) {
			aaz107= rs.get('aaz107') ;
			aae030=document.all.ake010bg.value;
			aae031=document.all.ake010ed.value;
		}
	}
	odin.billPrint("YW03010025","","AAZ107 "+aaz107+" AAE003 "+aae030+" AAE031 "+aae031,true);
	onQuery();
}


