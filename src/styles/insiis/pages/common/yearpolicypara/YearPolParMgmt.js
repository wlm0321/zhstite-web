//从Aa02获取年度政策参数信息
function getAa02(){
	var eaa022 = document.all.eaa022.value;
	getAa02Info(eaa022, getAa02Success, null);
}
function getAa02Success(response){
	var aa02Store = Ext.getCmp("aa02").store;
	var aa02Data=new Array(response.data.length);
	for(var i=0; i<response.data.length; i++){
		aa02Data[i]=new Ext.data.Record({});
		aa02Data[i].data.eaz072=response.data[i].eaz072;
		aa02Data[i].data.aaa027=response.data[i].aaa027;
		aa02Data[i].data.eaa021=response.data[i].eaa021;
		aa02Data[i].data.eaa022=response.data[i].eaa022;
		aa02Data[i].data.eaa023=response.data[i].eaa023;
	}
	aa02Store.removeAll();
  	aa02Store.add(aa02Data);
}

//双击显示
function doRowDClick(){ 		
	var grid=Ext.getCmp('aa02');
	var record=grid.getSelectionModel().getSelections()[0];
	var eaz072 = record.data.eaz072;
	var aaa027 = record.data.aaa027;
	var eaa021 = record.data.eaa021;
	var eaa022 = record.data.eaa022;
	var eaa023 = record.data.eaa023;
	document.all.eaz072.value = eaz072;
	document.all.aaa027.value = aaa027;
	document.all.eaa021.value = eaa021
	odin.setSelectValue("eaa022",eaa022);
	document.all.eaa023.value = eaa023;
}

//保存
function Save(){
	odin.submit(document.yppForm, SaveSuccess, null);
}

//保存成功
function SaveSuccess(){
	alert("保存成功!");
}

//清屏
function reset(){
	odin.reset();
}	
//新增
function add(){
	odin.reset();
	document.all.eaz072.value = "0";	
}

