//ODA Generated JavaScript Stub for JgMedFundTransinAlterVS.java.getAd55Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAd55InfoStub.js"></script>
function getAd55Info(aaz308,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/jgmedfundtransinalter/GetAd55InfoAction.do?method=getAd55Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

