//ODA Generated JavaScript Stub for BatchExecuteBusinessVS.java.execute_org
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="execute_orgStub.js"></script>
function execute_org(aaz001,aae002,eaz083,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.eaz083 = eaz083;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/batchexecutebusiness/Execute_orgAction.do?method=execute_org',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

