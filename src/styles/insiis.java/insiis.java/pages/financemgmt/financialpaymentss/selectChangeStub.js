//ODA Generated JavaScript Stub for FinacialPaymentssVS.java.selectChange
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectChangeStub.js"></script>
function selectChange(aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financialpaymentss/SelectChangeAction.do?method=selectChange',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

