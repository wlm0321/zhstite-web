//ODA Generated JavaScript Stub for TemporaryReceiptVS.java.seleInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleInfoStub.js"></script>
function seleInfo(aac001,aac002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aac002 = aac002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/temporaryReceipt/SeleInfoAction.do?method=seleInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

