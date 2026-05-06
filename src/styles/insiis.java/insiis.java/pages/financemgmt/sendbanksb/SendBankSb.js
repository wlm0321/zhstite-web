function clear(){
	odin.reset();
}


function query(){
	var begin = document.all.begin.value;
	var end = document.all.end.value;
	var aaz030 = document.all.aaz030.value;
	querySendInfo(begin,end,aaz030,querySuccess,null);
}

function update(){
	var ead001 = document.all.ead001.value;
	alert(ead001);
	var aae008 = document.all.aae008.value;
	alert(aae008);
	var aae009 = document.all.aae009.value;
	alert(aae008);
	var aae010 = document.all.aae010.value;
	updateAcdh(ead001,aae008,aae009,aae010,updateSuccess,null);
}

function updateSuccess(rm){
	alert("更新成功！");
	odin.reset();
}


function querySuccess(response){
	var adf7Store = Ext.getCmp('adf7list').store;
		if (response.data != null && response.data !='') {
			var adf7Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				adf7Data[i] = new Ext.data.Record({});
				adf7Data[i].data.check = false;
				adf7Data[i].data.bsb001 = response.data[i].bsb001;
				adf7Data[i].data.aaz030 = response.data[i].aaz030;
				adf7Data[i].data.bac043 = response.data[i].bac043;
				adf7Data[i].data.money = response.data[i].money;


			}
			adf7Store.removeAll();
			adf7Store.add(adf7Data);
		}else{
			adf7Store.removeAll();		
		}
}


function save(){
	 
	var adf7Store = Ext.getCmp('adf7list').store;
	var ezd001s = "0";;
	var count = 0;
	var money = 0.0;
	for(var i = 0; i < adf7Store.getCount(); i++){
		if(adf7Store.getAt(i).get('check') == true){
			//money = money + adf7Store.getAt(i).get('money')
			//count = count + 1;
			ezd001s = ezd001s + "," + adf7Store.getAt(i).get('bsb001');
			
		}
	}
	
	document.all.ezd001s.value = ezd001s;
	odin.submit(document.all.sendbanksbForm, doSuccess, null);
}

	
function doSuccess(rm){
	alert("处理成功！");
	odin.reset();
}
	
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	//document.all.aae008.value=ds.itemAt(rowIndex).get("aae008");   	
	odin.setSelectValue("aae008",ds.itemAt(rowIndex).get("aae008"));
	document.all.aae009.value=ds.itemAt(rowIndex).get("aae009");
	document.all.aae010.value=ds.itemAt(rowIndex).get("aae010");
    document.all.ead001.value=ds.itemAt(rowIndex).get("ead001");
}




