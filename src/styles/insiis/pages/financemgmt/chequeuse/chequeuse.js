function clear(){
	odin.reset();
}

function getQuery(){
	var aaa121 = document.all.aaa121.value;
	query(aaa121,querySuccess,null);
}



function querySuccess(response){
	var ad20Store = Ext.getCmp("ad20list").store;
		if (response.data != null && response.data !='') {
			var ad20Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad20Data[i] = new Ext.data.Record({});
				ad20Data[i].data.ead133 = response.data[i].ead133;
				ad20Data[i].data.aaa121 = response.data[i].aaa121;
				ad20Data[i].data.eaz056 = response.data[i].eaz056;
				ad20Data[i].data.aae100 = response.data[i].aae100;	
			}
			ad20Store.removeAll();
			ad20Store.add(ad20Data);
		}else{
			ad20Store.removeAll();		
		}
}

function doRowDClick(grid,rowIndex,event){ 	
	var ead133 =grid.store.getAt(rowIndex).get('ead133');
	load(ead133,loadSuccess,null);

}

function loadSuccess(response){
	odin.setSelectValue('aae100',response.data.aae100);
	odin.setSelectValue('aaa121',response.data.aaa121);
	document.all.ead133.value = response.data.ead133;
	document.all.eaz056.value = response.data.eaz056;
}

function getSave(){
	var ead133 = document.all.ead133.value;
	var aaa121 = document.all.aaa121.value;
	var eaz056 = document.all.eaz056.value;
	var aae100 = document.all.aae100.value;
	if(ead133==null || ead133==''){
		document.all.ead133.value = 0;
	}
	if(aaa121 ==null || aaa121==''){
		odin.alert('业务类型不能为空');
		return false;
	}
	if(eaz056 ==null || eaz056==''){
		odin.alert('支票用途不能为空');
		return false;
	}
	if(aae100 ==null || aae100==''){
		odin.alert('有效标志不能为空');
		return false;
	}
	odin.submit(document.chequeUseForm,doSuccess,null);
}

function doSuccess(rm){
  		odin.alert("保存成功");
  		getQuery();
		document.all.ead133.value = '';
		
  	}


