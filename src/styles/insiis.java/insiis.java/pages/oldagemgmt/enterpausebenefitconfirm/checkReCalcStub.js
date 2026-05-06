//ODA Generated JavaScript Stub for EnterPauseBenefitConfirmVS.java.checkReCalc
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkReCalcStub.js"></script>
function checkReCalc(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterpausebenefitconfirm/CheckReCalcAction.do?method=checkReCalc',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

