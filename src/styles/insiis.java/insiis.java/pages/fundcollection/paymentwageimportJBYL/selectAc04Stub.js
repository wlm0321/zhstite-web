//ODA Generated JavaScript Stub for PaymentWageImportJBYLVS.java.selectAc04
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectAc04Stub.js"></script>
function selectAc04(flag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.flag = flag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/paymentwageimportJBYL/SelectAc04Action.do?method=selectAc04',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

