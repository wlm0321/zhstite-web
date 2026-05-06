	function findPersonInfo(response){
		document.all.aac001.value = response.aac001;
	}
	
	function query(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
			aac001 = "0";
		}
		getRuralMedPerFund(aac001,querySucc,null,true,true);
	}
	
	function querySucc(response){
		var ac46Store = Ext.getCmp('ac46').store;
		var ac46data = new Array(response.data.length);
		for(var i=0; i<response.data.length; i++){
			ac46data[i] = new Ext.data.Record({});
			ac46data[i].data.check = true;
			ac46data[i].data.eac087 = response.data[i].eac087;
			ac46data[i].data.aac001 = response.data[i].aac001;
			ac46data[i].data.aac003 = response.data[i].aac003;
			ac46data[i].data.aae001 = response.data[i].aae001;
			ac46data[i].data.eab009 = response.data[i].eab009;
			ac46data[i].data.eaz076 = response.data[i].eaz076;
			ac46data[i].data.eaz077 = response.data[i].eaz077;
			ac46data[i].data.aae022 = response.data[i].aae022;
			ac46data[i].data.aae024 = response.data[i].aae024;
			ac46data[i].data.aae026 = response.data[i].aae026;
			ac46data[i].data.aae028 = response.data[i].aae028;
		}
		ac46Store.removeAll();
  		ac46Store.add(ac46data);
	}
	
	function save(){
		odin.getGridJsonData("ac46");
		odin.submit(document.ruralmedperfundForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		odin.reset();
	}
	
	function compute(){}
	
	function clear(){
		odin.reset()
	}
	
function doAddAll(){
	var grid = Ext.getCmp('ac46');
	for(var j=0;j<grid.store.getCount();j++){
		grid.store.getAt(j).set('check',true);
	}
}

function doRemoveAll(){
	var grid = Ext.getCmp('ac46');
	for (var j = 0; j < grid.store.getCount(); j++) {
		grid.store.getAt(j).set('check', false);
	}
}
	

