//ODA Generated JavaScript Stub for BenefitOnlinePayAgainVS.java.calculateBenefitAgain
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitAgainStub.js"></script>
function calculateBenefitAgain(aac001,eac044,aae140,eac157,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac044 = eac044;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.eac157 = eac157;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitonlinepayagain/CalculateBenefitAgainAction.do?method=calculateBenefitAgain',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

