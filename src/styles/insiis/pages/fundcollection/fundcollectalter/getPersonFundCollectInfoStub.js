//ODA Generated JavaScript Stub for FundCollectAlterVS.java.getPersonFundCollectInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonFundCollectInfoStub.js"></script>
function getPersonFundCollectInfo(aac001,aae140,aae078,aae003beg,aae003end,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae078 = aae078;
  ODA_TRANSMIT_OBJECT.aae003beg = aae003beg;
  ODA_TRANSMIT_OBJECT.aae003end = aae003end;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/fundcollectalter/GetPersonFundCollectInfoAction.do?method=getPersonFundCollectInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

