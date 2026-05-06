//ODA Generated JavaScript Stub for TerminationPaymentVS.java.selectIc30
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectIc30Stub.js"></script>
function selectIc30(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/terminationpayment/SelectIc30Action.do?method=selectIc30',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

