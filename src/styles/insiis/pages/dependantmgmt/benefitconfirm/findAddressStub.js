//ODA Generated JavaScript Stub for BenefitConfirmVS.java.findAddress
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findAddressStub.js"></script>
function findAddress(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/benefitconfirm/FindAddressAction.do?method=findAddress',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

