function retriveDeadRelationData(){
	retrieveDeadRelation(aac001,retrieveDeadRelationSucc,doFail);
}
function retrieveDeadRelationSucc(response){
		if(response.data.aab001){
			document.all.aab001.value=response.data.aab001;
			aab001Change();
		}
		document.all.eac001.value=response.data.eac001;
		document.all.aac003.value=response.data.aac003;
		document.all.aae135.value=response.data.aae135;
		document.all.aac006.value=response.data.aac006;
		odin.setSelectValue("aac004",response.data.aac004);
		odin.setSelectValue("aaa029",response.data.aaa029);
		var personLst=response.data.personLst;
	  	var gridItemStore1=Ext.getCmp("gridItemData").store;
  		var gridItemData1=new Array(); 		 
  		for(var i=0;i<personLst.length;i++){	
  			gridItemData1[i]=new Ext.data.Record({});
  			gridItemData1[i].data.eac001=personLst[i].eac001;
  			gridItemData1[i].data.aac003=personLst[i].aac003; 
  			gridItemData1[i].data.aac004=personLst[i].aac004;
  			gridItemData1[i].data.aac006=personLst[i].aac006;
  			gridItemData1[i].data.aae140=personLst[i].aae140;
  			gridItemData1[i].data.eac049=personLst[i].eac049;
  			gridItemData1[i].data.aae144=personLst[i].aae144;
  			gridItemData1[i].data.aic333=personLst[i].aic333;
  			gridItemData1[i].data.eae007=personLst[i].eae007;
  			gridItemData1[i].data.eac050=personLst[i].eac050;
  		}
  		gridItemStore1.removeAll();
  		gridItemStore1.add(gridItemData1); 
}
function doFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}

