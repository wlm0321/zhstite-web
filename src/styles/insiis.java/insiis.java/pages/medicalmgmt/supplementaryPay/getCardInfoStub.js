//ODA Generated JavaScript Stub for SupplementaryPayVS.java.getCardInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCardInfoStub.js"></script>
function getCardInfo(aac001,eaz050,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eaz050 = eaz050;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/supplementaryPay/GetCardInfoAction.do?method=getCardInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

