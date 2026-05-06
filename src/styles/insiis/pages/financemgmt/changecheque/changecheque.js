function clear(){
	odin.reset();
}


function query(){
	var eaz052 = document.all.eaz052_q.value;
	var eaz053 = document.all.eaz055_q.value;
	var eaz055 = document.all.eaz053_q.value;
	getChangeCheque(eaz052,eaz055,eaz053,querySuccess,null);
}

function querySuccess(response){
	var ad19Store = Ext.getCmp('ad19list').store;
		if (response.data != null && response.data !='') {
			var ad19Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad19Data[i] = new Ext.data.Record({});
				ad19Data[i].data.eaz050 = response.data[i].eaz050;
				ad19Data[i].data.eaz051 = response.data[i].eaz051;
				ad19Data[i].data.eaz052 = response.data[i].eaz052;
				ad19Data[i].data.eaz052_old = response.data[i].eaz052_old;
				ad19Data[i].data.eaz053 = response.data[i].eaz053;
				ad19Data[i].data.eaz054 = response.data[i].eaz054;
				ad19Data[i].data.eaz055 = odin.Ajax.formatDate(response.data[i].eaz055);
				ad19Data[i].data.eaz056 = response.data[i].eaz056;
				ad19Data[i].data.ead014 = response.data[i].ead014;
				ad19Data[i].data.eaz057 = response.data[i].eaz057;
				ad19Data[i].data.eaz110 = response.data[i].eaz110;
				ad19Data[i].data.aae010 = response.data[i].aae010;
				ad19Data[i].data.aae036 = odin.Ajax.formatDate(response.data[i].aae036);
				ad19Data[i].data.ead028 = response.data[i].ead028;
				
			}
			ad19Store.removeAll();
			ad19Store.add(ad19Data);
		}else{
			ad19Store.removeAll();	
			
		}
}

function doclick(grid,rowIndex,e){
	Ext.getCmp('mygroupBox2').show();
	Ext.getCmp('mygroupBox1').collapse();
	var a = grid.store.data.itemAt(rowIndex);
	var eaz050 = a.get('eaz050');
	var eaz051 = a.get('eaz051');
	var ead028 = a.get('ead028');
	var eaz110 = a.get('eaz110');
	var ead014 = a.get('ead014');
	var eaz055 = a.get('eaz055');
	var eaz053 = a.get('eaz053');
	var eaz054 = a.get('eaz054');
	var eaz056 = a.get('eaz056');
	var eaz052_old = a.get('eaz052_old');
	var eaz057 = a.get('eaz057');
	var aae036 = a.get('aae036');
	var aae010 = a.get('aae010');
	var eaz052 = a.get('eaz052');
	document.all.eaz050.value = eaz050;
	document.all.eaz051.value = eaz051;
	document.all.ead028.value = ead028;
	document.all.eaz110.value = eaz110;
	odin.setSelectValue('ead014',ead014);
	odin.setSelectValue('eaz057',eaz057);
	document.all.eaz052.value = eaz052;
	document.all.eaz055.value = eaz055;
	document.all.eaz053.value = eaz053;
	document.all.eaz054.value = eaz054;
	document.all.eaz056.value = eaz056;
	document.all.eaz052_old.value = eaz052_old;
	document.all.aae010.value = aae010;
	document.all.aae036.value = aae036;
}



function save(){
	odin.submit(document.changeChequeForm,doSuccess,null);
}

function doSuccess(rm){
	odin.reset();
}





