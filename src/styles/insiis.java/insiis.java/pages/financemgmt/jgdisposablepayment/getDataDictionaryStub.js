//ODA Generated JavaScript Stub for JgDisposablePaymentVS.java.getDataDictionary
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getDataDictionaryStub.js"></script>
function getDataDictionary(aaa102,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa102 = aaa102;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/jgdisposablepayment/GetDataDictionaryAction.do?method=getDataDictionary',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

