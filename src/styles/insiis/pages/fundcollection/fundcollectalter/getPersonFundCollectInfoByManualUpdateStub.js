//ODA Generated JavaScript Stub for FundCollectAlterVS.java.getPersonFundCollectInfoByManualUpdate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonFundCollectInfoByManualUpdateStub.js"></script>
function getPersonFundCollectInfoByManualUpdate(aae140,eac003,aae003,aaz157,aae180,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.eac003 = eac003;
  ODA_TRANSMIT_OBJECT.aae003 = aae003;
  ODA_TRANSMIT_OBJECT.aaz157 = aaz157;
  ODA_TRANSMIT_OBJECT.aae180 = aae180;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/fundcollectalter/GetPersonFundCollectInfoByManualUpdateAction.do?method=getPersonFundCollectInfoByManualUpdate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

