//ODA Generated JavaScript Stub for PersonArchiveQueryVS.java.getInsureCollectInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsureCollectInfoStub.js"></script>
function getInsureCollectInfo(aac001,aae140,aae003beg,aae003end,aae078,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae003beg = aae003beg;
  ODA_TRANSMIT_OBJECT.aae003end = aae003end;
  ODA_TRANSMIT_OBJECT.aae078 = aae078;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/nsofz/personarchivequery/GetInsureCollectInfoAction.do?method=getInsureCollectInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

