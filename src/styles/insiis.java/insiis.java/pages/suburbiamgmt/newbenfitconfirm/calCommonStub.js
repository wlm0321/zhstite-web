//ODA Generated JavaScript Stub for BenefitConfirmVS.java.calCommon
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calCommonStub.js"></script>
function calCommon(aac001,aaz159,aaz159s,aic162,aae201,eae007,param1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  ODA_TRANSMIT_OBJECT.aaz159s = aaz159s;
  ODA_TRANSMIT_OBJECT.aic162 = aic162;
  ODA_TRANSMIT_OBJECT.aae201 = aae201;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  ODA_TRANSMIT_OBJECT.param1 = param1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/newbenefitconfirm/CalCommonAction.do?method=calCommon',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

