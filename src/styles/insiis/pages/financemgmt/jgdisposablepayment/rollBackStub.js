//ODA Generated JavaScript Stub for JgDisposablePaymentVS.java.rollBack
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="rollBackStub.js"></script>
function rollBack(ead001,aaa121,aaa121s,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead001 = ead001;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.aaa121s = aaa121s;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/jgdisposablepayment/RollBackAction.do?method=rollBack',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

