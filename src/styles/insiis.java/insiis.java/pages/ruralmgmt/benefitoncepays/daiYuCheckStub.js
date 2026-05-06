//ODA Generated JavaScript Stub for BenefitOncePaysVS.java.daiYuCheck
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="daiYuCheckStub.js"></script>
function daiYuCheck(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/benefitoncepays/DaiYuCheckAction.do?method=daiYuCheck',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

