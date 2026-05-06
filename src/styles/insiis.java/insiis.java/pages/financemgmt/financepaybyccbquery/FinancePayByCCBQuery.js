function clear(){
	odin.reset();
}

function query(){
	var ead185 = document.all.ead185.value;
	var ead202 = document.all.ead202.value;
	var aae140 = document.all.aae140.value;
	if(ead202 == null || ead202 == ""){
		alert("支付类型不允许为空！");
		return false;
	}
	if(aae140 == null || aae140 == ""){
		alert("险种不允许为空！");
		return false;
	}
	if(ead185 == null || ead185 == ""){
		alert("支付日期不允许为空！");
		return false;
	}
	getPayInfo(ead185,aae140,ead202,querySucc,null);
}

function querySucc(response){
	var adc1Store = Ext.getCmp('adc1list').store;
	if(response.data != null && response.data != ""){
		var adc1data = Array(response.data.length);
		for (var i = 0; i < response.data.length; i++) {
			adc1data[i] = new Ext.data.Record({});
			adc1data[i].data.ead184 = response.data[i].ead184;
			adc1data[i].data.aae136 = response.data[i].aae136;
			adc1data[i].data.aae009 = response.data[i].aae009;
			adc1data[i].data.aae010 = response.data[i].aae010;
			adc1data[i].data.aae117 = response.data[i].aae117;
			adc1data[i].data.eaz106 = response.data[i].eaz106;
			adc1data[i].data.ead202 = response.data[i].ead202;
			adc1data[i].data.aac003 = response.data[i].aac003;
			adc1data[i].data.aae011 = response.data[i].aae011;
			adc1data[i].data.aae036 = odin.Ajax.formatDateTime(response.data[i].aae036);
		}
		adc1Store.removeAll();
		adc1Store.add(adc1data);
	}
}

function save(){}

function print(){
	var ead202 = document.all.ead202.value;
	var aae140 = document.all.aae140.value;
	var ead185 = document.all.ead185.value;
	if(ead202 == null || ead202 == ""){
		alert("支付类型不允许为空！");
		return false;
	}
	if(aae140 == null || aae140 == ""){
		alert("险种不允许为空！");
		return false;
	}
	if(ead185 == null || ead185 == ""){
		alert("支付日期不允许为空！");
		return false;
	}
  	if(confirm("是否打印现金支票？")){
  		odin.billPrint("YW01010047","","ead202 "+ead202+" ead185 "+ead185+" aae140 "+aae140,true);
  	}
}

