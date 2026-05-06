
function retrieveHisPayInfoDetailSucc(response){
			var hisPayInfoLst=response.data;
			var gridItemStore=Ext.getCmp("gridItemDetail").store;
			var itemData = new Array(hisPayInfoLst.length);		
	    	for(var i=0;i<hisPayInfoLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.aae002 = hisPayInfoLst[i].aae002;
				itemData[i].data.eac064 = hisPayInfoLst[i].eac064;
				itemData[i].data.aaa036 = hisPayInfoLst[i].aaa036;
				itemData[i].data.aaa037 = hisPayInfoLst[i].aaa037;
				itemData[i].data.aae019 = hisPayInfoLst[i].aae019;
				itemData[i].data.hz="明细"; 
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
			
}

function doFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}


