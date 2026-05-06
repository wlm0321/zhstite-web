//ODA Generated JavaScript Stub for BenefitAdjustPolicyVS.java.intelligentSearchOrgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="intelligentSearchOrgInfoStub.js"></script>
function intelligentSearchOrgInfo(start,limit,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitadjustpolicy/IntelligentSearchOrgInfoAction.do?method=intelligentSearchOrgInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

