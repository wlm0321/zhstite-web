//ODA Generated JavaScript Stub for RuralMedTownFundVS.java.getRuralMedTownFund
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRuralMedTownFundStub.js"></script>
function getRuralMedTownFund(eab009,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab009 = eab009;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/ruralmedtownfund/GetRuralMedTownFundAction.do?method=getRuralMedTownFund',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

