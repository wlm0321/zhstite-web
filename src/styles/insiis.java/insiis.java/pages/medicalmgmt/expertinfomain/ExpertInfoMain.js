function getInfo1(){
	odin.ext.getCmp('grid5').store.removeAll();
	var eimqDTO={};
	eimqDTO.aaz107=document.all.aaz1071.value;
	getInfo(eimqDTO,reserveQuerySuccess,null);
	}
function reserveQuerySuccess(response){
	var gridStore=Ext.getCmp("grid5").store;
	var gridData=new Array(response.data.ka10List.length);
    for(var i=0;i<response.data.ka10List.length;i++){
		gridData[i] = new Ext.data.Record({});
		gridData[i].data.ekz040 = (response.data.ka10List[i])[0].ekz040;
		gridData[i].data.ekz041 = (response.data.ka10List[i])[0].ekz041;
		gridData[i].data.aaz107 = (response.data.ka10List[i])[0].aaz107;
		gridData[i].data.aae044 = (response.data.ka10List[i])[1].aae044;
		gridData[i].data.akf001 = (response.data.ka10List[i])[0].akf001;
		gridData[i].data.ekc010 = (response.data.ka10List[i])[0].ekc010;
		gridData[i].data.ekc011 = (response.data.ka10List[i])[0].ekc011;
		gridData[i].data.aka020 = (response.data.ka10List[i])[0].aka020;
		gridData[i].data.aka021 = (response.data.ka10List[i])[0].aka021;
		gridData[i].data.aae013 = (response.data.ka10List[i])[0].aae013;
		}
	gridStore.removeAll();
	gridStore.add(gridData);
}
function checkItem(grid,rowIndex,event){
	var ds=grid.store.data;
	document.all.ekz040.value=ds.itemAt(rowIndex).get("ekz040");
	document.all.ekz041.value=ds.itemAt(rowIndex).get("ekz041");
	odin.setSelectValue("aae044",ds.itemAt(rowIndex).get("aae044"));
	document.all.aaz107.value=ds.itemAt(rowIndex).get("aaz107");
	odin.setSelectValue("ekc010",ds.itemAt(rowIndex).get("ekc010"));
	odin.setSelectValue("akf001",ds.itemAt(rowIndex).get("akf001"));
	odin.setSelectValue("ekc011",ds.itemAt(rowIndex).get("ekc011"));
	document.all.aka020.value=ds.itemAt(rowIndex).get("aka020");
	document.all.aka021.value=ds.itemAt(rowIndex).get("aka021");
	document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
}
function save(){
	if(document.all.ekz041.value==""){
		alert("专家姓名不能为空");
		return false;
	}
	if(document.all.aaz107.value==""){
		alert("医疗机构不能为空");
		return false;
	}
	if(document.all.akf001.value==""){
		alert("科室不能为空");
		return false;
	}	 
    odin.submit(document.all.eimForm,doSuccess,null);
	}
function add(){
	document.all.ekz040.value="";
	document.all.ekz041.value="";
	odin.setSelectValue("aae044","");
	document.all.aaz107.value="";
	odin.setSelectValue("ekc010","");
	odin.setSelectValue("akf001","");
	odin.setSelectValue("ekc011","");
	document.all.aka020.value="";
	document.all.aka021.value="";
	document.all.aae013.value="";
	}
function doSuccess(){
	alert("保存成功!");
	document.all.ekz040.value="";
	document.all.ekz041.value="";
	odin.setSelectValue("aae044","");
	document.all.aaz107.value="";
	odin.setSelectValue("ekc010","");
	odin.setSelectValue("akf001","");
	odin.setSelectValue("ekc011","");
	document.all.aka020.value="";
	document.all.aka021.value="";
	document.all.aae013.value=""; 
	getInfo1();
	}
function openQuery(){
    var aac001='1';
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?value="+aac001+"",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}
function getInfo3(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.aae044.value=record.get('value'); 
	}
function openQuery2(){
    var aac001='1';
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?value="+aac001+"",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz1071.value=rs.aaz107;
		odin.setSelectValue("aae0441",rs.aae044);
	}	
}
function getInfo2(record,index){
	document.all.aaz1071.value=record.get('key');
	document.all.aae0441.value=record.get('value'); 
	}
function query(){}
function clear(){}

function getAka020(){
	alert(1);
	var ekz021 = document.all.ekz041.value;
	if(ekz021 != ""){ 
		getIme(ekz021,getImeSuccess,null);
	}
}
function getImeSuccess(response){
    document.all.aka020.value=response.data.aka020;
    document.all.aka021.value=response.data.aka021;		
}


