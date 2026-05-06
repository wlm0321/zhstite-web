function getPerInfo(response){
	document.all.aac001.value = response.aac001;
	load();
}

function orgSucc(){
	load();	
}

function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
    }else{
    	load();
    }
}

function load(){
	var aaz001 = document.all.aaz001.value;
	var aac001 = document.all.aac001.value;
	if(aac001 == null || aac001 == ""){
    	aac001 = "0";
    }
    if(aaz001 == null || aaz001 == ""){
    	aaz001 = "0";
    }
    var aae140 = MDParam.param1;
    odin.loadPageGridWithQueryParams("grid",{aaz001:aaz001,aac001:aac001,aae140:aae140});
}

function print(){
	var griddata = Ext.getCmp('grid').store.data;
	for(var i = 0; i < griddata.length; i++){
		if(griddata.itemAt(i).get('check') == true){
			var aac001 = griddata.itemAt(i).get('aac001');
			odin.billPrint("YW01010021","","RYID "+aac001,false);
		}
	}
}

function save(){}

function clear(){
	odin.reset();
}

function compute(){}

function query(){}

function doAddAll(){
	var grid = Ext.getCmp('grid');
	for(var j=0;j<grid.store.getCount();j++){
		grid.store.getAt(j).set('check',true);
	}
}

function doRemoveAll(){
	var grid = Ext.getCmp('grid');
	for (var j = 0; j < grid.store.getCount(); j++) {
		grid.store.getAt(j).set('check', false);
	}
}

