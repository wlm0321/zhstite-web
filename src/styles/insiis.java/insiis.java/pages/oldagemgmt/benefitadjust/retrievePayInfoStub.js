//ODA Generated JavaScript Stub for BenefitAdjustVS.java.retrievePayInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrievePayInfoStub.js"></script>
function retrievePayInfo(aac001,param1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.param1 = param1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitadjust/RetrievePayInfoAction.do?method=retrievePayInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

