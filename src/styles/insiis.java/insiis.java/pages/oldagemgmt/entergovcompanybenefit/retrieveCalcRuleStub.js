//ODA Generated JavaScript Stub for EnterGovCompanyBenefitVS.java.retrieveCalcRule
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveCalcRuleStub.js"></script>
function retrieveCalcRule(aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/entergovcompanybenefit/RetrieveCalcRuleAction.do?method=retrieveCalcRule',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

