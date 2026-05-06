//ODA Generated JavaScript Stub for FinancialPaymentVS.java.selectChange
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectChangeStub.js"></script>
function selectChange(aae002,param1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.param1 = param1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financialpayment/SelectChangeAction.do?method=selectChange',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

