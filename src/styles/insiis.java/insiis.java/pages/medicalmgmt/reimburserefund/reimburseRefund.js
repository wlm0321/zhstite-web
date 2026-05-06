function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
	if(rs){
		document.all.aae044.value=rs.aae044;
		document.all.aaz107.value=rs.aaz107;
	}	
}

function checkRetrieAdminAudit(response){
	

	
	
	document.all.aac001.value = response.aac001;
	Ext.getCmp("kc24List").store.removeAll();
	document.all.aaz216.value="";
	document.all.ake010_str.value="";
	document.all.ake010_end.value="";
	odin.ext.getCmp('kc24List').store.removeAll();
	
	
	var qemDTO = {};
	qemDTO.aka130 = document.all.aka130.value;
	//qemDTO.aaz216 = document.all.aaz2161.value;
	
	qemDTO.aac001 = document.all.aac001.value;
	qemDTO.ake010_str = document.all.ake010_str.value;
	qemDTO.ake010_end = document.all.ake010_end.value;
	if(document.all.aac001.value=="" ||document.all.aac001.value==null){
		alert("请先读卡，输入报销退费人员！");
		odin.reset();
		return true;
	}
// queryExpMaster(qemDTO,doQuerySuccess,null);
}

function query(){
	odin.ext.getCmp('kc24List').store.removeAll();
	var qemDTO = {};
	qemDTO.aka130 = document.all.aka130.value;
	//qemDTO.aaz216 = document.all.aaz2161.value;
	
	qemDTO.aac001 = document.all.aac001.value;
	qemDTO.ake010_str = document.all.ake010_str.value;
	qemDTO.ake010_end = document.all.ake010_end.value;
	if(document.all.aac001.value=="" ||document.all.aac001.value==null){
		alert("请先读卡，输入报销退费人员！");
		 
		return true;
	}
 queryExpMaster(qemDTO,doQuerySuccess,null);
	 
}

function doQuerySuccess(response){
	var grid1Store=Ext.getCmp("kc24List").store;
	var grid1Data=new Array(response.data.length);
	if(response.data.length == 0){
		alert("没找到人员信息！");
		odin.reset();
	}
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		// a.aaz216,a.aac001,b.aac003,b.eac001,a.aka130,c.aae044,a.aaz107,d.ekc005,a.aae030,a.aae031  ,a.akc264,a.eke060,a.akc253,a.akb081,a.elc007,a.eae020 ,a.aae283 ,a.aka077
		grid1Data[i].data.aaz216=(response.data[i])[0];
		grid1Data[i].data.aac001=(response.data[i])[1];
		grid1Data[i].data.aac003=(response.data[i])[2];
		grid1Data[i].data.eac001=(response.data[i])[3];
		grid1Data[i].data.aka130=(response.data[i])[4];
		grid1Data[i].data.aae044=(response.data[i])[5];
	 
		grid1Data[i].data.aaz107=(response.data[i])[6];
		grid1Data[i].data.ekc005=(response.data[i])[7];
		grid1Data[i].data.aae030=(response.data[i])[8];
		grid1Data[i].data.aae031=(response.data[i])[9];
		grid1Data[i].data.akc264=(response.data[i])[10];
		grid1Data[i].data.eke060=(response.data[i])[11];
		grid1Data[i].data.akc253=(response.data[i])[12];
	 
		grid1Data[i].data.akb081=(response.data[i])[13];
		grid1Data[i].data.elc007=(response.data[i])[14];
		grid1Data[i].data.eae020=(response.data[i])[15];
		 
		grid1Data[i].data.aae283=(response.data[i])[16];
		grid1Data[i].data.aka077=(response.data[i])[17];
		
		
		   
	       	grid1Data[i].data.akb067=(response.data[i])[18];
			 grid1Data[i].data.ake029=(response.data[i])[19];
			 grid1Data[i].data.sbzj=(response.data[i])[14]-(response.data[i])[19];
		 
  	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

	function doDbClick(grid,rowIndex,event){
		var ds=grid.store.data;
		var aaz216=ds.itemAt(rowIndex).get("aaz216");
		  
		queryItem(aaz216,itemQuerySuccess,null);     
	 
	}
	function itemQuerySuccess(response){
	
	//	sql_yp.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.eke022,a.aac001,a.aaz107, a.aaz216,a.aaz217,a.aaz213,a.aaz210,b.eke039, a.ake005,a.ake006,a.ake007 ,akb081 from Kc22 a,Ka02 b where a.ake001 = b.ake001 and a.ake003 = '1'");
		                     //医嘱明细序号                     药品剂量单位 标准价格  数量        金额   自付比例         合计自付金额                                        人员医疗费用明细ID 人员医疗费用单据ID 通用名 医疗机构目录ID 医疗机构目录名称 费用发生日期                                          药品
	 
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
		grid1Data[i].data.eke022=(response.data.queryList_yp[i])[8];
		grid1Data[i].data.aac001=(response.data.queryList_yp[i])[9];
		grid1Data[i].data.aaz107=(response.data.queryList_yp[i])[10];
		grid1Data[i].data.aaz216=(response.data.queryList_yp[i])[11];
		grid1Data[i].data.aaz217=(response.data.queryList_yp[i])[12];
		grid1Data[i].data.aaz213=(response.data.queryList_yp[i])[13];
		grid1Data[i].data.aaz210=(response.data.queryList_yp[i])[14];
		grid1Data[i].data.eke039=(response.data.queryList_yp[i])[15];
		grid1Data[i].data.ake005=(response.data.queryList_yp[i])[16];
		grid1Data[i].data.ake006= (response.data.queryList_yp[i])[17];
		grid1Data[i].data.ake007=(response.data.queryList_yp[i])[18];
		grid1Data[i].data.akb081=odin.round(grid1Data[i].data.aae019-grid1Data[i].data.eke022,2);
	
	}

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
		grid2Data[i].data.eke022=(response.data.queryList_zl[i])[8];
		grid2Data[i].data.aac001=(response.data.queryList_zl[i])[9];
		grid2Data[i].data.aaz107=(response.data.queryList_zl[i])[10];
		grid2Data[i].data.aaz216=(response.data.queryList_zl[i])[11];
		grid2Data[i].data.aaz217=(response.data.queryList_zl[i])[12];
		grid2Data[i].data.aaz213=(response.data.queryList_zl[i])[13];
		grid2Data[i].data.aaz210=(response.data.queryList_zl[i])[14];
		 
		grid2Data[i].data.eke039=(response.data.queryList_zl[i])[15];
		grid2Data[i].data.ake005=(response.data.queryList_zl[i])[16];
		grid2Data[i].data.ake006=(response.data.queryList_zl[i])[17];
		grid2Data[i].data.ake007=(response.data.queryList_zl[i])[18];
 		grid2Data[i].data.akb081=odin.round(grid2Data[i].data.aae019-grid2Data[i].data.eke022,2);

	}
 
		var obj ={}; 	 
		obj.grid1Data=grid1Data;	 
		obj.grid2Data=grid2Data;	 
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/reimburserefund/ApplyEspecially_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:30");
	
}
function doRefund(){
	var store = odin.ext.getCmp('kc24List').store;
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
		odin.getGridJsonData("kc24List");	
        odin.submit(document.ReimburseRefundForm,doRefundSuccess,null);
	   } 
}

function doRefundSuccess(response){
	odin.billPrint("JX1021021","","ezd001 "+response.data,true);//
	alert("退费成功！");
	var qemDTO = {};
	qemDTO.aka130 = document.all.aka130.value;
	//qemDTO.aaz216 = document.all.aaz2161.value;
	
	qemDTO.aac001 = document.all.aac001.value;
	qemDTO.ake010_str = document.all.ake010_str.value;
	qemDTO.ake010_end = document.all.ake010_end.value;
	if(document.all.aac001.value=="" ||document.all.aac001.value==null){
		alert("请先读卡，输入报销退费人员！");
		odin.reset();
		return true;
	}
 //queryExpMaster(qemDTO,doQuerySuccess,null);
	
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
	if(obj.value<document.all.ake010_str.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

