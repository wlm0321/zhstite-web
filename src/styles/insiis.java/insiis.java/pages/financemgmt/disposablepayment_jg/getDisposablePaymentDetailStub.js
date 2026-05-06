//ODA Generated JavaScript Stub for DisposablePayment_jgVS.java.getDisposablePaymentDetail
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getDisposablePaymentDetailStub.js"></script>
function getDisposablePaymentDetail(ead001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead001 = ead001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/disposablepayment_jg/GetDisposablePaymentDetailAction.do?method=getDisposablePaymentDetail',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

