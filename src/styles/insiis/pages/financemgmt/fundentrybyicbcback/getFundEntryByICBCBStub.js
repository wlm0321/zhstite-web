//ODA Generated JavaScript Stub for FundEntryByICBCBackVS.java.getFundEntryByICBCB
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFundEntryByICBCBStub.js"></script>
function getFundEntryByICBCB(ead184,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead184 = ead184;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/fundentrybyicbcback/GetFundEntryByICBCBAction.do?method=getFundEntryByICBCB',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

