function AlertQuery1(aac001){
	
	
	AlertQuery(aac001,AlertQuerySucc,doFail);
	
	
}


function AlertQuerySucc(response){

			var AlertQueryLst=response.data;
			var gridItemStore=Ext.getCmp("gridItem").store;
			var itemData = new Array(AlertQueryLst.length);	
			for(var i=0;i<AlertQueryLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.aae002 = AlertQueryLst[i].aae002;
				itemData[i].data.eae001 = AlertQueryLst[i].eae001;
				itemData[i].data.eae016 = AlertQueryLst[i].eae016;
				itemData[i].data.eae017 = AlertQueryLst[i].eae017;
				itemData[i].data.eae018 = AlertQueryLst[i].eae018;
				itemData[i].data.eic021 = AlertQueryLst[i].eic021;
				itemData[i].data.eae015 = AlertQueryLst[i].eae015;
				itemData[i].data.aae011 = AlertQueryLst[i].aae011;
				itemData[i].data.aae036 = AlertQueryLst[i].aae036;
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
	
}


function doFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}

