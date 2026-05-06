//ODA Generated JavaScript Stub for FundCollectAlterVS.java.getPersonFundCollectInfoByManualInsert
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonFundCollectInfoByManualInsertStub.js"></script>
function getPersonFundCollectInfoByManualInsert(aac001,aae140,aae180,aaz289,aab033,aae041,aae042,eac002,aae078,aaa115,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae180 = aae180;
  ODA_TRANSMIT_OBJECT.aaz289 = aaz289;
  ODA_TRANSMIT_OBJECT.aab033 = aab033;
  ODA_TRANSMIT_OBJECT.aae041 = aae041;
  ODA_TRANSMIT_OBJECT.aae042 = aae042;
  ODA_TRANSMIT_OBJECT.eac002 = eac002;
  ODA_TRANSMIT_OBJECT.aae078 = aae078;
  ODA_TRANSMIT_OBJECT.aaa115 = aaa115;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/fundcollectalter/GetPersonFundCollectInfoByManualInsertAction.do?method=getPersonFundCollectInfoByManualInsert',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

