var documpute = false;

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

function query(){
	var aaz001 = document.all.aaz001.value;
	var aae140 = document.all.aae140.value;
	if(aaz001 == null || aaz001 == ""){
		alert("请输入单位");
	}
	else if(aae140 == null || aae140 == ""){
		alert("请输入险种");
	}
	else{
		getPersonnelInsuranceInfo(aaz001, aae140, querySucc, null);
		if(MDParam.param1 == "bj"){
			//getAab454(aaz001, getAab454Succ, null);
		}
	}
}

function getAab454Succ(response){
	document.all.aab454.value = response.data;
	odin.setSelectValue('aab033',"");
	if(response.data == "1" || response.data == "2"){
		odin.reSetSelectData('aab033',[{key:'3',value:'经办机构自收'},{key:'4',value:'税务征收(只发个人部分)'}]);
	}
	if(response.data == "0" || response.data == "3"){
		odin.reSetSelectData('aab033',[{key:'3',value:'经办机构自收'},{key:'2',value:'税务征收(全部社保发送)'}]);
	}
}

function querySucc(response){
	var aae180 = document.all.aae180.value;
	var aae041 = document.all.aae041.value;
	var aae042 = document.all.aae042.value;
	var gridStore = Ext.getCmp('grid').store;
	var gridData = new Array(response.data.length);
	for(var i = 0; i < response.data.length; i++){
		gridData[i] = new Ext.data.Record({});
		gridData[i].data.check = false;
		gridData[i].data.aaz157 = response.data[i].aaz157;
		gridData[i].data.aac001 = response.data[i].aac001;
		gridData[i].data.eac001 = response.data[i].eac001;
		gridData[i].data.aac003 = response.data[i].aac003;
		gridData[i].data.aae140 = response.data[i].aae140;
		//gridData[i].data.aab033 = response.data[i].aab033;
		if(aae180 != "" && aae180 != null){
			gridData[i].data.aae180 = aae180;
		}else{
			gridData[i].data.aae180 = response.data[i].aae180;
		}
		if(aae041 != "" && aae041 != null){
			gridData[i].data.aae041 = aae041;
		}else{
			gridData[i].data.aae041 = "";
		}
		if(aae042 != "" && aae042 != null){
			gridData[i].data.aae042 = aae042;
		}else{
			gridData[i].data.aae042 = "";
		}
	}
	gridStore.removeAll();
  	gridStore.add(gridData);
}

function compute(){
	var grid = odin.getGridJsonData("grid");
	var aaa121 = document.all.aaa121.value;
	var eaa035 = document.all.eaa035.value;
//	var aae041 = document.all.aae041.value;
//	var aae042 = document.all.aae042.value;
	var aab033 = document.all.aab033.value;
//	if(aae041 == null || aae041 == ""){
//		alert("请输入补缴年月");
//	}
	if(eaa035 == null || eaa035 == ""){
		alert("请输入缴费方式");
	}
	else if(aab033 == null || aab033 == ""){
		alert("请输入征收方式");
	}
	else if(aaa121 == null || aaa121 == ""){
		alert("请输入补缴类型");
	}
	else{
		/*
		if(aab033 == "3" || aab033 == "0"){	//经办机构自征或不征收
			odin.setSelectValue('eaa035',"2");	//个人缴费
			eaa035 = "2"
		}
		else if(aab033 == "2" || aab033 == "4"){
			odin.setSelectValue('eaa035',"1");	//随单位缴费(与月底应征一起发地税)
			eaa035 = "1"
		}
		*/
		calculate(grid, aaa121, eaa035, aab033, calSucc, null);
	}
}

function calSucc(response){
	var times = 0;
	var sum = 0.00;
	var gridStore = Ext.getCmp('grid').store;
	for(var i = 0, j = 0; i < gridStore.getCount(); i++){
		if(gridStore.getAt(i).get('check') == true){
			gridStore.getAt(i).set('aae020', response.data[j].aae020);
			gridStore.getAt(i).set('aae021', response.data[j].aae021);
			gridStore.getAt(i).set('aae022', response.data[j].aae022);
			gridStore.getAt(i).set('aae023', response.data[j].aae023);
			gridStore.getAt(i).set('total', Math.round((response.data[j].aae020 + response.data[j].aae022)*100)/100);
			j++;
			sum += gridStore.getAt(i).get('total')
			times++;
		}
	}
	document.all.times.value = times;
	document.all.sum.value = Math.round(sum*100)/100;
	documpute = true;
}

function save(){
/*
	var aab033 = document.all.aab033.value;
	if(aab033 == "3" || aab033 == "0"){	//经办机构自征或不征收
		odin.setSelectValue('eaa035',"2");	//个人缴费
	}
	else if(aab033 == "2" || aab033 == "4"){
		odin.setSelectValue('eaa035',"1");	//随单位缴费(与月底应征一起发地税)
	}*/
	if(documpute != true){
		alert("请先计算后,再保存!");
		return false;
	}
	odin.getGridJsonData("grid");
	odin.submit(orgdeferredcontrapplyForm, saveSucc, null);
}
/*	var aae041 = document.all.aae041.value;
	var aae042 = document.all.aae042.value;
	if(aae041 == null || aae041 == ""){
		alert("请输入开始年月！")
	}
	if(aae042 == null || aae042 == ""){
		alert("请输入开始年月！")
	}
	else{
		aae041 = Math.round(aae041/100)*100;
		aae042 = Math.round(aae042/100)*100;
		if(aae041 != aae042){
			alert("不可进行跨年度补登！");
		}
		else{
			odin.getGridJsonData("grid");
			odin.submit(orgdeferredcontrapplyForm, saveSucc, null);
		}
	}
*/
//}

function saveSucc(response){
	alert("保存成功!");
	clear();
}

function setAae180(){
	var aae180 = document.all.aae180.value;
	var gridStore = Ext.getCmp('grid').store;
	for(var i = 0; i < gridStore.getCount(); i++){
		gridStore.getAt(i).set('aae180', aae180);
	}
}
/*

function ckeckDate(){
	var aae041 = document.all.aae041.value;
	var aae042 = document.all.aae042.value;
	aae041 = Math.round(aae041/100)*100;
	aae042 = Math.round(aae042/100)*100;
	if(aae041 == aae042){
		alert("不可进行跨年度补登！");
	}
}*/

	//双击增加一行	
	function addrow(grid,rowIndex,e){
		var record=grid.store.data.itemAt(rowIndex);
		document.all.grid_aaz157.value = record.data.aaz157;
		document.all.grid_aac001.value = record.data.aac001;
		document.all.grid_eac001.value = record.data.eac001;
		document.all.grid_aac003.value = record.data.aac003;
		document.all.grid_aae140.value = record.data.aae140;
		document.all.grid_aae180.value = record.data.aae180;
		document.all.grid_aab033.value = record.data.aab033;
		odin.confirm('是否增加一行',showResult,'提示');	//提示是否增加一行
		//odin.addGridRowData('grid1',{check:true,aaz157:aaz157,aae140:aae140,aae180:aae180,aaz289:aaz289,aae030:0,aae031:0});
	}
	
	function showResult(btn){
		if(btn == "ok"){
			var aaz157 = document.all.grid_aaz157.value;
			var aac001 = document.all.grid_aac001.value;
			var eac001 = document.all.grid_eac001.value;
			var aac003 = document.all.grid_aac003.value;
			var aae140 = document.all.grid_aae140.value;
			var aae180 = document.all.grid_aae180.value;
			var aab033 = document.all.grid_aab033.value;
			//增加一行
			odin.addGridRowData('grid',{check:true,aaz157:aaz157,aac001:aac001,eac001:eac001,
				aac003:aac003,aae140:aae140,aae180:aae180,aab033:aab033,aae041:"",aae042:"",
				aae020:"",aae021:"",aae022:"",aae023:"",total:""});
		}
	}
	
		//设置补缴起止年月
	function setDate(){
//		var grid1data = Ext.getCmp("grid1").store.data;
		var aae041 = document.all.aae041.value;
		var aae042 = document.all.aae042.value;
		if(aae041 == null){
			aae041 = "";
		}
		if(aae042 == null){
			aae042 = "";
		}
		var grid1 = Ext.getCmp('grid');
		for (var j = 0; j < grid1.store.getCount(); j++) {
			grid1.store.getAt(j).set('aae041', aae041);
			grid1.store.getAt(j).set('aae042', aae042);
		}
	}
	
	function setEaa035byAab033(){
		var aab033 = document.all.aab033.value;
		//alert(aab033);
		if(aab033 == "3" || aab033 == "1" ){	//经办机构自征或银行托收
			odin.setSelectValue('eaa035',"2");	//个人缴费
		}
		else{
			odin.setSelectValue('eaa035',"1");	//随单位缴费(与月底应征一起发地税)
		}
	}

	function filter(){
		var aaz001 = document.all.aaz001.value;
		var aae140 = document.all.aae140.value;
		var aae041 = document.all.aae041.value;
		var aae042 = document.all.aae042.value;
		getPerson(aaz001, aae140, aae041, aae042, getPersonSucc, null);
	}
	
	function getPersonSucc(response){
		//alert(response.data);
		if(response.data == null){
			return false;
		}
		var gridStore = Ext.getCmp('grid').store;
		for(var i = 0; i < gridStore.getCount(); i++){
			for(var j = 0; j < response.data.length; j++){
				if(gridStore.getAt(i).get("aac001") == response.data[j]){
					//alert(response.data[i] + "---" + gridStore.getAt(i).get("aac001"));
					gridStore.getAt(i).set('check', false);
					break;
				}
			}
		}
	}

