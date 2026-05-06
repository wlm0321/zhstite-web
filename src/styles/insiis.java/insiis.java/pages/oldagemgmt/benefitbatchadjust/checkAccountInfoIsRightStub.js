//ODA Generated JavaScript Stub for BenefitBatchAdjustVS.java.checkAccountInfoIsRight
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAccountInfoIsRightStub.js"></script>
function checkAccountInfoIsRight(info,eae003,aaa036,aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.info = info;
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  ODA_TRANSMIT_OBJECT.aaa036 = aaa036;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitbatchadjust/CheckAccountInfoIsRightAction.do?method=checkAccountInfoIsRight',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

