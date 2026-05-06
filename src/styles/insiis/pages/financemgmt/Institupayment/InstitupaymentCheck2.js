function pay(){
	var begin_pay = document.all.begin_pay.value;
	var end_pay = document.all.end_pay.value;
	monthsendfinanace(begin_pay,end_pay,monthsendfinanaceSucc,null);
}

function monthsendfinanaceSucc(response){
	var count = 0;
	var money = 0.0;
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
				count = count + 1;
				money = money + response.data[i].money;

			}
			adf7Store.removeAll();
			adf7Store.add(adf7Data);
		}else{
			adf7Store.removeAll();		
		}
	document.all.count.value = count;
	document.all.money.value =  Math.round(money*100)/100;;
}

