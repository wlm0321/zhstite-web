var fileNameSim = "";
var sheetNameSim = "";
var querySQLSim = "";
var isChangeName = "0";
var isGetInfo = "0";

function queryPerson(response) {
	document.all.aac001.value = response.aac001;
}


function getInfo() {
	var aac001 = document.all.aac001.value;
	var ptt001 = document.all.ptt001.value;
	getPersonTransInfo(aac001,ptt001,getPersonTransInfoSucc,null);
}

function getPersonTransInfoSucc(response) {
	isGetInfo = "1";
	var aac001 = document.all.aac001.value;
	var ptt001 = document.all.ptt001.value;
	if(response.data.ic03List.length > 0) {
		if(ptt001 == "T01021") {
			var gridStore = Ext.getCmp("grid").store;
			var gridData = new Array(response.data.ic03List.length);
			for(var i = 0; i < response.data.ic03List.length; i++){
				gridData[i] = new Ext.data.Record({});
				gridData[i].data.check = false;
				gridData[i].data.aaz308 = response.data.ic03List[i].aaz308;
				gridData[i].data.aac076 = response.data.ic03List[i].aac076;
				gridData[i].data.aac077 = response.data.ic03List[i].aac077;
				gridData[i].data.aac078 = response.data.ic03List[i].aac078;
				gridData[i].data.aac079 = response.data.ic03List[i].aac079;
				gridData[i].data.aac080 = response.data.ic03List[i].aac080;
				gridData[i].data.eac073 = response.data.ic03List[i].eac073;
				gridData[i].data.aae033 = response.data.ic03List[i].aae033;
				gridData[i].data.aae035 = response.data.ic03List[i].aae035;
				gridData[i].data.aae036 = odin.Ajax.formatDate(response.data.ic03List[i].aae036);
				gridData[i].data.aae160 = response.data.ic03List[i].aae160;
				gridData[i].data.aae200 = response.data.ic03List[i].aae200;
				gridData[i].data.aae201 = response.data.ic03List[i].aae201;
				gridData[i].data.aic099 = response.data.ic03List[i].aic099;
				gridData[i].data.aic100 = response.data.ic03List[i].aic100;
				gridData[i].data.aic102 = response.data.ic03List[i].aic102;
				gridData[i].data.aae011 = response.data.ic03List[i].aae011;
			}
			gridStore.removeAll();
			gridStore.add(gridData);
		}
	}
	if(response.data.ac64List.length > 0) {
		var gridStore = Ext.getCmp("grid1").store;
		var gridData = new Array(response.data.ac64List.length);
		for(var i = 0; i < response.data.ac64List.length; i++){
			gridData[i] = new Ext.data.Record({});
			gridData[i].data.check = false;
			gridData[i].data.aaz308 = response.data.ac64List[i].aaz308;
			gridData[i].data.eab026 = response.data.ac64List[i].eab026;
			gridData[i].data.aae135 = response.data.ac64List[i].aae135;
			gridData[i].data.aac003 = response.data.ac64List[i].aac003;
			gridData[i].data.eac001 = response.data.ac64List[i].eac001;
			gridData[i].data.aae044 = response.data.ac64List[i].aae044;
			gridData[i].data.aae036 = odin.Ajax.formatDate(response.data.ac64List[i].aae036);
		}
		gridStore.removeAll();
		gridStore.add(gridData);
	}
	
	if(response.data.dtoList.length > 0) {//转入办结反馈
		var gridStore = Ext.getCmp("grid2").store;
		var gridData = new Array(response.data.dtoList.length);
		for(var i = 0; i < response.data.dtoList.length; i++){
			gridData[i] = new Ext.data.Record({});
			gridData[i].data.check = false;
			gridData[i].data.aaz308 = response.data.dtoList[i].aaz308;
			gridData[i].data.aae135 = response.data.dtoList[i].aae135;
			gridData[i].data.aac003 = response.data.dtoList[i].aac003;
			gridData[i].data.eac001 = response.data.dtoList[i].eac001;
			gridData[i].data.aae036 = response.data.dtoList[i].aae036;
			gridData[i].data.aae011 = response.data.dtoList[i].aae011;
		}
		gridStore.removeAll();
		gridStore.add(gridData);
	}
	
}

function createData() {
	if(isGetInfo=="0") {
		alert("请先查询数据");
		return false;
	}
	var dto={};
	var grid = Ext.getCmp('grid');
	var response = grid.getSelectionModel().getSelections()[0];
	
	var grid1 = Ext.getCmp('grid1');
	var response1 = grid1.getSelectionModel().getSelections()[0];
	
	var grid2 = Ext.getCmp('grid2');
	var response2 = grid2.getSelectionModel().getSelections()[0];
	
	if(grid.store.getCount()==0 && grid1.store.getCount()==0 && grid2.store.getCount()==0 ) {
		alert("请选择转出数据");
	} else {
		if(grid.store.getCount()!=0) {
			dto.aaz308 = response.data.aaz308;
			document.all.aaz308.value = response.data.aaz308;
			dto.aac001 = document.all.aac001.value;
			dto.ptt001 = document.all.ptt001.value;
			createTransferData(dto,createTransferDataSucc,null);
		} else if(grid1.store.getCount()!=0) {
			dto.aaz308 = response1.data.aaz308;
			document.all.aaz308.value = response1.data.aaz308;
			dto.aac001 = document.all.aac001.value;
			dto.ptt001 = document.all.ptt001.value;
			createTransferData(dto,createTransferDataSucc,null);
		} else if(grid2.store.getCount()!=0) {
			dto.aaz308 = response2.data.aaz308;
			document.all.aaz308.value = response2.data.aaz308;
			dto.aac001 = document.all.aac001.value;
			dto.ptt001 = document.all.ptt001.value;
			createTransferData(dto,createTransferDataSucc,null);
		}
	}
}

function createTransferDataSucc(response) {
	document.all.fileName.value = response.data.fileName;
	document.all.ptt105.value = response.data.ptt105;
	
	var gridStore = Ext.getCmp("dataGrid").store;
	var gridData = new Array(response.data.ic03List.length);
	gridData[0] = new Ext.data.Record({});
	gridData[0].data.ptt105 = response.data.ptt105;
	gridStore.removeAll();
	gridStore.add(gridData);	
	
	alert("已成功生成数据，可以导出");
}

function exportFile() {
	var aaz308 = document.all.aaz308.value;
	var fileName = document.all.fileName.value;
	if(fileName==null || fileName=="") {
		alert("请先生成数据!");
		return false;
	}
	var fileName = document.all.fileName.value;
	fileNameSim = fileName;
	sheetNameSim = fileName;
	querySQLSim = "select ptt105 from ptt3 where aae074="+aaz308+" and eac250='1'";
	odin.showWindowWithSrc('simpleTextExpWin',contextPath+'/sys/text/simpleExpTextWindowNew.jsp');
}





