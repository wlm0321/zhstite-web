function clear(){
	odin.reset();
}


function query(){
	var balanceproject = document.all.balanceproject.value;
	var begin = document.all.begin.value;
	var end = document.all.end.value;
	querySendInfo(balanceproject,begin,end,querySuccess,null);
}


function querySuccess(response){
	var adf7Store = Ext.getCmp('adf7list').store;
		if (response.data != null && response.data !='') {
			var adf7Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				adf7Data[i] = new Ext.data.Record({});
				adf7Data[i].data.check = false;
				adf7Data[i].data.ezd001 = response.data[i].ezd001;
				adf7Data[i].data.balanceproject = response.data[i].balanceproject;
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
	var ezd001s = "0";;
	var count = 0;
	var money = 0.0;
	for(var i = 0; i < adf7Store.getCount(); i++){
		if(adf7Store.getAt(i).get('check') == true){
			money = money + adf7Store.getAt(i).get('money')
			count = count + 1;
			ezd001s = ezd001s + "," + adf7Store.getAt(i).get('ezd001');
			
		}
	}
	document.all.count.value = Math.round(count*100)/100;
	document.all.money.value = Math.round(money*100)/100;
	document.all.ezd001s.value = ezd001s;
	
	var info = "条数：" + count + "笔，金额：" + Math.round(money*100)/100 + "。是否确认发送？";
	if(count > 0){
		odin.confirm(info,function(btn){     
			if(btn=='ok') {
				odin.submit(document.all.centralizedpaymentform, doSuccess, null);
			}else{
				return false;
			}    
		},'提示');
		
	}
		

}

	
function doSuccess(rm){
	alert("财政发送成功！");
	odin.reset();
}
	





