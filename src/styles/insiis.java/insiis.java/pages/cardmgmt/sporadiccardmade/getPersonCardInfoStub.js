//ODA Generated JavaScript Stub for SporadicCardMadeVS.java.getPersonCardInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonCardInfoStub.js"></script>
function getPersonCardInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/sporadiccardmade/GetPersonCardInfoAction.do?method=getPersonCardInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

