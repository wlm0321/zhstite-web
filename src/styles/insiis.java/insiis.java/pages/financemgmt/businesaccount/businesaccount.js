function clear(){
	odin.reset();
}

function max(){
	var ead017 = document.all.ead017.value;
	if(ead017>99){
		document.all.ead017.value=99;
		return false;
	}else{
		return true;
	}
}

function getQuery(){
	var aaa121 = document.all.aaa121.value;
	query(aaa121,querySuccess,null);
}

function querySuccess(response){
	var ad04Store = Ext.getCmp("ad04list").store;
		if (response.data != null && response.data !='') {
			var ad04Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad04Data[i] = new Ext.data.Record({});
				ad04Data[i].data.ead016 = response.data[i].ead016;
				ad04Data[i].data.aaa121 = response.data[i].aaa121;
				ad04Data[i].data.aae009 = response.data[i].aae009;
				ad04Data[i].data.ead014 = response.data[i].ead014;
				ad04Data[i].data.ead017 = response.data[i].ead017;
			}
			ad04Store.removeAll();
			ad04Store.add(ad04Data);
		}else{
			ad04Store.removeAll();		
		}
}

function doRowDClick(grid,rowIndex,event){ 	
	var ead016 = grid.store.getAt(rowIndex).get('ead016');
	load(ead016,loadSuccess,null);
}

function loadSuccess(response){
	document.all.ead016.value = response.data.ead016;
	odin.setSelectValue('aaa121',response.data.aaa121);
	odin.setSelectValue('ead014',response.data.ead014);
	document.all.ead017.value = response.data.ead017;
}

function getSave(){
	var ead016 = document.all.ead016.value;
	var aaa121 = document.all.aaa121.value;
	var ead014 = document.all.ead014.value;
	var ead017 = document.all.ead017.value;
	if (ead016 == null || ead016 == '') {
		document.all.ead016.value = 0;
	}
	if(aaa121==null || aaa121==''){
		odin.alert('业务类型不能为空');
		return false;
	}
	if(ead014==null || ead014==''){
		odin.alert('社保帐户不能为空');
		return false;
	}
	if(ead017==null || ead017==''){
		odin.alert('显示排序号不能为空');
		return false;
	}
	odin.submit(document.businesAccountForm,doSuccess,null);
}

function doSuccess(rm){
  		odin.alert("保存成功");
  		getQuery();
		document.all.ead016.value = null;
}


