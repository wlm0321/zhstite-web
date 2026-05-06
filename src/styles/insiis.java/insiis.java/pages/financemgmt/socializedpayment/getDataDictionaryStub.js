//ODA Generated JavaScript Stub for SocializedPaymentVS.java.getDataDictionary
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getDataDictionaryStub.js"></script>
function getDataDictionary(aaa102,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa102 = aaa102;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/socializedpayment/GetDataDictionaryAction.do?method=getDataDictionary',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

