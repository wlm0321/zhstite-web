//ODA Generated JavaScript Stub for PerCCBBackAccountVS.java.getPerCCBAccount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPerCCBAccountStub.js"></script>
function getPerCCBAccount(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/perccbbackaccountmgmt/GetPerCCBAccountAction.do?method=getPerCCBAccount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

