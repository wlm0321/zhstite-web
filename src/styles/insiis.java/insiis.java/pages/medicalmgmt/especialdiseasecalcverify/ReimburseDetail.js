function itemQuerySuccess(response){
	var grid1Store=Ext.getCmp("grid2").store;
	var grid1Data = new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){	
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.aaz217=(response.data[i])[0];
		grid1Data[i].data.aaz216=(response.data[i])[1];
		grid1Data[i].data.aaz208=(response.data[i])[2];
		grid1Data[i].data.aac001=(response.data[i])[3];
		grid1Data[i].data.aac003=(response.data[i])[4];
		grid1Data[i].data.akc021=(response.data[i])[5];
		grid1Data[i].data.akb081=(response.data[i])[6];
		grid1Data[i].data.ake034=(response.data[i])[7];
		grid1Data[i].data.ake039=(response.data[i])[8];
		grid1Data[i].data.ake035=(response.data[i])[9];
		grid1Data[i].data.ake029=(response.data[i])[10];
		grid1Data[i].data.ake024=(response.data[i])[11];
		grid1Data[i].data.ake043=(response.data[i])[12];
		grid1Data[i].data.aae030=(response.data[i])[13];
		grid1Data[i].data.aae031=(response.data[i])[14];
		grid1Data[i].data.aae044=(response.data[i])[15];
		grid1Data[i].data.aaz107=(response.data[i])[16];
		grid1Data[i].data.ake021=(response.data[i])[17];
		grid1Data[i].data.ake023=(response.data[i])[18];
		grid1Data[i].data.ekc004=(response.data[i])[19];
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

