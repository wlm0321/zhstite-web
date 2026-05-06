///////////////查询///////////
function query(){
search();
}
function search(){
	query(succ,null);
}
function succ(response){
     var ea06Store=Ext.getCmp("ea06").store;
	 var ea06Data=new Array(response.data.length);
	 for(var i=0;i<response.data.length;i++){
	  	ea06Data[i]=new Ext.data.Record({});
	  	ea06Data[i].data.eaz093=response.data[i].eaz093;//筹资群体ID
	  	ea06Data[i].data.eaz094=response.data[i].eaz094;//筹资群体描述
	  	ea06Data[i].data.aac050=response.data[i].aac050;//人员参保变更类型
	  	ea06Data[i].data.aae140=response.data[i].aae140;//险种编码串
	    ea06Data[i].data.aae140_s=response.data[i].aae140_s;//险种编码串名称
	  	ea06Data[i].data.aab019=response.data[i].aab019;//单位性质串
	  	ea06Data[i].data.aab019_s=response.data[i].aab019_s;//单位性质串名称
	  	ea06Data[i].data.aaa179=response.data[i].aaa179;//从业状态串
	  	ea06Data[i].data.aaa179_s=response.data[i].aaa179_s;//从业状态串名称
	  	ea06Data[i].data.aaa151=response.data[i].aaa151;//军转干
	    ea06Data[i].data.aaz289=response.data[i].aaz289;//征缴规则ID
	    ea06Data[i].data.eac103=response.data[i].eac103;//征缴规则ID处理方式
	    ea06Data[i].data.eac104=response.data[i].eac104;//个人缴费状态处理方式
	    ea06Data[i].data.aac031=response.data[i].aac031;//个人缴费状态
	    ea06Data[i].data.eac105=response.data[i].eac105;//享受待遇状态处理方式
	    ea06Data[i].data.eac070=response.data[i].eac070;//享受待遇状态
	    ea06Data[i].data.eac106=response.data[i].eac106;
	    ea06Data[i].data.aac008=response.data[i].aac008;
	  	}       			
	  	ea06Store.removeAll();
	  	ea06Store.add(ea06Data);  	
	}

	////////////增加////////
function add(){
	document.all.eaz093.value="0"
	document.all.eaz094.value="";
	document.all.aac050.value="";
	document.all.aab019_s.value="";
	document.all.aab019.value="";
	document.all.aaa179_s.value="";
	document.all.aaa179.value="";
	document.all.aae140.value="";
	document.all.aae140_s.value="";
	document.all.aaz289.value="";
	document.all.eac104.value="";
	document.all.aac031.value="";
	document.all.eac105.value="";
	document.all.eac070.value="";
	document.all.eac106.value="";
	document.all.aac008.value="";
	odin.setSelectValue("aaa151","");
	odin.setSelectValue("eac103","");
	odin.setSelectValue("aaz289","");
	odin.setSelectValue("eac104","");
	odin.setSelectValue("aac031","");
	odin.setSelectValue("eac105","");
	odin.setSelectValue("eac070","");
	odin.setSelectValue("eac106","");
	odin.setSelectValue("aac008","");
	query(succ,null);
}
/////////////////清屏////////////
function clear(){
  odin.reset();
}
////////////保存////////////
function save(){
   odin.submit(document.fundColonyParaMaintainForm,Succ,null);
}
function Succ(){
  odin.alert("保存成功",doOther);
}
function doOther(){
	document.all.eaz093.value="0"
	document.all.eaz094.value="";
	odin.setSelectValue("aac050",""); 
	document.all.aae140_s.value="";
	document.all.aae140.value="";
	document.all.aab019_s.value="";
	document.all.aab019.value="";
	document.all.aaa179_s.value="";
	document.all.aaa179.value="";
	odin.setSelectValue("aaa151","");
	odin.setSelectValue("eac103","");
	odin.setSelectValue("aaz289","");
	odin.setSelectValue("eac104","");
	odin.setSelectValue("aac031","");
	odin.setSelectValue("eac105","");
	odin.setSelectValue("eac070","");
	odin.setSelectValue("eac106","");
	odin.setSelectValue("aac008","");
	query(succ,null);
}
function doubleclick(grid,rowIndex){
 document.all.eaz093.value=grid.store.getAt(rowIndex).get('eaz093');
 document.all.eaz094.value=grid.store.getAt(rowIndex).get('eaz094');
 odin.setSelectValue("aac050",grid.store.getAt(rowIndex).get('aac050'));
 document.all.aae140_s.value=grid.store.getAt(rowIndex).get('aae140_s');
 document.all.aae140.value=grid.store.getAt(rowIndex).get('aae140');
 document.all.aab019_s.value=grid.store.getAt(rowIndex).get('aab019_s');
 document.all.aab019.value=grid.store.getAt(rowIndex).get('aab019');
 document.all.aaa179_s.value=grid.store.getAt(rowIndex).get('aaa179_s');
 document.all.aaa179.value=grid.store.getAt(rowIndex).get('aaa179');
 odin.setSelectValue("aaa151",grid.store.getAt(rowIndex).get('aaa151'));
 odin.setSelectValue("eac103",grid.store.getAt(rowIndex).get('eac103')); 
 odin.setSelectValue("aaz289",grid.store.getAt(rowIndex).get('aaz289'));
 odin.setSelectValue("eac104",grid.store.getAt(rowIndex).get('eac104')); 
 odin.setSelectValue("aac031",grid.store.getAt(rowIndex).get('aac031')); 
 odin.setSelectValue("eac105",grid.store.getAt(rowIndex).get('eac105')); 
 odin.setSelectValue("eac070",grid.store.getAt(rowIndex).get('eac070')); 
 odin.setSelectValue("eac106",grid.store.getAt(rowIndex).get('eac106')); 
 odin.setSelectValue("aac008",grid.store.getAt(rowIndex).get('aac008')); 
}
function openaab019(){
    var a = document.all.aab019.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAB019&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	if(rs!=null){
		document.all.aab019_s.value = rs.value;
		document.all.aab019.value = rs.key; 
		}
}
function openaaa179(){
    var a = document.all.aaa179.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAA179&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	if(rs!=null){
		document.all.aaa179_s.value = rs.value;
		document.all.aaa179.value = rs.key; 
		}
}
function openaae140(){
    var a = document.all.aae140.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAE140&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	if(rs!=null){
		document.all.aae140_s.value = rs.value;
		document.all.aae140.value = rs.key; 
		}
}
 //////////////////根据险种编码过滤征缴规则ID////////////////////
	function filterAaz289(){
	   var aae140=document.all.aae140.value;
	   odin.loadDataForSelectStore('aaz289','AAZ289',aae140,null);
	}
	function compute(){}

