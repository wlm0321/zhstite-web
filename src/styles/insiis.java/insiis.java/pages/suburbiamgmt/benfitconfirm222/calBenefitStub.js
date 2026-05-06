//ODA Generated JavaScript Stub for Benfitconfirm222VS.java.calBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calBenefitStub.js"></script>
function calBenefit(aac001,eae007,aac013,enc010,aae201,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  ODA_TRANSMIT_OBJECT.aac013 = aac013;
  ODA_TRANSMIT_OBJECT.enc010 = enc010;
  ODA_TRANSMIT_OBJECT.aae201 = aae201;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/benfitconfirm222/CalBenefitAction.do?method=calBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

