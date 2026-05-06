//ODA Generated JavaScript Stub for BenefitBackPayVS.java.getItemsDetails
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getItemsDetailsStub.js"></script>
function getItemsDetails(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitbackpay/GetItemsDetailsAction.do?method=getItemsDetails',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

