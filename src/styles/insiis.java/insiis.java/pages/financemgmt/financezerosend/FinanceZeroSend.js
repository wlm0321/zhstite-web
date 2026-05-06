function clear(){
	odin.reset();
}


function query(){
	var aac001 = document.all.aac001.value;
	var begin = document.all.begin.value;
	var end = document.all.end.value;
	if(aac001 == null || aac001 == ""){
		aac001 = "0";
	}
	querySendInfo(aac001,begin,end,querySuccess,null);
}

function querySuccess(response){
	var adf2Store = Ext.getCmp('adf2list').store;
		if (response.data != null && response.data !='') {
			var adf2Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				adf2Data[i] = new Ext.data.Record({});
				adf2Data[i].data.check = false;
				adf2Data[i].data.ezd001 = response.data[i].ezd001;
				adf2Data[i].data.eac001 = response.data[i].eac001;
				adf2Data[i].data.aac003 = response.data[i].aac003;
				adf2Data[i].data.aae135 = response.data[i].aae135;
				adf2Data[i].data.ezd003 = response.data[i].ezd003;
				adf2Data[i].data.ezd005 = response.data[i].ezd005;
				adf2Data[i].data.ezd007 = response.data[i].ezd007;
				adf2Data[i].data.aae036 = odin.Ajax.formatDate(response.data[i].aae036);
				adf2Data[i].data.ezd404 = response.data[i].ezd404;

			}
			adf2Store.removeAll();
			adf2Store.add(adf2Data);
		}else{
			adf2Store.removeAll();		
		}
}


function save(){
	odin.getGridJsonData("adf2list");
	odin.submit(document.financezerosendform,doSuccess,null);
}

	
function doSuccess(rm){
	alert("发送财政成功！");
	odin.reset();
}
	


function doSelect(record){
	document.all.aac001.value =  record.aac001;
}

function doReset(){
	odin.reset();
}



