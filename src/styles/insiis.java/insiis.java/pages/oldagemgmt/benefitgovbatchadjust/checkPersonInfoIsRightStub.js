//ODA Generated JavaScript Stub for BenefitGovBatchAdjustVS.java.checkPersonInfoIsRight
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonInfoIsRightStub.js"></script>
function checkPersonInfoIsRight(aaz001,aae041,info,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae041 = aae041;
  ODA_TRANSMIT_OBJECT.info = info;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitgovbatchadjust/CheckPersonInfoIsRightAction.do?method=checkPersonInfoIsRight',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

