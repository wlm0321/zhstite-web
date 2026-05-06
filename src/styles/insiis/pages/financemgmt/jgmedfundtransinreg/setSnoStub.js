//ODA Generated JavaScript Stub for JgSocializedPaymentVS.java.setSno
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="setSnoStub.js"></script>
function setSno(sno,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.sno = sno;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/jgsocializedpayment/SetSnoAction.do?method=setSno',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

