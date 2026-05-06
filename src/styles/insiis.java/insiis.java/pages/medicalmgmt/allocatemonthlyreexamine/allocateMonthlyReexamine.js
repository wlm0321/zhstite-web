function openQuery(){
	var aac001 = '0'; 
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?value="+aac001+"",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz1071.value=rs.aaz107;
		document.all.aae0441.value=rs.aae044;
	}	
}

function onQuery(){
	Ext.getCmp("grid1").store.removeAll();
	var qemDTO = {};
	qemDTO.aae030 = document.all.aae0301.value;
	qemDTO.aae031 = document.all.aae0311.value;
	if(document.all.aae0301.value > document.all.aae0311.value){
		alert("结算开始日期不能大于结算结束日期！");
		return ;
	}
	qemDTO.aaz107 = document.all.aaz1071.value;
	qemDTO.eka024 = document.all.eka0241.value;
	query(qemDTO,querySuccess,null)
}

function querySuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check = "false";
		grid1Data[i].data.aaz272 = (response.data[i])[0].aaz272;
		grid1Data[i].data.akb020 = (response.data[i])[0].akb020;
		grid1Data[i].data.aae044 = (response.data[i])[1].aae044; 
		grid1Data[i].data.aaz107 = (response.data[i])[0].aaz107;
		grid1Data[i].data.aae030 = (response.data[i])[0].aae030;
		grid1Data[i].data.aae031 = (response.data[i])[0].aae031;
		grid1Data[i].data.ekb009 = (response.data[i])[0].ekb009;
		grid1Data[i].data.bfbl   = 1 - (response.data[i])[0].akb082;
		grid1Data[i].data.akb065 = (response.data[i])[0].akb065;  
		grid1Data[i].data.ekb006 = (response.data[i])[0].ekb006;  
		grid1Data[i].data.akb068 = (response.data[i])[0].akb068;
		grid1Data[i].data.tcbffy = (response.data[i])[0].akb068 - (response.data[i])[0].akb090;
		grid1Data[i].data.akb090 = (response.data[i])[0].akb090;  
		grid1Data[i].data.ekb001 = (response.data[i])[0].ekb001;
		grid1Data[i].data.bzzfze = (response.data[i])[0].ekb002 + (response.data[i])[0].ekb005;
		grid1Data[i].data.ekb004 = (response.data[i])[0].ekb004;  
		grid1Data[i].data.ekb003 = (response.data[i])[0].ekb003; 
		grid1Data[i].data.ekb014 = (response.data[i])[0].ekb014;
		grid1Data[i].data.ekb015 = (response.data[i])[0].ekb015;
		grid1Data[i].data.akb094 = (response.data[i])[0].akb094;
		grid1Data[i].data.akb069 = (response.data[i])[0].akb069;
		grid1Data[i].data.ekb011 = (response.data[i])[0].ekb011;
		grid1Data[i].data.akb081 = (response.data[i])[0].akb081;
		grid1Data[i].data.aae016 = (response.data[i])[0].aae016;
		grid1Data[i].data.eka024 = (response.data[i])[0].eka024;
  	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;	
	document.all.akb020.value = ds.itemAt(rowIndex).get("akb020");
	document.all.aae044.value = ds.itemAt(rowIndex).get("aae044");
	document.all.aaz107.value = ds.itemAt(rowIndex).get("aaz107");
	document.all.aae030.value = ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value = ds.itemAt(rowIndex).get("aae031");
	document.all.ekb009.value = ds.itemAt(rowIndex).get("ekb009");
	document.all.bfbl.value = ds.itemAt(rowIndex).get("bfbl");    
	document.all.akb065.value = ds.itemAt(rowIndex).get("akb065");
	document.all.ekb006.value = ds.itemAt(rowIndex).get("ekb006");
	document.all.akb068.value = ds.itemAt(rowIndex).get("akb068");
	document.all.tcbffy.value = ds.itemAt(rowIndex).get("tcbffy");
	document.all.akb090.value = ds.itemAt(rowIndex).get("akb090");
	document.all.ekb001.value = ds.itemAt(rowIndex).get("ekb001");
	document.all.bzzfze.value = ds.itemAt(rowIndex).get("bzzfze");
	document.all.ekb004.value = ds.itemAt(rowIndex).get("ekb004");
	document.all.ekb003.value = ds.itemAt(rowIndex).get("ekb003");
	document.all.ekb014.value = ds.itemAt(rowIndex).get("ekb014");
	document.all.ekb015.value = ds.itemAt(rowIndex).get("ekb015");
	document.all.akb094.value = ds.itemAt(rowIndex).get("akb094");
	document.all.akb069.value = ds.itemAt(rowIndex).get("akb069");
	document.all.ekb011.value = ds.itemAt(rowIndex).get("ekb011");
	document.all.akb081.value = ds.itemAt(rowIndex).get("akb081");
	document.all.aaz272.value = ds.itemAt(rowIndex).get("aaz272");
	document.all.aae016.value = ds.itemAt(rowIndex).get("aae016");
	
}

function doAudit(){
	var store = odin.ext.getCmp('grid1').store;
	document.all.flag.value = 1;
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
	  	odin.getGridJsonData('grid1'); 	 
		odin.submit(document.AllocateMonthlyReexamineForm,doAuditSuccess,null); 
	}
}

function doAuditSuccess(){
	alert("审核通过！");
	onQuery();
//	var store = odin.ext.getCmp('grid1').store;
//	for(i=0;i<store.getCount();i++){
//  	    var rs = store.getAt(i);
//  	    if(rs.get('check')==true){
//  	       var aaz272 = rs.get('aaz272');
//  	       //odin.billPrint("YW03010011","","ID "+aaz272,true);
//  	       odin.billPrint("YW03010013","","ID "+aaz272,true);
//  	    }
//  	}
}

function doUnAudit(){
	var store = odin.ext.getCmp('grid1').store;
	document.all.flag.value = 2;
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
	  	odin.getGridJsonData('grid1'); 	 
		odin.submit(document.AllocateMonthlyReexamineForm,doUnAuditSuccess,null); 
	}
}

function doUnAuditSuccess(){
	alert("审核不通过！");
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
	if(obj.value<document.all.aae0301.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

