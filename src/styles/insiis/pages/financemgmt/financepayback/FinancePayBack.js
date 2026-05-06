function clear(){
	odin.reset();
}


function query(){
	var vouno = document.all.vouno.value;
	var begin = document.all.begin.value;
	var end = document.all.end.value;
	querySendInfo(vouno,begin,end,querySuccess,null);
}


function querySuccess(response){
	var adf7Store = Ext.getCmp('adf7list').store;
		if (response.data != null && response.data !='') {
			var adf7Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				adf7Data[i] = new Ext.data.Record({});
				adf7Data[i].data.check = false;
				adf7Data[i].data.ezd001 = response.data[i].ezd001;
				adf7Data[i].data.vouno = response.data[i].vouno;
				adf7Data[i].data.transno = response.data[i].transno;
				adf7Data[i].data.receaccname = response.data[i].receaccname;
				adf7Data[i].data.recebankacc = response.data[i].recebankacc;
				adf7Data[i].data.recebanknodename = response.data[i].recebanknodename;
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
	var ezd001;
	var count = 0;
	for(var i = 0; i < adf7Store.getCount(); i++){
		if(adf7Store.getAt(i).get('check') == true){
			if(count == 0){
				count = count + 1;
				ezd001 = adf7Store.getAt(i).get('ezd001');
			}else{
				alert("一次只能确认一笔，不能同时确认多笔!");
				return false;
			}
		}
	}
	if(count == 1 && ezd001 != null && ezd001 != ""){
		document.all.ezd001.value = ezd001;
		odin.submit(document.all.financepayBackForm, doSuccess, null);
	}
}

	
function doSuccess(rm){
	alert("财政回退成功！");
	odin.reset();
}
	


function doSelect(record){
	document.all.aac001.value =  record.aac001;
}

function doReset(){
	odin.reset();
}



