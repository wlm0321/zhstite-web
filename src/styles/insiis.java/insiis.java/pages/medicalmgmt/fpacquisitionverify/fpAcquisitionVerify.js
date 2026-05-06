function checkRetrieAdminAudit(response){
	var aac001 = response.aac001;
	 
	document.all.aac001.value = aac001;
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

function query(){
	Ext.getCmp("gridkc11").store.removeAll();
	Ext.getCmp("grid2").store.removeAll();
	Ext.getCmp("grid3").store.removeAll();
	var qemDTO = {};
	qemDTO.aaz107 = document.all.aaz107.value;
	qemDTO.aac001 = document.all.aac001.value;
	qemDTO.akc190 = document.all.akc190.value;
	qemDTO.eke066 = document.all.eke066.value;
	applyQuery(qemDTO,queryExpMasterSuccess,null);
}

function queryExpMasterSuccess(response){
	var grid1Store=Ext.getCmp("gridkc11").store;
	var grid1Data=new Array(response.data.length);	
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.aac001=(response.data[i])[0];
		grid1Data[i].data.aac003=(response.data[i])[1];
		grid1Data[i].data.akc190=(response.data[i])[2];
		grid1Data[i].data.ake023=(response.data[i])[3];
		grid1Data[i].data.ekc004=(response.data[i])[4];
		grid1Data[i].data.aae030=(response.data[i])[5];
		grid1Data[i].data.ake020=(response.data[i])[6];
		grid1Data[i].data.ekc006=(response.data[i])[7];
		grid1Data[i].data.eke066=(response.data[i])[8];
		grid1Data[i].data.eke067=(response.data[i])[9];
		grid1Data[i].data.eke068=(response.data[i])[10];
		grid1Data[i].data.eke069=(response.data[i])[11];
		grid1Data[i].data.aaz217=(response.data[i])[12];	
		grid1Data[i].data.aaz107=(response.data[i])[13];
		grid1Data[i].data.ekz022=(response.data[i])[14];
		grid1Data[i].data.aae013=(response.data[i])[15];
		grid1Data[i].data.aae016=(response.data[i])[15];
		}	
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data); 		
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;	
	var aaz217=ds.itemAt(rowIndex).get("aaz217");
	queryItem(aaz217,itemQuerySuccess,null);
}

function itemQuerySuccess(response){
	var grid1Store=Ext.getCmp("grid2").store;
	var grid1Data = new Array(response.data.queryList_yp.length);
	for(var i=0;i<response.data.queryList_yp.length;i++){	
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.eke057=(response.data.queryList_yp[i])[0];
		grid1Data[i].data.ake001=(response.data.queryList_yp[i])[1];
		grid1Data[i].data.ake002=(response.data.queryList_yp[i])[2];
		grid1Data[i].data.aka067=(response.data.queryList_yp[i])[3];
		grid1Data[i].data.aka068=(response.data.queryList_yp[i])[4];
		grid1Data[i].data.akc226=(response.data.queryList_yp[i])[5];
		grid1Data[i].data.aae019=(response.data.queryList_yp[i])[6];
		grid1Data[i].data.aka069=(response.data.queryList_yp[i])[7];
		grid1Data[i].data.akc228=(response.data.queryList_yp[i])[8];
		grid1Data[i].data.aac001=(response.data.queryList_yp[i])[9];
		grid1Data[i].data.aaz107=(response.data.queryList_yp[i])[10];
		grid1Data[i].data.aaz216=(response.data.queryList_yp[i])[11];
		grid1Data[i].data.aaz217=(response.data.queryList_yp[i])[12];
		grid1Data[i].data.aaz213=(response.data.queryList_yp[i])[13];
		grid1Data[i].data.aaz210=(response.data.queryList_yp[i])[14];
		grid1Data[i].data.kbje=(response.data.queryList_yp[i])[6] - (response.data.queryList_yp[i])[8];
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
	
	
	var grid2Store=Ext.getCmp("grid3").store;
	var grid2Data = new Array(response.data.queryList_zl.length);
	for(var i=0;i<response.data.queryList_zl.length;i++){	
		grid2Data[i]=new Ext.data.Record({});
		grid2Data[i].data.eke057=(response.data.queryList_zl[i])[0];
		grid2Data[i].data.ake001=(response.data.queryList_zl[i])[1];
		grid2Data[i].data.ake002=(response.data.queryList_zl[i])[2];
		grid2Data[i].data.aka067=(response.data.queryList_zl[i])[3];
		grid2Data[i].data.aka068=(response.data.queryList_zl[i])[4];
		grid2Data[i].data.akc226=(response.data.queryList_zl[i])[5];
		grid2Data[i].data.aae019=(response.data.queryList_zl[i])[6];
		grid2Data[i].data.aka069=(response.data.queryList_zl[i])[7];
		grid2Data[i].data.akc228=(response.data.queryList_zl[i])[8];
		grid2Data[i].data.aac001=(response.data.queryList_zl[i])[9];
		grid2Data[i].data.aaz107=(response.data.queryList_zl[i])[10];
		grid2Data[i].data.aaz216=(response.data.queryList_zl[i])[11];
		grid2Data[i].data.aaz217=(response.data.queryList_zl[i])[12];
		grid2Data[i].data.aaz213=(response.data.queryList_zl[i])[13];
		grid2Data[i].data.aaz210=(response.data.queryList_zl[i])[14];
		grid2Data[i].data.kbje=(response.data.queryList_zl[i])[6] - (response.data.queryList_zl[i])[8];
	}
	grid2Store.removeAll();
	grid2Store.add(grid2Data);
}

function doAudit(){
  	var store = odin.ext.getCmp('gridkc11').store;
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
  		document.all.flag.value = "1";
	  	odin.getGridJsonData("gridkc11");
		odin.submit(document.FpAcquisitionVerifyForm,null,null); 
	}
}

function unAudit(){
  	var store = odin.ext.getCmp('gridkc11').store;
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
  		document.all.flag.value = "2";
	  	odin.getGridJsonData("gridkc11"); 	 
		odin.submit(document.FpAcquisitionVerifyForm,null,null); 
	}
}

