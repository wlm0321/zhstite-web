function clear(){
	odin.reset();
}

function open(){
	var ead002 = document.all.ead002.value;
	window.showModalDialog(contextPath+"/pages/financemgmt/financeinterfacemaintenancedetail/financeinterfacemaintenancedetail.jsp?ead002="+ead002,null,"help:no;status:no;dialogWidth:60;dialogHeight:35");
}

function getQuery(){
	query(querySuccess,null)
}

function querySuccess(response){
	var ad01Store = Ext.getCmp("ad01list").store;
		if (response.data != null && response.data !='') {
			var ad01Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad01Data[i] = new Ext.data.Record({});
				ad01Data[i].data.ead002 = response.data[i].ead002;
				ad01Data[i].data.aaa121 = response.data[i].aaa121;
				ad01Data[i].data.ead003 = response.data[i].ead003;
				ad01Data[i].data.ead004 = response.data[i].ead004;
				ad01Data[i].data.ead005 = response.data[i].ead005;
				ad01Data[i].data.ead006 = response.data[i].ead006;	
				ad01Data[i].data.ead019 = response.data[i].ead019;
				ad01Data[i].data.aae100 = response.data[i].aae100;	
			}
			ad01Store.removeAll();
			ad01Store.add(ad01Data);
		}else{
			ad01Store.removeAll();		
		}
}

function doRowDClick(grid,rowIndex,event){ 	
	var ead002=grid.store.getAt(rowIndex).get('ead002');
	load(ead002,loadSuccess,null);

}

function renderDigest(value, params, record, rowIndex, colIndex, ds){
		if(value==null || value ==''){
			value = '';
		}
    	return "<font color='#009933'><a style='text-decoration:none' href='javascript:void(0);' title='"+value+"'>"+value+"</a></font>";
	}
	


function loadSuccess(response){
	odin.setSelectValue('aaa121',response.data.aaa121);
	odin.setSelectValue('aae100',response.data.aae100);
	document.all.ead002.value = response.data.ead002;
	document.all.ead003.value = response.data.ead003;
	document.all.ead004.value = response.data.ead004;
	document.all.ead005.value = response.data.ead005;
	document.all.ead006.value = response.data.ead006;
	odin.setSelectValue('ead019',response.data.ead019);
}


function getSave(){
	var aaa121 = document.all.aaa121.value;
	var aae100 = document.all.aae100.value;
	var ead002 = document.all.ead002.value;
	if(ead002==null || ead002==''){
		document.all.ead002.value = 0;
	}
	if(aaa121==null || aaa121==''){
		odin.alert('业务类型不能为空');
		return false;
	}
	
	if(aae100==null || aae100==''){
		odin.alert('有效标志不能为空');
		return false;
	}
	odin.submit(document.financeInterfaceMaintenanceForm,doSuccess,null);
}

function doSuccess(rm){
  		odin.alert("保存成功");
  		getQuery();
		document.all.ead002.value = null;
}
	
	

