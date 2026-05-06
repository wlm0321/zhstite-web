//ODA Generated JavaScript Stub for AddRegNewReadVS.java.checkDslw
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkDslwStub.js"></script>
function checkDslw(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/CheckDslwAction.do?method=checkDslw',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

