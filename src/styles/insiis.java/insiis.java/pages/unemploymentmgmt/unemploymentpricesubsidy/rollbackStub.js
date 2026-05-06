//ODA Generated JavaScript Stub for UnemploymentPriceSubsidyVS.java.rollback
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="rollbackStub.js"></script>
function rollback(aae002,eab036,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.eab036 = eab036;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentpricesubsidy/RollbackAction.do?method=rollback',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

