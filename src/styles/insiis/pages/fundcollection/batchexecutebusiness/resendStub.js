//ODA Generated JavaScript Stub for BatchExecuteBusinessVS.java.resend
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="resendStub.js"></script>
function resend(ead001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead001 = ead001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/batchexecutebusiness/ResendAction.do?method=resend',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

