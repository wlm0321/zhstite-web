//ODA Generated JavaScript Stub for SendCardInfoQueryVS.java.getSendCardInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getSendCardInfoStub.js"></script>
function getSendCardInfo(eab001,aae135,eaz117,eac113,eac116,eaz044,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.eaz117 = eaz117;
  ODA_TRANSMIT_OBJECT.eac113 = eac113;
  ODA_TRANSMIT_OBJECT.eac116 = eac116;
  ODA_TRANSMIT_OBJECT.eaz044 = eaz044;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/sendcardinfoquery/GetSendCardInfoAction.do?method=getSendCardInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

