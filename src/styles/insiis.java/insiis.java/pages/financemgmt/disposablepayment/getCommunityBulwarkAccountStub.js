//ODA Generated JavaScript Stub for DisposablePaymentVS.java.getCommunityBulwarkAccount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCommunityBulwarkAccountStub.js"></script>
function getCommunityBulwarkAccount(aaa121,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/disposablepayment/GetCommunityBulwarkAccountAction.do?method=getCommunityBulwarkAccount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

