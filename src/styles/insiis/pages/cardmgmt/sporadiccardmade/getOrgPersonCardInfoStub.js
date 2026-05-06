//ODA Generated JavaScript Stub for SporadicCardMadeVS.java.getOrgPersonCardInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgPersonCardInfoStub.js"></script>
function getOrgPersonCardInfo(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/sporadiccardmade/GetOrgPersonCardInfoAction.do?method=getOrgPersonCardInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

