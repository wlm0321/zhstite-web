//ODA Generated JavaScript Stub for PaymentWageImportJBYLVS.java.unnecessaryPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="unnecessaryPersonStub.js"></script>
function unnecessaryPerson(ac01List,dtolist,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ac01List = ac01List;
  ODA_TRANSMIT_OBJECT.dtolist = dtolist;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/paymentwageimportJBYL/UnnecessaryPersonAction.do?method=unnecessaryPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

