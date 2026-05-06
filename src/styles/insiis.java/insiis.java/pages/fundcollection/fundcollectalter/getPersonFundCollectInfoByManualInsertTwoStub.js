//ODA Generated JavaScript Stub for FundCollectAlterVS.java.getPersonFundCollectInfoByManualInsertTwo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonFundCollectInfoByManualInsertTwoStub.js"></script>
function getPersonFundCollectInfoByManualInsertTwo(collectInfo,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.collectInfo = collectInfo;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/fundcollectalter/GetPersonFundCollectInfoByManualInsertTwoAction.do?method=getPersonFundCollectInfoByManualInsertTwo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

