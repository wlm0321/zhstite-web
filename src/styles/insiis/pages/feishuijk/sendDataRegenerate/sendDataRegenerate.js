function getPerInfo(response){
	document.all.aae135.value = response.aae135;
	query();
}

function query(){
	var aae135 = document.all.aae135.value;
	if(aae135 == null || aae135 == ""){
		alert("请输入身份证号码");
		return;
	}
	getADF2ListByAAE135(aae135,callSuccessFunc,null);
}

function callSuccessFunc(response){
	var gridStore = Ext.getCmp("grid").store;
	var gridData = new Array(response.data.length);
	for(var i = 0; i < response.data.length; i++){
		gridData[i] = new Ext.data.Record({});
		gridData[i].data.check = false;
		gridData[i].data.ezd001 = response.data[i].ezd001;
		gridData[i].data.eac001 = response.data[i].eac001;
		gridData[i].data.aac003 = response.data[i].aac003;
		gridData[i].data.ezd004 = response.data[i].ezd004;
		gridData[i].data.ezd003 = response.data[i].ezd003;	
	}
	gridStore.removeAll();
  	gridStore.add(gridData);
}

function save(){
	var addStore = Ext.getCmp('grid').store;	
	var ezd001String = "";
	for(var i = 0; i < addStore.data.length;i++){
		var check = addStore.data.itemAt(i).get('check');
		if(check == true){
			ezd001String = addStore.data.itemAt(i).get('ezd001') + "," + ezd001String
		}	
	}	
	if(ezd001String.length == 0){
		alert("请至少选择一条记录");
		return;
	}
	ezd001String = ezd001String.substring(0,ezd001String.length-1);
	saveAction(ezd001String,saveActionSuccessFunc,null);
} 

function saveActionSuccessFunc(response){
	alert("保存成功！");
	odin.reset();
}



