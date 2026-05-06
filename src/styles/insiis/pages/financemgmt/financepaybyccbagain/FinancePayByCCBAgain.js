function clear(){
	odin.reset();
}

function query(){
	var date = document.all.date.value;
	getFailureInfo(date,querySucc,null);
}

function querySucc(response){
	var adc1Store = Ext.getCmp('adc1list').store;
	if(response.data != null && response.data != ""){
		var adc1data = Array(response.data.length);
		for (var i = 0; i < response.data.length; i++) {
			adc1data[i] = new Ext.data.Record({});
			adc1data[i].data.check = false;
			adc1data[i].data.ead184 = response.data[i].ead184;
			adc1data[i].data.aae136 = response.data[i].aae136;
			adc1data[i].data.aae009 = response.data[i].aae009;
			adc1data[i].data.aae010 = response.data[i].aae010;
			adc1data[i].data.aae117 = response.data[i].aae117;
			adc1data[i].data.eaz106 = response.data[i].eaz106;
			adc1data[i].data.eaz110 = response.data[i].eaz110;
			adc1data[i].data.aae011 = response.data[i].aae011;
			adc1data[i].data.ead185 = odin.Ajax.formatDateTime(response.data[i].ead185);
			adc1data[i].data.aae036 = odin.Ajax.formatDateTime(response.data[i].aae036);
		}
		adc1Store.removeAll();
		adc1Store.add(adc1data);
	}
}

function save(){
	var adc1Store = Ext.getCmp('adc1list').store;
	var ead184 = "";
	var count = 0;
	for(var i = 0; i < adc1Store.getCount(); i++){
		if(adc1Store.getAt(i).get('check') == true){
			if(count == 0){
				count = count + 1;
				ead184 = adc1Store.getAt(i).get('ead184');
			}else{
				alert("一次只能确认一笔，不能同时确认多笔!");
				return false;
			}
		}
	}
	if(count == 1 && ead184 != null && ead184 != ""){
		document.all.ead184.value = ead184;
		odin.submit(document.all.financepaybyccbagainForm, saveSucc, null);
	}
}

function saveSucc(response){
	if(response.data.key == "20"){
  		alert("转账失败：受理号："+response.data.value+"！");
  	}
  	else if(response.data.key == "21"){	//转账支付成功
  		if(confirm("是否打印嘉兴医保基金转账支付成功单？")){
  			odin.billPrint("YW01010046","","ead184 "+response.data.value.substring(0, 20),true);
  		}
  	}
  	odin.reset();
}

