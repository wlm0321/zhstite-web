//ODA Generated JavaScript Stub for AddRegTownVS.java.saveDslw
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveDslwStub.js"></script>
function saveDslw(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insureregverify/SaveDslwAction.do?method=saveDslw',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

