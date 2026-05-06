function orgSearch(){
	var rs=OrgIntelligentSearch();
	var gridStore = Ext.getCmp('grid').store;
	gridStore.removeAll();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
    }
}

function clear(){
	odin.reset();
}

function compute(){}

function save(){
	odin.getGridJsonData("grid");
	odin.submit(printdeferredpaperform, saveSucc, null);
}

function saveSucc(rm){
	alert("保存成功!");
	odin.billPrint("YW01010042","","eaz123 "+rm.data,true);
	//odin.billPrint("YW01010043","","eaz123 "+rm.data,true);
	odin.reset();
}

function query(){
	var aaz001 = document.all.aaz001.value;
	var aae002 = document.all.aae002.value;
	//var aae002_s = document.all.aae002_s.value;
	//var aae002_e = document.all.aae002_e.value;
	if(aaz001 == null || aaz001 == ""){
		alert("请输入单位！");
		return false;
	}
	if(aae002 == null || aae002 == ""){
		alert("请输入业务年月！");
		return false;
	}
	//if(aae002_s == null || aae002_s == ""){
	//	aae002_s = 0;
	//}
	//if(aae002_e == null || aae002_e == ""){
	//	aae002_e = 999999;
	//}
	//search(aaz001,aae002_s,aae002_e,querySucc,null);
	search(aaz001,aae002,querySucc,null);
}

function querySucc(response){
	var gridStore = Ext.getCmp('grid').store;
	var gridData = new Array(response.data.length);
	for(var i = 0; i < response.data.length; i++){
		gridData[i] = new Ext.data.Record({});
		gridData[i].data.check = true;
		//alert(response.data[i].aaz312_s+response.data[i].aaz313);
		gridData[i].data.aae002 = response.data[i].aae002;
		gridData[i].data.aae140 = response.data[i].aae140;
		gridData[i].data.aaz312 = response.data[i].aaz312;
		//gridData[i].data.aaz312_s = response.data[i].aaz312_s;
		gridData[i].data.aaz313 = response.data[i].aaz313;
	}
	gridStore.removeAll();
  	gridStore.add(gridData);
}


	//双击增加一行	
	function addrow(grid,rowIndex,e){
		odin.confirm('是否增加一行',showResult,'提示');	//提示是否增加一行
	}
	
	function showResult(btn){
		if(btn == "ok"){
			//增加一行
			var aae002 = document.all.aae002.value;
			if(aae002 == null || aae002 == ""){
				alert("请输入业务年月!");
				return false;
			}
			else{
				odin.addGridRowData('grid',{check:true,aae002:aae002,aae140:'',aaz312:'',aaz313:''});
			}
		}
	}

