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
	var today = new Date();
	var a = today.format('Y-m-d');
	if(obj.value>a){
		alert("不能大于今天!");
		obj.value=a;
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function getInfo1(){
	odin.ext.getCmp('grid1').store.removeAll();
	if((document.all.ake001_1.value=="")&&(document.all.ake002_1.value=="")&&(document.all.aka020_1.value=="")&&(document.all.aka021_1.value=="")){
		alert("请输入查询条件!");
		return false;
	}
	var msmqDTO={};
	msmqDTO.ake001_1=document.all.ake001_1.value;
	msmqDTO.ake002_1=document.all.ake002_1.value;
	msmqDTO.aka020_1=document.all.aka020_1.value;
	msmqDTO.aka021_1=document.all.aka021_1.value;
	medSubQuery1(msmqDTO,itemQuerySuccess1,null);
}
function itemQuerySuccess1(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data = new Array(response.data.list1.length);
	for(var i=0;i<response.data.list1.length;i++){	
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.ake0011=(response.data.list1[i])[0].ake001;
		grid1Data[i].data.ekz0081=(response.data.list1[i])[1].ekz008;
		grid1Data[i].data.ake0021=(response.data.list1[i])[0].ake002;
		grid1Data[i].data.eka0151=(response.data.list1[i])[1].eka015;
		grid1Data[i].data.eka0161=(response.data.list1[i])[1].eka016;
		grid1Data[i].data.eka0171=(response.data.list1[i])[1].eka017;
		grid1Data[i].data.eka0221=(response.data.list1[i])[1].eka022;
		grid1Data[i].data.aae0301=(response.data.list1[i])[1].aae030;
		grid1Data[i].data.aae0311=(response.data.list1[i])[1].aae031;
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

function getInfo2(){
	odin.ext.getCmp('grid2').store.removeAll();
	if((document.all.ake001_2.value=="")&&(document.all.ake002_2.value=="")&&(document.all.aka020_2.value=="")&&(document.all.aka021_2.value=="")){
		alert("请输入查询条件!");
		return false;
	}
 	var msmqDTO={};
	msmqDTO.ake001_2=document.all.ake001_2.value;
	msmqDTO.ake002_2=document.all.ake002_2.value;
	msmqDTO.aka020_2=document.all.aka020_2.value;
	msmqDTO.aka021_2=document.all.aka021_2.value;
	medSubQuery2(msmqDTO,itemQuerySuccess2,null);
}
function itemQuerySuccess2(response){
	var grid2Store=Ext.getCmp("grid2").store;
	var grid2Data = new Array(response.data.list2.length);
	for(var i=0;i<response.data.list2.length;i++){	
		grid2Data[i]=new Ext.data.Record({});
		grid2Data[i].data.ake0012=(response.data.list2[i])[0].ake001;
		grid2Data[i].data.ekz0082=(response.data.list2[i])[1].ekz008;
		grid2Data[i].data.ake0022=(response.data.list2[i])[0].ake002;
		grid2Data[i].data.eka0152=(response.data.list2[i])[1].eka015;
		grid2Data[i].data.eka0162=(response.data.list2[i])[1].eka016;
		grid2Data[i].data.eka0172=(response.data.list2[i])[1].eka017;
		grid2Data[i].data.eka0222=(response.data.list2[i])[1].eka022;
		grid2Data[i].data.aae0302=(response.data.list2[i])[1].aae030;
		grid2Data[i].data.aae0312=(response.data.list2[i])[1].aae031;
	}
	grid2Store.removeAll();
	grid2Store.add(grid2Data);
}
function getInfo3(){
	odin.ext.getCmp('grid3').store.removeAll();
 	var msmqDTO={};
	medSubQuery3(msmqDTO,itemQuerySuccess3,null);
}
function itemQuerySuccess3(response){
	var grid3Store=Ext.getCmp("grid3").store;
	var grid3Data = new Array(response.data.list3.length);
	for(var i=0;i<response.data.list3.length;i++){	
		grid3Data[i]=new Ext.data.Record({});
		if(response.data.list3[i].aaz231==11){
			grid3Data[i].data.ake0023="起付标准";
		}
		if(response.data.list3[i].aaz231==12){
			grid3Data[i].data.ake0023="报销基数";
		}
		if(response.data.list3[i].aaz231==13){
			grid3Data[i].data.ake0023="转院自负";
		}
		if(response.data.list3[i].aaz231==2){
			grid3Data[i].data.ake0023="国家劳模";
		}
		if(response.data.list3[i].aaz231==302){
			grid3Data[i].data.ake0023="省级劳模";
		}
		if(response.data.list3[i].aaz231==502){
			grid3Data[i].data.ake0023="市(地)级劳模";
		}
		if(response.data.list3[i].aaz231==104){
			grid3Data[i].data.ake0023="省先进生产工作者";
		}
		if(response.data.list3[i].aaz231==602){
			grid3Data[i].data.ake0023="市(县)级劳模";
		}
		grid3Data[i].data.ekz0083=response.data.list3[i].ekz008;
		grid3Data[i].data.eka012=response.data.list3[i].eka012;
		grid3Data[i].data.aae0303=response.data.list3[i].aae030;
		grid3Data[i].data.aae0313=response.data.list3[i].aae031;
	}
	grid3Store.removeAll();
	grid3Store.add(grid3Data);
}
function checkItem1(grid,rowIndex,event){
	var ds=grid.store.data;
	odin.setSelectValue("aka1201",ds.itemAt(rowIndex).get("ake0021"));
	document.all.eka0151.value=ds.itemAt(rowIndex).get("eka0151");
	document.all.eka0161.value=ds.itemAt(rowIndex).get("eka0161");
	document.all.eka0171.value=ds.itemAt(rowIndex).get("eka0171");
	document.all.eka0221.value=ds.itemAt(rowIndex).get("eka0221");
	document.all.aae0301.value=ds.itemAt(rowIndex).get("aae0301");
	document.all.aae0311.value=ds.itemAt(rowIndex).get("aae0311");
	document.all.ekz0081.value=ds.itemAt(rowIndex).get("ekz0081");
}
function checkItem2(grid,rowIndex,event){
	var ds=grid.store.data;
	odin.setSelectValue("aka1202",ds.itemAt(rowIndex).get("ake0022"));
	document.all.eka0152.value=ds.itemAt(rowIndex).get("eka0152");
	document.all.eka0162.value=ds.itemAt(rowIndex).get("eka0162");
	document.all.eka0172.value=ds.itemAt(rowIndex).get("eka0172");
	document.all.eka0222.value=ds.itemAt(rowIndex).get("eka0222");
	document.all.aae0302.value=ds.itemAt(rowIndex).get("aae0302");
	document.all.aae0312.value=ds.itemAt(rowIndex).get("aae0312");
	document.all.ekz0082.value=ds.itemAt(rowIndex).get("ekz0082");
}
function checkItem3(grid,rowIndex,event){
	var ds=grid.store.data;
	document.all.aka1203.value=ds.itemAt(rowIndex).get("ake0023");
	document.all.eka012.value=ds.itemAt(rowIndex).get("eka012");
	document.all.aae0303.value=ds.itemAt(rowIndex).get("aae0303");
	document.all.aae0313.value=ds.itemAt(rowIndex).get("aae0313");
	document.all.ekz0083.value=ds.itemAt(rowIndex).get("ekz0083");
}
function doSave1(){	
	document.all.flag.value="1"; 
	if(document.all.aka1201.value==""){
		alert("请输入社保目录名称!");
		return false;
	}
    odin.submit(document.all.msmForm,doSuccess1,null);
	}
function doSave2(){	
	document.all.flag.value="2"; 
	if(document.all.aka1202.value==""){
		alert("请输入社保目录名称!");
		return false;
	}
	odin.submit(document.all.msmForm,doSuccess2,null);
}
function doSave3(){
	document.all.flag.value="3";
	if(document.all.aka1203.value==""){
		alert("请输入社保目录名称!");
		return false;
	}	 
	odin.submit(document.all.msmForm,doSuccess3,null);
}
function doSuccess1(){
	alert("保存成功!");
	getInfo1();
	add1();
	}
function doSuccess2(){
	alert("保存成功!");
	getInfo2();
	add2();
	}
function doSuccess3(){
	alert("保存成功!");
	getInfo3();
	document.all.aka1203.value="";
	document.all.eka012.value="";
	document.all.aae0303.value="";
	document.all.aae0313.value="";
	document.all.ekz0083.value="";
	}
function openInfoQuery1(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openItemInfoCommonQueryAction.do",null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
	if(rs){
		odin.setSelectValue("aka1201",rs.ake002);
		document.all.aaz2311.value=rs.aaz231;
		}
	}
function openInfoQuery2(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openItemInfoCommonQueryAction.do",null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
	if(rs){
		odin.setSelectValue("aka1202",rs.ake002);
		document.all.aaz2312.value=rs.aaz231;
		}
	}
function openInfoQuery3(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openItemInfoCommonQueryAction.do",null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
	if(rs){
		odin.setSelectValue("aka1203",rs.ake002);
		document.all.aaz2313.value=rs.aaz231;
		}
	}
function add1(){
	odin.setSelectValue("aka1201","");
	document.all.eka0151.value="";
	document.all.eka0161.value="";
	document.all.eka0171.value="";
	document.all.eka0221.value="";
	document.all.aae0301.value="";
	document.all.aae0311.value="";
	document.all.ekz0081.value="";
}
function add2(){
	odin.setSelectValue("aka1202","");
	document.all.eka0152.value="";
	document.all.eka0162.value="";
	document.all.eka0172.value="";
	document.all.eka0222.value="";
	document.all.aae0302.value="";
	document.all.aae0312.value="";
	document.all.ekz0082.value="";
}
function add3(){

}

