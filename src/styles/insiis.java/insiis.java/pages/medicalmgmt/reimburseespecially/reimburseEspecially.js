function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
	}	
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}

function onQuery(){
	var queryDTO = {};
	queryDTO.aae030 = document.all.aae030.value;
	queryDTO.aae031 = document.all.aae031.value;
	queryDTO.aaz107 = document.all.aaz107.value;
	if(document.all.aae030.value=="" || document.all.aae031.value==""){
		alert("请先输入结算日期段！");
		odin.reset();
	}
	query(queryDTO,querySuccess,null);
}

function querySuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.aae030 = document.all.aae030.value;
		grid1Data[i].data.aae031 = document.all.aae031.value;
		if((response.data[i]).aka018 == ""){
			grid1Data[i].data.aka018 = "-1";
		}else{
			grid1Data[i].data.aka018=(response.data[i]).aka018;
		}	
		grid1Data[i].data.akb020=(response.data[i]).akb020;
		grid1Data[i].data.ekb006=(response.data[i]).ekb006;
		grid1Data[i].data.aae044=(response.data[i]).aae044;
		grid1Data[i].data.aaz107=(response.data[i]).aaz107;
		grid1Data[i].data.eaz016=(response.data[i]).eaz016;
		grid1Data[i].data.eaz020=(response.data[i]).eaz020;
		grid1Data[i].data.eaz021=(response.data[i]).eaz021;
		grid1Data[i].data.eaz022=(response.data[i]).eaz022;
		grid1Data[i].data.eaz023=(response.data[i]).eaz023;
		grid1Data[i].data.akb094=(response.data[i]).akb094;
		grid1Data[i].data.费用合计="点击回缩";
	} 		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);	
}

function doSave(){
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
        odin.submit(document.all.ReimburseEspeciallyForm,doSuccess,null);  
	}
}

function doSuccess(){
	alert("拨付成功！");
	var aae030 = document.all.aae030.value.replace(/-/g,"");
	var aae031 = document.all.aae031.value.replace(/-/g,"");
	var aaz107 = document.all.aaz107.value;
	odin.billPrint("YW03010010","","AAE030 "+aae030+" AAE031 "+aae031+" AAZ107 "+aaz107 + " EKA024 1",true);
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

