//ODA Generated JavaScript Stub for LedgerParaMaintainVS.java.getLedgerPara
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getLedgerParaStub.js"></script>
function getLedgerPara(aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/ledgerparamaintain/GetLedgerParaAction.do?method=getLedgerPara',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

