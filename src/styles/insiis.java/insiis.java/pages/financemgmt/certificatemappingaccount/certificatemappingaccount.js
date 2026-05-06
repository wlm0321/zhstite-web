function clear(){
	odin.reset();
}

function getQuery(){
	var aaa121 = document.all.aaa121.value;
	query(aaa121,querySuccess,null);
}



function querySuccess(response){
	var ad21Store = Ext.getCmp("ad21list").store;
		if (response.data != null && response.data !='') {
			var ad21Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad21Data[i] = new Ext.data.Record({});
				ad21Data[i].data.ead171 = response.data[i].ead171;
				ad21Data[i].data.aaa121 = response.data[i].aaa121;
				ad21Data[i].data.ead014 = response.data[i].ead014;
				ad21Data[i].data.ead172 = response.data[i].ead172;	
			}
			ad21Store.removeAll();
			ad21Store.add(ad21Data);
		}else{
			ad21Store.removeAll();		
		}
}

function doRowDClick(grid,rowIndex,event){ 	
	var ead171 =grid.store.getAt(rowIndex).get('ead171');
	load(ead171,loadSuccess,null);

}

function loadSuccess(response){
	odin.setSelectValue('ead172',response.data.ead172);
	odin.setSelectValue('ead014',response.data.ead014);
	odin.setSelectValue('aaa121',response.data.aaa121);
	document.all.ead171.value = response.data.ead171;
}

function save(){
	var ead171 = document.all.ead171.value;
	if(ead171==null || ead171==''){
		document.all.ead171.value = 0;
	}
	odin.submit(document.certificateMappingAccountForm,doSuccess,null);
}

function doSuccess(rm){
  		odin.alert("保存成功");
  		getQuery();
		document.all.ead171.value = '';
		
  	}

