function clear(){
	odin.reset();
}

function changed(){
	var aae140 = document.all.aae140.value;
	odin.loadDataForSelectStore('aaa007','AAA007',aae140,null);
}

function getQuery(){
	query(querySuccess,null)
}

function querySuccess(response){
	var aa15Store = Ext.getCmp("aa15list").store;
		if (response.data != null && response.data !='') {
			var aa15Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				aa15Data[i] = new Ext.data.Record({});
				aa15Data[i].data.aaz072 = response.data[i].aaz072;
				aa15Data[i].data.aaa007 = response.data[i].aaa007;
				aa15Data[i].data.aae140 = response.data[i].aae140;
				aa15Data[i].data.aaa027 = response.data[i].aaa027;
				aa15Data[i].data.aae100 = response.data[i].aae100;		
			}
			aa15Store.removeAll();
			aa15Store.add(aa15Data);
		}else{
			aa15Store.removeAll();		
		}
}

function doRowDClick(grid,rowIndex,event){ 	
	var aaz072=grid.store.getAt(rowIndex).get('aaz072');
	load(aaz072,loadSuccess,null);
	

}

function loadSuccess(response){
	var aae140 = document.all.aae140.value;
	odin.setSelectValue('aae140',response.data.aae140);
	odin.setSelectValue('aae100',response.data.aae100);
	changed();
	odin.setSelectValue('aaa007',response.data.aaa007);
	document.all.aaz072.value = response.data.aaz072;
	document.all.aaa027.value = response.data.aaa027;
}

function getSave(){
	var aaz072 = document.all.aaz072.value;
	var aae140 = document.all.aae140.value;
	var aaa007 = document.all.aaa007.value;
	var aae100 = document.all.aae100.value;
	if(aaz072==null || aaz072==''){
		document.all.aaz072.value = 0;
	}
	if(aae140==null || aae140==''){
		odin.alert('险种类型不能为空');
		return false;
	}
	if(aaa007==null || aaa007==''){
		odin.alert('基金类别不能为空');
		return false;
	}
	if(aae100==null || aae100==''){
		odin.alert('有效标记不能为空');
		return false;
	}
	odin.submit(document.insurMappingFoundForm,doSuccess,null);
}

function doSuccess(rm){
  		odin.alert("保存成功");
  		getQuery();
		document.all.aaz072.value = null;
  	}


