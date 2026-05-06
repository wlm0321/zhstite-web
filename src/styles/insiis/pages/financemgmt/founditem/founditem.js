function clear(){
	odin.reset();
}

function getQuery(){
	var aaa007 = document.all.aaa007.value;
	query(aaa007,querySuccess,null)
}


function querySuccess(response){
	var aa16Store = Ext.getCmp("aa16list").store;
		if (response.data != null && response.data !='') {
			var aa16Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				aa16Data[i] = new Ext.data.Record({});
				aa16Data[i].data.aaa157 = response.data[i].aaa157;
				aa16Data[i].data.aaa007 = response.data[i].aaa007;
				aa16Data[i].data.aad006 = response.data[i].aad006;	
			}
			aa16Store.removeAll();
			aa16Store.add(aa16Data);
		}else{
			aa16Store.removeAll();		
		}
}


function doRowDClick(grid,rowIndex,event){ 	
	var aaa157=grid.store.getAt(rowIndex).get('aaa157');
	document.all.flag.value = 1;
	load(aaa157,loadSuccess,null);

}

function loadSuccess(response){
	odin.setSelectValue('aaa007',response.data.aaa007);
	document.all.aaa157.value = response.data.aaa157;
	document.all.aad006.value = response.data.aad006;
}

function getSave(){
	var aaa157 = document.all.aaa157.value;
	var aad006 = document.all.aad006.value;
	if(aaa157==null || aaa157==''){
		odin.alert('基金款项代码不能为空');
		return false;
	}
	
	if(aad006==null || aad006==''){
		odin.alert('基金款项名称不能为空');
		return false;
	}
	odin.submit(document.foundItemForm,doSuccess,null);
}

function doSuccess(rm){
  		odin.alert("保存成功");
  		getQuery();
		document.all.flag.value = 0;
		document.all.aad006.value = '';
		
  	}

