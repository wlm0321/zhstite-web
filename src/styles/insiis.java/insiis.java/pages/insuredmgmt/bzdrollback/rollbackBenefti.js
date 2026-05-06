

function doSelect(response){
	document.all.aac001.value = response.aac001;
	getDy0011Base(response.aac001,getDy0011BaseSucc,fail);
}


 
function getDy0011BaseSucc(response){
	var rollbackStore = Ext.getCmp("grid1").store;
   	var rs = new Array(response.data.bases.length);
 	for(i=0; i<response.data.bases.length; i++){
   		rs[i] = new Ext.data.Record(response.data.bases[i]);
   	}
	rollbackStore.removeAll();
 	rollbackStore.add(rs);	
}

// 请求失败 
function fail(response){
	odin.showErrorMessage(response);
}

function doReset(){
	odin.reset();
}


// 保存        
function save(){
	odin.submit(document.RollbackBenefitFormId, saveSucc, fail);
}

function saveSucc(){
	odin.alert("执行回退成功！");
	doReset();
}





