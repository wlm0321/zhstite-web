function clear(){
	odin.reset();
}


function query(){
	var balanceproject = document.all.balanceproject.value;
	var begin = document.all.begin.value;
	var end = document.all.end.value;
	var aac003 = document.all.aac003.value;
	var aae135 = document.all.aae135.value;
	querySendInfo(balanceproject,begin,end,aac003,aae135,querySuccess,null);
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
				adf7Data[i].data.ead001 = response.data[i].ead001;
				adf7Data[i].data.aac003 = response.data[i].aac003;
				adf7Data[i].data.aae135 = response.data[i].aae135;
				adf7Data[i].data.aae008 = response.data[i].aae008;
				adf7Data[i].data.aae009 = response.data[i].aae009;
				adf7Data[i].data.aae010 = response.data[i].aae010;
				adf7Data[i].data.ezd001 = response.data[i].ezd001;
				adf7Data[i].data.balanceproject = response.data[i].balanceproject;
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
				odin.submit(document.all.yhfailurepaymentForm, doSuccess, null);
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
	
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	//document.all.aae008.value=ds.itemAt(rowIndex).get("aae008");   	
	odin.setSelectValue("aae008",ds.itemAt(rowIndex).get("aae008"));
	document.all.aae009.value=ds.itemAt(rowIndex).get("aae009");
	document.all.aae010.value=ds.itemAt(rowIndex).get("aae010");
    document.all.ead001.value=ds.itemAt(rowIndex).get("ead001");
}




