//ODA Generated JavaScript Stub for BenefitBatchAdjustVS.java.checkAlreadyConfirm
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAlreadyConfirmStub.js"></script>
function checkAlreadyConfirm(aaz001,eae003,aaa036,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  ODA_TRANSMIT_OBJECT.aaa036 = aaa036;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitbatchadjust/CheckAlreadyConfirmAction.do?method=checkAlreadyConfirm',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

