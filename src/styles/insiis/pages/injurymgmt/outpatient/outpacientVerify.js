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

//function query(){
//	var qemDTO = {};
//	qemDTO.aaz107 = document.all.aaz107.value;
//	qemDTO.aac001 = document.all.aac001.value;
//	qemDTO.ake010bg = document.all.ake010bg.value;
//	qemDTO.ake010ed = document.all.ake010ed.value;
//	qemDTO.aka130 = document.all.aka130.value;
//	qemDTO.akc021 = document.all.akc021.value;
//	if (radio[0].checked){
//		qemDTO.flag = 0;
//	}
//	if (radio[1].checked){
//		qemDTO.flag = 1;
//	}
//	if (radio[2].checked){
//		qemDTO.flag = 2;
//	}
//	applyQuery(qemDTO,queryExpMasterSuccess,null);
//}

function query(){
	if(document.all.ake010bg.value =="" ||document.all.ake010bg.value ==null){
		odin.alert("数据量太大,请输入开始日期！");
		return false;
	}
	if(document.all.ake010ed.value =="" ||document.all.ake010ed.value ==null){
		odin.alert("数据量太大,请输入结算日期！");
		return false;
	}
	if(document.all.aaz107.value =="" || document.all.aaz107.value ==null){
		odin.alert("数据量太大,请输入定点医疗机构！");
		return false;
	}
	var querySQL="select d.eac001,d.aac003, a.aae283 ,a.akc021,c.ekc005,a.akc253,a.akc264, a.aaz217,a.ake010,a.akb081,a.eke060,a.elc007,a.akb067,b.aae044,a.aaz216,a.aaz107,a.eae020 from Kc25 a, Kb01 b,Kc29 c ,Ac01 d where a.aka077='0' and b.aaz107 = a.aaz107 and  a.aaz217 =c.aaz217 and d.aac001=a.aac001 and a.aka030='2' and a.aae140='30' and c.aka078='1' and a.akc021='60' ";
	querySQL=querySQL+" and a.ake010 >= " + document.all.ake010bg.value.toString().replace(/(-)/g,"");	
	querySQL=querySQL+" and a.ake010 <= " + document.all.ake010ed.value.toString().replace(/(-)/g,"");	
	querySQL=querySQL+" and a.aaz107="+document.all.aaz107.value;
	if(document.all.aac001.value){
		querySQL=querySQL+" and a.aac001="+document.all.aac001.value;
	}
	if(document.all.aka130.value){
		querySQL=querySQL+" and a.aka130='"+document.all.aka130.value+"'";
	}
//	if(document.all.akc021.value == "1"){
//		querySQL=querySQL+" and a.akc021 in ('60')";	
//	}
//	if(document.all.akc021.value == "2"){
//		querySQL=querySQL+" and a.akc021 not in ('31','34','35')";	
//	}
	/*if(radio[0].checked){
		querySQL=querySQL+" and (a.eae020 = '25' or a.eae020 = '26')";	
	}
	if(radio[1].checked){
		querySQL=querySQL+" and a.eae020 = '20'";	
	} */
	odin.loadPageGridWithQueryParams("gridKc24",{querySQL:querySQL,sqlType:"SQL"});
}

function queryExpMasterSuccess(response){
	Ext.getCmp("gridKc24").store.removeAll();
	 
	var grid1Store=Ext.getCmp("gridKc24").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.eac001=(response.data[i])[0];
		grid1Data[i].data.aac003=(response.data[i])[1];
		grid1Data[i].data.akc021=(response.data[i])[2];
		grid1Data[i].data.aae044=(response.data[i])[12];
		grid1Data[i].data.aaz217=(response.data[i])[3];
		grid1Data[i].data.ekc005=(response.data[i])[4];
		grid1Data[i].data.ake010=(response.data[i])[5];
		grid1Data[i].data.akb081=(response.data[i])[6];
		grid1Data[i].data.eke060=(response.data[i])[7];
		grid1Data[i].data.ake051=(response.data[i])[8];
		grid1Data[i].data.elc007=(response.data[i])[9];
		grid1Data[i].data.ake034=(response.data[i])[10];
		grid1Data[i].data.akb067=(response.data[i])[11];
		grid1Data[i].data.aaz216 = (response.data[i])[13];
		grid1Data[i].data.aaz107 = (response.data[i])[14];
		grid1Data[i].data.eae020 = (response.data[i])[15];
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
}

function doDbClick(grid,rowIndex,event){
	 	 
	 	return;
	var ds=grid.store.data;
	document.all.aaz216.value = ds.itemAt(rowIndex).get("aaz216");
	document.all.ake010.value = ds.itemAt(rowIndex).get("ake010");
	document.all.eae020.value = ds.itemAt(rowIndex).get("eae020");
	var qemDTO = {};
	qemDTO.aaz216 = document.all.aaz216.value;
	queryItem(qemDTO,itemQuerySuccess,null);
}


function save(){
	odin.getGridJsonData("grid2"); 	
	odin.getGridJsonData("grid3"); 	
	odin.submit(document.MedDetListForm,saveSuccess,null);
}

function saveSuccess(){
	odin.alert("扣款成功！");
	Ext.getCmp("grid2").store.removeAll();
	Ext.getCmp("grid3").store.removeAll();
}
function choosebox1(){
	var qemDTO = {};
	qemDTO.aaz216 = document.all.aaz216.value;
	if(chk1.checked){
		qemDTO.eke010 = "1";
	}else{
		qemDTO.eke010 = "0";
	}
	queryItem(qemDTO,itemQuerySuccess,null);  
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
	if(obj.value<document.all.ake010bg.value){
		odin.alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}


 function   dorowClick(grid,rowIndex,event){
 	
 	 var data = grid.store.data;
 
 		var aae283 = data.itemAt(rowIndex).get('aae283');
 		var aaz216 = data.itemAt(rowIndex).get('aaz216');
 		
 		document.all.eae020.value = data.itemAt(rowIndex).get('eae020');
 		var qemDTO=  {};
 		qemDTO.aae283=aae283;
 		qemDTO.aaz216=aaz216;
 	

 		queryFund(qemDTO,queryFundSuccess,null);  
 	
 }
	 function queryFundSuccess(response){
	 		Ext.getCmp("grid2").store.removeAll();
	 		var grid1Store=Ext.getCmp("grid2").store;
		var grid1Data = new Array(response.data.length);
		
	 
		for(var i=0;i<response.data.length;i++){	
		 
			grid1Data[i]=new Ext.data.Record({}); 
			grid1Data[i].data.aaz215=(response.data[i])[0];
			grid1Data[i].data.eka014=(response.data[i])[1];
			grid1Data[i].data.aae019=(response.data[i])[2];
			grid1Data[i].data.ake010=(response.data[i])[3];
			grid1Data[i].data.aaz308=(response.data[i])[4];
			grid1Data[i].data.aaz107=(response.data[i])[5];
			grid1Data[i].data.aaz217=(response.data[i])[6];
			grid1Data[i].data.aaz216=(response.data[i])[7];
			grid1Data[i].data.aae283=(response.data[i])[8];	
			grid1Data[i].data.akc265=(response.data[i])[9];
			grid1Data[i].data.akc269=(response.data[i])[10];
			grid1Data[i].data.akb020=(response.data[i])[11];
		
				 
	 }
	 	grid1Store.removeAll();
	   grid1Store.add(grid1Data);
}
 
 function opsenToDetail(aaz216,params,record){
	var aaz216=record.data.aaz216;
	var aae283=record.data.aae283;
	var eae020=record.data.eae020;
	
  
	 

	return "<a href='javascript:showDetail("+aaz216+"," +aae283+"," +eae020+")'>费用明细</a>";
	
	}
 function showDetail(aaz216 ,aae283,eae020){
 	var rs=window.showModalDialog(contextPath+"/pages/injurymgmt/inhospital/outpacientList.jsp?aaz216="+aaz216+"&aae283="+aae283+"&eae020="+eae020,null,"help:no;status:no;dialogWidth:62;dialogHeight:33");
    if(rs){
  var dto ={};
      dto.aaz216=rs.aaz216;
      dto.aae283=rs.aae283;   
       dto.eae020=rs.eae020; 
      document.all.aaz216.value=dto.aaz216;
      document.all.aae283.value= dto.aae283;
      document.all.eae020.value=dto.eae020;
      
//      var dto1 ={};
//     
//	dto1.aaz216= document.all.aaz216.value;
//    dto1.aae283= document.all.aae283.value;
//	 queryFund(dto1,queryFundSuccess,null);  
 		 changeFund(dto,succ,null);
		} 
	}
	function succ(response){
	   var dto ={};
	   dto.aaz216= document.all.aaz216.value;
       dto.aae283= document.all.aae283.value;
	 queryFund(dto,queryFundSuccess,null);  
	}
function savefund(e){
	  var grid = e.grid;
	    var record = e.record;
	    var field = e.field;
	    var originalValue = e.originalValue;
	    var value = e.value;
	    row = e.row;
	    var column = e.column;
	    var rowData=grid.store.getAt(row);
	    if(rowData.get('akc265')<='0'){
	 	odin.alert("请输入正确金额");
	 	return;
	 }
	 document.all.rownum.value=row;
	     if(rowData.get('akc265')>rowData.get('aae019')){
	 	odin.alert("扣除金额不能大于可报金额");
	 	return;
	 }
	    var aaz308 = rowData.get('aaz308');//人员医疗费用复核扣款事件ID
 	  	var aka075 = rowData.get('aka075');//扣款类型
 	  	var aaz107 = rowData.get('aaz107');//
 	  	var aaz217 = rowData.get('aaz217');//
 	  	var aaz216 = rowData.get('aaz216');//结算次序号
 	  	var aae283 = rowData.get('aae283');//就诊结算日期
 	  		
 	  	var eae020 = document.all.eae020.value;//医保小险种类型
 	  
 	  	var ake010 = rowData.get('ake010');//
 	  	var aaz215 = rowData.get('aaz215');//序号
 	  	var eka014 = rowData.get('eka014');//基金类别
 	  	var aae019 = rowData.get('aae019');
 	  	var akc265 = rowData.get('akc265');//扣款原因
 	  	var akc269 = document.all.akc269.value; //扣款金额
                 	
 		var qemDTO=  {};
  
 	 	qemDTO.aaz308 = aaz308;// 
 	   	qemDTO.aka075 = aka075;//扣款类型
 	  	qemDTO.aaz107 = aaz107;//
 	  	qemDTO.aaz217 = aaz217;//
 	  	qemDTO.aaz216 = aaz216 ;//结算次序号
 	  	qemDTO.aae283 = aae283 ;//就诊结算日期
 	  	qemDTO.eae020 = eae020 ;//医保小险种类型
 	  	qemDTO.ake010 = ake010 ;//
 	  	qemDTO.aaz215 = aaz215;//序号
 	  	qemDTO.eka014 = eka014;//基金类别
 	  	qemDTO.aae019 = aae019 ;
 	  	qemDTO.akc265 = akc265;//扣款原因
 	  	qemDTO.akc269 = akc269; //扣款金额
 	    deductFundSave(qemDTO,success,null);
	
}	
function success(response){
      var grid2Store=Ext.getCmp("grid2").store;
 	    grid2Store.data.itemAt(document.all.rownum.value).set('aaz308',response.data.aaz308);
 	odin.alert("修改成功");
}
 function doselect(record,index){
  
    document.all.akc269.value=record.get('key');
 }

