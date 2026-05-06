var canSave = false;

function create(){
	var aae002 = document.all.aae002.value;
	if(aae002 == null || aae002 == ""){
		alert("请输入业务期");
		return false;
	}
	checkAbe7(aae002,checkAbe7Success,checkAbe7Fail);
}

function checkAbe7Success(response){
	if(response.data){
		alert("该业务期的数据已经生成了，不需要再生成");
	}else{
		var aae002 = document.all.aae002.value;
		createAbe7Info(aae002,createAbe7InfoSuccess,createAbe7InfoFail);
	}
}
function createAbe7InfoSuccess(response){
	alert("生成结算数据成功");
}
function createAbe7InfoFail(response){
	odin.showErrorMessage();
}

function checkAbe7Fail(response){
	odin.showErrorMessage();
}

function query(){
	var aae002 = document.all.aae002.value;
	if(aae002 == null || aae002 == ""){
		alert("请输入业务期");
		return false;
	}
	queryAbe7(aae002,queryAbe7Sucess,queryAbe7Fail);
}

function queryAbe7Sucess(response){
	var grid1Store = Ext.getCmp("grid1").store;
		var grid1Data=new Array(response.data.length);
		for(var i=0; i<response.data.length; i++){
			grid1Data[i]=new Ext.data.Record({});
			grid1Data[i].data.eab014 = response.data[i].eab014;
			grid1Data[i].data.aae002 = response.data[i].aae002;
			grid1Data[i].data.aab119 = response.data[i].aab119;
			grid1Data[i].data.aic020 = response.data[i].aic020;
			grid1Data[i].data.aae058 = response.data[i].aae058;
			grid1Data[i].data.aae024 = response.data[i].aae024;
			grid1Data[i].data.aae020 = response.data[i].aae020;
			grid1Data[i].data.tad002 = (response.data[i].aae058*0.005).toFixed(2);
			grid1Data[i].data.tad003 = (response.data[i].aae058*0.995).toFixed(2);
		}
		grid1Store.removeAll();
	  	grid1Store.add(grid1Data);
	  	canSave = true;
}

function queryAbe7Fail(response){
	odin.showErrorMessage(response);
}

function save(){
	if(canSave){
		var temp = 0;
		var grid=Ext.getCmp('grid1').store;
  	 	var data=grid.data;
 	    var count = data.length;
  	    for(var i=0;i<count;i++){
    	 	if(data.itemAt(i).get("eab014") != null && data.itemAt(i).get("eab014") == "5"){
     			temp = temp + 1;
     		}	
   	    }
   	    if(temp > 1){
   	    	alert("知青人员有多条数据");
   	    	return false;
   	    }
		
		
		odin.getGridJsonData("grid1");
		odin.submit(document.complementarymedicineForm,saveSuccess,saveFail);
	}
}

function saveSuccess(response){
	alert("保存成功！");	
	odin.confirm("是否打印补充医疗保险基金投保资金结算表",doOther,"提示");
}

function saveFail(response){
	odin.showErrorMessage(response);
}

function click(){
	var aae002 = document.all.aae002.value;
	if(aae002 == null || aae002 == ""){
		alert("请输入业务期");
		return false;
	}
	getEaa023(aae002,getEaa023Success,null);
}

function getEaa023Success(response){
	var eaa023 = response.data;
	var aae002 = document.all.aae002.value;
	odin.addGridRowData('grid1',{eab014:'5',aae002:aae002,aab119:'',aic020:eaa023,aae058:'',aae024:'',aae020:''});
}

function click1(){
	
}
function getRow(e){
	    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        document.all.rowId.value=row;
	}

function inprint(){
	var aae002 = document.all.aae002.value;
	if(aae002 == null || aae002 == ""){
		alert("请输入业务期");
		return false;
	}
	odin.confirm("是否打印补充医疗保险基金投保资金结算表",doOther,"提示");		
	
}	

 function doOther(btn)
 {
 	var aae002 = document.all.aae002.value;
    if(btn=="ok"){
    	odin.billPrint("JX03030110","","aae002 "+aae002,true);
    }
        odin.reset();
 }

