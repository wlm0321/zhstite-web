function BenefitOtherOncePay1(aac001){
	
	
	BenefitOtherOncePay(aac001,BenefitOtherOncePaySucc,doFail);
	
	
}


function BenefitOtherOncePaySucc(response){

			var BenefitOtherOncePay=response.data;
			var gridItemStore=Ext.getCmp("gridItem").store;
			var itemData = new Array(BenefitOtherOncePay.length);	
			for(var i=0;i<BenefitOtherOncePay.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.aae002 = BenefitOtherOncePay[i].aae002;
				itemData[i].data.aae042 = BenefitOtherOncePay[i].aae042;
				itemData[i].data.eic023 = BenefitOtherOncePay[i].eic023;
				itemData[i].data.eac046 = BenefitOtherOncePay[i].eac046;
				itemData[i].data.aae013 = BenefitOtherOncePay[i].aae013;
				itemData[i].data.aae145 = BenefitOtherOncePay[i].aae145;
				itemData[i].data.eae021 = BenefitOtherOncePay[i].eae021;
				itemData[i].data.aae133 = BenefitOtherOncePay[i].aae133;
				itemData[i].data.aae136 = BenefitOtherOncePay[i].aae136;
				itemData[i].data.aae011 = BenefitOtherOncePay[i].aae011;
				itemData[i].data.aae036 = BenefitOtherOncePay[i].aae036;
										
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
	
}


function doFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}

