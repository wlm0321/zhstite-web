

function queryGrid(){
	var aac147 = document.all.aac147.value;
	var aab301 = document.all.aab301.value;
	var aaf013 = document.all.eab009.value;
	var aaf030 = document.all.eab030.value;
	var bac150 = document.all.bac150.value;
	var bab107 = document.all.bab107.value;
	var sfcz = document.all.sfcz.value;
	getFinancingList(aac147,aab301,aaf013,aaf030,bac150,bab107,sfcz,succfun,null);
}

function succfun(response){
	var gridresultStore = Ext.getCmp('grid3').store;
    gridresultStore.removeAll();  
    var results = response.data;
  	var gridresultData = new Array(results.length); 	
	for (var index in results){
		gridresultData[index] = new Ext.data.Record(results[index]);
	}
	// 加载数据
  	gridresultStore.add(gridresultData); 
}



function expExcelData(){
	//odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
	expExcel("grid3");	
}

function billPrintData(){



}

function checkPersonInfo(response){
	document.all.aac147.value = response.aae135;
}


function getEab009(){
    var aab301 = document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
}


function getEab030(){
	var eab009 = document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

