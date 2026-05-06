//ODA Generated JavaScript Stub for CardTerminateVS.java.getCardInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCardInfoStub.js"></script>
function getCardInfo(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/cardterminate/GetCardInfoAction.do?method=getCardInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

