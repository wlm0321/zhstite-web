
var printId;
var reportName;
var waterMarkName;

function checkPersonInfo(record){
  	getPrintItemByAac001(record.aac001,succ,null);	
  	waterMarkName = record.aac003;	 		
}

function succ(response){

	var gridresultStore = Ext.getCmp('list3').store;
    gridresultStore.removeAll();  
    var results = response.data;
  	var gridresultData = new Array(results.length); 	
	for (var index in results){
		gridresultData[index] = new Ext.data.Record(results[index]);
	}
	// 加载数据
  	gridresultStore.add(gridresultData); 
}



function print (){
	// 选中才可以打印报表
	var store = Ext.getCmp('list3').store;
	var canprint;
	for(var q=0; q < store.data.length; q++){
      var check = Ext.getCmp("list3").store.data.itemAt(q).get("check");
      canprint = canprint || check;
    } 
	if(canprint){
		getReportData(printId,getReportDataSuccess,null);
	}else {
	   alert("请选择需要打印的人员！");
	   return ;	
	}
}


function getReportDataSuccess (response){

	reportAgain(waterMarkName,reportName,response.data);
}



// 单选，获取打印ID
function checkJBclick(rowIndex,colIndex,dataIndex,grid){
	var check = Ext.getCmp("list3").store.data.itemAt(rowIndex).get("check");
	var store = Ext.getCmp('list3').store;
	if(check){       
	   for(var q=0; q < store.data.length; q++){
          Ext.getCmp("list3").store.data.itemAt(q).set("check",false); 
       } 
       Ext.getCmp("list3").store.data.itemAt(rowIndex).set("check",true);    
       printId = Ext.getCmp("list3").store.data.itemAt(rowIndex).get("icn200");    
       reportName = Ext.getCmp("list3").store.data.itemAt(rowIndex).get("icn210");  
	}	
}



