//ODA Generated JavaScript Stub for BeneFitOnlinePayVS.java.calculateBenefitOnline
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitOnlineStub.js"></script>
function calculateBenefitOnline(aac001,aae140,aae030,aac006,eac044,eac157,jgnxzr,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae030 = aae030;
  ODA_TRANSMIT_OBJECT.aac006 = aac006;
  ODA_TRANSMIT_OBJECT.eac044 = eac044;
  ODA_TRANSMIT_OBJECT.eac157 = eac157;
  ODA_TRANSMIT_OBJECT.jgnxzr = jgnxzr;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitonlinepay/CalculateBenefitOnlineAction.do?method=calculateBenefitOnline',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

