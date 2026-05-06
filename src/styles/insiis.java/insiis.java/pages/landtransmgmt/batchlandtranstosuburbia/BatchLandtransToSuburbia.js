function orgSucc(){
	var aaz001 = document.all.aaz001.value;
}

function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
    }else{
    	var aaz001 = document.all.aaz001.value;
    }
}

function clear(){}

function query(){
	var aaz001 = document.all.aaz001.value;
	loadInsureInfo(aaz001, querySucc, null);
}

function querySucc(response){
	var gridStore = Ext.getCmp('grid').store;
	var rs = new Array(response.data.length);
	for(var i = 0; i < response.data.length; i++){
		rs[i] = new Ext.data.Record(response.data[i]);
		rs[i].data.check = false;
    }
	gridStore.removeAll();
  	gridStore.add(rs);
  	document.all.eac061.value = Date.addMonthYM(SysParam.pjym,1);
}

function compute(){
	var eac061 = document.all.eac061.value;
	var grid = odin.getGridJsonData("grid");
	calculateBenefit(grid ,Date.addMonthYM(eac061,-1), computeSucc, null);
}

function computeSucc(response){
	var gridStore = Ext.getCmp('grid').store;
	var rs = new Array(response.data.length);
	for(var i = 0; i < response.data.length; i++){
		rs[i] = new Ext.data.Record(response.data[i]);
		rs[i].data.check = true;
    }
	gridStore.removeAll();
  	gridStore.add(rs);
	
	//var gridStore = Ext.getCmp('grid').store;
	//for(var i = 0, j = 0; i < gridStore.getCount(); i++){
		//if(gridStore.getAt(i).get('check') == true){
		//	gridStore.getAt(i).set('aae019', response.data[j].aae019);
		//	gridStore.getAt(i).set('aae239', response.data[j].aae239);
		//	gridStore.getAt(i).set('eac046', response.data[j].eac046);
		//	gridStore.getAt(i).set('ezz001', response.data[j].ezz001);
		//	gridStore.getAt(i).set('ezz002', response.data[j].ezz002);
		//	j++;
		//}
		//else{
		//	gridStore.getAt(i).set('aae019', "");
		//	gridStore.getAt(i).set('aae239', "");
		//	gridStore.getAt(i).set('eac046', "");
		//	gridStore.getAt(i).set('ezz001', "");
		//	gridStore.getAt(i).set('ezz002', "");
		//}
	//}
}

function save(){
	odin.getGridJsonData("grid");
	odin.submit(document.batchlandtranstoluburbiaForm, saveSucc, null);
}

function saveSucc(response){
	alert("变更成功!");
	odin.reset();
}

	function openCopInfoQuerys(){
		
		var rs=window.showModalDialog(contextPath+"/pages/common/openCorpInfoCommonQueryAction.do",null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		if(rs){
			document.all.eab001s.value=rs.eab001;
			eab001sChange();
		}
	
	}
	
	function eab001sChange(){
		var eab001s = document.all.eab001s.value;
		if(eab001s==null||eab001s==""){
			return;
		}
		corpInfoSearch(eab001s,corpInfoSearchSucc,corpInfoSearchFail);
	}
	
	function corpInfoSearchSucc(response){
		document.all.aae044s.value=response.data.aae044;
		document.all.aaz001s.value=response.data.aaz001;
	}
	
	function corpInfoSearchFail(response){
   		odin.showErrorMessage(response);
		document.all.eab001s.value="";
		document.all.aae044.value="";
    }

