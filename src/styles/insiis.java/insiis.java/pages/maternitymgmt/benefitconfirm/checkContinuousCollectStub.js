//ODA Generated JavaScript Stub for MaternityBenefitConfirmVS.java.checkContinuousCollect
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkContinuousCollectStub.js"></script>
function checkContinuousCollect(aac001,amc020,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.amc020 = amc020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirm/CheckContinuousCollectAction.do?method=checkContinuousCollect',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

