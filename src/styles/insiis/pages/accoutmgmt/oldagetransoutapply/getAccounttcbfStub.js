//ODA Generated JavaScript Stub for OldageTransoutApplyVS.java.getAccounttcbf
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAccounttcbfStub.js"></script>
function getAccounttcbf(aaz159,eac165,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  ODA_TRANSMIT_OBJECT.eac165 = eac165;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransoutapply/GetAccounttcbfAction.do?method=getAccounttcbf',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

