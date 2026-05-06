//ODA Generated JavaScript Stub for JuBaoDeferredcontrApplyVS.java.PaymentOver15Years
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="PaymentOver15YearsStub.js"></script>
function PaymentOver15Years(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/jubaodeferredcontrapply/PaymentOver15YearsAction.do?method=PaymentOver15Years',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

