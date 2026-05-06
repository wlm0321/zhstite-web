//ODA Generated JavaScript Stub for InsureRetrievalVS.java.checkAac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAac001Stub.js"></script>
function checkAac001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insureretrieval/CheckAac001Action.do?method=checkAac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

