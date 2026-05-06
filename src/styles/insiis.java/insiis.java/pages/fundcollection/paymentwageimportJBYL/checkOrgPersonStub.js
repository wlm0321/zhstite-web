//ODA Generated JavaScript Stub for PaymentWageImportJBYLVS.java.checkOrgPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkOrgPersonStub.js"></script>
function checkOrgPerson(aaz001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/paymentwageimportJBYL/CheckOrgPersonAction.do?method=checkOrgPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

