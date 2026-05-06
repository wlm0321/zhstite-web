function doSelect(record){
	document.all.aac001.value = record.aac001;
}
function query(){
	if(document.all.aac001.value==''){
		alert("无人员信息");
		return;
	}
	searchPersonInfo(document.all.aac001.value,checkPersonBatchInsureSuccess,null);
}

function checkPersonBatchInsureSuccess(response){
	 	var gridStore=Ext.getCmp("grid").store;
  		var gridData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			gridData[i] = new Ext.data.Record({});
  			gridData[i].data.eaz035 = response.data[i][0];
  			gridData[i].data.aac001 = response.data[i][1];
  			gridData[i].data.aae140 = response.data[i][2];
  			gridData[i].data.aae003 = response.data[i][3];
  			gridData[i].data.aae022 = response.data[i][6];
  			gridData[i].data.aae026 = response.data[i][7];
  			gridData[i].data.aae024 = response.data[i][8];
  			
  		}  		
  		gridStore.removeAll();
  		gridStore.add(gridData); 	 	
}
function doReset(){
    odin.reset();
}
function save(){
	var gridItemStore=Ext.getCmp("grid").store;
	var saveData=new Array();
	var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('check')){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
					}
			j++;
		 }		 
	}
	var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   		document.all.saveData.value=store;
    	if(store=="[]"){
    		alert("请选择要保存的项目");
    		return;
    } 
	odin.submit(document.YaolaotuifeiForm, saveSucc, null);		
}
function saveSucc(response){
	alert('保存成功');	
    odin.reset();
}
function clear(){}
function compute(){}

function checkBankFail(response){
	odin.showErrorMessage(response);
}

