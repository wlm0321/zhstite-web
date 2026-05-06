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
function gethosptial(){
	var aka030 = document.all.aka030.value;
	if(aka030=='1'){
		document.all.aaz107.value = '80001';
		document.all.akb020.value = '80001';
		odin.setSelectValue("aae044","中心虚拟医院");
	}else{
		document.all.aaz107.value = '';
		document.all.akb020.value = '';
		odin.setSelectValue("aae044","");
	}
}
function query(){
	var queryDTO = {};
	if(document.all.aae030.value=="" || document.all.aae031.value==""){
		odin.alert("请先输入结算日期段！");
		return;
	}
	if(document.all.aka030.value==""){
		odin.alert("请选择结算类型！");
		return;
	}
	if(document.all.aaz107.value==""){
		odin.alert("请选择结算医院！");
		return;
	}
	queryDTO.aae030 = document.all.aae030.value;
	queryDTO.aae031 = document.all.aae031.value;
	queryDTO.aaz107 = document.all.aaz107.value;
	queryDTO.aka030 = document.all.aka030.value;
	getmonthdata(queryDTO,getmonthdataSuccess,null);
}

function getmonthdataSuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.aka030=document.all.aka030.value;
		grid1Data[i].data.aae030=document.all.aae030.value;
		grid1Data[i].data.akb020=(response.data[i]).akb020;
		grid1Data[i].data.aae031=document.all.aae031.value;
		grid1Data[i].data.aae044=(response.data[i]).aae044;
		grid1Data[i].data.aae209=(response.data[i]).aae209;
		grid1Data[i].data.ake056=(response.data[i]).ake056;
		grid1Data[i].data.ekb016=(response.data[i]).ekb016;
		grid1Data[i].data.ekb007=(response.data[i]).ekb007;
		grid1Data[i].data.ekb008=(response.data[i]).ekb008;
		grid1Data[i].data.aae011=(response.data[i]).aae011;
		grid1Data[i].data.aae036=odin.Ajax.formatDateTime(response.data[i].aae036);
		grid1Data[i].data.aaz107=document.all.aaz107.value;
		if((response.data[i]).aka018 == ""){
			grid1Data[i].data.aka018 = "-1";
		}else{
			grid1Data[i].data.aka018=(response.data[i]).aka018;
		}	
	} 		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

function save(){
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
		odin.submit(document.monthlyCalcForm,saveSuccess,null);
  	}
}

function saveSuccess(){
	odin.alert("保存成功");
	var aae030 = document.all.aae030.value;
	var aae031 = document.all.aae031.value;
	var aaz107 = document.all.aaz107.value;
	var aka030 = document.all.aka030.value;
	odin.billPrint("YW03010028","","AAE030 "+aae030+" AAE031 "+aae031+"  AKA030 "+aka030+" AAZ107 "+aaz107,true);
    clear();
}
function clear(){
	odin.reset();
}

