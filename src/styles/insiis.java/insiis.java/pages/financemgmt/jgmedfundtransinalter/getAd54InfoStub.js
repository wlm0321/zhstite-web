//ODA Generated JavaScript Stub for JgMedFundTransinAlterVS.java.getAd54Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAd54InfoStub.js"></script>
function getAd54Info(aaa121,sd,ed,ead041,aac003,aae135,ead041new,ead138,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.sd = sd;
  ODA_TRANSMIT_OBJECT.ed = ed;
  ODA_TRANSMIT_OBJECT.ead041 = ead041;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.ead041new = ead041new;
  ODA_TRANSMIT_OBJECT.ead138 = ead138;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/jgmedfundtransinalter/GetAd54InfoAction.do?method=getAd54Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

