//ODA Generated JavaScript Stub for LandPayMentVS.java.checkPersonInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonInsureInfoStub.js"></script>
function checkPersonInsureInfo(aac001,aaa121,aaa122,aic020,aae002,aae001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.aaa122 = aaa122;
  ODA_TRANSMIT_OBJECT.aic020 = aic020;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/landpayment/CheckPersonInsureInfoAction.do?method=checkPersonInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

