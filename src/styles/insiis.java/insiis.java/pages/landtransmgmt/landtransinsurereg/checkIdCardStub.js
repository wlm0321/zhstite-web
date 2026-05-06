//ODA Generated JavaScript Stub for LandtransInsureRegVS.java.checkIdCard
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkIdCardStub.js"></script>
function checkIdCard(aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/landtransinsurereg/CheckIdCardAction.do?method=checkIdCard',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

