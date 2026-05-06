//ODA Generated JavaScript Stub for MedSettlementVS.java.settlementFK
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="settlementFKStub.js"></script>
function settlementFK(redto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.redto = redto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medsettlement/SettlementFKAction.do?method=settlementFK',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

