//ODA Generated JavaScript Stub for OldAgeElementVS.java.retriveElementsInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveElementsInfoStub.js"></script>
function retriveElementsInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/printPaymentVouchers/RetriveElementsInfoAction.do?method=retriveElementsInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

