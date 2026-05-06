//ODA Generated JavaScript Stub for JBpaygradechangesVS.java.getPersonhk
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonhkStub.js"></script>
function getPersonhk(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbpaygradechanges/GetPersonhkAction.do?method=getPersonhk',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

