function getDisposablePaymentDetailSuccess(response){
	var ad12Store = Ext.getCmp('ad12list').store;
		if (response.data != null && response.data !='') {
			var ad12Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad12Data[i] = new Ext.data.Record({});
				ad12Data[i].data.ead027 = response.data[i].ead027;
				ad12Data[i].data.ead001 = response.data[i].ead001;
				ad12Data[i].data.aaa157 = response.data[i].aaa157;
				ad12Data[i].data.aaa007 = response.data[i].aaa007;
				ad12Data[i].data.aad006 = response.data[i].aad006;
				ad12Data[i].data.ead018 = response.data[i].ead018;
				ad12Data[i].data.ead130 = response.data[i].ead130;
				ad12Data[i].data.ead167 = response.data[i].ead167;			
			}
			ad12Store.removeAll();
			ad12Store.add(ad12Data);
		}else{
			ad12Store.removeAll();	
			
		}

	
}

