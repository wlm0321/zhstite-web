//ODA Generated JavaScript Stub for InsureRegVS.java.produceAab001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="produceAab001Stub.js"></script>
function produceAab001(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurereg/ProduceAab001Action.do?method=produceAab001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

