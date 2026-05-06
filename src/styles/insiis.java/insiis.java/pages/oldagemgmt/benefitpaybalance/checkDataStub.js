//ODA Generated JavaScript Stub for BenefitPayBalanceVS.java.checkData
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkDataStub.js"></script>
function checkData(aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitpaybalance/CheckDataAction.do?method=checkData',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

