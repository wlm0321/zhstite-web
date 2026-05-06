//ODA Generated JavaScript Stub for VirtualPaymentVS.java.queryPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryPersonStub.js"></script>
function queryPerson(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/virtualpayment/QueryPersonAction.do?method=queryPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

