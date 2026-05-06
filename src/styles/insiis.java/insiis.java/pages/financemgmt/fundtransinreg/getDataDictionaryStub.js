//ODA Generated JavaScript Stub for FundTransInRegVS.java.getDataDictionary
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getDataDictionaryStub.js"></script>
function getDataDictionary(aae140,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/fundtransinreg/GetDataDictionaryAction.do?method=getDataDictionary',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

