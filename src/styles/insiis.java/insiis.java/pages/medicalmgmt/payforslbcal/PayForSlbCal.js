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
var queryDTO = {};

	queryDTO.aae001 = document.all.aae001.value;
	var t=/(^[1-2]{1}[0-9]{2,4}$)/
	var a=document.all.aae001.value;
	 
	if(t.test(a)==false){
		alert("请先选择正确年度");
		return;
	}
	if(document.all.aae001.value>=2200||document.all.aae001.value<=1950){
		alert("请先选择正确年度");
		return;
	};
	
   queryDTO.eke103 = document.all.eke103.value;
	 
	query(queryDTO,querySuccess,fail);
}
function fail(response){
	odin.ext.getCmp('grid1').store.removeAll();
}

function querySuccess(response){
	 
	 
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.eac001=(response.data[i])[1] ;
		grid1Data[i].data.aac003=(response.data[i])[2]  ;
		grid1Data[i].data.elc007=(response.data[i])[3] ;
		grid1Data[i].data.aab004=(response.data[i])[4] ;
		grid1Data[i].data.aac001=(response.data[i])[5] ;
		  grid1Data[i].data.aae044=(response.data[i])[6] ;
	     grid1Data[i].data.aab0041=(response.data[i])[7] ;
	 


	} 		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

function onSave(){
	 
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true){
  	       isCheck = true;
  	    }
  	}
  	if(isCheck==false){
  	   alert("请选择数据");
  	}else{  	
	  	odin.getGridJsonData("grid1");
	//   alert(document.all.grid1Data.value);
		odin.submit(document.PayForSlbCalForm1,saveSuccess,null);
  	}
}

function saveSuccess(){
	alert("保存成功");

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

