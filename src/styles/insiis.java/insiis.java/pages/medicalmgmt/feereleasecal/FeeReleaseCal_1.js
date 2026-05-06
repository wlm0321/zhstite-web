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
	var year = document.getElementById('eke054').value;
	queryByYear(year,succfun,failfun,null,null);
}
function succfun(response){
	
}
function failfun(){
	
}
function save(){
	
}

function querySuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.aae030=document.all.aae030.value;
		grid1Data[i].data.aae031=document.all.aae031.value;
		grid1Data[i].data.eka024=document.all.eka024.value;
		grid1Data[i].data.akb020=(response.data[i]).akb020;
		grid1Data[i].data.aaz107=(response.data[i]).aaz107;	
		grid1Data[i].data.aae044=(response.data[i]).aae044;
		grid1Data[i].data.akb082=(response.data[i]).akb082;
		grid1Data[i].data.ekb009=(response.data[i]).ekb009;
		grid1Data[i].data.ekb010=(response.data[i]).ekb010;
		if((response.data[i]).aka018 == ""){
			grid1Data[i].data.aka018 = "-1";
		}else{
			grid1Data[i].data.aka018=(response.data[i]).aka018;
		}	
		grid1Data[i].data.akb065=(response.data[i]).akb065;
		grid1Data[i].data.ekb006=(response.data[i]).ekb006;
		grid1Data[i].data.akb068=(response.data[i]).akb068;
		grid1Data[i].data.ekb012=(response.data[i]).ekb012;
		grid1Data[i].data.ekb013=(response.data[i]).ekb013;
		grid1Data[i].data.akb090=(response.data[i]).akb090;
		grid1Data[i].data.ekb001=(response.data[i]).ekb001;
		grid1Data[i].data.ekb002=(response.data[i]).ekb002;
		grid1Data[i].data.ekb005=(response.data[i]).ekb005;
		grid1Data[i].data.ekb004=(response.data[i]).ekb004;
		grid1Data[i].data.ekb003=(response.data[i]).ekb003;
		grid1Data[i].data.ekb014=(response.data[i]).ekb014;
		grid1Data[i].data.ekb015=(response.data[i]).ekb015;
		grid1Data[i].data.akb094=(response.data[i]).akb094;
		grid1Data[i].data.akb069=(response.data[i]).akb069;
		grid1Data[i].data.ekb017 = (response.data[i]).ekb017;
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
		odin.submit(document.AllocateMonthlyForm,saveSuccess,null);
  	}
}

function saveSuccess(){
	alert("保存成功");
	var aae030 = document.all.aae030.value.replace(/-/g,"");
	var aae031 = document.all.aae031.value.replace(/-/g,"");
	var aaz107 = document.all.aaz107.value;
	var eka024 = document.all.eka024.value;
	if( eka024 == '1'){
		odin.billPrint("YW03010011","","AAE030 "+aae030+" AAE031 "+aae031+" AAZ107 "+aaz107+" EKA024 "+eka024,true);
	}else{ 
		odin.billPrint("YW03010008","","AAE030 "+aae030+" AAE031 "+aae031+" AAZ107 "+aaz107+" EKA024 "+eka024,true);
	}
	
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

