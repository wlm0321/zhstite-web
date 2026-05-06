//ODA Generated JavaScript Stub for PersonAccountVS.java.findPersonInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findPersonInsureInfoStub.js"></script>
function findPersonInsureInfo(aab023,eab009,aab001,aab002,eac001,eac002,aac031,aae140,aab301,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab023 = aab023;
  ODA_TRANSMIT_OBJECT.eab009 = eab009;
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  ODA_TRANSMIT_OBJECT.aab002 = aab002;
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  ODA_TRANSMIT_OBJECT.eac002 = eac002;
  ODA_TRANSMIT_OBJECT.aac031 = aac031;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aab301 = aab301;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/personaccount/FindPersonInsureInfoAction.do?method=findPersonInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

