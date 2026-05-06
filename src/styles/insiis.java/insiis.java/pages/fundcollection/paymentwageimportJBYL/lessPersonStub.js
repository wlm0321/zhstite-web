//ODA Generated JavaScript Stub for PaymentWageImportJBYLVS.java.lessPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="lessPersonStub.js"></script>
function lessPerson(ac01List,dtolist,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ac01List = ac01List;
  ODA_TRANSMIT_OBJECT.dtolist = dtolist;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/paymentwageimportJBYL/LessPersonAction.do?method=lessPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

