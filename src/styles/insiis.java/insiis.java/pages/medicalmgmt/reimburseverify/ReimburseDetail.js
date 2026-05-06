
function itemQuerySuccess(response){
	var grid1Store=Ext.getCmp("grid2").store;
	var grid1Data = new Array(response.data.queryList_yp.length);
	for(var i=0;i<response.data.queryList_yp.length;i++){	
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.eke057=(response.data.queryList_yp[i])[0];
		grid1Data[i].data.ake001=(response.data.queryList_yp[i])[1];
		grid1Data[i].data.ake002=(response.data.queryList_yp[i])[2];
		grid1Data[i].data.aka067=(response.data.queryList_yp[i])[3];
		grid1Data[i].data.aka068=(response.data.queryList_yp[i])[4];
		grid1Data[i].data.akc226=(response.data.queryList_yp[i])[5];
		grid1Data[i].data.aae019=(response.data.queryList_yp[i])[6];
		grid1Data[i].data.aka069=(response.data.queryList_yp[i])[7];
		grid1Data[i].data.akc228=(response.data.queryList_yp[i])[8];
		grid1Data[i].data.aac001=(response.data.queryList_yp[i])[9];
		grid1Data[i].data.aaz107=(response.data.queryList_yp[i])[10];
		grid1Data[i].data.aaz217=(response.data.queryList_yp[i])[12];
		grid1Data[i].data.aaz213=(response.data.queryList_yp[i])[13];
		grid1Data[i].data.aaz210=(response.data.queryList_yp[i])[14];
		grid1Data[i].data.kbje=(response.data.queryList_yp[i])[6] - (response.data.queryList_yp[i])[8];
		if((response.data.queryList_yp[i])[15] == null){
			grid1Data[i].data.aaz212 = 0;
		}else{
			grid1Data[i].data.aaz212 = (response.data.queryList_yp[i])[18];
		}		
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
	
	var grid2Store=Ext.getCmp("grid3").store;
	var grid2Data = new Array(response.data.queryList_zl.length);
	for(var i=0;i<response.data.queryList_zl.length;i++){	
		grid2Data[i]=new Ext.data.Record({});
		grid2Data[i].data.eke057=(response.data.queryList_zl[i])[0];
		grid2Data[i].data.ake001=(response.data.queryList_zl[i])[1];
		grid2Data[i].data.ake002=(response.data.queryList_zl[i])[2];
		grid2Data[i].data.aka067=(response.data.queryList_zl[i])[3];
		grid2Data[i].data.aka068=(response.data.queryList_zl[i])[4];
		grid2Data[i].data.akc226=(response.data.queryList_zl[i])[5];
		grid2Data[i].data.aae019=(response.data.queryList_zl[i])[6];
		grid2Data[i].data.aka069=(response.data.queryList_zl[i])[7];
		grid2Data[i].data.akc228=(response.data.queryList_zl[i])[8];
		grid2Data[i].data.aac001=(response.data.queryList_zl[i])[9];
		grid2Data[i].data.aaz107=(response.data.queryList_zl[i])[10];
		grid2Data[i].data.aaz217=(response.data.queryList_zl[i])[12];
		grid2Data[i].data.aaz213=(response.data.queryList_zl[i])[13];
		grid2Data[i].data.aaz210=(response.data.queryList_zl[i])[14];
		grid2Data[i].data.kbje=(response.data.queryList_zl[i])[6] - (response.data.queryList_zl[i])[8];
		if((response.data.queryList_zl[i])[15] == null){
			grid2Data[i].data.aaz212 = 0;
		}else{
			grid2Data[i].data.aaz212 = (response.data.queryList_zl[i])[18];
		}
	}
	grid2Store.removeAll();
	grid2Store.add(grid2Data);
}



